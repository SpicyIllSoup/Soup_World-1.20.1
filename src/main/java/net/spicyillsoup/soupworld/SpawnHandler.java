package net.spicyillsoup.soupworld;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = SoupWorld.MOD_ID)
public class SpawnHandler {
    private static final int STEP = 128;
    private static final int MAX_RADIUS = 8000;

    @SubscribeEvent
    public static void onCreateSpawn(LevelEvent.CreateSpawnPosition event) {
        if (!(event.getLevel() instanceof ServerLevel level)) return;
        if (level.dimension() != Level.OVERWORLD) return;

        ChunkGenerator generator = level.getChunkSource().getGenerator();
        RandomState random = level.getChunkSource().randomState();

        for (int r = 0; r <= MAX_RADIUS; r += STEP) {
            for (int i = -r; i <= r; i += STEP) {
                BlockPos found = tryPos(level, generator, random, i, r);
                if (found == null) found = tryPos(level, generator, random, i, -r);
                if (found == null) found = tryPos(level, generator, random, r, i);
                if (found == null) found = tryPos(level, generator, random, -r, i);
                if (found != null) {
                    event.getSettings().setSpawn(found, 0.0F);
                    event.setCanceled(true);
                    return;
                }
            }
        }
        // Si no hay tierra cerca, se deja la lógica de vanilla.
    }

    private static BlockPos tryPos(ServerLevel level, ChunkGenerator gen, RandomState random, int x, int z) {
        int y = height(level, gen, random, x, z);
        if (y <= level.getSeaLevel() + 1) return null;
        // Evita islotes: los 4 puntos a 16 bloques también deben ser tierra
        for (int[] d : new int[][]{{16, 0}, {-16, 0}, {0, 16}, {0, -16}}) {
            if (height(level, gen, random, x + d[0], z + d[1]) <= level.getSeaLevel() + 1) return null;
        }
        return new BlockPos(x, y, z);
    }

    private static int height(ServerLevel level, ChunkGenerator gen, RandomState random, int x, int z) {
        return gen.getBaseHeight(x, z, Heightmap.Types.OCEAN_FLOOR_WG, level, random);
    }
}
