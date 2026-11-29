package alabaster.prospect;

import alabaster.prospect.common.event.MiningHelmetCleaning;
import alabaster.prospect.common.prospecting.ProspectingGems;
import alabaster.prospect.common.registry.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.ModList;
import alabaster.prospect.integration.curios.CuriosCompat;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(Prospect.MODID)
public class Prospect {
    public static final String MODID = "prospect";
    public static final Logger LOGGER = LogManager.getLogger();

    public Prospect(IEventBus modEventBus, ModContainer modContainer) {

        NeoForge.EVENT_BUS.register(this);

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.COMMON_CONFIG);
        ProspectModBlocks.BLOCKS.register(modEventBus);
        ProspectModItems.ITEMS.register(modEventBus);
        ProspectModEntities.ENTITIES.register(modEventBus);
        ProspectFeatures.FEATURES.register(modEventBus);
        ProspectStructureTypes.STRUCTURE_TYPES.register(modEventBus);
        ProspectStructureTypes.PROCESSORS.register(modEventBus);
        ProspectStructureTypes.PIECES.register(modEventBus);
        ProspectStructureTypes.PLACEMENTS.register(modEventBus);
        ProspectModCreativeTabs.CREATIVE_TABS.register(modEventBus);
        ProspectParticleTypes.PARTICLE_TYPES.register(modEventBus);
        ProspectRecipeSerializers.RECIPE_SERIALIZERS.register(modEventBus);
        ProspectDataComponents.DATA_COMPONENTS.register(modEventBus);
        ProspectSounds.SOUNDS.register(modEventBus);
        ProspectMobEffects.MOB_EFFECTS.register(modEventBus);
        ProspectMapDecorations.MAP_DECORATIONS.register(modEventBus);
        ProspectLootModifiers.LOOT_MODIFIERS.register(modEventBus);
        ProspectingGems.bootstrap();

        modEventBus.addListener(this::commonSetup);
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event)
    {
        LOGGER.info("Prospect is starting");
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(MiningHelmetCleaning::register);
        event.enqueueWork(ProspectModBlocks::registerPottedPlants);
        if (ModList.get().isLoaded(CuriosCompat.MODID)) {
            event.enqueueWork(CuriosCompat::register);
        }
    }
}