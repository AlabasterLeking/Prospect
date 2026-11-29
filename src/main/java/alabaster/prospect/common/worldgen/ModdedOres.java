package alabaster.prospect.common.worldgen;

import alabaster.prospect.Config;
import alabaster.prospect.Prospect;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.TagsUpdatedEvent;
import org.jetbrains.annotations.Nullable;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;
import java.util.function.Predicate;
import java.util.stream.Collectors;

@EventBusSubscriber(modid = Prospect.MODID)
public final class ModdedOres {

    public static final String THEME_KEY = "prospect_ore_theme";
    private static final String RAW_BLOCK_PREFIX = "storage_blocks/raw_";
    private static final TagKey<Block> STONE_ORES = blockTag("ores_in_ground/stone");
    private static final List<TagKey<Block>> OTHER_GROUNDS = List.of(blockTag("ores_in_ground/deepslate"), blockTag("ores_in_ground/netherrack"), blockTag("ores_in_ground/end_stone"));
    private static final List<String> OTHER_GROUND_NAMES = List.of("deepslate", "nether", "end_");

    public record Entry(String metal, Block raw, Block ore, @Nullable Item rawItem, @Nullable Item ingot, @Nullable Item nugget) {
    }

    private static volatile List<Entry> detected;
    private static volatile List<Entry> filtered;
    private static volatile List<? extends String> filteredBy;

    private ModdedOres() {
    }

    public static List<Entry> get() {
        if (!Config.MODDED_ORES.get()) return List.of();
        List<Entry> entries = detected;
        if (entries == null) {
            synchronized (ModdedOres.class) {
                entries = detected;
                if (entries == null) {
                    entries = detect();
                    detected = entries;
                }
            }
        }
        List<? extends String> values = Config.MODDED_ORE_BLACKLIST.get();
        List<Entry> result = filtered;
        if (result != null && values.equals(filteredBy)) return result;
        Set<String> blacklist = values.stream().map(value -> value.toLowerCase(Locale.ROOT)).collect(Collectors.toSet());
        List<Entry> source = entries;
        result = blacklist.isEmpty() ? source : source.stream().filter(entry -> !blacklisted(entry, blacklist)).toList();
        filtered = result;
        filteredBy = values;
        return result;
    }

    @Nullable
    public static Entry byMetal(String metal) {
        for (Entry entry : get()) {
            if (entry.metal().equals(metal)) return entry;
        }
        return null;
    }

    @SubscribeEvent
    public static void onTagsUpdated(TagsUpdatedEvent event) {
        synchronized (ModdedOres.class) {
            detected = null;
            filtered = null;
        }
    }

    private static boolean blacklisted(Entry entry, Set<String> blacklist) {
        ResourceLocation raw = BuiltInRegistries.BLOCK.getKey(entry.raw());
        ResourceLocation ore = BuiltInRegistries.BLOCK.getKey(entry.ore());
        return blacklist.contains(entry.metal()) || blacklist.contains(raw.toString()) || blacklist.contains(ore.toString()) || blacklist.contains(raw.getNamespace());
    }

    private static List<Entry> detect() {
        Map<String, Entry> found = new TreeMap<>();
        BuiltInRegistries.BLOCK.getTagNames()
                .filter(tag -> tag.location().getNamespace().equals("c") && tag.location().getPath().startsWith(RAW_BLOCK_PREFIX))
                .forEach(tag -> {
                    String metal = tag.location().getPath().substring(RAW_BLOCK_PREFIX.length());
                    if (metal.isEmpty() || metal.contains("/")) return;
                    Block raw = pick(BuiltInRegistries.BLOCK, tag, block -> true);
                    if (raw == null || BuiltInRegistries.BLOCK.getKey(raw).getNamespace().equals(ResourceLocation.DEFAULT_NAMESPACE)) return;
                    Block ore = stoneOre(metal);
                    if (ore == null) return;
                    found.put(metal, new Entry(metal, raw, ore,
                            pick(BuiltInRegistries.ITEM, itemTag("raw_materials/" + metal), item -> true),
                            pick(BuiltInRegistries.ITEM, itemTag("ingots/" + metal), item -> true),
                            pick(BuiltInRegistries.ITEM, itemTag("nuggets/" + metal), item -> true)));
                });
        return List.copyOf(found.values());
    }

    @Nullable
    private static Block stoneOre(String metal) {
        TagKey<Block> ores = blockTag("ores/" + metal);
        Block stone = pick(BuiltInRegistries.BLOCK, ores, block -> block.defaultBlockState().is(STONE_ORES));
        if (stone != null) return stone;
        return pick(BuiltInRegistries.BLOCK, ores, block -> {
            if (OTHER_GROUNDS.stream().anyMatch(ground -> block.defaultBlockState().is(ground))) return false;
            String path = BuiltInRegistries.BLOCK.getKey(block).getPath();
            return OTHER_GROUND_NAMES.stream().noneMatch(path::contains);
        });
    }

    @Nullable
    private static <T> T pick(Registry<T> registry, TagKey<T> tag, Predicate<T> filter) {
        Optional<HolderSet.Named<T>> set = registry.getTag(tag);
        if (set.isEmpty()) return null;
        return set.get().stream()
                .map(Holder::value)
                .filter(filter)
                .min(Comparator.comparing((T value) -> registry.getKey(value).getNamespace().equals(ResourceLocation.DEFAULT_NAMESPACE)).thenComparing(value -> registry.getKey(value).toString()))
                .orElse(null);
    }

    private static TagKey<Block> blockTag(String path) {
        return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("c", path));
    }

    private static TagKey<Item> itemTag(String path) {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", path));
    }
}
