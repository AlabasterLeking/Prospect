package alabaster.prospect.common.loot;

import alabaster.prospect.common.registry.ProspectLootModifiers;
import alabaster.prospect.common.worldgen.ModdedOres;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;
import org.jetbrains.annotations.Nullable;

public class MineOreThemeModifier extends LootModifier {

    public static final MapCodec<MineOreThemeModifier> CODEC = RecordCodecBuilder.mapCodec(instance -> codecStart(instance).apply(instance, MineOreThemeModifier::new));

    public MineOreThemeModifier(LootItemCondition[] conditions) {
        super(conditions);
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> loot, LootContext context) {
        String metal = theme(context);
        if (metal == null) return loot;
        ModdedOres.Entry entry = ModdedOres.byMetal(metal);
        if (entry == null) return loot;
        RandomSource random = context.getRandom();
        int rolls = 1 + random.nextInt(3);
        for (int i = 0; i < rolls; i++) {
            int roll = random.nextInt(22);
            if (roll < 10) {
                add(loot, entry.rawItem(), 2, 6, random);
            } else if (roll < 16) {
                add(loot, entry.ingot(), 1, 3, random);
            } else {
                add(loot, entry.nugget(), 3, 9, random);
            }
        }
        return loot;
    }

    private static void add(ObjectArrayList<ItemStack> loot, @Nullable Item item, int min, int max, RandomSource random) {
        if (item == null) return;
        loot.add(new ItemStack(item, min + random.nextInt(max - min + 1)));
    }

    @Nullable
    private static String theme(LootContext context) {
        Entity entity = context.getParamOrNull(LootContextParams.ATTACKING_ENTITY);
        if (entity != null && entity.getPersistentData().contains(ModdedOres.THEME_KEY)) {
            return entity.getPersistentData().getString(ModdedOres.THEME_KEY);
        }
        Vec3 origin = context.getParamOrNull(LootContextParams.ORIGIN);
        if (origin == null) return null;
        BlockEntity blockEntity = context.getLevel().getBlockEntity(BlockPos.containing(origin));
        if (blockEntity == null) return null;
        CompoundTag data = blockEntity.getPersistentData();
        return data.contains(ModdedOres.THEME_KEY) ? data.getString(ModdedOres.THEME_KEY) : null;
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return ProspectLootModifiers.MINE_ORE_THEME.get();
    }
}
