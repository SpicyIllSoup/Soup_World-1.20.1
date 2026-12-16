package net.spicyillsoup.soupworld.data;

import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.MatchTool;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraftforge.common.Tags;
import net.minecraftforge.registries.RegistryObject;
import net.spicyillsoup.soupworld.block.SWBlocks;
import net.spicyillsoup.soupworld.block.custom.HangingWartBlock;
import net.spicyillsoup.soupworld.item.SWItems;

import java.util.Set;

public class SWBlockLoot extends BlockLootSubProvider {

    public SWBlockLoot() {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags());
    }

    @Override
    protected void generate() {
        add(SWBlocks.CRIMSON_NYLIUM_PATH.get(),
                block -> createSingleItemTableWithSilkTouch(block, Blocks.NETHERRACK));
        add(SWBlocks.WARPED_NYLIUM_PATH.get(),
                block -> createSingleItemTableWithSilkTouch(block, Blocks.NETHERRACK));
        add(SWBlocks.UMBRAL_NYLIUM.get(),
                block -> createSingleItemTableWithSilkTouch(block, Blocks.NETHERRACK));

        add(SWBlocks.WORLD_CHEST.get(),
                block -> createSingleItemTableWithSilkTouch(block, Items.CRYING_OBSIDIAN, ConstantValue.exactly(8.0F)));

        add((SWBlocks.ASHEN_NETHER_BRICKS_SLAB.get()),
                block -> createSlabItemTable(SWBlocks.ASHEN_NETHER_BRICKS_SLAB.get()));
        add((SWBlocks.WARPED_NETHER_BRICKS_SLAB.get()),
                block -> createSlabItemTable(SWBlocks.WARPED_NETHER_BRICKS_SLAB.get()));
        add((SWBlocks.POLISHED_NETHERRACK_SLAB.get()),
                block -> createSlabItemTable(SWBlocks.POLISHED_NETHERRACK_SLAB.get()));
        add((SWBlocks.CRIMSON_ROOT_THATCH_SLAB.get()),
                block -> createSlabItemTable(SWBlocks.CRIMSON_ROOT_THATCH_SLAB.get()));
        add((SWBlocks.WARPED_ROOT_THATCH_SLAB.get()),
                block -> createSlabItemTable(SWBlocks.WARPED_ROOT_THATCH_SLAB.get()));
        add((SWBlocks.CHARRED_SLAB.get()),
                block -> createSlabItemTable(SWBlocks.CHARRED_SLAB.get()));

        LootItemCondition.Builder hasShears = MatchTool.toolMatches(ItemPredicate.Builder.item().of(Tags.Items.SHEARS));

        add(SWBlocks.SHROOMSTEM.get(), block -> createSelfDropDispatchTable(block, hasShears,
                LootItem.lootTableItem(SWItems.SHROOMFRUIT.get())
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F)))));
        add(SWBlocks.TWISTED_SHROOMSTEM.get(), block -> createSelfDropDispatchTable(block, hasShears,
                LootItem.lootTableItem(SWItems.TWISTED_SHROOMFRUIT.get())
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F)))));

        add(SWBlocks.WARPED_WART.get(), block -> {
            LootItemCondition.Builder mature = LootItemBlockStatePropertyCondition.hasBlockStateProperties(block)
                    .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(HangingWartBlock.AGE, 3));
            return LootTable.lootTable().withPool(applyExplosionDecay(block, LootPool.lootPool()
                    .setRolls(ConstantValue.exactly(1.0F))
                    .add(LootItem.lootTableItem(SWItems.WARPED_WART.get())
                            .apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 4.0F)).when(mature))
                            .apply(ApplyBonusCount.addUniformBonusCount(Enchantments.BLOCK_FORTUNE).when(mature)))));
        });

        Set<Block> special = Set.of(
                SWBlocks.CRIMSON_NYLIUM_PATH.get(),
                SWBlocks.SHROOMSTEM.get(),
                SWBlocks.WARPED_NYLIUM_PATH.get(),
                SWBlocks.TWISTED_SHROOMSTEM.get(),
                SWBlocks.UMBRAL_NYLIUM.get(),
                SWBlocks.WORLD_CHEST.get(),
                SWBlocks.ASHEN_NETHER_BRICKS_SLAB.get(),
                SWBlocks.WARPED_NETHER_BRICKS_SLAB.get(),
                SWBlocks.WARPED_WART.get(),
                SWBlocks.POLISHED_NETHERRACK_SLAB.get(),
                SWBlocks.CRIMSON_ROOT_THATCH_SLAB.get(),
                SWBlocks.CHARRED_SLAB.get());
        for (RegistryObject<Block> entry : SWBlocks.BLOCKS.getEntries()) {
            if (!special.contains(entry.get())) {
                dropSelf(entry.get());
            }
        }
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return SWBlocks.BLOCKS.getEntries().stream().<Block>map(RegistryObject::get)::iterator;
    }
}
