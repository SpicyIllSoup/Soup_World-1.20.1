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
        // Con toque de seda sueltan el bloque; sin él, netherrack (como el nilio vanilla)
        add(SWblocks.CRIMSON_NYLIUM_PATH.get(),
                block -> createSingleItemTableWithSilkTouch(block, Blocks.NETHERRACK));
        add(SWblocks.WARPED_NYLIUM_PATH.get(),
                block -> createSingleItemTableWithSilkTouch(block, Blocks.NETHERRACK));
        add(SWblocks.UMBRAL_NYLIUM.get(),
                block -> createSingleItemTableWithSilkTouch(block, Blocks.NETHERRACK));

        // Como el ender chest: toque de seda -> el cofre; si no, 8 de obsidiana llorona
        add(SWblocks.WORLD_CHEST.get(),
                block -> createSingleItemTableWithSilkTouch(block, Items.CRYING_OBSIDIAN, ConstantValue.exactly(8.0F)));

        // Todo lo demás se suelta a sí mismo
        Set<Block> special = Set.of(
                SWblocks.CRIMSON_NYLIUM_PATH.get(),
                SWblocks.WARPED_NYLIUM_PATH.get(),
                SWblocks.UMBRAL_NYLIUM.get(),
                SWblocks.WORLD_CHEST.get());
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
