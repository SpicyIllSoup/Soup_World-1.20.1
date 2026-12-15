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
import net.minecraft.world.level.block.Blocks;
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
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.BLACK_ASH_BLOCK.get())
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .define('#', SWItems.BLACK_ASH.get())
                .unlockedBy("has_black_ash", has(SWItems.BLACK_ASH.get()))
                .save(c, id("black_ash_block"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, SWItems.BLACK_ASH.get(), 9)
                .requires(SWblocks.BLACK_ASH_BLOCK.get())
                .unlockedBy("has_black_ash_block", has(SWblocks.BLACK_ASH_BLOCK.get()))
                .save(c, id("black_ash_from_block"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, SWItems.SHROOMJUICE.get())
                .requires(SWItems.SHROOMFRUIT.get())
                .requires(SWItems.SHROOMFRUIT.get())
                .requires(SWItems.SHROOMFRUIT.get())
                .requires(Items.GLASS_BOTTLE)
                .unlockedBy("has_shroomfruit", has(SWItems.SHROOMFRUIT.get()))
                .save(c, id("shroomjuice"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, SWItems.TWISTED_SHROOMJUICE.get())
                .requires(SWItems.TWISTED_SHROOMFRUIT.get())
                .requires(SWItems.TWISTED_SHROOMFRUIT.get())
                .requires(SWItems.TWISTED_SHROOMFRUIT.get())
                .requires(Items.GLASS_BOTTLE)
                .unlockedBy("has_twisted_shroomfruit", has(SWItems.TWISTED_SHROOMFRUIT.get()))
                .save(c, id("twisted_shroomjuice"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, SWItems.ASHEN_ARROW.get())
                .pattern("###")
                .pattern("#f#")
                .pattern("###")
                .define('#', SWItems.BLACK_ASH.get())
                .define('f', Items.ARROW)
                .unlockedBy("has_black_ash", has(SWItems.BLACK_ASH.get()))
                .save(c, id("ashen_arrow"));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.ASHEN_NETHER_BRICKS.get())
                .pattern("#b")
                .pattern("b#")
                .define('#', Items.NETHER_BRICK)
                .define('b', SWItems.BLACK_ASH.get())
                .unlockedBy("has_black_ash", has(SWItems.BLACK_ASH.get()))
                .save(c, id("ashen_nether_bricks"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.ASHEN_NETHER_BRICKS_STAIRS.get(), 4)
                .pattern("#  ")
                .pattern("## ")
                .pattern("###")
                .define('#', SWblocks.ASHEN_NETHER_BRICKS.get())
                .unlockedBy("has_ashen_nether_bricks", has(SWblocks.ASHEN_NETHER_BRICKS.get()))
                .save(c, id("ashen_nether_bricks_stairs"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.ASHEN_NETHER_BRICKS_SLAB.get(), 6)
                .pattern("###")
                .define('#', SWblocks.ASHEN_NETHER_BRICKS.get())
                .unlockedBy("has_ashen_nether_bricks", has(SWblocks.ASHEN_NETHER_BRICKS.get()))
                .save(c, id("ashen_nether_bricks_slab"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.ASHEN_NETHER_BRICKS_WALL.get(), 6)
                .pattern("###")
                .pattern("###")
                .define('#', SWblocks.ASHEN_NETHER_BRICKS.get())
                .unlockedBy("has_ashen_nether_bricks", has(SWblocks.ASHEN_NETHER_BRICKS.get()))
                .save(c, id("ashen_nether_bricks_wall"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.ASHEN_NETHER_BRICKS_FENCE.get(), 6)
                .pattern("#b#")
                .pattern("#b#")
                .define('#', SWblocks.ASHEN_NETHER_BRICKS.get())
                .define('b', Items.NETHER_BRICK)
                .unlockedBy("has_ashen_nether_bricks", has(SWblocks.ASHEN_NETHER_BRICKS.get()))
                .save(c, id("ashen_nether_bricks_fence"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.CHISELED_ASHEN_NETHER_BRICKS.get())
                .pattern("#")
                .pattern("#")
                .define('#', SWblocks.ASHEN_NETHER_BRICKS_SLAB.get())
                .unlockedBy("has_ashen_nether_bricks", has(SWblocks.ASHEN_NETHER_BRICKS.get()))
                .save(c, id("chiseled_ashen_nether_bricks"));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.WARPED_NETHER_BRICKS.get())
                .pattern("#b")
                .pattern("b#")
                .define('#', Items.NETHER_BRICK)
                .define('b', SWItems.WARPED_WART.get())
                .unlockedBy("has_warped_wart", has(SWItems.WARPED_WART.get()))
                .save(c, id("warped_nether_bricks"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.WARPED_NETHER_BRICKS_STAIRS.get(), 4)
                .pattern("#  ")
                .pattern("## ")
                .pattern("###")
                .define('#', SWblocks.WARPED_NETHER_BRICKS.get())
                .unlockedBy("has_warped_nether_bricks", has(SWblocks.WARPED_NETHER_BRICKS.get()))
                .save(c, id("warped_nether_bricks_stairs"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.WARPED_NETHER_BRICKS_SLAB.get(), 6)
                .pattern("###")
                .define('#', SWblocks.WARPED_NETHER_BRICKS.get())
                .unlockedBy("has_warped_nether_bricks", has(SWblocks.WARPED_NETHER_BRICKS.get()))
                .save(c, id("warped_nether_bricks_slab"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.WARPED_NETHER_BRICKS_WALL.get(), 6)
                .pattern("###")
                .pattern("###")
                .define('#', SWblocks.WARPED_NETHER_BRICKS.get())
                .unlockedBy("has_warped_nether_bricks", has(SWblocks.WARPED_NETHER_BRICKS.get()))
                .save(c, id("warped_nether_bricks_wall"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.WARPED_NETHER_BRICKS_FENCE.get(), 6)
                .pattern("#b#")
                .pattern("#b#")
                .define('#', SWblocks.WARPED_NETHER_BRICKS.get())
                .define('b', Items.NETHER_BRICK)
                .unlockedBy("has_warped_nether_bricks", has(SWblocks.WARPED_NETHER_BRICKS.get()))
                .save(c, id("warped_nether_bricks_fence"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.CHISELED_WARPED_NETHER_BRICKS.get())
                .pattern("#")
                .pattern("#")
                .define('#', SWblocks.WARPED_NETHER_BRICKS_SLAB.get())
                .unlockedBy("has_warped_nether_bricks", has(SWblocks.WARPED_NETHER_BRICKS.get()))
                .save(c, id("chiseled_warped_nether_bricks"));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.CHISELED_CRIMSON_NETHER_BRICKS.get())
                .pattern("#")
                .pattern("#")
                .define('#', Blocks.RED_NETHER_BRICK_SLAB)
                .unlockedBy("has_red_nether_bricks", has(Items.RED_NETHER_BRICKS))
                .save(c, id("chiseled_crimson_nether_bricks"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.CRIMSON_NETHER_BRICKS_FENCE.get(), 6)
                .pattern("#b#")
                .pattern("#b#")
                .define('#', Items.RED_NETHER_BRICKS)
                .define('b', Items.NETHER_BRICK)
                .unlockedBy("has_red_nether_bricks", has(Items.RED_NETHER_BRICKS))
                .save(c, id("red_nether_bricks_fence"));

        smelt(c, SWblocks.ASHEN_NETHER_BRICKS.get(),
                SWblocks.CRACKED_ASHEN_NETHER_BRICKS.get(), "cracked_ashen_nether_bricks");

        smelt(c, Items.RED_NETHER_BRICKS,
                SWblocks.CRACKED_CRIMSON_NETHER_BRICKS.get(), "cracked_crimson_nether_bricks");

        smelt(c, SWblocks.WARPED_NETHER_BRICKS.get(),
                SWblocks.CRACKED_WARPED_NETHER_BRICKS.get(), "cracked_warped_nether_bricks");

        stonecut(c, SWblocks.ASHEN_NETHER_BRICKS.get(),
                SWblocks.CHISELED_ASHEN_NETHER_BRICKS.get(), 1, "chiseled_ashen_nether_bricks_from_stonecutting");
        stonecut(c, SWblocks.ASHEN_NETHER_BRICKS.get(),
                SWblocks.ASHEN_NETHER_BRICKS_STAIRS.get(), 1, "ashen_nether_bricks_stairs_from_stonecutting");
        stonecut(c, SWblocks.ASHEN_NETHER_BRICKS.get(),
                SWblocks.ASHEN_NETHER_BRICKS_SLAB.get(), 2, "ashen_nether_bricks_slab_from_stonecutting");
        stonecut(c, SWblocks.ASHEN_NETHER_BRICKS.get(),
                SWblocks.ASHEN_NETHER_BRICKS_WALL.get(), 1, "ashen_nether_bricks_wall_from_stonecutting");

        stonecut(c, Items.RED_NETHER_BRICKS,
                SWblocks.CHISELED_CRIMSON_NETHER_BRICKS.get(), 1, "chiseled_crimson_nether_bricks_from_stonecutting");

        stonecut(c, SWblocks.WARPED_NETHER_BRICKS.get(),
                SWblocks.CHISELED_WARPED_NETHER_BRICKS.get(), 1, "chiseled_warped_nether_bricks_from_stonecutting");
        stonecut(c, SWblocks.WARPED_NETHER_BRICKS.get(),
                SWblocks.WARPED_NETHER_BRICKS_SLAB.get(), 1, "warped_nether_bricks_lab_from_stonecutting");
        stonecut(c, SWblocks.WARPED_NETHER_BRICKS.get(),
                SWblocks.WARPED_NETHER_BRICKS_STAIRS.get(), 1, "warped_nether_bricks_stairs_from_stonecutting");
        stonecut(c, SWblocks.WARPED_NETHER_BRICKS.get(),
                SWblocks.WARPED_NETHER_BRICKS_WALL.get(), 1, "warped_nether_bricks_wall_from_stonecutting");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.POLISHED_NETHERRACK.get(), 4)
                .pattern("##")
                .pattern("##")
                .define('#', Items.NETHERRACK)
                .unlockedBy("has_netherrack", has(Items.NETHERRACK))
                .save(c, id("polished_netherrack"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.POLISHED_NETHERRACK_STAIRS.get(), 4)
                .pattern("#  ")
                .pattern("## ")
                .pattern("###")
                .define('#', SWblocks.POLISHED_NETHERRACK.get())
                .unlockedBy("has_netherrack", has(Items.NETHERRACK))
                .save(c, id("polished_netherrack_stairs"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.POLISHED_NETHERRACK_SLAB.get(), 6)
                .pattern("###")
                .define('#', SWblocks.POLISHED_NETHERRACK.get())
                .unlockedBy("has_netherrack", has(Items.NETHERRACK))
                .save(c, id("polished_netherrack_slab"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.POLISHED_NETHERRACK_WALL.get(), 6)
                .pattern("###")
                .pattern("###")
                .define('#', SWblocks.POLISHED_NETHERRACK.get())
                .unlockedBy("has_netherrack", has(Items.NETHERRACK))
                .save(c, id("polished_netherrack_wall"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.CHISELED_POLISHED_NETHERRACK.get())
                .pattern("#")
                .pattern("#")
                .define('#', SWblocks.POLISHED_NETHERRACK_SLAB.get())
                .unlockedBy("has_netherrack", has(Items.NETHERRACK))
                .save(c, id("chiseled_polished_netherrack"));

        stonecut(c, Items.NETHERRACK,
                SWblocks.POLISHED_NETHERRACK.get(), 1, "polished_netherrack_from_stonecutting");

        stonecut(c, Items.NETHERRACK,
                SWblocks.POLISHED_NETHERRACK_STAIRS.get(), 1, "polished_netherrack_stairs_from_stonecutting");

        stonecut(c, Items.NETHERRACK,
                SWblocks.POLISHED_NETHERRACK_SLAB.get(), 2, "polished_netherrack_slab_from_stonecutting");

        stonecut(c, Items.NETHERRACK,
                SWblocks.POLISHED_NETHERRACK_WALL.get(), 1, "polished_netherrack_wall_from_stonecutting");

        stonecut(c, SWblocks.POLISHED_NETHERRACK.get(),
                SWblocks.POLISHED_NETHERRACK_STAIRS.get(), 1, "polished_netherrack_stairs_from_polished_stonecutting");

        stonecut(c, SWblocks.POLISHED_NETHERRACK.get(),
                SWblocks.POLISHED_NETHERRACK_SLAB.get(), 2, "polished_netherrack_slab_from_polished_stonecutting");

        stonecut(c, SWblocks.POLISHED_NETHERRACK.get(),
                SWblocks.POLISHED_NETHERRACK_WALL.get(), 1, "polished_netherrack_wall_from_polished_stonecutting");

        stonecut(c, SWblocks.POLISHED_NETHERRACK.get(),
                SWblocks.CHISELED_POLISHED_NETHERRACK.get(), 1, "chiseled_polished_netherrack_from_stonecutting");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.POLISHED_GLOWSTONE.get(), 4)
                .pattern("##")
                .pattern("##")
                .define('#', Items.GLOWSTONE)
                .unlockedBy("has_glowstone", has(Items.GLOWSTONE))
                .save(c, id("polished_glowstone"));
        stonecut(c, Items.GLOWSTONE,
                SWblocks.POLISHED_GLOWSTONE.get(), 1, "polished_glowstone_from_stonecutting");
        stonecut(c, SWblocks.POLISHED_GLOWSTONE.get(),
                SWblocks.CHISELED_POLISHED_GLOWSTONE.get(), 1, "chiseled_polished_glowstone_from_stonecutting");

        SimpleCookingRecipeBuilder.blasting(Ingredient.of(SWblocks.RAW_IGNITE.get()), RecipeCategory.MISC,
                        SWItems.IGNITE_INGOT.get(), 0.7F, 100)
                .group("ignite_ingot")
                .unlockedBy("has_raw_ignite", has(SWblocks.RAW_IGNITE.get()))
                .save(c, id("ignite_ingot_from_blasting_raw_ignite"));
        SimpleCookingRecipeBuilder.blasting(Ingredient.of(SWblocks.BOOMSTONE.get()), RecipeCategory.MISC,
                        SWblocks.RAW_IGNITE.get(), 0.7F, 100)
                .group("raw_ignite")
                .unlockedBy("has_boomstone", has(SWblocks.BOOMSTONE.get()))
                .save(c, id("raw_ignite_from_blasting_boomstone"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.IGNITE_BLOCK.get())
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .define('#', SWItems.IGNITE_INGOT.get())
                .unlockedBy("has_ignite_ingot", has(SWItems.IGNITE_INGOT.get()))
                .save(c, id("ignite_block"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, SWItems.IGNITE_INGOT.get(), 9)
                .requires(SWblocks.IGNITE_BLOCK.get())
                .unlockedBy("has_ignite_block", has(SWblocks.IGNITE_BLOCK.get()))
                .save(c, id("ignite_ingot_from_block"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, SWItems.IGNITE_INGOT.get())
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .define('#', SWItems.IGNITE_NUGGET.get())
                .unlockedBy("has_ignite_nugget", has(SWItems.IGNITE_NUGGET.get()))
                .save(c, id("ignite_ingot_from_nuggets"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, SWItems.IGNITE_NUGGET.get(), 9)
                .requires(SWItems.IGNITE_INGOT.get())
                .unlockedBy("has_ignite_ingot", has(SWItems.IGNITE_INGOT.get()))
                .save(c, id("ignite_nugget_from_ingot"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.IGNITE_TILES.get(), 4)
                .pattern("##")
                .pattern("##")
                .define('#', SWblocks.IGNITE_BLOCK.get())
                .unlockedBy("has_ignite_block", has(SWblocks.IGNITE_BLOCK.get()))
                .save(c, id("ignite_tiles"));
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, SWblocks.IGNITE_BARS.get(), 16)
                .pattern("###")
                .pattern("###")
                .define('#', SWItems.IGNITE_INGOT.get())
                .unlockedBy("has_ignite_ingot", has(SWItems.IGNITE_INGOT.get()))
                .save(c, id("ignite_bars"));
        stonecut(c, SWblocks.IGNITE_BLOCK.get(),
                SWblocks.IGNITE_TILES.get(),1, "ignite_tiles_from_stonecutting");
        stonecut(c, SWblocks.IGNITE_BLOCK.get(),
                SWblocks.CHISELED_IGNITE_TILES.get(),1, "chiseledignitetiles_from_stonecutting");
        stonecut(c, SWblocks.IGNITE_TILES.get(),
                SWblocks.CHISELED_IGNITE_TILES.get(),1, "chiseledtiles_from_stonecutting");
        stonecut(c, SWblocks.IGNITE_BLOCK.get(),
                SWblocks.IGNITE_PILLAR.get(), 1, "ignite_pillar_from_stonecutting");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.HEATED_IGNITE_TILES.get(), 4)
                .pattern("##")
                .pattern("##")
                .define('#', SWblocks.HEATED_IGNITE_BLOCK.get())
                .unlockedBy("has_heated_ignite_block", has(SWblocks.HEATED_IGNITE_BLOCK.get()))
                .save(c, id("heated_ignite_tiles"));
        stonecut(c, SWblocks.HEATED_IGNITE_BLOCK.get(),
                SWblocks.HEATED_IGNITE_TILES.get(),1, "heated_ignite_tiles_from_stonecutting");
        stonecut(c, SWblocks.HEATED_IGNITE_BLOCK.get(),
                SWblocks.HEATED_CHISELED_IGNITE_TILES.get(),1, "heated_chiseledignitetiles_from_stonecutting");
        stonecut(c, SWblocks.HEATED_IGNITE_TILES.get(),
                SWblocks.HEATED_CHISELED_IGNITE_TILES.get(),1, "heated_chiseledtiles_from_stonecutting");
        stonecut(c, SWblocks.HEATED_IGNITE_BLOCK.get(),
                SWblocks.HEATED_IGNITE_PILLAR.get(), 1, "heated_ignite_pillar_from_stonecutting");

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

        SimpleCookingRecipeBuilder.smoking(Ingredient.of(ItemTags.PLANKS), RecipeCategory.BUILDING_BLOCKS,
                        SWblocks.CHARRED_PLANKS.get(), 0.35F, 400)
                .unlockedBy("has_planks", has(ItemTags.PLANKS))
                .save(c, id("charred_planks"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.CHARRED_STAIRS.get(), 4)
                .pattern("#  ")
                .pattern("## ")
                .pattern("###")
                .define('#', SWblocks.CHARRED_PLANKS.get())
                .unlockedBy("has_charred_planks", has(SWblocks.CHARRED_PLANKS.get()))
                .save(c, id("charred_stairs"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.CHARRED_SLAB.get(), 6)
                .pattern("###")
                .define('#', SWblocks.CHARRED_PLANKS.get())
                .unlockedBy("has_charred_planks", has(SWblocks.CHARRED_PLANKS.get()))
                .save(c, id("charred_slab"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.CHARRED_FENCE.get(), 3)
                .pattern("#r#")
                .pattern("#r#")
                .define('#', SWblocks.CHARRED_PLANKS.get())
                .define('r', Items.STICK)
                .unlockedBy("has_charred_planks", has(SWblocks.CHARRED_PLANKS.get()))
                .save(c, id("charred_fence"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.CHARRED_FENCE_GATE.get())
                .pattern("#r#")
                .pattern("#r#")
                .define('r', SWblocks.CHARRED_PLANKS.get())
                .define('#', Items.STICK)
                .unlockedBy("has_charred_planks", has(SWblocks.CHARRED_PLANKS.get()))
                .save(c, id("charred_fence_gate"));
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, SWblocks.CHARRED_PRESSURE_PLATE.get())
                .pattern("##")
                .define('#', SWblocks.CHARRED_PLANKS.get())
                .unlockedBy("has_charred_planks", has(SWblocks.CHARRED_PLANKS.get()))
                .save(c, id("charred_pressure_plate"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.REDSTONE, SWblocks.CHARRED_BUTTON.get())
                .requires(SWblocks.CHARRED_PLANKS.get())
                .unlockedBy("has_charred_planks", has(SWblocks.CHARRED_PLANKS.get()))
                .save(c, id("charred_button"));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.CRIMSON_ROOT_THATCH.get())
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .define('#', Items.CRIMSON_ROOTS)
                .unlockedBy("has_crimson_roots", has(Items.CRIMSON_ROOTS))
                .save(c, id("crimson_root_thatch"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.CRIMSON_ROOT_THATCH_STAIRS.get(), 4)
                .pattern("#  ")
                .pattern("## ")
                .pattern("###")
                .define('#', SWblocks.CRIMSON_ROOT_THATCH.get())
                .unlockedBy("has_crimson_roots", has(Items.CRIMSON_ROOTS))
                .save(c, id("crimson_root_thatch_stairs"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.CRIMSON_ROOT_THATCH_SLAB.get(), 6)
                .pattern("###")
                .define('#', SWblocks.CRIMSON_ROOT_THATCH.get())
                .unlockedBy("has_crimson_roots", has(Items.CRIMSON_ROOTS))
                .save(c, id("crimson_root_thatch_slab"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Blocks.WARPED_WART_BLOCK)
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .define('#', SWItems.WARPED_WART.get())
                .unlockedBy("has_warped_wart", has(SWItems.WARPED_WART.get()))
                .save(c, id("warped_wart_block"));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.WARPED_ROOT_THATCH.get())
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .define('#', Items.WARPED_ROOTS)
                .unlockedBy("has_warped_roots", has(Items.WARPED_ROOTS))
                .save(c, id("warped_root_thatch"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.WARPED_ROOT_THATCH_STAIRS.get(), 4)
                .pattern("#  ")
                .pattern("## ")
                .pattern("###")
                .define('#', SWblocks.WARPED_ROOT_THATCH.get())
                .unlockedBy("has_warped_roots", has(Items.WARPED_ROOTS))
                .save(c, id("warped_root_thatch_stairs"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.WARPED_ROOT_THATCH_SLAB.get(), 6)
                .pattern("###")
                .define('#', SWblocks.WARPED_ROOT_THATCH.get())
                .unlockedBy("has_warped_roots", has(Items.WARPED_ROOTS))
                .save(c, id("warped_root_thatch_slab"));

        lamp(c, Items.SHROOMLIGHT, SWblocks.SHROOMLAMP.get(), "shroomlamp");
        lamp(c, SWblocks.TWISTED_SHROOMLIGHT.get(), SWblocks.TWISTED_SHROOMLAMP.get(), "twisted_shroomlamp");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.BONE_MEAL, 3)
                .requires(SWItems.HOGLIN_TUSK.get())
                .unlockedBy("has_hoglin_tusk", has(SWItems.HOGLIN_TUSK.get()))
                .save(c, id("bone_meal_from_tusk"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, SWItems.WITHER_BONE_MEAL.get(), 3)
                .requires(SWItems.WITHER_BONE.get())
                .unlockedBy("has_wither_bone", has(SWItems.WITHER_BONE.get()))
                .save(c, id("wither_bone_meal"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SWblocks.WITHER_BONE_BLOCK.get())
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .define('#', SWItems.WITHER_BONE_MEAL.get())
                .unlockedBy("has_wither_bone_meal", has(SWItems.WITHER_BONE_MEAL.get()))
                .save(c, id("wither_bone_block"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, SWItems.WITHER_BONE_MEAL.get(), 9)
                .requires(SWblocks.WITHER_BONE_BLOCK.get())
                .unlockedBy("has_wither_bone_block", has(SWblocks.WITHER_BONE_BLOCK.get()))
                .save(c, id("wither_bone_meal_from_block"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, SWItems.GALLOPEDE_SHELL_HELMET.get())
                .pattern("###")
                .pattern("# #")
                .define('#', SWItems.GALLOPEDE_SHELL.get())
                .unlockedBy("has_gallopede_shell", has(SWItems.GALLOPEDE_SHELL.get()))
                .save(c, id("gallopede_shell_helmet"));

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, SWblocks.WORLD_CHEST.get())
                .pattern("###")
                .pattern("#e#")
                .pattern("###")
                .define('#', Items.CRYING_OBSIDIAN)
                .define('e', Items.ENDER_EYE)
                .unlockedBy("has_ender_eye", has(Items.ENDER_EYE))
                .save(c, id("world_chest"));
    }

    private void lamp(Consumer<FinishedRecipe> c, ItemLike light, ItemLike lamp, String name) {
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, lamp)
                .pattern(" # ")
                .pattern("#b#")
                .pattern(" # ")
                .define('#', Items.REDSTONE)
                .define('b', light)
                .unlockedBy("has_redstone", has(Items.REDSTONE))
                .save(c, id(name));
    }

    private void smelt(Consumer<FinishedRecipe> c, ItemLike input, ItemLike output, String name) {
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(input), RecipeCategory.BUILDING_BLOCKS, output, 0.1F, 200)
                .unlockedBy(getHasName(input), has(input))
                .save(c, id(name));
    }

    private void stonecut(Consumer<FinishedRecipe> c, ItemLike input,
                          ItemLike output, int count, String name) {
        SingleItemRecipeBuilder.stonecutting(Ingredient.of(input), RecipeCategory.BUILDING_BLOCKS, output,
                        count).unlockedBy(getHasName(input), has(input)).save(c, id(name));
    }

    private static ResourceLocation id(String path) {
        return new ResourceLocation(SoupWorld.MOD_ID, path);
    }
}
