package alabaster.prospect.data.loot;

import alabaster.prospect.Prospect;
import alabaster.prospect.common.loot.MineOreThemeModifier;
import alabaster.prospect.common.loot.ReplaceWithTableModifier;
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.advancements.critereon.FishingHookPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.predicates.AnyOfCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemEntityPropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import net.neoforged.neoforge.common.loot.AddTableLootModifier;
import net.neoforged.neoforge.common.loot.LootTableIdCondition;

import java.util.Arrays;
import java.util.concurrent.CompletableFuture;

public class ProspectLootModifierProvider extends GlobalLootModifierProvider {

    public ProspectLootModifierProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, Prospect.MODID);
    }

    @Override
    protected void start() {
        add("mine_ore_theme", new MineOreThemeModifier(conditions(tables(ProspectLootKeys.ABANDONED_MINE))));

        inject("abandoned_mineshaft", ProspectLootKeys.INJECT_MINESHAFT, tables(BuiltInLootTables.ABANDONED_MINESHAFT));
        inject("village_toolsmith", ProspectLootKeys.INJECT_TOOLSMITH, tables(BuiltInLootTables.VILLAGE_TOOLSMITH));
        inject("village_armorer", ProspectLootKeys.INJECT_ARMORER, tables(BuiltInLootTables.VILLAGE_ARMORER));
        inject("village_cartographer", ProspectLootKeys.INJECT_CARTOGRAPHER, tables(BuiltInLootTables.VILLAGE_CARTOGRAPHER));
        inject("village_house", ProspectLootKeys.INJECT_VILLAGE_HOUSE, tables(BuiltInLootTables.VILLAGE_PLAINS_HOUSE, BuiltInLootTables.VILLAGE_TAIGA_HOUSE));
        inject("ruined_portal", ProspectLootKeys.INJECT_RUINED_PORTAL, tables(BuiltInLootTables.RUINED_PORTAL));
        inject("stronghold", ProspectLootKeys.INJECT_STRONGHOLD, tables(BuiltInLootTables.STRONGHOLD_CORRIDOR, BuiltInLootTables.STRONGHOLD_CROSSING));
        inject("desert_pyramid", ProspectLootKeys.INJECT_DESERT_PYRAMID, tables(BuiltInLootTables.DESERT_PYRAMID));
        inject("jungle_temple", ProspectLootKeys.INJECT_JUNGLE_TEMPLE, tables(BuiltInLootTables.JUNGLE_TEMPLE));
        inject("treasure", ProspectLootKeys.INJECT_TREASURE, tables(BuiltInLootTables.BURIED_TREASURE, BuiltInLootTables.SHIPWRECK_TREASURE));
        inject("simple_dungeon", ProspectLootKeys.INJECT_DUNGEON, tables(BuiltInLootTables.SIMPLE_DUNGEON));

        replace("desert_archaeology", ProspectLootKeys.INJECT_DESERT_ARCHAEOLOGY,
                tables(BuiltInLootTables.DESERT_PYRAMID_ARCHAEOLOGY, BuiltInLootTables.DESERT_WELL_ARCHAEOLOGY),
                LootItemRandomChanceCondition.randomChance(0.15F));
        replace("trail_ruins_archaeology", ProspectLootKeys.INJECT_TRAIL_RUINS_ARCHAEOLOGY,
                tables(BuiltInLootTables.TRAIL_RUINS_ARCHAEOLOGY_COMMON, BuiltInLootTables.TRAIL_RUINS_ARCHAEOLOGY_RARE),
                LootItemRandomChanceCondition.randomChance(0.1F));
        replace("fishing_treasure", ProspectLootKeys.INJECT_FISHING,
                tables(BuiltInLootTables.FISHING),
                LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS, EntityPredicate.Builder.entity().subPredicate(FishingHookPredicate.inOpenWater(true))),
                LootItemRandomChanceCondition.randomChance(0.015F));

        inject("toolsmith_gift", ProspectLootKeys.INJECT_TOOLSMITH_GIFT, tables(BuiltInLootTables.TOOLSMITH_GIFT), LootItemRandomChanceCondition.randomChance(0.25F));
        inject("cartographer_gift", ProspectLootKeys.INJECT_CARTOGRAPHER_GIFT, tables(BuiltInLootTables.CARTOGRAPHER_GIFT), LootItemRandomChanceCondition.randomChance(0.25F));
    }

    private void inject(String name, ResourceKey<LootTable> table, LootItemCondition.Builder... conditions) {
        add("inject/" + name, new AddTableLootModifier(conditions(conditions), table));
    }

    private void replace(String name, ResourceKey<LootTable> table, LootItemCondition.Builder... conditions) {
        add("inject/" + name, new ReplaceWithTableModifier(conditions(conditions), table));
    }

    @SafeVarargs
    private static LootItemCondition.Builder tables(ResourceKey<LootTable>... targets) {
        if (targets.length == 1) return table(targets[0].location());
        return AnyOfCondition.anyOf(Arrays.stream(targets).map(target -> table(target.location())).toArray(LootItemCondition.Builder[]::new));
    }

    private static LootItemCondition.Builder table(ResourceLocation id) {
        return LootTableIdCondition.builder(id);
    }

    private static LootItemCondition[] conditions(LootItemCondition.Builder... builders) {
        return Arrays.stream(builders).map(LootItemCondition.Builder::build).toArray(LootItemCondition[]::new);
    }
}
