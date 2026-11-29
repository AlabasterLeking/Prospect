package alabaster.prospect.data;

import alabaster.prospect.data.loot.ProspectBlockLoot;
import alabaster.prospect.data.loot.ProspectChestLoot;
import alabaster.prospect.data.loot.ProspectEntityLoot;
import alabaster.prospect.data.loot.ProspectGameplayLoot;
import alabaster.prospect.data.loot.ProspectLootModifierProvider;
import alabaster.prospect.data.loot.ProspectPanningLoot;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(
        modid = "prospect",
        bus = EventBusSubscriber.Bus.MOD
)
public class DataGenerators {
    public DataGenerators() {
    }

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();
        ExistingFileHelper helper = event.getExistingFileHelper();
        DatapackProvider datapack = new DatapackProvider(output, lookupProvider);
        CompletableFuture<HolderLookup.Provider> registries = datapack.getRegistryProvider();
        ProspectBlockTags blockTags = new ProspectBlockTags(output, lookupProvider, helper);
        generator.addProvider(event.includeServer(), blockTags);
        generator.addProvider(event.includeServer(), new ProspectItemTags(output, lookupProvider, blockTags.contentsGetter(), helper));
        generator.addProvider(event.includeServer(), new ProspectBiomeTags(output, lookupProvider, helper));
        generator.addProvider(event.includeServer(), new Recipes(output, lookupProvider));
        generator.addProvider(event.includeServer(), new Advancements(output, lookupProvider, helper));
        generator.addProvider(event.includeServer(), new LootTableProvider(output, Collections.emptySet(), List.of(
                new LootTableProvider.SubProviderEntry(ProspectBlockLoot::new, LootContextParamSets.BLOCK),
                new LootTableProvider.SubProviderEntry(ProspectEntityLoot::new, LootContextParamSets.ENTITY),
                new LootTableProvider.SubProviderEntry(ProspectChestLoot::new, LootContextParamSets.CHEST),
                new LootTableProvider.SubProviderEntry(ProspectPanningLoot::new, LootContextParamSets.ENTITY),
                new LootTableProvider.SubProviderEntry(lookup -> new ProspectGameplayLoot(lookup, ProspectGameplayLoot.Kind.ARCHAEOLOGY), LootContextParamSets.ARCHAEOLOGY),
                new LootTableProvider.SubProviderEntry(lookup -> new ProspectGameplayLoot(lookup, ProspectGameplayLoot.Kind.FISHING), LootContextParamSets.FISHING),
                new LootTableProvider.SubProviderEntry(lookup -> new ProspectGameplayLoot(lookup, ProspectGameplayLoot.Kind.GIFT), LootContextParamSets.GIFT)
        ), registries));
        generator.addProvider(event.includeServer(), new ProspectLootModifierProvider(output, registries));
        BlockStates blockStates = new BlockStates(output, helper);
        generator.addProvider(event.includeClient(), blockStates);
        generator.addProvider(event.includeClient(), new ItemModels(output, blockStates.models().existingFileHelper));
        generator.addProvider(event.includeServer(), datapack);
    }
}