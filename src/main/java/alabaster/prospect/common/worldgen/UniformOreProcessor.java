package alabaster.prospect.common.worldgen;

import alabaster.prospect.Config;
import alabaster.prospect.common.registry.ProspectStructureTypes;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.util.random.WeightedEntry;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalLong;
import java.util.concurrent.atomic.AtomicReference;

public class UniformOreProcessor extends StructureProcessor {

    private static final String LOOT_TABLE_TAG = "LootTable";
    private static final String PERSISTENT_DATA_TAG = "NeoForgeData";

    private static final Map<Block, Block> VANILLA_ORES = Map.of(
            Blocks.RAW_COPPER_BLOCK, Blocks.COPPER_ORE,
            Blocks.RAW_IRON_BLOCK, Blocks.IRON_ORE,
            Blocks.RAW_GOLD_BLOCK, Blocks.GOLD_ORE,
            Blocks.COAL_BLOCK, Blocks.COAL_ORE);

    private record Settings(List<Block> targets, SimpleWeightedRandomList<Block> options, Optional<ResourceLocation> lootBase, Map<Block, ResourceLocation> lootByOre,
                            float oreChance, List<Block> oreTargets, Map<Block, Block> ores) {
    }

    private static final MapCodec<Settings> SETTINGS_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            BuiltInRegistries.BLOCK.byNameCodec().listOf().fieldOf("targets").forGetter(Settings::targets),
            SimpleWeightedRandomList.wrappedCodec(BuiltInRegistries.BLOCK.byNameCodec()).fieldOf("options").forGetter(Settings::options),
            ResourceLocation.CODEC.optionalFieldOf("loot_base").forGetter(Settings::lootBase),
            Codec.unboundedMap(BuiltInRegistries.BLOCK.byNameCodec(), ResourceLocation.CODEC).optionalFieldOf("loot_by_ore", Map.of()).forGetter(Settings::lootByOre),
            Codec.floatRange(0.0F, 1.0F).optionalFieldOf("ore_chance", 0.0F).forGetter(Settings::oreChance),
            BuiltInRegistries.BLOCK.byNameCodec().listOf().optionalFieldOf("ore_targets", List.of()).forGetter(Settings::oreTargets),
            Codec.unboundedMap(BuiltInRegistries.BLOCK.byNameCodec(), BuiltInRegistries.BLOCK.byNameCodec()).optionalFieldOf("ores", VANILLA_ORES).forGetter(Settings::ores)
    ).apply(instance, Settings::new));

    public static final MapCodec<UniformOreProcessor> CODEC = SETTINGS_CODEC.xmap(settings -> new UniformOreProcessor(settings, OptionalLong.empty(), new AtomicReference<>()), processor -> processor.spec);

    private record Theme(Block raw, @Nullable Block ore, @Nullable ModdedOres.Entry modded) {
    }

    private record Themes(List<ModdedOres.Entry> entries, SimpleWeightedRandomList<Theme> list) {
    }

    private final Settings spec;
    private final OptionalLong seed;
    private final AtomicReference<Themes> themes;

    private UniformOreProcessor(Settings spec, OptionalLong seed, AtomicReference<Themes> themes) {
        this.spec = spec;
        this.seed = seed;
        this.themes = themes;
    }

    public UniformOreProcessor seeded(long theme) {
        return new UniformOreProcessor(spec, OptionalLong.of(theme), themes);
    }

    private RandomSource random(BlockPos offset) {
        return RandomSource.create(seed.isPresent() ? seed.getAsLong() : Mth.getSeed(offset));
    }

    private Optional<Theme> pick(BlockPos offset) {
        List<ModdedOres.Entry> modded = ModdedOres.get();
        if (modded.isEmpty()) {
            return spec.options().getRandomValue(random(offset)).map(this::vanilla);
        }
        return themes(modded).list().getRandomValue(random(offset));
    }

    private Themes themes(List<ModdedOres.Entry> modded) {
        Themes current = themes.get();
        if (current != null && current.entries() == modded) return current;
        SimpleWeightedRandomList.Builder<Theme> builder = SimpleWeightedRandomList.builder();
        int total = 0;
        List<WeightedEntry.Wrapper<Block>> options = spec.options().unwrap();
        for (WeightedEntry.Wrapper<Block> option : options) {
            builder.add(vanilla(option.data()), option.weight().asInt());
            total += option.weight().asInt();
        }
        int each = Math.max(1, Math.round((float) total / Math.max(1, options.size())));
        for (ModdedOres.Entry entry : modded) {
            builder.add(new Theme(entry.raw(), entry.ore(), entry), each);
        }
        current = new Themes(modded, builder.build());
        themes.set(current);
        return current;
    }

    private Theme vanilla(Block raw) {
        return new Theme(raw, spec.ores().get(raw), null);
    }

    @Nullable
    private CompoundTag themedLoot(@Nullable CompoundTag nbt, BlockPos offset) {
        Optional<ResourceLocation> lootBase = spec.lootBase();
        if (nbt == null || !Config.MINE_THEMED_LOOT.get() || lootBase.isEmpty() || !lootBase.get().toString().equals(nbt.getString(LOOT_TABLE_TAG))) return null;
        Theme theme = pick(offset).orElse(null);
        if (theme == null) return null;
        CompoundTag copy = nbt.copy();
        if (theme.modded() != null) {
            CompoundTag data = copy.getCompound(PERSISTENT_DATA_TAG);
            data.putString(ModdedOres.THEME_KEY, theme.modded().metal());
            copy.put(PERSISTENT_DATA_TAG, data);
            return copy;
        }
        ResourceLocation table = spec.lootByOre().get(theme.raw());
        if (table == null) return null;
        copy.putString(LOOT_TABLE_TAG, table.toString());
        return copy;
    }

    @Nullable
    @Override
    public StructureTemplate.StructureBlockInfo processBlock(LevelReader level, BlockPos offset, BlockPos pos, StructureTemplate.StructureBlockInfo blockInfo,
                                                             StructureTemplate.StructureBlockInfo relativeBlockInfo, StructurePlaceSettings settings) {
        Block block = relativeBlockInfo.state().getBlock();
        if (spec.targets().contains(block)) {
            return pick(offset)
                    .map(theme -> new StructureTemplate.StructureBlockInfo(relativeBlockInfo.pos(), placed(theme, relativeBlockInfo.pos()).defaultBlockState(), null))
                    .orElse(relativeBlockInfo);
        }
        if (spec.oreTargets().contains(block)) {
            return pick(offset)
                    .map(Theme::ore)
                    .map(ore -> new StructureTemplate.StructureBlockInfo(relativeBlockInfo.pos(), ore.defaultBlockState(), null))
                    .orElse(relativeBlockInfo);
        }
        CompoundTag loot = themedLoot(relativeBlockInfo.nbt(), offset);
        return loot == null ? relativeBlockInfo : new StructureTemplate.StructureBlockInfo(relativeBlockInfo.pos(), relativeBlockInfo.state(), loot);
    }

    private Block placed(Theme theme, BlockPos pos) {
        if (theme.modded() == null || spec.oreChance() <= 0.0F) return theme.raw();
        return RandomSource.create(Mth.getSeed(pos)).nextFloat() < spec.oreChance() ? theme.modded().ore() : theme.raw();
    }

    @Nullable
    @Override
    public StructureTemplate.StructureEntityInfo processEntity(LevelReader level, BlockPos seedPos, StructureTemplate.StructureEntityInfo rawEntityInfo,
                                                               StructureTemplate.StructureEntityInfo entityInfo, StructurePlaceSettings settings, StructureTemplate template) {
        CompoundTag loot = themedLoot(entityInfo.nbt, seedPos);
        return loot == null ? entityInfo : new StructureTemplate.StructureEntityInfo(entityInfo.pos, entityInfo.blockPos, loot);
    }

    @Override
    protected StructureProcessorType<?> getType() {
        return ProspectStructureTypes.UNIFORM_ORE.get();
    }
}