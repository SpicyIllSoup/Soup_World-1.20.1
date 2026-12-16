package net.spicyillsoup.soupworld.data;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.spicyillsoup.soupworld.SWTags;
import net.spicyillsoup.soupworld.SoupWorld;
import net.spicyillsoup.soupworld.block.SWBlocks;

import javax.annotation.Nullable;

import java.util.concurrent.CompletableFuture;

public class SWBlockTagsProvider extends BlockTagsProvider {

    public SWBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookup,
                               @Nullable ExistingFileHelper helper) {
        super(output, lookup, SoupWorld.MOD_ID, helper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(
                SWBlocks.BOOMSTONE.get(),
                SWBlocks.RAW_IGNITE.get(),
                SWBlocks.UMBRAL_NYLIUM.get(),
                SWBlocks.CRIMSON_NYLIUM_PATH.get(),
                SWBlocks.WARPED_NYLIUM_PATH.get(),
                SWBlocks.GLOWING_OBSIDIAN.get(),
                SWBlocks.ASHEN_NETHER_BRICKS.get(),
                SWBlocks.ASHEN_NETHER_BRICKS_STAIRS.get(),
                SWBlocks.ASHEN_NETHER_BRICKS_SLAB.get(),
                SWBlocks.ASHEN_NETHER_BRICKS_WALL.get(),
                SWBlocks.ASHEN_NETHER_BRICKS_FENCE.get(),
                SWBlocks.CHISELED_ASHEN_NETHER_BRICKS.get(),
                SWBlocks.CRACKED_ASHEN_NETHER_BRICKS.get(),
                SWBlocks.CRACKED_CRIMSON_NETHER_BRICKS.get(),
                SWBlocks.CRIMSON_NETHER_BRICKS_FENCE.get(),
                SWBlocks.CHISELED_CRIMSON_NETHER_BRICKS.get(),
                SWBlocks.WARPED_NETHER_BRICKS.get(),
                SWBlocks.WARPED_NETHER_BRICKS_STAIRS.get(),
                SWBlocks.WARPED_NETHER_BRICKS_WALL.get(),
                SWBlocks.WARPED_NETHER_BRICKS_SLAB.get(),
                SWBlocks.WARPED_NETHER_BRICKS_FENCE.get(),
                SWBlocks.CHISELED_WARPED_NETHER_BRICKS.get(),
                SWBlocks.CRACKED_WARPED_NETHER_BRICKS.get(),
                SWBlocks.POLISHED_NETHERRACK.get(),
                SWBlocks.POLISHED_NETHERRACK_STAIRS.get(),
                SWBlocks.POLISHED_NETHERRACK_SLAB.get(),
                SWBlocks.POLISHED_NETHERRACK_WALL.get(),
                SWBlocks.CHISELED_POLISHED_NETHERRACK.get(),
                SWBlocks.POLISHED_GLOWSTONE.get(),
                SWBlocks.CHISELED_POLISHED_GLOWSTONE.get(),
                SWBlocks.IGNITE_BLOCK.get(),
                SWBlocks.IGNITE_TILES.get(),
                SWBlocks.IGNITE_BARS.get(),
                SWBlocks.CHISELED_IGNITE_TILES.get(),
                SWBlocks.IGNITE_PILLAR.get(),
                SWBlocks.HEATED_IGNITE_BLOCK.get(),
                SWBlocks.HEATED_IGNITE_TILES.get(),
                SWBlocks.HEATED_IGNITE_BARS.get(),
                SWBlocks.HEATED_CHISELED_IGNITE_TILES.get(),
                SWBlocks.HEATED_IGNITE_PILLAR.get(),
                SWBlocks.SHROOMLAMP.get(),
                SWBlocks.TWISTED_SHROOMLAMP.get(),
                SWBlocks.WITHER_BONE_BLOCK.get(),
                SWBlocks.BLACKSTONE_FUMAROLE.get(),
                SWBlocks.BASALT_FUMAROLE.get(),
                SWBlocks.NETHERRACK_FUMAROLE.get(),
                SWBlocks.WORLD_CHEST.get());

        tag(BlockTags.FENCES).add(
                SWBlocks.ASHEN_NETHER_BRICKS_FENCE.get(),
                SWBlocks.CRIMSON_NETHER_BRICKS_FENCE.get(),
                SWBlocks.WARPED_NETHER_BRICKS_FENCE.get());

        tag(BlockTags.WOODEN_FENCES).add(
                SWBlocks.CHARRED_FENCE.get());

        tag(BlockTags.FENCE_GATES).add(
                SWBlocks.CHARRED_FENCE_GATE.get());

        tag(BlockTags.WALLS).add(
                SWBlocks.ASHEN_NETHER_BRICKS_WALL.get(),
                SWBlocks.WARPED_NETHER_BRICKS_WALL.get(),
                SWBlocks.POLISHED_NETHERRACK_WALL.get());

        tag(BlockTags.SLABS).add(
                SWBlocks.ASHEN_NETHER_BRICKS_SLAB.get(),
                SWBlocks.WARPED_NETHER_BRICKS_SLAB.get(),
                SWBlocks.CHARRED_SLAB.get(),
                SWBlocks.CRIMSON_ROOT_THATCH_SLAB.get(),
                SWBlocks.WARPED_ROOT_THATCH_SLAB.get(),
                SWBlocks.BASALT_FUMAROLE.get(),
                SWBlocks.BLACKSTONE_FUMAROLE.get(),
                SWBlocks.NETHERRACK_FUMAROLE.get(),
                SWBlocks.POLISHED_NETHERRACK_SLAB.get());

        tag(BlockTags.STAIRS).add(
                SWBlocks.ASHEN_NETHER_BRICKS_STAIRS.get(),
                SWBlocks.WARPED_NETHER_BRICKS_STAIRS.get(),
                SWBlocks.POLISHED_NETHERRACK_STAIRS.get(),
                SWBlocks.CRIMSON_ROOT_THATCH_STAIRS.get(),
                SWBlocks.WARPED_ROOT_THATCH_STAIRS.get(),
                SWBlocks.CHARRED_STAIRS.get());

        tag(BlockTags.PRESSURE_PLATES).add(
                SWBlocks.CHARRED_PRESSURE_PLATE.get());

        tag(BlockTags.BUTTONS).add(
                SWBlocks.CHARRED_BUTTON.get());

        tag(BlockTags.MINEABLE_WITH_AXE).add(
                SWBlocks.TWISTED_SHROOMLIGHT.get(),
                SWBlocks.TWISTED_SHROOMFRUIT_CRATE.get(),
                SWBlocks.HOLLOW_TWISTED_SHROOMLIGHT.get(),
                SWBlocks.HOLLOW_SHROOMLIGHT.get(),
                SWBlocks.SHROOMFRUIT_CRATE.get(),
                SWBlocks.CHARRED_CHERRY_LOG.get(),
                SWBlocks.CHARRED_CHERRY_WOOD.get(),
                SWBlocks.CHARRED_STRIPPED_CHERRY_LOG.get(),
                SWBlocks.CHARRED_STRIPPED_CHERRY_WOOD.get(),
                SWBlocks.CHARRED_PLANKS.get(),
                SWBlocks.CHARRED_STAIRS.get(),
                SWBlocks.CHARRED_SLAB.get(),
                SWBlocks.CHARRED_FENCE.get(),
                SWBlocks.CHARRED_FENCE_GATE.get(),
                SWBlocks.CHARRED_PRESSURE_PLATE.get());

        tag(BlockTags.MINEABLE_WITH_HOE).add(
                SWBlocks.UMBRAL_WART_BLOCK.get(),
                SWBlocks.CRIMSON_ROOT_THATCH.get(),
                SWBlocks.CRIMSON_ROOT_THATCH_STAIRS.get(),
                SWBlocks.CRIMSON_ROOT_THATCH_SLAB.get(),
                SWBlocks.WARPED_ROOT_THATCH_STAIRS.get(),
                SWBlocks.WARPED_ROOT_THATCH_SLAB.get(),
                SWBlocks.WARPED_ROOT_THATCH.get());

        tag(BlockTags.MINEABLE_WITH_SHOVEL).add(SWBlocks.BLACK_ASH_BLOCK.get());

        tag(BlockTags.NEEDS_DIAMOND_TOOL).add(
                SWBlocks.RAW_IGNITE.get(),
                SWBlocks.IGNITE_BLOCK.get(),
                SWBlocks.IGNITE_TILES.get(),
                SWBlocks.CHISELED_IGNITE_TILES.get(),
                SWBlocks.IGNITE_PILLAR.get(),
                SWBlocks.IGNITE_BARS.get(),
                SWBlocks.HEATED_IGNITE_BLOCK.get(),
                SWBlocks.HEATED_IGNITE_TILES.get(),
                SWBlocks.HEATED_IGNITE_BARS.get(),
                SWBlocks.HEATED_CHISELED_IGNITE_TILES.get(),
                SWBlocks.HEATED_IGNITE_PILLAR.get(),
                SWBlocks.GLOWING_OBSIDIAN.get());

        tag(SWTags.NETHER_VEGETATION).add(
                Blocks.CRIMSON_NYLIUM, Blocks.WARPED_NYLIUM, Blocks.NETHERRACK,
                Blocks.CRIMSON_FUNGUS, Blocks.WARPED_FUNGUS,
                Blocks.WEEPING_VINES, Blocks.WEEPING_VINES_PLANT,
                Blocks.TWISTING_VINES, Blocks.TWISTING_VINES_PLANT);

        tag(SWTags.HEAT_SOURCES).add(
                Blocks.MAGMA_BLOCK,
                Blocks.LAVA);
    }
}
