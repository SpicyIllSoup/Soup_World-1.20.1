package net.spicyillsoup.soupworld.client;

import java.util.UUID;

public final class AccessoryVariants {
    private AccessoryVariants() {}

    /** Devuelve 0 (sin accesorio) o 1..count, de forma estable para ese UUID y ese hueco. */
    public static int pick(UUID uuid, int salt, int count) {
        long h = uuid.getMostSignificantBits() * 31L + uuid.getLeastSignificantBits() + salt * 0x9E3779B97F4A7C15L;
        h ^= (h >>> 33);
        h *= 0xFF51AFD7ED558CCDL;
        h ^= (h >>> 33);
        return (int) Math.floorMod(h, (long) (count + 1));
    }
}
