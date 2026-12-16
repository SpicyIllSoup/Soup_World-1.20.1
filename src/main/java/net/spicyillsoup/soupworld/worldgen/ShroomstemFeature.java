package net.spicyillsoup.soupworld.worldgen;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public class ShroomstemFeature extends Feature<NoneFeatureConfiguration> {
    private static final int MIN_Y = 30;
    private static final int MAX_Y = 126;

    public ShroomstemFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        BlockPos origin = context.origin();
        return ShroomstemPlacer.hang(context.level(), context.random(),
                new BlockPos(origin.getX(), MIN_Y, origin.getZ()),
                new BlockPos(origin.getX() + 15, MAX_Y, origin.getZ() + 15));
    }
}
