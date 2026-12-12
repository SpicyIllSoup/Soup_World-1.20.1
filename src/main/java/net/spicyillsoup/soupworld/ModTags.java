package net.spicyillsoup.soupworld;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static final TagKey<Block> NETHER_VEGETATION =
            TagKey.create(Registries.BLOCK, new ResourceLocation(SoupWorld.MOD_ID,"nether_vegetation"));
}
