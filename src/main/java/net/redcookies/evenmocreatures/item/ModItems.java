package net.redcookies.evenmocreatures.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.redcookies.evenmocreatures.EvenMoCreatures;
import net.redcookies.evenmocreatures.block.ModBlocks;
import net.redcookies.evenmocreatures.item.custom.ThunderstruckerItem;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, EvenMoCreatures.MODID);

    public static final RegistryObject<Item> THUNDERSTRUCKER = ITEMS.register("thunderstrucker",
            () -> new ThunderstruckerItem(new Item.Properties()));


    public static final RegistryObject<Item> BEAR_FUR = ITEMS.register("bear_fur",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> GOAT_WOOL = ITEMS.register("goat_wool",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> YATA_FUR = ITEMS.register("yata_fur",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> HANDICRAFT_YARN = ITEMS.register("handicraft_yarn",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> YATA_FERTILIZER = ITEMS.register("yata_fertilizer",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> CLOVER_SEEDS = ITEMS.register("clover_seeds",
            () -> new ItemNameBlockItem(ModBlocks.CLOVER_CROP.get(), new Item.Properties()));

    public static final RegistryObject<Item> CLOVER = ITEMS.register("clover",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> COMBINED_FEED = ITEMS.register("combined_feed",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> YATA_MEAT = ITEMS.register("yata_meat",
            () -> new Item(new Item.Properties().food(ModFoods.YATA_MEAT)));

    public static final RegistryObject<Item> COOKED_YATA_MEAT = ITEMS.register("cooked_yata_meat",
            () -> new Item(new Item.Properties().food(ModFoods.COOKED_YATA_MEAT)));

    public static final RegistryObject<Item> RAW_ARCHEUM_ORE = ITEMS.register("raw_archeum_ore",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> ARCHEUM_INGOT = ITEMS.register("archeum_ingot",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> STURDY_INGOT = ITEMS.register("study_ingot",
            () -> new Item(new Item.Properties()));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
