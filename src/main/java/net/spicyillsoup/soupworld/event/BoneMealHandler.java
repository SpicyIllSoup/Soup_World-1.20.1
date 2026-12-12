package net.spicyillsoup.soupworld.event;

import net.minecraft.world.item.Items;
import net.minecraftforge.event.entity.player.BonemealEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.spicyillsoup.soupworld.ModTags;
import net.spicyillsoup.soupworld.SoupWorld;

@Mod.EventBusSubscriber(modid = SoupWorld.MOD_ID)
public class BoneMealHandler {

    @SubscribeEvent
    public static void onBonemeal(BonemealEvent event) {
        if (event.getStack().is(Items.BONE_MEAL) && event.getBlock().is(ModTags.NETHER_VEGETATION)) {
            event.setCanceled(true);
        }
    }
}
