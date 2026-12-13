package net.spicyillsoup.soupworld.data;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.spicyillsoup.soupworld.ModTags;
import net.spicyillsoup.soupworld.SoupWorld;
import net.spicyillsoup.soupworld.block.SWblocks;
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
                SWblocks.BOOMSTONE.get(),
                SWblocks.RAW_IGNITE.get(),
                SWblocks.UMBRAL_NYLIUM.get(),
                SWblocks.CRIMSON_NYLIUM_PATH.get(),
                SWblocks.WARPED_NYLIUM_PATH.get(),
                SWblocks.GLOWING_OBSIDIAN.get(),
                SWblocks.ASHEN_NETHER_BRICKS.get(),
                SWblocks.CHISELED_ASHEN_NETHER_BRICKS.get(),
                SWblocks.CRACKED_ASHEN_NETHER_BRICKS.get(),
                SWblocks.CRACKED_CRIMSON_NETHER_BRICKS.get(),
                SWblocks.CHISELED_CRIMSON_NETHER_BRICKS.get(),
                SWblocks.WARPED_NETHER_BRICKS.get(),
                SWblocks.CHISELED_WARPED_NETHER_BRICKS.get(),
                SWblocks.CRACKED_WARPED_NETHER_BRICKS.get(),
                SWblocks.POLISHED_NETHERRACK.get(),
                SWblocks.CHISELED_POLISHED_NETHERRACK.get(),
                SWblocks.POLISHED_GLOWSTONE.get(),
                SWblocks.CHISELED_POLISHED_GLOWSTONE.get(),
                SWblocks.IGNITE_BLOCK.get(),
                SWblocks.IGNITE_TILES.get(),
                SWblocks.IGNITE_PILLAR.get(),
                SWblocks.SHROOMLAMP.get(),
                SWblocks.TWISTED_SHROOMLAMP.get(),
                SWblocks.WITHER_BONE_BLOCK.get(),
                SWblocks.WORLD_CHEST.get());                      // añadido: antes faltaba

        tag(BlockTags.MINEABLE_WITH_AXE).add(
                SWblocks.TWISTED_SHROOMLIGHT.get(),
                SWblocks.HOLLOW_TWISTED_SHROOMLIGHT.get(),
                SWblocks.HOLLOW_SHROOMLIGHT.get(),
                SWblocks.CHARRED_PLANKS.get());

        tag(BlockTags.MINEABLE_WITH_HOE).add(
                SWblocks.UMBRAL_WART_BLOCK.get(),
                SWblocks.CRIMSON_ROOT_THATCH.get(),               // añadido
                SWblocks.WARPED_ROOT_THATCH.get());               // añadido

        tag(BlockTags.MINEABLE_WITH_SHOVEL).add(SWblocks.BLACK_ASH_BLOCK.get());

        tag(BlockTags.NEEDS_DIAMOND_TOOL).add(
                SWblocks.RAW_IGNITE.get(),
                SWblocks.IGNITE_BLOCK.get(),
                SWblocks.IGNITE_TILES.get(),
                SWblocks.IGNITE_PILLAR.get(),
                SWblocks.GLOWING_OBSIDIAN.get());

        // Etiqueta propia: vegetación del Nether que solo crece con polvo de hueso de wither
        tag(ModTags.NETHER_VEGETATION).add(
                Blocks.CRIMSON_NYLIUM, Blocks.WARPED_NYLIUM, Blocks.NETHERRACK,
                Blocks.CRIMSON_FUNGUS, Blocks.WARPED_FUNGUS,
                Blocks.WEEPING_VINES, Blocks.WEEPING_VINES_PLANT,
                Blocks.TWISTING_VINES, Blocks.TWISTING_VINES_PLANT);
    }
}
