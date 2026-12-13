package net.spicyillsoup.soupworld.data;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraft.data.tags.ItemTagsProvider;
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
        // Permite que el arco y la ballesta usen la flecha
        tag(ItemTags.ARROWS).add(SWItems.ASHEN_ARROW.get());
    }
}
