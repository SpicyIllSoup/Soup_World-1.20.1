package net.spicyillsoup.soupworld.data;

import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.data.recipes.SingleItemRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.spicyillsoup.soupworld.SoupWorld;
import net.spicyillsoup.soupworld.block.SWblocks;
import net.spicyillsoup.soupworld.item.SWItems;

import java.util.function.Consumer;

public class SWRecipeProvider extends RecipeProvider {

    public SWRecipeProvider(PackOutput output) {
        super(output);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> c) {
        // ---------- Ceniza negra ----------
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.BLACK_ASH_BLOCK.get())
                .pattern("###").pattern("###").pattern("###")
                .define('#', SWItems.BLACK_ASH.get())
                .unlockedBy("has_black_ash", has(SWItems.BLACK_ASH.get()))
                .save(c, id("black_ash_block"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, SWItems.BLACK_ASH.get(), 9)
                .requires(SWblocks.BLACK_ASH_BLOCK.get())
                .unlockedBy("has_black_ash_block", has(SWblocks.BLACK_ASH_BLOCK.get()))
                .save(c, id("black_ash_from_block"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, SWItems.ASHEN_ARROW.get())
                .pattern("###").pattern("#f#").pattern("###")
                .define('#', SWItems.BLACK_ASH.get())
                .define('f', Items.ARROW)
                .unlockedBy("has_black_ash", has(SWItems.BLACK_ASH.get()))
                .save(c, id("ashen_arrow"));

        // ---------- Ladrillos del Nether ----------
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.ASHEN_NETHER_BRICKS.get())
                .pattern("#b").pattern("b#")
                .define('#', Items.NETHER_BRICK)
                .define('b', SWItems.BLACK_ASH.get())
                .unlockedBy("has_black_ash", has(SWItems.BLACK_ASH.get()))
                .save(c, id("ashen_nether_bricks"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.WARPED_NETHER_BRICKS.get())
                .pattern("#b").pattern("b#")
                .define('#', Items.NETHER_BRICK)
                .define('b', SWItems.WARPED_WART.get())
                .unlockedBy("has_warped_wart", has(SWItems.WARPED_WART.get()))
                .save(c, id("warped_nether_bricks"));

        smelt(c, SWblocks.ASHEN_NETHER_BRICKS.get(), SWblocks.CRACKED_ASHEN_NETHER_BRICKS.get(), "cracked_ashen_nether_bricks");
        smelt(c, Items.RED_NETHER_BRICKS, SWblocks.CRACKED_CRIMSON_NETHER_BRICKS.get(), "cracked_crimson_nether_bricks");
        smelt(c, SWblocks.WARPED_NETHER_BRICKS.get(), SWblocks.CRACKED_WARPED_NETHER_BRICKS.get(), "cracked_warped_nether_bricks");

        stonecut(c, SWblocks.ASHEN_NETHER_BRICKS.get(), SWblocks.CHISELED_ASHEN_NETHER_BRICKS.get(), "chiseled_ashen_nether_bricks_from_stonecutting");
        stonecut(c, Items.RED_NETHER_BRICKS, SWblocks.CHISELED_CRIMSON_NETHER_BRICKS.get(), "chiseled_crimson_nether_bricks_from_stonecutting");
        stonecut(c, SWblocks.WARPED_NETHER_BRICKS.get(), SWblocks.CHISELED_WARPED_NETHER_BRICKS.get(), "chiseled_warped_nether_bricks_from_stonecutting");

        // ---------- Netherrack y glowstone pulidos ----------
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.POLISHED_NETHERRACK.get(), 4)
                .pattern("##").pattern("##")
                .define('#', Items.NETHERRACK)
                .unlockedBy("has_netherrack", has(Items.NETHERRACK))
                .save(c, id("polished_netherrack"));
        stonecut(c, Items.NETHERRACK, SWblocks.POLISHED_NETHERRACK.get(), "polished_netherrack_from_stonecutting");
        stonecut(c, SWblocks.POLISHED_NETHERRACK.get(), SWblocks.CHISELED_POLISHED_NETHERRACK.get(), "chiseled_polished_netherrack_from_stonecutting");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.POLISHED_GLOWSTONE.get(), 4)
                .pattern("##").pattern("##")
                .define('#', Items.GLOWSTONE)
                .unlockedBy("has_glowstone", has(Items.GLOWSTONE))
                .save(c, id("polished_glowstone"));
        stonecut(c, Items.GLOWSTONE, SWblocks.POLISHED_GLOWSTONE.get(), "polished_glowstone_from_stonecutting");
        stonecut(c, SWblocks.POLISHED_GLOWSTONE.get(), SWblocks.CHISELED_POLISHED_GLOWSTONE.get(), "chiseled_polished_glowstone_from_stonecutting");

        // ---------- Ignitio ----------
        SimpleCookingRecipeBuilder.blasting(Ingredient.of(SWblocks.RAW_IGNITE.get()), RecipeCategory.MISC,
                        SWItems.IGNITE_INGOT.get(), 0.7F, 100)
                .group("ignite_ingot")
                .unlockedBy("has_raw_ignite", has(SWblocks.RAW_IGNITE.get()))
                .save(c, id("ignite_ingot_from_blasting_raw_ignite"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.IGNITE_BLOCK.get())
                .pattern("###").pattern("###").pattern("###")
                .define('#', SWItems.IGNITE_INGOT.get())
                .unlockedBy("has_ignite_ingot", has(SWItems.IGNITE_INGOT.get()))
                .save(c, id("ignite_block"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, SWItems.IGNITE_INGOT.get(), 9)
                .requires(SWblocks.IGNITE_BLOCK.get())
                .unlockedBy("has_ignite_block", has(SWblocks.IGNITE_BLOCK.get()))
                .save(c, id("ignite_ingot_from_block"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, SWItems.IGNITE_INGOT.get())
                .pattern("###").pattern("###").pattern("###")
                .define('#', SWItems.IGNITE_NUGGET.get())
                .unlockedBy("has_ignite_nugget", has(SWItems.IGNITE_NUGGET.get()))
                .save(c, id("ignite_ingot_from_nuggets"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, SWItems.IGNITE_NUGGET.get(), 9)
                .requires(SWItems.IGNITE_INGOT.get())
                .unlockedBy("has_ignite_ingot", has(SWItems.IGNITE_INGOT.get()))
                .save(c, id("ignite_nugget_from_ingot"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.IGNITE_TILES.get(), 4)
                .pattern("##").pattern("##")
                .define('#', SWblocks.IGNITE_BLOCK.get())
                .unlockedBy("has_ignite_block", has(SWblocks.IGNITE_BLOCK.get()))
                .save(c, id("ignite_tiles"));
        stonecut(c, SWblocks.IGNITE_BLOCK.get(), SWblocks.IGNITE_TILES.get(), "ignite_tiles_from_stonecutting");
        stonecut(c, SWblocks.IGNITE_BLOCK.get(), SWblocks.IGNITE_PILLAR.get(), "ignite_pillar_from_stonecutting");

        // ---------- Costillas ----------
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(SWItems.RIBS.get()), RecipeCategory.FOOD,
                        SWItems.COOKED_RIBS.get(), 0.35F, 200)
                .unlockedBy("has_ribs", has(SWItems.RIBS.get()))
                .save(c, id("cooked_ribs"));
        SimpleCookingRecipeBuilder.smoking(Ingredient.of(SWItems.RIBS.get()), RecipeCategory.FOOD,
                        SWItems.COOKED_RIBS.get(), 0.35F, 100)
                .unlockedBy("has_ribs", has(SWItems.RIBS.get()))
                .save(c, id("cooked_ribs_from_smoking"));
        SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(SWItems.RIBS.get()), RecipeCategory.FOOD,
                        SWItems.COOKED_RIBS.get(), 0.35F, 600)
                .unlockedBy("has_ribs", has(SWItems.RIBS.get()))
                .save(c, id("cooked_ribs_from_campfire"));

        // ---------- Tablones chamuscados (corregido: ahora usa la etiqueta de tablones) ----------
        SimpleCookingRecipeBuilder.smoking(Ingredient.of(ItemTags.PLANKS), RecipeCategory.BUILDING_BLOCKS,
                        SWblocks.CHARRED_PLANKS.get(), 0.35F, 400)
                .unlockedBy("has_planks", has(ItemTags.PLANKS))
                .save(c, id("charred_planks"));

        // ---------- Lámparas ----------
        lamp(c, Items.SHROOMLIGHT, SWblocks.SHROOMLAMP.get(), "shroomlamp");
        lamp(c, SWblocks.TWISTED_SHROOMLIGHT.get(), SWblocks.TWISTED_SHROOMLAMP.get(), "twisted_shroomlamp");

        // ---------- Hueso de wither ----------
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, SWItems.WITHER_BONE_MEAL.get(), 3)
                .requires(SWItems.WITHER_BONE.get())
                .unlockedBy("has_wither_bone", has(SWItems.WITHER_BONE.get()))
                .save(c, id("wither_bone_meal"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.WITHER_BONE_BLOCK.get())
                .pattern("###").pattern("###").pattern("###")
                .define('#', SWItems.WITHER_BONE_MEAL.get())
                .unlockedBy("has_wither_bone_meal", has(SWItems.WITHER_BONE_MEAL.get()))
                .save(c, id("wither_bone_block"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, SWItems.WITHER_BONE_MEAL.get(), 9)
                .requires(SWblocks.WITHER_BONE_BLOCK.get())
                .unlockedBy("has_wither_bone_block", has(SWblocks.WITHER_BONE_BLOCK.get()))
                .save(c, id("wither_bone_meal_from_block"));

        // ---------- World chest ----------
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, SWblocks.WORLD_CHEST.get())
                .pattern("###").pattern("#e#").pattern("###")
                .define('#', Items.CRYING_OBSIDIAN)
                .define('e', Items.ENDER_EYE)
                .unlockedBy("has_ender_eye", has(Items.ENDER_EYE))
                .save(c, id("world_chest"));
    }

    private void lamp(Consumer<FinishedRecipe> c, ItemLike light, ItemLike lamp, String name) {
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, lamp)
                .pattern(" # ").pattern("#b#").pattern(" # ")
                .define('#', Items.REDSTONE)
                .define('b', light)
                .unlockedBy("has_redstone", has(Items.REDSTONE))
                .save(c, id(name));
    }

    /** Fundir: ladrillos -> ladrillos agrietados. */
    private void smelt(Consumer<FinishedRecipe> c, ItemLike input, ItemLike output, String name) {
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(input), RecipeCategory.BUILDING_BLOCKS, output, 0.1F, 200)
                .unlockedBy(getHasName(input), has(input))
                .save(c, id(name));
    }

    private void stonecut(Consumer<FinishedRecipe> c, ItemLike input, ItemLike output, String name) {
        SingleItemRecipeBuilder.stonecutting(Ingredient.of(input), RecipeCategory.BUILDING_BLOCKS, output)
                .unlockedBy(getHasName(input), has(input))
                .save(c, id(name));
    }

    private static ResourceLocation id(String path) {
        return new ResourceLocation(SoupWorld.MOD_ID, path);
    }
}
