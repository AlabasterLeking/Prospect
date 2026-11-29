package alabaster.prospect.data.loot;

import alabaster.prospect.common.registry.ProspectMapDecorations;
import alabaster.prospect.common.tag.ProspectModTags;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.EmptyLootItem;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolSingletonContainer;
import net.minecraft.world.level.storage.loot.functions.ExplorationMapFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemDamageFunction;
import net.minecraft.world.level.storage.loot.functions.SetNameFunction;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

final class LootHelpers {

    private LootHelpers() {
    }

    static LootPool.Builder pool(int min, int max) {
        return LootPool.lootPool().setRolls(min == max ? ConstantValue.exactly(min) : UniformGenerator.between(min, max));
    }

    static LootPoolSingletonContainer.Builder<?> item(ItemLike item, int weight) {
        return LootItem.lootTableItem(item).setWeight(weight);
    }

    static LootPoolSingletonContainer.Builder<?> item(ItemLike item, int weight, int min, int max) {
        return item(item, weight).apply(SetItemCountFunction.setCount(UniformGenerator.between(min, max)));
    }

    static LootPoolSingletonContainer.Builder<?> damaged(ItemLike item, int weight, float min, float max) {
        return item(item, weight).apply(SetItemDamageFunction.setDamage(UniformGenerator.between(min, max)));
    }

    static LootPoolSingletonContainer.Builder<?> empty(int weight) {
        return EmptyLootItem.emptyItem().setWeight(weight);
    }

    static LootPoolSingletonContainer.Builder<?> abandonedMineMap(int weight) {
        return item(Items.MAP, weight)
                .apply(ExplorationMapFunction.makeExplorationMap()
                        .setDestination(ProspectModTags.ABANDONED_MINES)
                        .setMapDecoration(ProspectMapDecorations.ABANDONED_MINE)
                        .setZoom((byte) 2)
                        .setSkipKnownStructures(true))
                .apply(SetNameFunction.setName(Component.translatable("filled_map.prospect.abandoned_mine"), SetNameFunction.Target.ITEM_NAME));
    }
}
