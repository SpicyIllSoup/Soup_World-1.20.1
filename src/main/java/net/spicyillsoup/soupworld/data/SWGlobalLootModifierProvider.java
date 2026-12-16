package net.spicyillsoup.soupworld.data;


import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraftforge.common.data.GlobalLootModifierProvider;
import net.minecraftforge.common.loot.LootTableIdCondition;
import net.spicyillsoup.soupworld.SoupWorld;
import net.spicyillsoup.soupworld.item.SWItems;
import net.spicyillsoup.soupworld.loot.AddItemModifier;

public class SWGlobalLootModifierProvider extends GlobalLootModifierProvider {
    public SWGlobalLootModifierProvider(PackOutput output) {
        super(output, SoupWorld.MOD_ID);
    }

    @Override
    protected void start() {
        add("gallopede_shell_from_ruined_portal", new AddItemModifier(new LootItemCondition[] {
                new LootTableIdCondition.Builder(new ResourceLocation("chests/ruined_portal")).build()}, SWItems.GALLOPEDE_SHELL.get()));
    }
}
