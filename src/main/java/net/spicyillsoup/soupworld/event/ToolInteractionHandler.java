package net.spicyillsoup.soupworld.event;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.ToolAction;
import net.minecraftforge.common.ToolActions;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.spicyillsoup.soupworld.SoupWorld;
import net.spicyillsoup.soupworld.block.SWBlocks;

@Mod.EventBusSubscriber(modid = SoupWorld.MOD_ID)
public class ToolInteractionHandler {

    @SubscribeEvent
    public static void onToolModification(BlockEvent.BlockToolModificationEvent event) {
        BlockState state = event.getState();
        ToolAction action = event.getToolAction();

        SWBlocks ModBlocks;
        if (action == ToolActions.SHOVEL_FLATTEN) {
            if (state.is(Blocks.CRIMSON_NYLIUM)) {
                event.setFinalState(SWBlocks.CRIMSON_NYLIUM_PATH.get().defaultBlockState());
            } else if (state.is(Blocks.WARPED_NYLIUM)) {
                event.setFinalState(SWBlocks.WARPED_NYLIUM_PATH.get().defaultBlockState());
            }
        } else if (action == ToolActions.AXE_STRIP) {
            if (state.is(SWBlocks.CHARRED_CHERRY_LOG.get())) {
                event.setFinalState(SWBlocks.CHARRED_STRIPPED_CHERRY_LOG.get().defaultBlockState());
            } else if (state.is(SWBlocks.CHARRED_CHERRY_WOOD.get())) {
                event.setFinalState(SWBlocks.CHARRED_STRIPPED_CHERRY_LOG.get().defaultBlockState());
            }
        }
    }
}