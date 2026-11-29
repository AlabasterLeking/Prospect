package alabaster.prospect.data.loot;

import alabaster.prospect.common.registry.ProspectModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootTable;

import java.util.function.BiConsumer;

import static alabaster.prospect.data.loot.LootHelpers.abandonedMineMap;
import static alabaster.prospect.data.loot.LootHelpers.damaged;
import static alabaster.prospect.data.loot.LootHelpers.item;
import static alabaster.prospect.data.loot.LootHelpers.pool;

public class ProspectGameplayLoot implements LootTableSubProvider {

    public enum Kind {
        ARCHAEOLOGY,
        FISHING,
        GIFT
    }

    private final Kind kind;

    public ProspectGameplayLoot(HolderLookup.Provider registries, Kind kind) {
        this.kind = kind;
    }

    @Override
    public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> output) {
        switch (kind) {
            case ARCHAEOLOGY -> {
                output.accept(ProspectLootKeys.ARCHAEOLOGY_ABANDONED_MINE, LootTable.lootTable().withPool(pool(1, 1)
                        .add(item(Items.RAW_GOLD, 2))
                        .add(item(Items.RAW_IRON, 3))
                        .add(item(Items.RAW_COPPER, 3))
                        .add(item(Items.GOLD_NUGGET, 3))
                        .add(item(Items.IRON_NUGGET, 3))
                        .add(item(ProspectModItems.RUBY.get(), 1))
                        .add(item(ProspectModItems.SAPPHIRE.get(), 1))
                        .add(item(ProspectModItems.TOPAZ.get(), 1))
                        .add(item(Items.MINER_POTTERY_SHERD, 1))));
                output.accept(ProspectLootKeys.ARCHAEOLOGY_ABANDONED_MINE_DESERT, LootTable.lootTable().withPool(pool(1, 1)
                        .add(item(Items.GOLD_NUGGET, 4))
                        .add(item(Items.RAW_GOLD, 2))
                        .add(item(Items.RAW_COPPER, 3))
                        .add(item(Items.BONE, 3))
                        .add(item(Items.EMERALD, 1))
                        .add(item(ProspectModItems.TOPAZ.get(), 1))
                        .add(item(ProspectModItems.RUBY.get(), 1))
                        .add(item(Items.MINER_POTTERY_SHERD, 1))
                        .add(item(Items.PRIZE_POTTERY_SHERD, 1))));
                output.accept(ProspectLootKeys.ARCHAEOLOGY_PROSPECTOR_CAMP, LootTable.lootTable().withPool(pool(1, 1)
                        .add(item(Items.RAW_GOLD, 2))
                        .add(item(Items.RAW_COPPER, 3))
                        .add(item(Items.RAW_IRON, 3))
                        .add(item(Items.EMERALD, 2))
                        .add(item(Items.GOLD_NUGGET, 3))
                        .add(item(ProspectModItems.RUBY.get(), 1))
                        .add(item(ProspectModItems.SAPPHIRE.get(), 1))
                        .add(item(ProspectModItems.TOPAZ.get(), 1))
                        .add(item(Items.MINER_POTTERY_SHERD, 1))));
                output.accept(ProspectLootKeys.INJECT_DESERT_ARCHAEOLOGY, LootTable.lootTable().withPool(pool(1, 1)
                        .add(item(ProspectModItems.TOPAZ.get(), 1))));
                output.accept(ProspectLootKeys.INJECT_TRAIL_RUINS_ARCHAEOLOGY, LootTable.lootTable().withPool(pool(1, 1)
                        .add(item(ProspectModItems.RUBY.get(), 1))
                        .add(item(ProspectModItems.SAPPHIRE.get(), 1))
                        .add(item(ProspectModItems.TOPAZ.get(), 1))));
            }
            case FISHING -> output.accept(ProspectLootKeys.INJECT_FISHING, LootTable.lootTable().withPool(pool(1, 1)
                    .add(item(ProspectModItems.SAPPHIRE.get(), 3))
                    .add(damaged(ProspectModItems.COPPER_PAN.get(), 1, 0.1F, 0.5F))));
            case GIFT -> {
                output.accept(ProspectLootKeys.INJECT_TOOLSMITH_GIFT, LootTable.lootTable().withPool(pool(1, 1)
                        .add(item(ProspectModItems.IRON_PAN.get(), 1))));
                output.accept(ProspectLootKeys.INJECT_CARTOGRAPHER_GIFT, LootTable.lootTable().withPool(pool(1, 1)
                        .add(abandonedMineMap(1))));
            }
        }
    }
}
