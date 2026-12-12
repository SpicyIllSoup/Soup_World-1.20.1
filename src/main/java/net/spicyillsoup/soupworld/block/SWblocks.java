package net.spicyillsoup.soupworld.block;

import com.teamabnormals.blueprint.common.block.thatch.ThatchBlock;
import com.teamabnormals.blueprint.core.util.registry.BlockSubRegistryHelper;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.spicyillsoup.soupworld.SoupWorld;
import net.spicyillsoup.soupworld.block.custom.Boomstone;
import net.spicyillsoup.soupworld.block.custom.GlowingObsidian;
import net.spicyillsoup.soupworld.block.custom.NyliumPath;
import net.spicyillsoup.soupworld.block.custom.WorldChestBlock;
import net.spicyillsoup.soupworld.client.WorldChestItemRenderer;
import net.spicyillsoup.soupworld.item.SWItems;

import java.util.function.Supplier;

public class SWblocks
{
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, SoupWorld.MOD_ID);
    private static final BlockSubRegistryHelper HELPER =
            new BlockSubRegistryHelper(SoupWorld.REGISTRY_HELPER, SWItems.ITEMS, BLOCKS);

    public static final RegistryObject<Block> BLACK_ASH_BLOCK = registerBlock("black_ash_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.SAND)));
    public static final RegistryObject<Block> ASHEN_NETHER_BRICKS = registerBlock("ashen_nether_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> CHISELED_ASHEN_NETHER_BRICKS = registerBlock("chiseled_ashen_nether_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> CRACKED_ASHEN_NETHER_BRICKS = registerBlock("cracked_ashen_nether_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));

    public static final RegistryObject<Block> CHISELED_CRIMSON_NETHER_BRICKS = registerBlock("chiseled_crimson_nether_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> CRACKED_CRIMSON_NETHER_BRICKS = registerBlock("cracked_crimson_nether_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));

    public static final RegistryObject<Block> WARPED_NETHER_BRICKS = registerBlock("warped_nether_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> CHISELED_WARPED_NETHER_BRICKS = registerBlock("chiseled_warped_nether_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> CRACKED_WARPED_NETHER_BRICKS = registerBlock("cracked_warped_nether_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));

    public static final RegistryObject<Block> BOOMSTONE = registerBlock("boomstone",
            () -> new Boomstone(BlockBehaviour.Properties.copy(Blocks.STONE)));

    public static final RegistryObject<Block> POLISHED_NETHERRACK = registerBlock("polished_netherrack",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHERRACK)));
    public static final RegistryObject<Block> CHISELED_POLISHED_NETHERRACK = registerBlock("chiseled_polished_netherrack",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHERRACK)));

    public static final RegistryObject<Block> POLISHED_GLOWSTONE = registerBlock("polished_glowstone",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.GLOWSTONE)));
    public static final RegistryObject<Block> CHISELED_POLISHED_GLOWSTONE = registerBlock("chiseled_polished_glowstone",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.GLOWSTONE)));

    public static final RegistryObject<Block> UMBRAL_WART_BLOCK = registerBlock("umbral_wart_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WARPED_WART_BLOCK)));
    public static final RegistryObject<Block> UMBRAL_NYLIUM = registerBlock("umbral_nylium",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.CRIMSON_NYLIUM)));

    public static final RegistryObject<Block> TWISTED_SHROOMLIGHT = registerBlock("twisted_shroomlight",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.SHROOMLIGHT).lightLevel(state -> 10)));
    public static final RegistryObject<Block> HOLLOW_TWISTED_SHROOMLIGHT = registerBlock("hollow_twisted_shroomlight",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.SHROOMLIGHT).lightLevel(state -> 3)));
    public static final RegistryObject<Block> HOLLOW_SHROOMLIGHT = registerBlock("hollow_shroomlight",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.SHROOMLIGHT).lightLevel(state -> 5)));

    public static final RegistryObject<Block> SHROOMLAMP = registerBlock("shroomlamp",
            () -> new RedstoneLampBlock(BlockBehaviour.Properties.copy(Blocks.REDSTONE_LAMP)));
    public static final RegistryObject<Block> TWISTED_SHROOMLAMP = registerBlock("twisted_shroomlamp",
            () -> new RedstoneLampBlock(BlockBehaviour.Properties.copy(Blocks.REDSTONE_LAMP).lightLevel(state ->10)));

    public static final RegistryObject<Block> RAW_IGNITE = registerBlock("raw_ignite",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.ANCIENT_DEBRIS).destroyTime(10.0F)));
    public static final RegistryObject<Block> IGNITE_BLOCK = registerBlock("ignite_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHERITE_BLOCK).destroyTime(10.0F)));
    public static final RegistryObject<Block> IGNITE_PILLAR = registerBlock("ignite_pillar",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHERITE_BLOCK).destroyTime(10.0F)));
    public static final RegistryObject<Block> IGNITE_TILES = registerBlock("ignite_tiles",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHERITE_BLOCK).destroyTime(10.0F)));

    public static final RegistryObject<Block> GLOWING_OBSIDIAN = registerBlock("glowing_obsidian",
            () -> new GlowingObsidian(BlockBehaviour.Properties.copy(Blocks.OBSIDIAN).lightLevel(state -> 5)));

    public static final RegistryObject<Block> CHARRED_PLANKS = registerBlock("charred_planks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)));

    public static final RegistryObject<Block> WITHER_BONE_BLOCK = registerBlock("wither_bone_block",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.BONE_BLOCK)));

    public static final RegistryObject<Block> CRIMSON_NYLIUM_PATH = HELPER.createBlock("crimson_nylium_path",
            () -> new NyliumPath(BlockBehaviour.Properties.copy(Blocks.DIRT_PATH)
                    .mapColor(MapColor.CRIMSON_NYLIUM).sound(SoundType.NYLIUM)
                    .strength(0.4F).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> WARPED_NYLIUM_PATH = HELPER.createBlock("warped_nylium_path",
            () -> new NyliumPath(BlockBehaviour.Properties.copy(Blocks.DIRT_PATH)
                    .mapColor(MapColor.WARPED_NYLIUM).sound(SoundType.NYLIUM)
                    .strength(0.4F).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> WORLD_CHEST = HELPER.createBlockWithBEWLR("world_chest",
            () -> new WorldChestBlock(BlockBehaviour.Properties.copy(Blocks.ENDER_CHEST)),
            () -> () -> WorldChestItemRenderer.lazy());

    public static final RegistryObject<Block> CRIMSON_ROOT_THATCH = HELPER.createBlock("crimson_root_thatch",
            () -> new ThatchBlock(BlockBehaviour.Properties.copy(Blocks.HAY_BLOCK)));
    public static final RegistryObject<Block> WARPED_ROOT_THATCH = HELPER.createBlock("warped_root_thatch",
            () -> new ThatchBlock(BlockBehaviour.Properties.copy(Blocks.HAY_BLOCK)));

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> registered = BLOCKS.register(name, block);
        SWItems.ITEMS.register(name, () -> new BlockItem(registered.get(), new Item.Properties()));
        return registered;
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
