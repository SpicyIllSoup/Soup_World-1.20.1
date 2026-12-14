package net.spicyillsoup.soupworld.data;

import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraftforge.registries.RegistryObject;
import net.spicyillsoup.soupworld.block.SWblocks;

import java.util.Set;

public class SWBlockLoot extends BlockLootSubProvider {

    public SWBlockLoot() {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags());
    }

    @Override
    protected void generate() {
        add(SWblocks.CRIMSON_NYLIUM_PATH.get(),
                block -> createSingleItemTableWithSilkTouch(block, Blocks.NETHERRACK));
        add(SWblocks.WARPED_NYLIUM_PATH.get(),
                block -> createSingleItemTableWithSilkTouch(block, Blocks.NETHERRACK));
        add(SWblocks.UMBRAL_NYLIUM.get(),
                block -> createSingleItemTableWithSilkTouch(block, Blocks.NETHERRACK));

        add(SWblocks.WORLD_CHEST.get(),
                block -> createSingleItemTableWithSilkTouch(block, Items.CRYING_OBSIDIAN, ConstantValue.exactly(8.0F)));

        add((SWblocks.ASHEN_NETHER_BRICKS_SLAB.get()),
                block -> createSlabItemTable(SWblocks.ASHEN_NETHER_BRICKS_SLAB.get()));
        add((SWblocks.WARPED_NETHER_BRICKS_SLAB.get()),
                block -> createSlabItemTable(SWblocks.WARPED_NETHER_BRICKS_SLAB.get()));
        add((SWblocks.POLISHED_NETHERRACK_SLAB.get()),
                block -> createSlabItemTable(SWblocks.POLISHED_NETHERRACK_SLAB.get()));
        add((SWblocks.CRIMSON_ROOT_THATCH_SLAB.get()),
                block -> createSlabItemTable(SWblocks.CRIMSON_ROOT_THATCH_SLAB.get()));
        add((SWblocks.WARPED_ROOT_THATCH_SLAB.get()),
                block -> createSlabItemTable(SWblocks.WARPED_ROOT_THATCH_SLAB.get()));
        add((SWblocks.CHARRED_SLAB.get()),
                block -> createSlabItemTable(SWblocks.CHARRED_SLAB.get()));

        Set<Block> special = Set.of(
                SWblocks.CRIMSON_NYLIUM_PATH.get(),
                SWblocks.WARPED_NYLIUM_PATH.get(),
                SWblocks.UMBRAL_NYLIUM.get(),
                SWblocks.WORLD_CHEST.get(),
                SWblocks.ASHEN_NETHER_BRICKS_SLAB.get(),
                SWblocks.WARPED_NETHER_BRICKS_SLAB.get(),
                SWblocks.POLISHED_NETHERRACK_SLAB.get(),
                SWblocks.CRIMSON_ROOT_THATCH_SLAB.get(),
                SWblocks.WARPED_ROOT_THATCH_SLAB.get(),
                SWblocks.CHARRED_SLAB.get());
        for (RegistryObject<Block> entry : SWblocks.BLOCKS.getEntries()) {
            if (!special.contains(entry.get())) {
                dropSelf(entry.get());
            }
        }
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return SWblocks.BLOCKS.getEntries().stream().<Block>map(RegistryObject::get)::iterator;
    }
}
