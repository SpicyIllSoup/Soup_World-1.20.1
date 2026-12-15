package net.spicyillsoup.soupworld.block.heat;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.spicyillsoup.soupworld.ModTags;

public final class HeatLogic {
    private static final int HEAT_RADIUS = 2;

    private HeatLogic() {}

    public static boolean isHeatSourceNear(Level level, BlockPos pos) {
        for (BlockPos p : BlockPos.betweenClosed(
                pos.offset(-HEAT_RADIUS, -HEAT_RADIUS, -HEAT_RADIUS),
                pos.offset(HEAT_RADIUS, HEAT_RADIUS, HEAT_RADIUS))) {
            if (level.getBlockState(p).is(ModTags.HEAT_SOURCES)) return true;
        }
        return false;
    }

    public static boolean touchesWaterOrIce(Level level, BlockPos pos) {
        for (Direction direction : Direction.values()) {
            BlockPos neighbor = pos.relative(direction);
            if (level.getFluidState(neighbor).is(FluidTags.WATER)
                    || level.getBlockState(neighbor).is(BlockTags.ICE)) {
                return true;
            }
        }
        return false;
    }

    public static void heat(Level level, BlockPos pos, BlockState state, Block heated) {
        level.setBlockAndUpdate(pos, heated.withPropertiesOf(state));
        level.playSound(null, pos, SoundEvents.LAVA_AMBIENT, SoundSource.BLOCKS, 0.5F, 1.2F);
        if (level instanceof ServerLevel server) {
            server.sendParticles(ParticleTypes.FLAME, pos.getX() + 0.5, pos.getY() + 1.0, pos.getZ() + 0.5,
                    6, 0.3, 0.2, 0.3, 0.01);
        }
    }

    public static void cool(Level level, BlockPos pos, BlockState state, Block normal) {
        level.setBlockAndUpdate(pos, normal.withPropertiesOf(state));
        level.playSound(null, pos, SoundEvents.FIRE_EXTINGUISH, SoundSource.BLOCKS, 0.7F, 1.0F);
        if (level instanceof ServerLevel server) {
            server.sendParticles(ParticleTypes.LARGE_SMOKE, pos.getX() + 0.5, pos.getY() + 1.0, pos.getZ() + 0.5,
                    8, 0.3, 0.2, 0.3, 0.02);
        }
    }

    public static void burnFeet(Entity entity) {
        if (!entity.isSteppingCarefully()
                && entity instanceof LivingEntity living
                && !EnchantmentHelper.hasFrostWalker(living)) {
            living.hurt(entity.level().damageSources().hotFloor(), 1.0F);
        }
    }
}
