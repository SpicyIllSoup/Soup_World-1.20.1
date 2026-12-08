package net.spicyillsoup.soupworld.event;

import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.spicyillsoup.soupworld.SoupWorld;
import net.spicyillsoup.soupworld.block.SWblocks;

@Mod.EventBusSubscriber(modid = SoupWorld.MOD_ID)
public class GlowingObsidianLavaHandler {
    private static final int MAX_Y = 10;

    @SubscribeEvent
    public static void onFluidPlaceBlock(BlockEvent.FluidPlaceBlockEvent event) {
        if (!event.getNewState().is(Blocks.OBSIDIAN)) return;
        if (!(event.getLevel() instanceof Level level) || level.dimension() != Level.OVERWORLD) return;
        if (event.getPos().getY() > MAX_Y) return;

        event.setNewState(SWblocks.GLOWING_OBSIDIAN.get().defaultBlockState());
    }
}
