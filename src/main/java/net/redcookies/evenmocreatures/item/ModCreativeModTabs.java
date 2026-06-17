package net.redcookies.evenmocreatures.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.redcookies.evenmocreatures.EvenMoCreatures;
import net.redcookies.evenmocreatures.block.ModBlocks;

public class ModCreativeModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, EvenMoCreatures.MODID);

    public static final RegistryObject<CreativeModeTab> EVEN_MO_CREATRESS_TAB =
            CREATIVE_MODE_TABS.register("even_mo_creatures_tab", () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.YATA_FUR.get()))
                    .title(Component.translatable("creativetab.even_mo_creatures_tab"))
                    .displayItems((itemDisplayParameters, output) -> {

                        output.accept(ModItems.YATA_FUR.get());
                        output.accept(ModItems.BEAR_FUR.get());
                        output.accept(ModItems.GOAT_WOOL.get());
                        output.accept(ModItems.HANDICRAFT_YARN.get());
                        output.accept(ModItems.YATA_FERTILIZER.get());
                        output.accept(ModBlocks.YATA_FERTILIZER_BLOCK.get());
                        output.accept(ModItems.CLOVER_SEEDS.get());
                        output.accept(ModItems.CLOVER.get());
                        output.accept(ModItems.COMBINED_FEED.get());
                        output.accept(ModItems.YATA_MEAT.get());
                        output.accept(ModItems.COOKED_YATA_MEAT.get());
                        output.accept(ModBlocks.ARCHEUM_ORE.get());
                        output.accept(ModItems.RAW_ARCHEUM_ORE.get());
                        output.accept(ModItems.ARCHEUM_INGOT.get());
                        output.accept(ModItems.STURDY_INGOT.get());
                        output.accept(ModBlocks.THUNDERSTRUCK_LOG.get());
                        output.accept(ModBlocks.THUNDERSTRUCK_WOOD.get());
                        output.accept(ModBlocks.THUNDERSTRUCK_PLANKS.get());
                        output.accept(ModItems.THUNDERSTRUCKER.get());

                    })
                    .build());


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
