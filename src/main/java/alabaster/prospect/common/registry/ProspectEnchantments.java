package alabaster.prospect.common.registry;

import alabaster.prospect.Prospect;
import alabaster.prospect.common.tag.ProspectModTags;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;

public final class ProspectEnchantments {
    private ProspectEnchantments() {}

    public static final ResourceKey<Enchantment> PANNING_LUCK = ResourceKey.create(
            Registries.ENCHANTMENT,
            ResourceLocation.fromNamespaceAndPath(Prospect.MODID, "panning_luck")
    );

    public static void bootstrap(BootstrapContext<Enchantment> context) {
        HolderGetter<Item> items = context.lookup(Registries.ITEM);
        context.register(PANNING_LUCK, Enchantment.enchantment(Enchantment.definition(
                items.getOrThrow(ProspectModTags.ENCHANTABLE_PANS),
                2,
                3,
                Enchantment.dynamicCost(15, 9),
                Enchantment.dynamicCost(65, 9),
                4,
                EquipmentSlotGroup.MAINHAND)).build(PANNING_LUCK.location()));
    }
}