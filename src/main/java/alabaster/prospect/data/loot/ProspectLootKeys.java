package alabaster.prospect.data.loot;

import alabaster.prospect.Prospect;
import alabaster.prospect.common.prospecting.PanningTables;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootTable;

public final class ProspectLootKeys {

    public static final ResourceKey<LootTable> ABANDONED_MINE = key("chests/abandoned_mine");
    public static final ResourceKey<LootTable> ABANDONED_MINE_COAL = key("chests/abandoned_mine_coal");
    public static final ResourceKey<LootTable> ABANDONED_MINE_COPPER = key("chests/abandoned_mine_copper");
    public static final ResourceKey<LootTable> ABANDONED_MINE_GOLD = key("chests/abandoned_mine_gold");
    public static final ResourceKey<LootTable> ABANDONED_MINE_IRON = key("chests/abandoned_mine_iron");
    public static final ResourceKey<LootTable> PROSPECTOR_CAMP = key("chests/prospector_camp");
    public static final ResourceKey<LootTable> ABANDONED_CAMP = key("chests/abandoned_camp");
    public static final ResourceKey<LootTable> ARCHAEOLOGY_ABANDONED_MINE = key("archaeology/abandoned_mine");
    public static final ResourceKey<LootTable> ARCHAEOLOGY_ABANDONED_MINE_DESERT = key("archaeology/abandoned_mine_desert");
    public static final ResourceKey<LootTable> ARCHAEOLOGY_PROSPECTOR_CAMP = key("archaeology/prospector_camp");

    public static final ResourceKey<LootTable> PROSPECTOR_CAMP_FOOD = key("chests/prospector_camp_food");
    public static final ResourceKey<LootTable> PROSPECTOR_CAMP_SUPPLIES = key("chests/prospector_camp_supplies");
    public static final ResourceKey<LootTable> ABANDONED_CAMP_FOOD = key("chests/abandoned_camp_food");
    public static final ResourceKey<LootTable> ABANDONED_CAMP_SUPPLIES = key("chests/abandoned_camp_supplies");

    public static final ResourceKey<LootTable> INJECT_MINESHAFT = key("inject/abandoned_mineshaft");
    public static final ResourceKey<LootTable> INJECT_TOOLSMITH = key("inject/village_toolsmith");
    public static final ResourceKey<LootTable> INJECT_ARMORER = key("inject/village_armorer");
    public static final ResourceKey<LootTable> INJECT_CARTOGRAPHER = key("inject/village_cartographer");
    public static final ResourceKey<LootTable> INJECT_VILLAGE_HOUSE = key("inject/village_house");
    public static final ResourceKey<LootTable> INJECT_RUINED_PORTAL = key("inject/ruined_portal");
    public static final ResourceKey<LootTable> INJECT_STRONGHOLD = key("inject/stronghold");
    public static final ResourceKey<LootTable> INJECT_DESERT_PYRAMID = key("inject/desert_pyramid");
    public static final ResourceKey<LootTable> INJECT_JUNGLE_TEMPLE = key("inject/jungle_temple");
    public static final ResourceKey<LootTable> INJECT_TREASURE = key("inject/treasure");
    public static final ResourceKey<LootTable> INJECT_DUNGEON = key("inject/simple_dungeon");
    public static final ResourceKey<LootTable> INJECT_DESERT_ARCHAEOLOGY = key("inject/desert_archaeology");
    public static final ResourceKey<LootTable> INJECT_TRAIL_RUINS_ARCHAEOLOGY = key("inject/trail_ruins_archaeology");
    public static final ResourceKey<LootTable> INJECT_FISHING = key("inject/fishing_treasure");
    public static final ResourceKey<LootTable> INJECT_TOOLSMITH_GIFT = key("inject/toolsmith_gift");
    public static final ResourceKey<LootTable> INJECT_CARTOGRAPHER_GIFT = key("inject/cartographer_gift");

    private ProspectLootKeys() {
    }

    public static ResourceKey<LootTable> panning(String name) {
        return ResourceKey.create(Registries.LOOT_TABLE, PanningTables.id(name));
    }

    private static ResourceKey<LootTable> key(String path) {
        return ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.fromNamespaceAndPath(Prospect.MODID, path));
    }
}
