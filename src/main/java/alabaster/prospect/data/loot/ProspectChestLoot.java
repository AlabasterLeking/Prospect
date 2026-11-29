package alabaster.prospect.data.loot;

import alabaster.prospect.common.registry.ProspectEnchantments;
import alabaster.prospect.common.registry.ProspectModItems;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.NestedLootTable;
import net.minecraft.world.level.storage.loot.functions.SetEnchantmentsFunction;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.function.BiConsumer;

import static alabaster.prospect.data.loot.LootHelpers.abandonedMineMap;
import static alabaster.prospect.data.loot.LootHelpers.damaged;
import static alabaster.prospect.data.loot.LootHelpers.empty;
import static alabaster.prospect.data.loot.LootHelpers.item;
import static alabaster.prospect.data.loot.LootHelpers.pool;

public class ProspectChestLoot implements LootTableSubProvider {

    private final HolderLookup.Provider registries;

    public ProspectChestLoot(HolderLookup.Provider registries) {
        this.registries = registries;
    }

    @Override
    public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> output) {
        Holder<Enchantment> panningLuck = registries.lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ProspectEnchantments.PANNING_LUCK);

        output.accept(ProspectLootKeys.ABANDONED_MINE, LootTable.lootTable()
                .withPool(pool(3, 6)
                        .add(item(ProspectModItems.DYNAMITE.get(), 10, 1, 3))
                        .add(item(Items.GUNPOWDER, 8, 1, 4))
                        .add(item(ProspectModItems.WOODEN_RAIL.get(), 10, 4, 12))
                        .add(item(Items.RAIL, 5, 2, 6))
                        .add(item(Items.TORCH, 10, 3, 10))
                        .add(item(Items.RAW_IRON, 8, 1, 4))
                        .add(item(Items.RAW_COPPER, 8, 2, 5))
                        .add(item(Items.RAW_GOLD, 4, 1, 2))
                        .add(item(Items.COAL, 8, 2, 6))
                        .add(item(Items.BREAD, 5, 1, 3))
                        .add(damaged(Items.IRON_PICKAXE, 2, 0.2F, 0.6F))
                        .add(damaged(Items.STONE_PICKAXE, 4, 0.2F, 0.8F))
                        .add(item(ProspectModItems.MINING_HELMET.get(), 1))
                        .add(item(ProspectModItems.STICKY_DYNAMITE.get(), 3, 1, 3))
                        .add(item(ProspectModItems.LAUNCH_RAIL.get(), 2, 1, 2))
                        .add(item(ProspectModItems.PAYLOAD_RAIL.get(), 2, 1, 2))
                        .add(item(ProspectModItems.EXTINGUISHED_LANTERN.get(), 3))
                        .add(item(ProspectModItems.ROCK_CANDY.get(), 4, 1, 3)))
                .withPool(pool(1, 1)
                        .add(empty(10))
                        .add(item(ProspectModItems.RUBY.get(), 1))
                        .add(item(ProspectModItems.SAPPHIRE.get(), 1))
                        .add(item(ProspectModItems.TOPAZ.get(), 1))
                        .add(item(Items.DIAMOND, 1)))
                .withPool(pool(1, 1)
                        .add(empty(14))
                        .add(damaged(ProspectModItems.GRAPPLING_HOOK.get(), 2, 0.2F, 0.6F))
                        .add(item(ProspectModItems.ALTIMETER.get(), 2))
                        .add(damaged(ProspectModItems.IRON_PAN.get(), 2, 0.3F, 0.8F))
                        .add(damaged(ProspectModItems.PROSPECTING_PICKAXE.get(), 1, 0.4F, 0.8F))
                        .add(item(ProspectModItems.PORTABLE_SMELTER.get(), 1))
                        .add(item(Items.BOOK, 1)
                                .apply(new SetEnchantmentsFunction.Builder().withEnchantment(panningLuck, UniformGenerator.between(1, 2))))));

        output.accept(ProspectLootKeys.ABANDONED_MINE_COAL, LootTable.lootTable()
                .withPool(pool(1, 1)
                        .add(NestedLootTable.lootTableReference(ProspectLootKeys.ABANDONED_MINE).setWeight(1)))
                .withPool(pool(1, 3)
                        .add(item(Items.COAL, 10, 4, 12))
                        .add(item(Items.CHARCOAL, 4, 2, 6))
                        .add(item(Items.TORCH, 6, 4, 12))
                        .add(item(Items.CAMPFIRE, 2))
                        .add(item(Items.FLINT_AND_STEEL, 2))
                        .add(item(ProspectModItems.PORTABLE_SMELTER.get(), 1))
                        .add(item(ProspectModItems.EXTINGUISHED_LANTERN.get(), 2))));

        output.accept(ProspectLootKeys.ABANDONED_MINE_COPPER, LootTable.lootTable()
                .withPool(pool(1, 1)
                        .add(NestedLootTable.lootTableReference(ProspectLootKeys.ABANDONED_MINE).setWeight(1)))
                .withPool(pool(1, 3)
                        .add(item(Items.RAW_COPPER, 10, 3, 9))
                        .add(item(Items.COPPER_INGOT, 6, 2, 5))
                        .add(item(Items.LIGHTNING_ROD, 2))
                        .add(item(Items.BRUSH, 2))
                        .add(item(Items.SPYGLASS, 1))
                        .add(damaged(ProspectModItems.COPPER_PAN.get(), 2, 0.2F, 0.7F))
                        .add(item(ProspectModItems.ALTIMETER.get(), 1))));

        output.accept(ProspectLootKeys.ABANDONED_MINE_GOLD, LootTable.lootTable()
                .withPool(pool(1, 1)
                        .add(NestedLootTable.lootTableReference(ProspectLootKeys.ABANDONED_MINE).setWeight(1)))
                .withPool(pool(1, 3)
                        .add(item(Items.RAW_GOLD, 10, 1, 4))
                        .add(item(Items.GOLD_NUGGET, 8, 3, 9))
                        .add(item(Items.GOLD_INGOT, 4, 1, 2))
                        .add(item(Items.GOLDEN_PICKAXE, 2))
                        .add(item(Items.CLOCK, 1))
                        .add(damaged(ProspectModItems.GOLDEN_PAN.get(), 2, 0.2F, 0.7F)))
                .withPool(pool(1, 1)
                        .add(empty(4))
                        .add(item(ProspectModItems.RUBY.get(), 1))
                        .add(item(ProspectModItems.SAPPHIRE.get(), 1))
                        .add(item(ProspectModItems.TOPAZ.get(), 1))
                        .add(item(Items.DIAMOND, 1)))
                .withPool(pool(1, 1)
                        .add(empty(6))
                        .add(item(Items.GOLD_BLOCK, 1))));

        output.accept(ProspectLootKeys.ABANDONED_MINE_IRON, LootTable.lootTable()
                .withPool(pool(1, 1)
                        .add(NestedLootTable.lootTableReference(ProspectLootKeys.ABANDONED_MINE).setWeight(1)))
                .withPool(pool(1, 3)
                        .add(item(Items.RAW_IRON, 10, 2, 6))
                        .add(item(Items.IRON_INGOT, 6, 1, 3))
                        .add(item(Items.IRON_NUGGET, 6, 3, 9))
                        .add(item(Items.CHAIN, 3, 2, 5))
                        .add(item(Items.BUCKET, 2))
                        .add(item(Items.SHEARS, 2))
                        .add(damaged(ProspectModItems.IRON_PAN.get(), 2, 0.2F, 0.7F))
                        .add(damaged(ProspectModItems.GRAPPLING_HOOK.get(), 1, 0.2F, 0.6F))));

        output.accept(ProspectLootKeys.PROSPECTOR_CAMP, LootTable.lootTable()
                .withPool(pool(4, 7)
                        .add(item(Items.TORCH, 10, 4, 12))
                        .add(item(Items.BREAD, 8, 1, 3))
                        .add(item(Items.COAL, 8, 2, 8))
                        .add(item(Items.RAW_COPPER, 8, 2, 6))
                        .add(item(Items.RAW_IRON, 7, 1, 4))
                        .add(item(Items.RAW_GOLD, 4, 1, 3))
                        .add(item(Items.GUNPOWDER, 5, 1, 4))
                        .add(item(Items.RAIL, 5, 2, 8))
                        .add(item(Items.STRING, 5, 1, 3))
                        .add(item(ProspectModItems.DYNAMITE.get(), 4, 1, 3))
                        .add(item(ProspectModItems.ROCK_CANDY.get(), 6, 1, 4))
                        .add(item(ProspectModItems.STICKY_DYNAMITE.get(), 2, 1, 3))
                        .add(item(ProspectModItems.WOODEN_RAIL.get(), 4, 4, 12)))
                .withPool(pool(1, 2)
                        .add(item(ProspectModItems.RUBY.get(), 3, 1, 2))
                        .add(item(ProspectModItems.SAPPHIRE.get(), 3, 1, 2))
                        .add(item(ProspectModItems.TOPAZ.get(), 3, 1, 2))
                        .add(item(Items.EMERALD, 2, 1, 3))
                        .add(item(Items.AMETHYST_SHARD, 2, 1, 4)))
                .withPool(pool(1, 1)
                        .add(empty(5))
                        .add(damaged(Items.IRON_PICKAXE, 3, 0.3F, 0.8F))
                        .add(item(ProspectModItems.COPPER_PAN.get(), 3))
                        .add(item(ProspectModItems.IRON_PAN.get(), 1))
                        .add(item(ProspectModItems.MINING_HELMET.get(), 1))
                        .add(item(ProspectModItems.DYNAMITE_BUNDLE.get(), 1))
                        .add(item(ProspectModItems.GOLDEN_PAN.get(), 1))
                        .add(item(ProspectModItems.ALTIMETER.get(), 2))
                        .add(item(ProspectModItems.GRAPPLING_HOOK.get(), 2))
                        .add(damaged(ProspectModItems.PROSPECTING_PICKAXE.get(), 1, 0.2F, 0.6F))
                        .add(item(ProspectModItems.PORTABLE_SMELTER.get(), 1))
                        .add(item(Items.BOOK, 2)
                                .apply(new SetEnchantmentsFunction.Builder().withEnchantment(panningLuck, UniformGenerator.between(1, 2))))));

        output.accept(ProspectLootKeys.ABANDONED_CAMP, LootTable.lootTable()
                .withPool(pool(2, 4)
                        .add(item(Items.ROTTEN_FLESH, 8, 1, 3))
                        .add(item(Items.TORCH, 6, 1, 4))
                        .add(item(Items.COAL, 6, 1, 3))
                        .add(item(Items.RAW_COPPER, 6, 1, 3))
                        .add(item(Items.RAW_IRON, 4, 1, 2))
                        .add(item(Items.STRING, 6, 1, 3))
                        .add(item(Items.RAIL, 4, 1, 3))
                        .add(item(Items.GUNPOWDER, 4, 1, 2))
                        .add(item(Items.BONE, 5, 1, 2))
                        .add(item(Items.COBWEB, 3))
                        .add(item(ProspectModItems.EXTINGUISHED_LANTERN.get(), 3))
                        .add(item(ProspectModItems.EXTINGUISHED_TORCH.get(), 4, 1, 4))
                        .add(item(ProspectModItems.ROCK_CANDY.get(), 3, 1, 2))
                        .add(item(ProspectModItems.DYNAMITE.get(), 3, 1, 3)))
                .withPool(pool(1, 1)
                        .add(empty(12))
                        .add(item(ProspectModItems.RUBY.get(), 1))
                        .add(item(ProspectModItems.SAPPHIRE.get(), 1))
                        .add(item(ProspectModItems.TOPAZ.get(), 1))
                        .add(item(Items.AMETHYST_SHARD, 2)))
                .withPool(pool(1, 1)
                        .add(empty(10))
                        .add(damaged(Items.STONE_PICKAXE, 3, 0.1F, 0.4F))
                        .add(damaged(ProspectModItems.COPPER_PAN.get(), 2, 0.1F, 0.5F))
                        .add(item(ProspectModItems.MINING_HELMET.get(), 1))
                        .add(damaged(ProspectModItems.IRON_PAN.get(), 1, 0.4F, 0.9F))
                        .add(item(ProspectModItems.ALTIMETER.get(), 1))
                        .add(damaged(ProspectModItems.GRAPPLING_HOOK.get(), 1, 0.4F, 0.8F)))
                .withPool(pool(1, 1)
                        .add(empty(3))
                        .add(abandonedMineMap(1))));

        output.accept(ProspectLootKeys.PROSPECTOR_CAMP_FOOD, LootTable.lootTable().withPool(pool(3, 6)
                .add(item(Items.BREAD, 10, 2, 5))
                .add(item(Items.BAKED_POTATO, 8, 2, 6))
                .add(item(Items.POTATO, 6, 2, 6))
                .add(item(Items.CARROT, 6, 2, 5))
                .add(item(Items.APPLE, 6, 1, 4))
                .add(item(Items.COOKED_BEEF, 5, 1, 3))
                .add(item(Items.COOKED_MUTTON, 5, 1, 3))
                .add(item(Items.COOKED_PORKCHOP, 4, 1, 3))
                .add(item(Items.COOKED_SALMON, 4, 1, 3))
                .add(item(Items.COOKED_COD, 4, 1, 3))
                .add(item(Items.DRIED_KELP, 5, 3, 8))
                .add(item(Items.BEETROOT, 4, 2, 5))
                .add(item(Items.SWEET_BERRIES, 4, 3, 8))
                .add(item(Items.WHEAT, 3, 2, 6))
                .add(item(Items.COOKIE, 3, 2, 6))
                .add(item(Items.PUMPKIN_PIE, 2, 1, 2))
                .add(item(Items.MUSHROOM_STEW, 2))
                .add(item(Items.HONEY_BOTTLE, 1))
                .add(item(ProspectModItems.ROCK_CANDY.get(), 3, 1, 3))));

        output.accept(ProspectLootKeys.PROSPECTOR_CAMP_SUPPLIES, LootTable.lootTable().withPool(pool(4, 7)
                .add(item(Items.TORCH, 10, 4, 12))
                .add(item(Items.STICK, 8, 4, 12))
                .add(item(Items.SPRUCE_PLANKS, 6, 4, 12))
                .add(item(Items.COAL, 6, 2, 8))
                .add(item(Items.STRING, 6, 2, 6))
                .add(item(Items.LEATHER, 5, 1, 4))
                .add(item(Items.RAIL, 4, 4, 10))
                .add(item(ProspectModItems.WOODEN_RAIL.get(), 4, 4, 10))
                .add(item(Items.LADDER, 4, 3, 8))
                .add(item(Items.PAPER, 4, 2, 6))
                .add(item(Items.CHARCOAL, 4, 2, 6))
                .add(item(Items.FLINT, 4, 2, 5))
                .add(item(Items.IRON_NUGGET, 4, 3, 9))
                .add(item(Items.SPRUCE_LOG, 3, 2, 6))
                .add(item(Items.WHITE_WOOL, 3, 1, 3))
                .add(item(Items.CANDLE, 3, 1, 3))
                .add(item(Items.CHAIN, 3, 1, 4))
                .add(item(Items.BOWL, 3, 1, 3))
                .add(item(Items.GLASS_BOTTLE, 3, 1, 3))
                .add(item(Items.GUNPOWDER, 3, 1, 4))
                .add(item(Items.LANTERN, 3, 1, 2))
                .add(item(Items.BUCKET, 2))
                .add(damaged(Items.SHEARS, 2, 0.3F, 0.8F))
                .add(damaged(Items.FLINT_AND_STEEL, 2, 0.3F, 0.8F))));

        output.accept(ProspectLootKeys.ABANDONED_CAMP_FOOD, LootTable.lootTable().withPool(pool(2, 4)
                .add(item(Items.ROTTEN_FLESH, 10, 1, 4))
                .add(item(Items.POISONOUS_POTATO, 6, 1, 3))
                .add(item(Items.POTATO, 5, 1, 3))
                .add(item(Items.BONE, 5, 1, 3))
                .add(item(Items.BREAD, 4, 1, 2))
                .add(item(Items.SPIDER_EYE, 4, 1, 2))
                .add(item(Items.DRIED_KELP, 4, 2, 5))
                .add(item(Items.BOWL, 3, 1, 2))
                .add(item(Items.COBWEB, 2))));

        output.accept(ProspectLootKeys.ABANDONED_CAMP_SUPPLIES, LootTable.lootTable().withPool(pool(2, 5)
                .add(item(Items.STICK, 8, 2, 8))
                .add(item(Items.STRING, 6, 1, 4))
                .add(item(ProspectModItems.EXTINGUISHED_TORCH.get(), 6, 2, 6))
                .add(item(Items.COBWEB, 4, 1, 2))
                .add(item(Items.COAL, 4, 1, 4))
                .add(item(Items.SPRUCE_PLANKS, 4, 1, 5))
                .add(item(Items.ROTTEN_FLESH, 3, 1, 3))
                .add(item(Items.RAIL, 3, 1, 4))
                .add(item(Items.LEATHER, 3, 1, 2))
                .add(item(Items.FLINT, 3, 1, 3))
                .add(item(Items.BONE, 3, 1, 3))
                .add(item(Items.PAPER, 2, 1, 3))
                .add(item(Items.BOWL, 2, 1, 2))
                .add(item(ProspectModItems.EXTINGUISHED_LANTERN.get(), 2))
                .add(item(Items.BUCKET, 1))
                .add(damaged(Items.SHEARS, 1, 0.05F, 0.3F))));

        output.accept(ProspectLootKeys.INJECT_MINESHAFT, LootTable.lootTable()
                .withPool(pool(1, 3)
                        .add(item(ProspectModItems.DYNAMITE.get(), 10, 1, 3))
                        .add(item(ProspectModItems.STICKY_DYNAMITE.get(), 4, 1, 2))
                        .add(item(ProspectModItems.WOODEN_RAIL.get(), 8, 4, 8))
                        .add(item(ProspectModItems.EXTINGUISHED_TORCH.get(), 8, 2, 6))
                        .add(item(ProspectModItems.EXTINGUISHED_LANTERN.get(), 3))
                        .add(item(ProspectModItems.ROCK_CANDY.get(), 6, 1, 3))
                        .add(empty(6)))
                .withPool(pool(1, 1)
                        .add(empty(20))
                        .add(damaged(ProspectModItems.COPPER_PAN.get(), 3, 0.2F, 0.7F))
                        .add(damaged(ProspectModItems.IRON_PAN.get(), 2, 0.2F, 0.7F))
                        .add(item(ProspectModItems.RUBY.get(), 2))
                        .add(item(ProspectModItems.SAPPHIRE.get(), 2))
                        .add(item(ProspectModItems.TOPAZ.get(), 2))
                        .add(damaged(ProspectModItems.MINING_HELMET.get(), 1, 0.3F, 0.8F))
                        .add(damaged(ProspectModItems.GRAPPLING_HOOK.get(), 1, 0.3F, 0.7F))));

        output.accept(ProspectLootKeys.INJECT_TOOLSMITH, LootTable.lootTable().withPool(pool(1, 1)
                .add(empty(3))
                .add(item(ProspectModItems.IRON_PAN.get(), 1))));

        output.accept(ProspectLootKeys.INJECT_ARMORER, LootTable.lootTable().withPool(pool(1, 1)
                .add(empty(4))
                .add(item(ProspectModItems.MINING_HELMET.get(), 1))));

        output.accept(ProspectLootKeys.INJECT_CARTOGRAPHER, LootTable.lootTable().withPool(pool(1, 1)
                .add(empty(3))
                .add(abandonedMineMap(1))));

        output.accept(ProspectLootKeys.INJECT_VILLAGE_HOUSE, LootTable.lootTable().withPool(pool(1, 1)
                .add(empty(2))
                .add(item(ProspectModItems.ROCK_CANDY.get(), 1, 1, 3))));

        output.accept(ProspectLootKeys.INJECT_RUINED_PORTAL, LootTable.lootTable().withPool(pool(1, 1)
                .add(empty(4))
                .add(damaged(ProspectModItems.GOLDEN_PAN.get(), 1, 0.1F, 0.5F))));

        output.accept(ProspectLootKeys.INJECT_STRONGHOLD, LootTable.lootTable().withPool(pool(1, 1)
                .add(empty(6))
                .add(item(ProspectModItems.ALTIMETER.get(), 1))
                .add(damaged(ProspectModItems.GRAPPLING_HOOK.get(), 1, 0.1F, 0.4F))
                .add(item(ProspectModItems.DYNAMITE.get(), 2, 1, 3))));

        output.accept(ProspectLootKeys.INJECT_DESERT_PYRAMID, LootTable.lootTable().withPool(pool(1, 1)
                .add(empty(3))
                .add(item(ProspectModItems.TOPAZ.get(), 2, 1, 2))));

        output.accept(ProspectLootKeys.INJECT_JUNGLE_TEMPLE, LootTable.lootTable().withPool(pool(1, 1)
                .add(empty(3))
                .add(item(ProspectModItems.RUBY.get(), 2, 1, 2))));

        output.accept(ProspectLootKeys.INJECT_TREASURE, LootTable.lootTable().withPool(pool(1, 1)
                .add(empty(2))
                .add(item(ProspectModItems.SAPPHIRE.get(), 3, 1, 3))));

        output.accept(ProspectLootKeys.INJECT_DUNGEON, LootTable.lootTable().withPool(pool(1, 1)
                .add(empty(6))
                .add(item(ProspectModItems.RUBY.get(), 1))
                .add(item(ProspectModItems.SAPPHIRE.get(), 1))
                .add(item(ProspectModItems.TOPAZ.get(), 1))
                .add(item(ProspectModItems.ROCK_CANDY.get(), 2, 1, 3))
                .add(item(ProspectModItems.GOLDEN_PAN.get(), 1))));
    }
}
