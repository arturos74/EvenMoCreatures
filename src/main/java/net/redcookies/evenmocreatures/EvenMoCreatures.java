package net.redcookies.evenmocreatures;

import com.mojang.logging.LogUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.redcookies.evenmocreatures.block.ModBlocks;
import net.redcookies.evenmocreatures.item.ModCreativeModTabs;
import net.redcookies.evenmocreatures.item.ModItems;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(EvenMoCreatures.MODID)
public class EvenMoCreatures
{
    // Define mod id in a common place for everything to reference
    public static final String MODID = "evenmocreatures";
    // Directly reference a slf4j logger
    private static final Logger LOGGER = LogUtils.getLogger();

    public EvenMoCreatures(FMLJavaModLoadingContext context)
    {
        IEventBus modEventBus = context.getModEventBus();

        ModCreativeModTabs.register(modEventBus);

        ModItems.register(modEventBus);

        ModBlocks.register(modEventBus);

        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);


        // Register ourselves for server and other game events we are interested in
        MinecraftForge.EVENT_BUS.register(this);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);

    }

    private void commonSetup(final FMLCommonSetupEvent event)
    {

    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event)
    {
        if(event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            //Items
            event.accept(ModItems.YATA_FUR);
            event.accept(ModItems.BEAR_FUR);
            event.accept(ModItems.GOAT_WOOL);
            event.accept(ModItems.HANDICRAFT_YARN);
            event.accept(ModItems.YATA_FERTILIZER);
            event.accept(ModItems.CLOVER_SEEDS);
            event.accept(ModItems.CLOVER);
            event.accept(ModItems.COMBINED_FEED);
            event.accept(ModItems.YATA_MEAT);
            event.accept(ModItems.COOKED_YATA_MEAT);
            event.accept(ModItems.RAW_ARCHEUM_ORE);
            event.accept(ModItems.ARCHEUM_INGOT);
            event.accept(ModItems.STURDY_INGOT);

            //Custom Items
            event.accept(ModItems.THUNDERSTRUCKER);

            //Blocks
            event.accept(ModBlocks.YATA_FERTILIZER_BLOCK);
            event.accept(ModBlocks.ARCHEUM_ORE);
            event.accept(ModBlocks.THUNDERSTRUCK_LOG);
            event.accept(ModBlocks.THUNDERSTRUCK_PLANKS);
            event.accept(ModBlocks.THUNDERSTRUCK_WOOD);
        }
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event)
    {

    }

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents
    {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event)
        {
            // Some client setup code
            LOGGER.info("HELLO FROM CLIENT SETUP");
            LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
        }
    }
}
