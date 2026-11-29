package alabaster.prospect.data.loot;

import alabaster.prospect.common.registry.ProspectModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolSingletonContainer;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

import java.util.function.BiConsumer;

public class ProspectPanningLoot implements LootTableSubProvider {

    public ProspectPanningLoot(HolderLookup.Provider registries) {
    }

    @Override
    public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> output) {
        output.accept(ProspectLootKeys.panning("badlands"), table(
                entry(Items.RED_SAND, 16, -2),
                entry(Items.RAW_GOLD, 12),
                entry(Items.GOLD_NUGGET, 8),
                entry(ProspectModItems.RUBY.get(), 4, 1)));

        output.accept(ProspectLootKeys.panning("basalt_deltas"), table(
                entry(Items.BASALT, 18, -2),
                entry(Items.BLACKSTONE, 16, -2),
                entry(Items.GOLD_NUGGET, 12),
                entry(Items.RAW_GOLD, 8),
                entry(Items.QUARTZ, 6),
                entry(Items.NETHERITE_SCRAP, 1)));

        output.accept(ProspectLootKeys.panning("cherry_grove"), table(
                entry(Items.GRAVEL, 14, -2),
                entry(Items.PINK_PETALS, 10, -2),
                entry(Items.RAW_COPPER, 10),
                entry(Items.IRON_NUGGET, 8),
                entry(Items.GOLD_NUGGET, 8),
                entry(ProspectModItems.TOPAZ.get(), 5, 1),
                entry(Items.AMETHYST_SHARD, 4),
                entry(Items.EMERALD, 1, 1)));

        output.accept(ProspectLootKeys.panning("crimson_forest"), table(
                entry(Items.NETHERRACK, 16, -2),
                entry(Items.GOLD_NUGGET, 12),
                entry(Items.CRIMSON_FUNGUS, 10),
                entry(Items.QUARTZ, 8),
                entry(Items.SHROOMLIGHT, 6, 1),
                entry(Items.RAW_GOLD, 4),
                entry(Items.NETHERITE_SCRAP, 1)));

        output.accept(ProspectLootKeys.panning("default"), table(
                entry(Items.COBBLESTONE, 20, -2),
                entry(Items.RAW_COPPER, 12),
                entry(Items.IRON_NUGGET, 10),
                entry(Items.GOLD_NUGGET, 8),
                entry(Items.DIAMOND, 1, 1),
                entry(Items.EMERALD, 1, 1),
                entry(ProspectModItems.TOPAZ.get(), 1, 1),
                entry(ProspectModItems.SAPPHIRE.get(), 1, 1),
                entry(ProspectModItems.RUBY.get(), 1, 1)));

        output.accept(ProspectLootKeys.panning("desert"), table(
                entry(Items.SAND, 18, -2),
                entry(Items.GOLD_NUGGET, 12),
                entry(Items.BONE, 8),
                entry(Items.IRON_NUGGET, 8),
                entry(Items.RAW_GOLD, 6),
                entry(ProspectModItems.RUBY.get(), 5, 1)));

        output.accept(ProspectLootKeys.panning("jungle"), table(
                entry(Items.GRAVEL, 16, -2),
                entry(Items.RAW_COPPER, 12),
                entry(Items.COCOA_BEANS, 10),
                entry(Items.IRON_NUGGET, 10),
                entry(Items.GOLD_NUGGET, 6),
                entry(Items.EMERALD, 1, 1),
                entry(ProspectModItems.TOPAZ.get(), 6, 1)));

        output.accept(ProspectLootKeys.panning("nether_default"), table(
                entry(Items.NETHERRACK, 20, -2),
                entry(Items.GOLD_NUGGET, 12),
                entry(Items.QUARTZ, 10),
                entry(Items.GLOWSTONE_DUST, 8),
                entry(Items.SOUL_SAND, 4, -2),
                entry(Items.RAW_GOLD, 4),
                entry(Items.NETHERITE_SCRAP, 1)));

        output.accept(ProspectLootKeys.panning("nether_wastes"), table(
                entry(Items.NETHERRACK, 22, -2),
                entry(Items.GOLD_NUGGET, 12),
                entry(Items.QUARTZ, 10),
                entry(Items.GLOWSTONE_DUST, 6),
                entry(Items.RAW_GOLD, 4),
                entry(Items.NETHERITE_SCRAP, 1)));

        output.accept(ProspectLootKeys.panning("ocean"), table(
                entry(Items.PRISMARINE_SHARD, 18),
                entry(Items.KELP, 10, -2),
                entry(Items.IRON_NUGGET, 10),
                entry(Items.PRISMARINE_CRYSTALS, 6, 1),
                entry(Items.GOLD_NUGGET, 6),
                entry(Items.NAUTILUS_SHELL, 1, 1)));

        output.accept(ProspectLootKeys.panning("river"), table(
                entry(Items.GRAVEL, 16, -2),
                entry(Items.GOLD_NUGGET, 16),
                entry(Items.IRON_NUGGET, 10),
                entry(Items.RAW_COPPER, 8),
                entry(Items.CLAY_BALL, 6, -2),
                entry(Items.RAW_GOLD, 4),
                entry(ProspectModItems.RUBY.get(), 1, 1),
                entry(ProspectModItems.SAPPHIRE.get(), 1, 1),
                entry(ProspectModItems.TOPAZ.get(), 1, 1),
                entry(Items.DIAMOND, 1, 1)));

        output.accept(ProspectLootKeys.panning("snowy"), table(
                entry(Items.GRAVEL, 14, -2),
                entry(Items.SNOWBALL, 10, -2),
                entry(Items.RAW_IRON, 10),
                entry(Items.IRON_NUGGET, 10),
                entry(Items.GOLD_NUGGET, 6),
                entry(ProspectModItems.SAPPHIRE.get(), 6, 1),
                entry(Items.DIAMOND, 1, 1)));

        output.accept(ProspectLootKeys.panning("soul_sand_valley"), table(
                entry(Items.SOUL_SAND, 18, -2),
                entry(Items.SOUL_SOIL, 14, -2),
                entry(Items.BONE, 10),
                entry(Items.QUARTZ, 10),
                entry(Items.GOLD_NUGGET, 8),
                entry(Items.GLOWSTONE_DUST, 6),
                entry(Items.NETHERITE_SCRAP, 1)));

        output.accept(ProspectLootKeys.panning("swamp"), table(
                entry(Items.CLAY_BALL, 20, -2),
                entry(Items.SLIME_BALL, 10),
                entry(Items.LILY_PAD, 8, -2),
                entry(Items.IRON_NUGGET, 10),
                entry(Items.GOLD_NUGGET, 6),
                entry(ProspectModItems.SAPPHIRE.get(), 1, 1)));

        output.accept(ProspectLootKeys.panning("taiga"), table(
                entry(Items.GRAVEL, 16, -2),
                entry(Items.RAW_IRON, 12),
                entry(Items.IRON_NUGGET, 10),
                entry(Items.GOLD_NUGGET, 6),
                entry(ProspectModItems.SAPPHIRE.get(), 6, 1),
                entry(Items.DIAMOND, 1, 1)));

        output.accept(ProspectLootKeys.panning("volcanic"), table(
                entry(Items.BASALT, 16, -2),
                entry(Items.GOLD_NUGGET, 10),
                entry(Items.RAW_IRON, 8),
                entry(Items.QUARTZ, 6),
                entry(Items.RAW_GOLD, 4),
                entry(Items.OBSIDIAN, 3),
                entry(ProspectModItems.RUBY.get(), 2, 1),
                entry(Items.DIAMOND, 1, 1)));

        output.accept(ProspectLootKeys.panning("warped_forest"), table(
                entry(Items.WARPED_NYLIUM, 14, -2),
                entry(Items.GOLD_NUGGET, 12),
                entry(Items.WARPED_FUNGUS, 10),
                entry(Items.QUARTZ, 8),
                entry(Items.SHROOMLIGHT, 6, 1),
                entry(Items.RAW_GOLD, 4),
                entry(Items.NETHERITE_SCRAP, 1)));

        output.accept(ProspectLootKeys.panning("windswept_hills"), table(
                entry(Items.COBBLESTONE, 16, -2),
                entry(Items.RAW_IRON, 12),
                entry(Items.RAW_COPPER, 10),
                entry(Items.EMERALD, 6, 1),
                entry(Items.GOLD_NUGGET, 6),
                entry(Items.DIAMOND, 2, 1),
                entry(ProspectModItems.TOPAZ.get(), 1, 1)));
    }

    private static LootTable.Builder table(LootPoolSingletonContainer.Builder<?>... entries) {
        LootPool.Builder pool = LootPool.lootPool().name("default").setRolls(ConstantValue.exactly(1));
        for (LootPoolSingletonContainer.Builder<?> entry : entries) {
            pool.add(entry);
        }
        return LootTable.lootTable().withPool(pool);
    }

    private static LootPoolSingletonContainer.Builder<?> entry(ItemLike item, int weight) {
        return LootItem.lootTableItem(item).setWeight(weight);
    }

    private static LootPoolSingletonContainer.Builder<?> entry(ItemLike item, int weight, int quality) {
        return entry(item, weight).setQuality(quality);
    }
}
