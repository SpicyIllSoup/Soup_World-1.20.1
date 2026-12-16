package net.spicyillsoup.soupworld.block;

import com.mojang.datafixers.util.Pair;
import com.teamabnormals.blueprint.common.block.sign.BlueprintStandingSignBlock;
import com.teamabnormals.blueprint.common.block.sign.BlueprintWallSignBlock;
import com.teamabnormals.blueprint.common.block.thatch.ThatchBlock;
import com.teamabnormals.blueprint.common.block.thatch.ThatchSlabBlock;
import com.teamabnormals.blueprint.common.block.thatch.ThatchStairBlock;
import com.teamabnormals.blueprint.core.util.registry.BlockSubRegistryHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.spicyillsoup.soupworld.SoupWorld;
import net.spicyillsoup.soupworld.block.custom.*;
import net.spicyillsoup.soupworld.block.heat.HeatableBarsBlock;
import net.spicyillsoup.soupworld.block.heat.HeatableBlock;
import net.spicyillsoup.soupworld.block.heat.HeatedBarsBlock;
import net.spicyillsoup.soupworld.block.heat.HeatedBlock;
import net.spicyillsoup.soupworld.client.WorldChestItemRenderer;
import net.spicyillsoup.soupworld.item.SWItems;

public class SWBlocks
{
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, SoupWorld.MOD_ID);
    private static final BlockSubRegistryHelper HELPER =
            new BlockSubRegistryHelper(SoupWorld.REGISTRY_HELPER, SWItems.ITEMS, BLOCKS);

    public static final RegistryObject<Block> BLACK_ASH_BLOCK = HELPER.createBlock("black_ash_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.SAND)));

    public static final RegistryObject<Block> ASHEN_NETHER_BRICKS = HELPER.createBlock("ashen_nether_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> CHISELED_ASHEN_NETHER_BRICKS = HELPER.createBlock("chiseled_ashen_nether_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> CRACKED_ASHEN_NETHER_BRICKS = HELPER.createBlock("cracked_ashen_nether_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> ASHEN_NETHER_BRICKS_STAIRS = HELPER.createBlock("ashen_nether_bricks_stairs",
            () -> new StairBlock(()-> SWBlocks.ASHEN_NETHER_BRICKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> ASHEN_NETHER_BRICKS_SLAB = HELPER.createBlock("ashen_nether_bricks_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> ASHEN_NETHER_BRICKS_WALL = HELPER.createBlock("ashen_nether_bricks_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> ASHEN_NETHER_BRICKS_FENCE = HELPER.createBlock("ashen_nether_bricks_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));

    public static final RegistryObject<Block> CHISELED_CRIMSON_NETHER_BRICKS = HELPER.createBlock("chiseled_crimson_nether_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> CRACKED_CRIMSON_NETHER_BRICKS = HELPER.createBlock("cracked_crimson_nether_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> CRIMSON_NETHER_BRICKS_FENCE = HELPER.createBlock("crimson_nether_bricks_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));

    public static final RegistryObject<Block> WARPED_NETHER_BRICKS = HELPER.createBlock("warped_nether_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> CHISELED_WARPED_NETHER_BRICKS = HELPER.createBlock("chiseled_warped_nether_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> CRACKED_WARPED_NETHER_BRICKS = HELPER.createBlock("cracked_warped_nether_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> WARPED_NETHER_BRICKS_STAIRS = HELPER.createBlock("warped_nether_bricks_stairs",
            () -> new StairBlock(()-> SWBlocks.WARPED_NETHER_BRICKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> WARPED_NETHER_BRICKS_SLAB = HELPER.createBlock("warped_nether_bricks_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> WARPED_NETHER_BRICKS_WALL = HELPER.createBlock("warped_nether_bricks_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> WARPED_NETHER_BRICKS_FENCE = HELPER.createBlock("warped_nether_bricks_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));

    public static final RegistryObject<Block> BOOMSTONE = HELPER.createBlock("boomstone",
            () -> new Boomstone(BlockBehaviour.Properties.copy(Blocks.STONE)));

    public static final RegistryObject<Block> POLISHED_NETHERRACK = HELPER.createBlock("polished_netherrack",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHERRACK)));
    public static final RegistryObject<Block> POLISHED_NETHERRACK_STAIRS = HELPER.createBlock("polished_netherrack_stairs",
            () -> new StairBlock(()-> SWBlocks.POLISHED_NETHERRACK.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.NETHERRACK)));
    public static final RegistryObject<Block> POLISHED_NETHERRACK_SLAB = HELPER.createBlock("polished_netherrack_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.NETHERRACK)));
    public static final RegistryObject<Block> POLISHED_NETHERRACK_WALL = HELPER.createBlock("polished_netherrack_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(Blocks.NETHERRACK)));
    public static final RegistryObject<Block> CHISELED_POLISHED_NETHERRACK = HELPER.createBlock("chiseled_polished_netherrack",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHERRACK)));

    public static final RegistryObject<Block> POLISHED_GLOWSTONE = HELPER.createBlock("polished_glowstone",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.GLOWSTONE)));
    public static final RegistryObject<Block> CHISELED_POLISHED_GLOWSTONE = HELPER.createBlock("chiseled_polished_glowstone",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.GLOWSTONE)));

    public static final RegistryObject<Block> UMBRAL_WART_BLOCK = HELPER.createBlock("umbral_wart_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WARPED_WART_BLOCK)));
    public static final RegistryObject<Block> UMBRAL_NYLIUM = HELPER.createBlock("umbral_nylium",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.CRIMSON_NYLIUM)));

    public static final RegistryObject<Block> TWISTED_SHROOMLIGHT = HELPER.createBlock("twisted_shroomlight",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.SHROOMLIGHT).lightLevel(state -> 7)));
    public static final RegistryObject<Block> HOLLOW_TWISTED_SHROOMLIGHT = HELPER.createBlock("hollow_twisted_shroomlight",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.SHROOMLIGHT).lightLevel(state -> 3)));
    public static final RegistryObject<Block> HOLLOW_SHROOMLIGHT = HELPER.createBlock("hollow_shroomlight",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.SHROOMLIGHT).lightLevel(state -> 5)));

    public static final RegistryObject<Block> SHROOMFRUIT_CRATE = HELPER.createBlock("shroomfruit_crate",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.CRIMSON_PLANKS).lightLevel(state -> 5)));
    public static final RegistryObject<Block> SHROOMSTEM = HELPER.createBlock("shroomstem",
            () -> new HangingRootsBlock(BlockBehaviour.Properties.copy(Blocks.HANGING_ROOTS).lightLevel(state -> 15)));
    public static final RegistryObject<Block> TWISTED_SHROOMFRUIT_CRATE = HELPER.createBlock("twisted_shroomfruit_crate",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WARPED_PLANKS).lightLevel(state -> 5)));
    public static final RegistryObject<Block> TWISTED_SHROOMSTEM = HELPER.createBlock("twisted_shroomstem",
            () -> new HangingRootsBlock(BlockBehaviour.Properties.copy(Blocks.HANGING_ROOTS).lightLevel(state -> 7)));

    public static final RegistryObject<Block> SHROOMLAMP = HELPER.createBlock("shroomlamp",
            () -> new RedstoneLampBlock(BlockBehaviour.Properties.copy(Blocks.REDSTONE_LAMP)));
    public static final RegistryObject<Block> TWISTED_SHROOMLAMP = HELPER.createBlock("twisted_shroomlamp",
            () -> new RedstoneLampBlock(BlockBehaviour.Properties.copy(Blocks.REDSTONE_LAMP).lightLevel(state ->10)));

    public static final RegistryObject<Block> RAW_IGNITE = HELPER.createBlock("raw_ignite",
            () -> new HeatableBlock(BlockBehaviour.Properties.copy(Blocks.ANCIENT_DEBRIS).destroyTime(10.0F), ()-> SWBlocks.HEATED_RAW_IGNITE.get()));
    public static final RegistryObject<Block> IGNITE_BLOCK = HELPER.createBlock("ignite_block",
            () -> new HeatableBlock(BlockBehaviour.Properties.copy(Blocks.NETHERITE_BLOCK).destroyTime(10.0F), ()-> SWBlocks.HEATED_IGNITE_BLOCK.get()));
    public static final RegistryObject<Block> IGNITE_PILLAR = HELPER.createBlock("ignite_pillar",
            () -> new HeatableBlock(BlockBehaviour.Properties.copy(Blocks.NETHERITE_BLOCK).destroyTime(10.0F), ()-> SWBlocks.HEATED_IGNITE_PILLAR.get()));
    public static final RegistryObject<Block> IGNITE_TILES = HELPER.createBlock("ignite_tiles",
            () -> new HeatableBlock(BlockBehaviour.Properties.copy(Blocks.NETHERITE_BLOCK).destroyTime(10.0F), ()-> SWBlocks.HEATED_IGNITE_TILES.get()));
    public static final RegistryObject<Block> CHISELED_IGNITE_TILES = HELPER.createBlock("chiseled_ignite_tiles",
            () -> new HeatableBlock(BlockBehaviour.Properties.copy(Blocks.NETHERITE_BLOCK).destroyTime(10.0F), ()-> SWBlocks.HEATED_CHISELED_IGNITE_TILES.get()));
    public static final RegistryObject<Block> IGNITE_BARS = HELPER.createBlock("ignite_bars",
            () -> new HeatableBarsBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BARS).sound(SoundType.NETHERITE_BLOCK)
                    .destroyTime(10.0F), ()-> SWBlocks.HEATED_IGNITE_BARS.get()));

    public static final RegistryObject<Block> HEATED_RAW_IGNITE = HELPER.createBlock("heated_raw_ignite",
            () -> new HeatedBlock(BlockBehaviour.Properties.copy(Blocks.ANCIENT_DEBRIS).destroyTime(10.0F).lightLevel(state->3), ()-> SWBlocks.RAW_IGNITE.get()));
    public static final RegistryObject<Block> HEATED_IGNITE_BLOCK = HELPER.createBlock("heated_ignite_block",
            () -> new HeatedBlock(BlockBehaviour.Properties.copy(Blocks.NETHERITE_BLOCK).destroyTime(10.0F).lightLevel(state->3), ()-> SWBlocks.IGNITE_BLOCK.get()));
    public static final RegistryObject<Block> HEATED_IGNITE_PILLAR = HELPER.createBlock("heated_ignite_pillar",
            () -> new HeatedBlock(BlockBehaviour.Properties.copy(Blocks.NETHERITE_BLOCK).destroyTime(10.0F).lightLevel(state->3), ()-> SWBlocks.IGNITE_PILLAR.get()));
    public static final RegistryObject<Block> HEATED_IGNITE_TILES = HELPER.createBlock("heated_ignite_tiles",
            () -> new HeatedBlock(BlockBehaviour.Properties.copy(Blocks.NETHERITE_BLOCK).destroyTime(10.0F).lightLevel(state->3), ()-> SWBlocks.IGNITE_TILES.get()));
    public static final RegistryObject<Block> HEATED_CHISELED_IGNITE_TILES = HELPER.createBlock("heated_chiseled_ignite_tiles",
            () -> new HeatedBlock(BlockBehaviour.Properties.copy(Blocks.NETHERITE_BLOCK).destroyTime(10.0F).lightLevel(state->3), ()-> SWBlocks.CHISELED_IGNITE_TILES.get()));
    public static final RegistryObject<Block> HEATED_IGNITE_BARS = HELPER.createBlock("heated_ignite_bars",
            () -> new HeatedBarsBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BARS).sound(SoundType.NETHERITE_BLOCK)
                    .destroyTime(10.0F).lightLevel(state->3), ()-> SWBlocks.IGNITE_BARS.get()));

    public static final RegistryObject<Block> GLOWING_OBSIDIAN = HELPER.createBlock("glowing_obsidian",
            () -> new GlowingObsidian(BlockBehaviour.Properties.copy(Blocks.OBSIDIAN).lightLevel(state -> 5)));

    public static final RegistryObject<Block> CHARRED_CHERRY_LOG = HELPER.createBlock("charred_cherry_log",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.CRIMSON_STEM).strength(3F)));
    public static final RegistryObject<Block> CHARRED_CHERRY_WOOD = HELPER.createBlock("charred_cherry_wood",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.CRIMSON_HYPHAE).strength(3F)));
    public static final RegistryObject<Block> CHARRED_STRIPPED_CHERRY_LOG = HELPER.createBlock("charred_stripped_cherry_log",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_CRIMSON_STEM).strength(3F)));
    public static final RegistryObject<Block> CHARRED_STRIPPED_CHERRY_WOOD = HELPER.createBlock("charred_stripped_cherry_wood",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_CRIMSON_HYPHAE).strength(3F)));

    public static final RegistryObject<Block> CHARRED_PLANKS = HELPER.createBlock("charred_planks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)));
    public static final RegistryObject<Block> CHARRED_STAIRS = HELPER.createBlock("charred_stairs",
            () -> new StairBlock(()-> SWBlocks.CHARRED_PLANKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)));
    public static final RegistryObject<Block> CHARRED_SLAB = HELPER.createBlock("charred_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)));
    public static final RegistryObject<Block> CHARRED_FENCE = HELPER.createBlock("charred_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)));
    public static final RegistryObject<Block> CHARRED_FENCE_GATE = HELPER.createBlock("charred_fence_gate",
            () -> new FenceGateBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS),
                    SoundEvents.FENCE_GATE_OPEN, SoundEvents.FENCE_GATE_CLOSE));
    public static final RegistryObject<Block> CHARRED_PRESSURE_PLATE = HELPER.createBlock("charred_pressure_plate",
            () -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.EVERYTHING,
                    BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS), BlockSetType.OAK));
    public static final RegistryObject<Block> CHARRED_BUTTON = HELPER.createBlock("charred_button",
            () -> new ButtonBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)
                    , BlockSetType.OAK, 10, true));

    public static final WoodType CHARRED = WoodType.register(
            new WoodType(new ResourceLocation(SoupWorld.MOD_ID, "charred").toString(), BlockSetType.OAK));;

    public static final Pair<RegistryObject<BlueprintStandingSignBlock>, RegistryObject<BlueprintWallSignBlock>> CHARRED_SIGN =
            HELPER.createSignBlock("charred", CHARRED, BlockBehaviour.Properties.copy(Blocks.OAK_SIGN));

    public static final RegistryObject<Block> WITHER_BONE_BLOCK = HELPER.createBlock("wither_bone_block",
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
    public static final RegistryObject<Block> CRIMSON_ROOT_THATCH_SLAB = HELPER.createBlock("crimson_root_thatch_slab",
            () -> new ThatchSlabBlock(BlockBehaviour.Properties.copy(Blocks.HAY_BLOCK)));
    public static final RegistryObject<Block> CRIMSON_ROOT_THATCH_STAIRS = HELPER.createBlock("crimson_root_thatch_stairs",
            () -> new ThatchStairBlock(SWBlocks.CRIMSON_ROOT_THATCH.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.HAY_BLOCK)));

    public static final RegistryObject<Block> WARPED_ROOT_THATCH = HELPER.createBlock("warped_root_thatch",
            () -> new ThatchBlock(BlockBehaviour.Properties.copy(Blocks.HAY_BLOCK)));
    public static final RegistryObject<Block> WARPED_ROOT_THATCH_SLAB = HELPER.createBlock("warped_root_thatch_slab",
            () -> new ThatchSlabBlock(BlockBehaviour.Properties.copy(Blocks.HAY_BLOCK)));
    public static final RegistryObject<Block> WARPED_ROOT_THATCH_STAIRS = HELPER.createBlock("warped_root_thatch_stairs",
            () -> new ThatchStairBlock(SWBlocks.WARPED_ROOT_THATCH.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.HAY_BLOCK)));

    public static final RegistryObject<Block> BASALT_FUMAROLE = HELPER.createBlock("basalt_fumarole",
            () -> new FumaroleBlock(BlockBehaviour.Properties.copy(Blocks.BASALT)));
    public static final RegistryObject<Block> BLACKSTONE_FUMAROLE = HELPER.createBlock("blackstone_fumarole",
            () -> new FumaroleBlock(BlockBehaviour.Properties.copy(Blocks.BLACKSTONE)));
    public static final RegistryObject<Block> NETHERRACK_FUMAROLE = HELPER.createBlock("netherrack_fumarole",
            () -> new FumaroleBlock(BlockBehaviour.Properties.copy(Blocks.NETHERRACK)));

    public static final RegistryObject<Block> WARPED_WART_SACK = HELPER.createBlock("warped_wart_sack",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WARPED_WART_BLOCK)));
    public static final RegistryObject<Block> WARPED_WART = HELPER.createBlockNoItem("warped_wart",
            () -> new HangingWartBlock(BlockBehaviour.Properties.copy(Blocks.NETHER_WART)
                    .noCollission().noOcclusion().randomTicks()));

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
