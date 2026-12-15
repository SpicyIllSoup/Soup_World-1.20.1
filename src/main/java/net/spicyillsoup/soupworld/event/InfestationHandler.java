package net.spicyillsoup.soupworld.event;

import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.spicyillsoup.soupworld.ModTags;
import net.spicyillsoup.soupworld.SoupWorld;
import net.spicyillsoup.soupworld.effect.InfestedEffect;
import net.spicyillsoup.soupworld.effect.SWEffects;

@Mod.EventBusSubscriber(modid = SoupWorld.MOD_ID)
public class InfestationHandler {

    @SubscribeEvent
    public static void onDamage(LivingDamageEvent event) {
        LivingEntity entity = event.getEntity();
        if (entity.level().isClientSide || event.getAmount() <= 0) return;
        if (entity.hasEffect(SWEffects.INFESTED.get())) {
            InfestedEffect.infest(entity, event.getAmount());
        }
    }

    @SubscribeEvent
    public static void onItemFinished(LivingEntityUseItemEvent.Finish event) {
        LivingEntity entity = event.getEntity();
        if (!entity.level().isClientSide && event.getItem().is(ModTags.SHROOMJUICE)) {
            entity.removeEffect(SWEffects.INFESTED.get());
        }
    }
}
