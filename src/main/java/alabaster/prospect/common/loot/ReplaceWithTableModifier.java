package alabaster.prospect.common.loot;

import alabaster.prospect.common.registry.ProspectLootModifiers;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;

public class ReplaceWithTableModifier extends LootModifier {

    public static final MapCodec<ReplaceWithTableModifier> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            IGlobalLootModifier.LOOT_CONDITIONS_CODEC.fieldOf("conditions").forGetter(modifier -> modifier.conditions),
            ResourceKey.codec(Registries.LOOT_TABLE).fieldOf("table").forGetter(modifier -> modifier.table)
    ).apply(instance, ReplaceWithTableModifier::new));

    private final ResourceKey<LootTable> table;

    public ReplaceWithTableModifier(LootItemCondition[] conditions, ResourceKey<LootTable> table) {
        super(conditions);
        this.table = table;
    }

    @SuppressWarnings("deprecation")
    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> loot, LootContext context) {
        context.getResolver().get(Registries.LOOT_TABLE, table).ifPresent(replacement -> {
            ObjectArrayList<ItemStack> rolled = new ObjectArrayList<>();
            replacement.value().getRandomItemsRaw(context, LootTable.createStackSplitter(context.getLevel(), rolled::add));
            if (rolled.isEmpty()) return;
            if (!loot.isEmpty()) loot.remove(0);
            loot.addAll(0, rolled);
        });
        return loot;
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return ProspectLootModifiers.REPLACE_WITH_TABLE.get();
    }
}