package net.spicyillsoup.soupworld.event;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraftforge.common.Tags;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.spicyillsoup.soupworld.SoupWorld;
import net.spicyillsoup.soupworld.block.SWBlocks;
import net.spicyillsoup.soupworld.item.SWItems;

@Mod.EventBusSubscriber(modid = SoupWorld.MOD_ID)
public class ShroomlightShearsHandler {

    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        ItemStack stack = event.getItemStack();
        if (!stack.is(Tags.Items.SHEARS)) return;

        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        BlockState state = level.getBlockState(pos);

        BlockState hollow;
        Item fruit;
        if (state.is(Blocks.SHROOMLIGHT)) {
            hollow = SWBlocks.HOLLOW_SHROOMLIGHT.get().defaultBlockState();
            fruit = SWItems.SHROOMFRUIT.get();
        } else if (state.is(SWBlocks.TWISTED_SHROOMLIGHT.get())) {
            hollow = SWBlocks.HOLLOW_TWISTED_SHROOMLIGHT.get().defaultBlockState();
            fruit = SWItems.TWISTED_SHROOMFRUIT.get();
        } else {
            return;
        }

        if (!level.isClientSide) {
            level.setBlock(pos, hollow, Block.UPDATE_ALL);
            level.playSound(null, pos, SoundEvents.PUMPKIN_CARVE, SoundSource.BLOCKS, 1.0F, 1.0F);
            Direction face = event.getFace() != null ? event.getFace() : Direction.UP;
            Block.popResourceFromFace(level, pos, face, new ItemStack(fruit, 1 + level.random.nextInt(2)));
            stack.hurtAndBreak(1, event.getEntity(), player -> player.broadcastBreakEvent(event.getHand()));
            level.gameEvent(event.getEntity(), GameEvent.SHEAR, pos);
        }
        event.setCancellationResult(InteractionResult.sidedSuccess(level.isClientSide));
        event.setCanceled(true);
    }
}