package net.spicyillsoup.soupworld.world;

import net.minecraft.core.Holder;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.Climate;

import java.util.function.Function;

public final class BeachRiverSeparator {
    /** Distancia mínima playa-río, en celdas de bioma (4 bloques cada una). */
    private static final int RADIUS = 2;

    private BeachRiverSeparator() {}

    public static boolean isBeach(Holder<Biome> biome) {
        return biome.is(BiomeTags.IS_BEACH) || biome.is(Biomes.STONY_SHORE);
    }

    public static Holder<Biome> apply(Holder<Biome> biome, int x, int y, int z, Climate.Sampler sampler,
                                      Function<Climate.TargetPoint, Holder<Biome>> lookup) {
        if (!isBeach(biome)) return biome;

        Holder<Biome> river = null;
        Holder<Biome> land = null;
        for (int dx = -RADIUS; dx <= RADIUS; dx++) {
            for (int dz = -RADIUS; dz <= RADIUS; dz++) {
                if (dx == 0 && dz == 0) continue;
                Holder<Biome> n = lookup.apply(sampler.sample(x + dx, y, z + dz));
                if (n.is(BiomeTags.IS_RIVER)) {
                    if (river == null) river = n;
                } else if (land == null && !isBeach(n) && !n.is(BiomeTags.IS_OCEAN)) {
                    land = n;
                }
            }
        }
        if (river == null) return biome;
        return land != null ? land : river;
    }
}