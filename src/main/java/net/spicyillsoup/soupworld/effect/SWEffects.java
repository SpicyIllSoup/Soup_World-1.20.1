package net.spicyillsoup.soupworld.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.spicyillsoup.soupworld.SoupWorld;

public class SWEffects {
    public static final DeferredRegister<MobEffect> EFFECTS =
            DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, SoupWorld.MOD_ID);
    public static final DeferredRegister<Potion> POTIONS =
            DeferredRegister.create(ForgeRegistries.POTIONS, SoupWorld.MOD_ID);

    public static final RegistryObject<MobEffect> INFESTED =
            EFFECTS.register("infested", () -> new InfestedEffect(MobEffectCategory.HARMFUL, 0x1AA7A1));

    public static final RegistryObject<Potion> INFESTED_POTION = POTIONS.register("infested",
            () -> new Potion(new MobEffectInstance(INFESTED.get(), 800)));
    public static final RegistryObject<Potion> LONG_INFESTED_POTION = POTIONS.register("long_infested",
            () -> new Potion("infested", new MobEffectInstance(INFESTED.get(), 1800)));

    public static void register(IEventBus eventBus) {
        EFFECTS.register(eventBus);
        POTIONS.register(eventBus);
    }
}
