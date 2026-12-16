package net.spicyillsoup.soupworld.data;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraft.data.tags.ItemTagsProvider;
import net.spicyillsoup.soupworld.SWTags;
import net.spicyillsoup.soupworld.SoupWorld;
import net.spicyillsoup.soupworld.item.SWItems;
import javax.annotation.Nullable;

import java.util.concurrent.CompletableFuture;

public class SWItemTagsProvider extends ItemTagsProvider {

    public SWItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookup,
                              CompletableFuture<TagsProvider.TagLookup<Block>> blockTags,
                              @Nullable ExistingFileHelper helper) {
        super(output, lookup, blockTags, SoupWorld.MOD_ID, helper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ItemTags.ARROWS).add(SWItems.ASHEN_ARROW.get());

        tag(SWTags.SHROOMJUICE).add(SWItems.SHROOMJUICE.get());

        tag(ItemTags.TRIMMABLE_ARMOR).add(SWItems.GALLOPEDE_SHELL_HELMET.get());

        tag(ItemTags.BOATS).add(SWItems.CHARRED_BOAT.get());

        tag(ItemTags.CHEST_BOATS).add(SWItems.CHARRED_CHEST_BOAT.get());
    }
}
