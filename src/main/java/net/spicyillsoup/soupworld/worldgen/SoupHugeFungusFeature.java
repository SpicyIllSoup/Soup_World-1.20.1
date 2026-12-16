package net.spicyillsoup.soupworld.worldgen;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.HugeFungusConfiguration;
import net.minecraft.world.level.levelgen.feature.HugeFungusFeature;

public class SoupHugeFungusFeature extends HugeFungusFeature {

    public SoupHugeFungusFeature(Codec<HugeFungusConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<HugeFungusConfiguration> context) {
        boolean placed = super.place(context);
        if (placed) {
            BlockPos origin = context.origin();
            ShroomstemPlacer.hang(context.level(), context.random(),
                    origin.offset(-7, 0, -7), origin.offset(7, 36, 7));
        }
        return placed;
    }
}
