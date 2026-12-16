package net.spicyillsoup.soupworld.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.spicyillsoup.soupworld.SoupWorld;
import net.spicyillsoup.soupworld.block.SWBlocks;

public class CreativeTab {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MOD_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SoupWorld.MOD_ID);

    public static final RegistryObject<CreativeModeTab> MOD_TAB = CREATIVE_MOD_TABS.register("mod_tab",
            ()-> CreativeModeTab.builder().icon(()-> new ItemStack(SWBlocks.BOOMSTONE.get()))
                    .title(Component.translatable("creativetab.mod_tab"))
                    .displayItems(((itemDisplayParameters, output) -> {
                        output.accept(SWItems.BLACK_ASH.get());
                        output.accept(SWItems.ASHEN_ARROW.get());
                        output.accept(SWBlocks.BLACK_ASH_BLOCK.get());

                        output.accept(SWBlocks.ASHEN_NETHER_BRICKS.get());
                        output.accept(SWBlocks.CRACKED_ASHEN_NETHER_BRICKS.get());
                        output.accept(SWBlocks.ASHEN_NETHER_BRICKS_STAIRS.get());
                        output.accept(SWBlocks.ASHEN_NETHER_BRICKS_SLAB.get());
                        output.accept(SWBlocks.ASHEN_NETHER_BRICKS_WALL.get());
                        output.accept(SWBlocks.ASHEN_NETHER_BRICKS_FENCE.get());
                        output.accept(SWBlocks.CHISELED_ASHEN_NETHER_BRICKS.get());

                        output.accept(SWBlocks.POLISHED_NETHERRACK.get());
                        output.accept(SWBlocks.POLISHED_NETHERRACK_STAIRS.get());
                        output.accept(SWBlocks.POLISHED_NETHERRACK_SLAB.get());
                        output.accept(SWBlocks.POLISHED_NETHERRACK_WALL.get());
                        output.accept(SWBlocks.CHISELED_POLISHED_NETHERRACK.get());

                        output.accept(SWBlocks.CRACKED_CRIMSON_NETHER_BRICKS.get());
                        output.accept(SWBlocks.CRIMSON_NETHER_BRICKS_FENCE.get());
                        output.accept(SWBlocks.CHISELED_CRIMSON_NETHER_BRICKS.get());

                        output.accept(SWBlocks.WARPED_NETHER_BRICKS.get());
                        output.accept(SWBlocks.CRACKED_WARPED_NETHER_BRICKS.get());
                        output.accept(SWBlocks.WARPED_NETHER_BRICKS_STAIRS.get());
                        output.accept(SWBlocks.WARPED_NETHER_BRICKS_SLAB.get());
                        output.accept(SWBlocks.WARPED_NETHER_BRICKS_WALL.get());
                        output.accept(SWBlocks.WARPED_NETHER_BRICKS_FENCE.get());
                        output.accept(SWBlocks.CHISELED_WARPED_NETHER_BRICKS.get());

                        output.accept(SWBlocks.POLISHED_GLOWSTONE.get());
                        output.accept(SWBlocks.CHISELED_POLISHED_GLOWSTONE.get());

                        output.accept(SWBlocks.BOOMSTONE.get());

                        output.accept(SWBlocks.CRIMSON_ROOT_THATCH.get());
                        output.accept(SWBlocks.CRIMSON_ROOT_THATCH_STAIRS.get());
                        output.accept(SWBlocks.CRIMSON_ROOT_THATCH_SLAB.get());

                        output.accept(SWBlocks.WARPED_ROOT_THATCH.get());
                        output.accept(SWBlocks.WARPED_ROOT_THATCH_STAIRS.get());
                        output.accept(SWBlocks.WARPED_ROOT_THATCH_SLAB.get());

                        //output.accept(SWblocks.UMBRAL_WART_BLOCK.get());
                        //output.accept(SWblocks.UMBRAL_NYLIUM.get());

                        output.accept(SWBlocks.CRIMSON_NYLIUM_PATH.get());
                        output.accept(SWBlocks.WARPED_NYLIUM_PATH.get());

                        output.accept(SWBlocks.HOLLOW_SHROOMLIGHT.get());
                        output.accept(SWBlocks.SHROOMLAMP.get());
                        output.accept(SWBlocks.SHROOMFRUIT_CRATE.get());
                        output.accept(SWItems.SHROOMFRUIT.get());
                        output.accept(SWItems.SHROOMJUICE.get());
                        output.accept(SWBlocks.SHROOMSTEM.get());

                        output.accept(SWBlocks.TWISTED_SHROOMLIGHT.get());
                        output.accept(SWBlocks.HOLLOW_TWISTED_SHROOMLIGHT.get());
                        output.accept(SWBlocks.TWISTED_SHROOMLAMP.get());
                        output.accept(SWBlocks.TWISTED_SHROOMFRUIT_CRATE.get());
                        output.accept(SWItems.TWISTED_SHROOMFRUIT.get());
                        output.accept(SWItems.TWISTED_SHROOMJUICE.get());
                        output.accept(SWBlocks.TWISTED_SHROOMSTEM.get());

                        output.accept(SWBlocks.RAW_IGNITE.get());
                        output.accept(SWItems.IGNITE_INGOT.get());
                        output.accept(SWItems.IGNITE_NUGGET.get());
                        output.accept(SWBlocks.IGNITE_BLOCK.get());
                        output.accept(SWBlocks.IGNITE_BARS.get());
                        output.accept(SWBlocks.IGNITE_PILLAR.get());
                        output.accept(SWBlocks.IGNITE_TILES.get());
                        output.accept(SWBlocks.CHISELED_IGNITE_TILES.get());

                        output.accept(SWBlocks.HEATED_RAW_IGNITE.get());
                        output.accept(SWBlocks.HEATED_IGNITE_BLOCK.get());
                        output.accept(SWBlocks.HEATED_IGNITE_BARS.get());
                        output.accept(SWBlocks.HEATED_IGNITE_PILLAR.get());
                        output.accept(SWBlocks.HEATED_IGNITE_TILES.get());
                        output.accept(SWBlocks.HEATED_CHISELED_IGNITE_TILES.get());

                        output.accept(SWBlocks.GLOWING_OBSIDIAN.get());

                        output.accept(SWItems.STRIDER_BUCKET.get());

                        output.accept(SWItems.RIBS.get());
                        output.accept(SWItems.COOKED_RIBS.get());
                        output.accept(SWItems.HOGLIN_TUSK.get());

                        output.accept(SWItems.GALLOPEDE_SHELL.get());
                        output.accept(SWItems.GALLOPEDE_SHELL_HELMET.get());

                        output.accept(SWBlocks.WARPED_WART_SACK.get());
                        output.accept(SWItems.WARPED_WART.get());
                        output.accept(SWItems.WARPED_SPORES.get());

                        output.accept(SWItems.WITHER_BONE.get());
                        output.accept(SWItems.WITHER_BONE_MEAL.get());
                        output.accept(SWBlocks.WITHER_BONE_BLOCK.get());

                        output.accept(SWBlocks.CHARRED_CHERRY_LOG.get());
                        output.accept(SWBlocks.CHARRED_CHERRY_WOOD.get());
                        output.accept(SWBlocks.CHARRED_STRIPPED_CHERRY_LOG.get());
                        output.accept(SWBlocks.CHARRED_STRIPPED_CHERRY_WOOD.get());
                        output.accept(SWBlocks.CHARRED_PLANKS.get());
                        output.accept(SWBlocks.CHARRED_STAIRS.get());
                        output.accept(SWBlocks.CHARRED_SLAB.get());
                        output.accept(SWBlocks.CHARRED_FENCE.get());
                        output.accept(SWBlocks.CHARRED_FENCE_GATE.get());
                        output.accept(SWBlocks.CHARRED_BUTTON.get());
                        output.accept(SWBlocks.CHARRED_PRESSURE_PLATE.get());
                        output.accept(SWItems.CHARRED_BOAT.get());
                        output.accept(SWItems.CHARRED_CHEST_BOAT.get());
                        output.accept(SWBlocks.CHARRED_SIGN.getFirst().get().asItem());

                        output.accept(SWBlocks.WORLD_CHEST.get());

                        output.accept(SWBlocks.BASALT_FUMAROLE.get());
                        output.accept(SWBlocks.BLACKSTONE_FUMAROLE.get());
                        output.accept(SWBlocks.NETHERRACK_FUMAROLE.get());
                    }))
                    .build());
    public static void register (IEventBus eventBus)
    {
        CREATIVE_MOD_TABS.register(eventBus);
    }
}
