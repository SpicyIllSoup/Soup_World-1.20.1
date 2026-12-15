package net.spicyillsoup.soupworld.block.heat;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;

import java.util.function.Supplier;

public class HeatablePillarBlock extends RotatedPillarBlock {
    private final Supplier<? extends Block> heated;

    public HeatablePillarBlock(Properties properties, Supplier<? extends Block> heated) {
        super(properties.randomTicks());
        this.heated = heated;
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (HeatLogic.isHeatSourceNear(level, pos) && !HeatLogic.touchesWaterOrIce(level, pos)) {
            HeatLogic.heat(level, pos, state, heated.get());
        }
    }
}
