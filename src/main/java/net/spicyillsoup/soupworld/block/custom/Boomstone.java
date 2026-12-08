package net.spicyillsoup.soupworld.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nullable;

public class Boomstone extends Block {
    private static final float EXPLOSION_CHANCE = 0.10F;
    private static final float EXPLOSION_POWER = 2.0F;

    public Boomstone(Properties properties) {
        super(properties);
    }

    @Override
    public void playerDestroy(Level level, Player player, BlockPos pos, BlockState state,
                              @Nullable BlockEntity blockEntity, ItemStack tool) {
        if (!level.isClientSide && level.random.nextFloat() < EXPLOSION_CHANCE) {
            level.explode(null, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5,
                    EXPLOSION_POWER, Level.ExplosionInteraction.BLOCK);
        }
        super.playerDestroy(level, player, pos, state, blockEntity, tool);
    }
}
