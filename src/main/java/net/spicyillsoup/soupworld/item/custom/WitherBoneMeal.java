package net.spicyillsoup.soupworld.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.BoneMealItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.spicyillsoup.soupworld.ModTags;

public class WitherBoneMeal extends Item {
    public WitherBoneMeal(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        BlockState state = level.getBlockState(pos);
        ItemStack stack = context.getItemInHand();

        // 1) Vegetación del Nether: crece con el polvo de wither
        if (state.is(ModTags.NETHER_VEGETATION)) {
            if (BoneMealItem.applyBonemeal(stack, level, pos, context.getPlayer())) {
                if (!level.isClientSide) level.levelEvent(1505, pos, 0);
                return InteractionResult.sidedSuccess(level.isClientSide);
            }
            return InteractionResult.PASS;
        }

        // 2) Césped y plantas: mueren
        if (state.is(Blocks.GRASS_BLOCK) || state.getBlock() instanceof BushBlock) {
            if (!level.isClientSide) {
                wither(level, pos, state);
                stack.shrink(1);
            }
            return InteractionResult.sidedSuccess(level.isClientSide);
        }
        return InteractionResult.PASS;
    }

    private static void wither(Level level, BlockPos pos, BlockState state) {
        if (state.is(Blocks.GRASS_BLOCK)) {
            level.setBlock(pos, Blocks.COARSE_DIRT.defaultBlockState(), Block.UPDATE_ALL);
        } else {
            BlockPos base = pos;
            if (state.getBlock() instanceof DoublePlantBlock) {
                if (state.getValue(DoublePlantBlock.HALF) == DoubleBlockHalf.UPPER) base = pos.below();
                level.setBlock(base.above(), Blocks.AIR.defaultBlockState(),
                        Block.UPDATE_ALL | Block.UPDATE_SUPPRESS_DROPS);
            }
            BlockState dead = Blocks.DEAD_BUSH.defaultBlockState();
            level.setBlock(base, dead.canSurvive(level, base) ? dead : Blocks.AIR.defaultBlockState(),
                    Block.UPDATE_ALL | Block.UPDATE_SUPPRESS_DROPS);
        }

        level.playSound(null, pos, SoundEvents.WITHER_BREAK_BLOCK, SoundSource.BLOCKS, 0.4F, 1.4F);
        if (level instanceof ServerLevel server) {
            server.sendParticles(ParticleTypes.SMOKE, pos.getX() + 0.5, pos.getY() + 0.8, pos.getZ() + 0.5,
                    12, 0.3, 0.3, 0.3, 0.02);
        }
    }
}
