package alabaster.prospect.common.registry;

import alabaster.prospect.Prospect;
import alabaster.prospect.common.loot.MineOreThemeModifier;
import alabaster.prospect.common.loot.ReplaceWithTableModifier;
import com.mojang.serialization.MapCodec;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public class ProspectLootModifiers {

    public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> LOOT_MODIFIERS = DeferredRegister.create(NeoForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, Prospect.MODID);

    public static final Supplier<MapCodec<MineOreThemeModifier>> MINE_ORE_THEME = LOOT_MODIFIERS.register("mine_ore_theme", () -> MineOreThemeModifier.CODEC);
    public static final Supplier<MapCodec<ReplaceWithTableModifier>> REPLACE_WITH_TABLE = LOOT_MODIFIERS.register("replace_with_table", () -> ReplaceWithTableModifier.CODEC);
}
