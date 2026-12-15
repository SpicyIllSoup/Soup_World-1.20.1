package net.spicyillsoup.soupworld.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.spicyillsoup.soupworld.SoupWorld;
import net.spicyillsoup.soupworld.block.SWblocks;

public class CreativeTab {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MOD_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SoupWorld.MOD_ID);

    public static final RegistryObject<CreativeModeTab> MOD_TAB = CREATIVE_MOD_TABS.register("mod_tab",
            ()-> CreativeModeTab.builder().icon(()-> new ItemStack(SWblocks.BOOMSTONE.get()))
                    .title(Component.translatable("creativetab.mod_tab"))
                    .displayItems(((itemDisplayParameters, output) -> {
                        output.accept(SWItems.BLACK_ASH.get());
                        output.accept(SWItems.ASHEN_ARROW.get());
                        output.accept(SWblocks.BLACK_ASH_BLOCK.get());

                        output.accept(SWblocks.ASHEN_NETHER_BRICKS.get());
                        output.accept(SWblocks.CRACKED_ASHEN_NETHER_BRICKS.get());
                        output.accept(SWblocks.ASHEN_NETHER_BRICKS_STAIRS.get());
                        output.accept(SWblocks.ASHEN_NETHER_BRICKS_SLAB.get());
                        output.accept(SWblocks.ASHEN_NETHER_BRICKS_WALL.get());
                        output.accept(SWblocks.ASHEN_NETHER_BRICKS_FENCE.get());
                        output.accept(SWblocks.CHISELED_ASHEN_NETHER_BRICKS.get());

                        output.accept(SWblocks.POLISHED_NETHERRACK.get());
                        output.accept(SWblocks.POLISHED_NETHERRACK_STAIRS.get());
                        output.accept(SWblocks.POLISHED_NETHERRACK_SLAB.get());
                        output.accept(SWblocks.POLISHED_NETHERRACK_WALL.get());
                        output.accept(SWblocks.CHISELED_POLISHED_NETHERRACK.get());

                        output.accept(SWblocks.CRACKED_CRIMSON_NETHER_BRICKS.get());
                        output.accept(SWblocks.CRIMSON_NETHER_BRICKS_FENCE.get());
                        output.accept(SWblocks.CHISELED_CRIMSON_NETHER_BRICKS.get());

                        output.accept(SWblocks.WARPED_NETHER_BRICKS.get());
                        output.accept(SWblocks.CRACKED_WARPED_NETHER_BRICKS.get());
                        output.accept(SWblocks.WARPED_NETHER_BRICKS_STAIRS.get());
                        output.accept(SWblocks.WARPED_NETHER_BRICKS_SLAB.get());
                        output.accept(SWblocks.WARPED_NETHER_BRICKS_WALL.get());
                        output.accept(SWblocks.WARPED_NETHER_BRICKS_FENCE.get());
                        output.accept(SWblocks.CHISELED_WARPED_NETHER_BRICKS.get());

                        output.accept(SWblocks.POLISHED_GLOWSTONE.get());
                        output.accept(SWblocks.CHISELED_POLISHED_GLOWSTONE.get());

                        output.accept(SWblocks.BOOMSTONE.get());

                        output.accept(SWblocks.CRIMSON_ROOT_THATCH.get());
                        output.accept(SWblocks.CRIMSON_ROOT_THATCH_STAIRS.get());
                        output.accept(SWblocks.CRIMSON_ROOT_THATCH_SLAB.get());

                        output.accept(SWblocks.WARPED_ROOT_THATCH.get());
                        output.accept(SWblocks.WARPED_ROOT_THATCH_STAIRS.get());
                        output.accept(SWblocks.WARPED_ROOT_THATCH_SLAB.get());

                        //output.accept(SWblocks.UMBRAL_WART_BLOCK.get());
                        //output.accept(SWblocks.UMBRAL_NYLIUM.get());

                        output.accept(SWblocks.CRIMSON_NYLIUM_PATH.get());
                        output.accept(SWblocks.WARPED_NYLIUM_PATH.get());

                        output.accept(SWblocks.HOLLOW_SHROOMLIGHT.get());
                        output.accept(SWblocks.SHROOMLAMP.get());
                        output.accept(SWItems.SHROOMFRUIT.get());
                        output.accept(SWItems.SHROOMJUICE.get());

                        output.accept(SWblocks.TWISTED_SHROOMLIGHT.get());
                        output.accept(SWblocks.HOLLOW_TWISTED_SHROOMLIGHT.get());
                        output.accept(SWblocks.TWISTED_SHROOMLAMP.get());
                        output.accept(SWItems.TWISTED_SHROOMFRUIT.get());
                        output.accept(SWItems.TWISTED_SHROOMJUICE.get());

                        output.accept(SWblocks.RAW_IGNITE.get());
                        output.accept(SWItems.IGNITE_INGOT.get());
                        output.accept(SWItems.IGNITE_NUGGET.get());
                        output.accept(SWblocks.IGNITE_BLOCK.get());
                        output.accept(SWblocks.IGNITE_BARS.get());
                        output.accept(SWblocks.IGNITE_PILLAR.get());
                        output.accept(SWblocks.IGNITE_TILES.get());
                        output.accept(SWblocks.CHISELED_IGNITE_TILES.get());

                        output.accept(SWblocks.HEATED_RAW_IGNITE.get());
                        output.accept(SWblocks.HEATED_IGNITE_BLOCK.get());
                        output.accept(SWblocks.HEATED_IGNITE_BARS.get());
                        output.accept(SWblocks.HEATED_IGNITE_PILLAR.get());
                        output.accept(SWblocks.HEATED_IGNITE_TILES.get());
                        output.accept(SWblocks.HEATED_CHISELED_IGNITE_TILES.get());

                        output.accept(SWblocks.GLOWING_OBSIDIAN.get());

                        output.accept(SWItems.STRIDER_BUCKET.get());

                        output.accept(SWItems.RIBS.get());
                        output.accept(SWItems.COOKED_RIBS.get());
                        output.accept(SWItems.HOGLIN_TUSK.get());

                        output.accept(SWItems.GALLOPEDE_SHELL.get());
                        output.accept(SWItems.GALLOPEDE_SHELL_HELMET.get());

                        output.accept(SWItems.WARPED_WART.get());
                        output.accept(SWItems.WARPED_SPORES.get());

                        output.accept(SWItems.WITHER_BONE.get());
                        output.accept(SWItems.WITHER_BONE_MEAL.get());
                        output.accept(SWblocks.WITHER_BONE_BLOCK.get());

                        output.accept(SWblocks.CHARRED_PLANKS.get());
                        output.accept(SWblocks.CHARRED_STAIRS.get());
                        output.accept(SWblocks.CHARRED_SLAB.get());
                        output.accept(SWblocks.CHARRED_FENCE.get());
                        output.accept(SWblocks.CHARRED_FENCE_GATE.get());
                        output.accept(SWblocks.CHARRED_BUTTON.get());
                        output.accept(SWblocks.CHARRED_PRESSURE_PLATE.get());

                        output.accept(SWblocks.WORLD_CHEST.get());

                        output.accept(SWblocks.BASALT_FUMAROLE.get());
                        output.accept(SWblocks.BLACKSTONE_FUMAROLE.get());
                        output.accept(SWblocks.NETHERRACK_FUMAROLE.get());
                    }))
                    .build());
    public static void register (IEventBus eventBus)
    {
        CREATIVE_MOD_TABS.register(eventBus);
    }
}
