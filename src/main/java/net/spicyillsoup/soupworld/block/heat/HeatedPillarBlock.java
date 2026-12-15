package net.spicyillsoup.soupworld.block.heat;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;

import java.util.function.Supplier;

public class HeatedPillarBlock extends RotatedPillarBlock {
    private final Supplier<? extends Block> normal;

    public HeatedPillarBlock(Properties properties, Supplier<? extends Block> normal) {
        super(properties);
        this.normal = normal;
    }

    @Override
    public void stepOn(Level level, BlockPos pos, BlockState state, Entity entity) {
        HeatLogic.burnFeet(entity);
        super.stepOn(level, pos, state, entity);
    }

    @Override
    public void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean moved) {
        coolIfWet(state, level, pos);
        super.onPlace(state, level, pos, oldState, moved);
    }

    @Override
    public void neighborChanged(BlockState state, Level level, BlockPos pos, Block block,
                                BlockPos fromPos, boolean moved) {
        coolIfWet(state, level, pos);
        super.neighborChanged(state, level, pos, block, fromPos, moved);
    }

    private void coolIfWet(BlockState state, Level level, BlockPos pos) {
        if (!level.isClientSide && HeatLogic.touchesWaterOrIce(level, pos)) {
            HeatLogic.cool(level, pos, state, normal.get());
        }
    }
}
