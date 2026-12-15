
package net.spicyillsoup.soupworld.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.core.particles.ParticleTypes;

public class FumaroleBlock extends SlabBlock {

    public FumaroleBlock(Properties properties) {
        super(properties);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {

        double surfaceY = pos.getY() + 0.5;

        // Humo principal
        if (random.nextInt(3) != 0) {

            double x = pos.getX() + 0.5 + (random.nextDouble() - 0.5) * 0.5;
            double z = pos.getZ() + 0.5 + (random.nextDouble() - 0.5) * 0.5;

            level.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, x, surfaceY, z, 0.0, 0.08, 0.0);
        }

        // Humo secundario
        if (random.nextInt(5) == 0) {

            double x = pos.getX() + 0.5 + (random.nextDouble() - 0.5) * 0.4;
            double z = pos.getZ() + 0.5 + (random.nextDouble() - 0.5) * 0.4;

            level.addParticle(ParticleTypes.SMOKE, x, surfaceY, z, 0.0, 0.12, 0.0);
        }

        // Pequeñas llamas
        if (random.nextInt(10) == 0) {

            level.addParticle(ParticleTypes.FLAME, pos.getX() + 0.3 + random.nextDouble() * 0.4,
                    surfaceY, pos.getZ() + 0.3 + random.nextDouble() * 0.4, 0.0, 0.02, 0.0);
        }
    }

    @Override
    public void entityInside(BlockState state, Level level, BlockPos pos, Entity entity) {

        if (!level.isClientSide && entity.isAlive()) {
            entity.hurt(level.damageSources().inFire(), 1.0F);
        }
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(TYPE, SlabType.BOTTOM);
    }
}

