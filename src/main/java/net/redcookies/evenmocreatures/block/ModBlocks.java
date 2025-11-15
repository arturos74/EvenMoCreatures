package net.redcookies.evenmocreatures.block;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.redcookies.evenmocreatures.EvenMoCreatures;
import net.redcookies.evenmocreatures.block.custom.CloverCropBlock;
import net.redcookies.evenmocreatures.item.ModItems;

import java.util.function.Supplier;

public class ModBlocks {

    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, EvenMoCreatures.MODID);

    public static final RegistryObject<Block> THUNDERSTRUCK_LOG = registerBlock("thunderstruck_log",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.DARK_OAK_LOG)));

    public static final RegistryObject<Block> THUNDERSTRUCK_WOOD = registerBlock("thunderstruck_wood",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.DARK_OAK_LOG)));

    public static final RegistryObject<Block> THUNDERSTRUCK_PLANKS = registerBlock("thunderstruck_planks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)));


    public static final RegistryObject<Block> YATA_FERTILIZER_BLOCK = registerBlock("yata_fertilizer_block",
            () -> new Block(BlockBehaviour
                    .Properties.copy(Blocks.MUD)));

    public static final RegistryObject<Block> ARCHEUM_ORE = registerBlock("archeum_ore",
            () -> new Block(BlockBehaviour.Properties
                    .copy(Blocks.DIAMOND_ORE)
                    .requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> DEEPSLATE_ARCHEUM_ORE = registerBlock("deepslate_archeum_ore",
            () -> new Block(BlockBehaviour
                    .Properties.copy(Blocks.DEEPSLATE_DIAMOND_ORE)));


    public static final RegistryObject<Block> CLOVER_CROP = BLOCKS.register("clover_crop",
            () -> new CloverCropBlock(BlockBehaviour.Properties.copy(Blocks.WHEAT).noOcclusion().noCollission()));


    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }


    private static <T extends Block>RegistryObject<Item> registerBlockItem(String name, RegistryObject<T> block) {
        return ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
