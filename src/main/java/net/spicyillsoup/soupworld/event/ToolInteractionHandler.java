package net.spicyillsoup.soupworld.event;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.ToolAction;
import net.minecraftforge.common.ToolActions;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.spicyillsoup.soupworld.SoupWorld;
import net.spicyillsoup.soupworld.block.SWblocks;
import net.spicyillsoup.soupworld.item.SWItems;

@Mod.EventBusSubscriber(modid = SoupWorld.MOD_ID)
public class ToolInteractionHandler {

    @SubscribeEvent
    public static void onToolModification(BlockEvent.BlockToolModificationEvent event) {
        BlockState state = event.getState();
        ToolAction action = event.getToolAction();

        SWblocks ModBlocks;
        if (action == ToolActions.SHOVEL_FLATTEN) {
            if (state.is(Blocks.CRIMSON_NYLIUM)) {
                event.setFinalState(SWblocks.CRIMSON_NYLIUM_PATH.get().defaultBlockState());
            } else if (state.is(Blocks.WARPED_NYLIUM)) {
                event.setFinalState(SWblocks.WARPED_NYLIUM_PATH.get().defaultBlockState());
            }
        } else if (action == ToolActions.AXE_STRIP) {
            if (state.is(Blocks.SHROOMLIGHT)) {
                event.setFinalState(SWblocks.HOLLOW_SHROOMLIGHT.get().defaultBlockState());
                dropFruit(event, SWItems.SHROOMFRUIT.get());
            } else if (state.is(SWblocks.TWISTED_SHROOMLIGHT.get())) {
                event.setFinalState(SWblocks.HOLLOW_TWISTED_SHROOMLIGHT.get().defaultBlockState());
                dropFruit(event, SWItems.TWISTED_SHROOMFRUIT.get());
            }
        }
    }
    private static void dropFruit(BlockEvent.BlockToolModificationEvent event, Item fruit) {
        if (event.isSimulated()) return;                       // solo cuando el cambio es real
        if (!(event.getLevel() instanceof Level level) || level.isClientSide) return;

        int count = 1 + level.random.nextInt(2);               // 1 o 2 frutas
        Block.popResourceFromFace(level, event.getPos(), event.getContext().getClickedFace(),
                new ItemStack(fruit, count));
    }
}