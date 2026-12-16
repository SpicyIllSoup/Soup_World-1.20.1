package net.spicyillsoup.soupworld.worldgen;

import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.HugeFungusConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.spicyillsoup.soupworld.SoupWorld;

public class SWFeatures {
    public static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(ForgeRegistries.FEATURES, SoupWorld.MOD_ID);

    public static final RegistryObject<Feature<NoneFeatureConfiguration>> SHROOMSTEMS =
            FEATURES.register("shroomstems", () -> new ShroomstemFeature(NoneFeatureConfiguration.CODEC));
    public static final RegistryObject<Feature<HugeFungusConfiguration>> HUGE_FUNGUS =
            FEATURES.register("huge_fungus", () -> new SoupHugeFungusFeature(HugeFungusConfiguration.CODEC));

    public static void register(IEventBus eventBus) {
        FEATURES.register(eventBus);
    }
}
