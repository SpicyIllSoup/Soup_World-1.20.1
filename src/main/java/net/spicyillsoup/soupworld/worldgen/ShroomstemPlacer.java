package net.spicyillsoup.soupworld.worldgen;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.spicyillsoup.soupworld.block.SWBlocks;

public final class ShroomstemPlacer {
    public static final float CHANCE = 0.35F;

    private ShroomstemPlacer() {}

    public static boolean hang(WorldGenLevel level, RandomSource random, BlockPos from, BlockPos to) {
        boolean placed = false;
        for (BlockPos pos : BlockPos.betweenClosed(from, to)) {
            Block stem = stemFor(level.getBlockState(pos));
            if (stem == null || random.nextFloat() >= CHANCE) continue;

            BlockPos below = pos.below();
            if (level.isEmptyBlock(below)) {
                level.setBlock(below, stem.defaultBlockState(), 2);
                placed = true;
            }
        }
        return placed;
    }

    private static Block stemFor(BlockState state) {
        if (state.is(Blocks.SHROOMLIGHT)) return SWBlocks.SHROOMSTEM.get();
        if (state.is(SWBlocks.TWISTED_SHROOMLIGHT.get())) return SWBlocks.TWISTED_SHROOMSTEM.get();
        return null;
    }
}
