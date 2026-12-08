package net.spicyillsoup.soupworld.block;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.spicyillsoup.soupworld.SoupWorld;
import net.spicyillsoup.soupworld.block.custom.Boomstone;
import net.spicyillsoup.soupworld.block.custom.GlowingObsidian;
import net.spicyillsoup.soupworld.item.SWItems;

import java.util.function.Supplier;

public class SWblocks
{
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, SoupWorld.MOD_ID);

    public static final RegistryObject<Block> BLACK_ASH_BLOCK = registerBlock("black_ash_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.SAND)));
    public static final RegistryObject<Block> BOOMSTONE = registerBlock("boomstone",
            () -> new Boomstone(BlockBehaviour.Properties.copy(Blocks.STONE)));
    public static final RegistryObject<Block> UMBRAL_WART_BLOCK = registerBlock("umbral_wart_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WARPED_WART_BLOCK)));
    public static final RegistryObject<Block> UMBRAL_NYLIUM = registerBlock("umbral_nylium",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.CRIMSON_NYLIUM)));
    public static final RegistryObject<Block> TWISTED_SHROOMLIGHT = registerBlock("twisted_shroomlight",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.SHROOMLIGHT)));
    public static final RegistryObject<Block> RAW_IGNITE = registerBlock("raw_ignite",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.ANCIENT_DEBRIS)));
    public static final RegistryObject<Block> GLOWING_OBSIDIAN = registerBlock("glowing_obsidian",
            () -> new GlowingObsidian(BlockBehaviour.Properties.copy(Blocks.OBSIDIAN).lightLevel(state -> 9)));

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> registered = BLOCKS.register(name, block);
        SWItems.ITEMS.register(name, () -> new BlockItem(registered.get(), new Item.Properties()));
        return registered;
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
