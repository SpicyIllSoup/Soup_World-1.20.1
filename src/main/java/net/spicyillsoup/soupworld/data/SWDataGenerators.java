package net.spicyillsoup.soupworld.data;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.spicyillsoup.soupworld.SoupWorld;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

/**
 * Punto de entrada del datagen. Se ejecuta con: ./gradlew runData
 * Genera todo en src/generated/resources.
 */
@Mod.EventBusSubscriber(modid = SoupWorld.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class SWDataGenerators {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        ExistingFileHelper helper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookup = event.getLookupProvider();

        boolean client = event.includeClient();
        boolean server = event.includeServer();

        // --- Cliente: blockstates, modelos y textos ---
        generator.addProvider(client, new SWBlockStateProvider(output, SoupWorld.MOD_ID, helper));
        generator.addProvider(client, new SWItemModelProvider(output, SoupWorld.MOD_ID, helper));
        generator.addProvider(client, new SWLanguageProvider(output, SoupWorld.MOD_ID));
        generator.addProvider(client, new SWSpanishLanguageProvider(output, SoupWorld.MOD_ID));

        // --- Servidor: tags, recetas y tablas de botín ---
        SWBlockTagsProvider blockTags = new SWBlockTagsProvider(output, lookup, helper);
        generator.addProvider(server, blockTags);
        generator.addProvider(server, new SWItemTagsProvider(output, lookup, blockTags.contentsGetter(), helper));
        generator.addProvider(server, new SWRecipeProvider(output));
        generator.addProvider(server, new LootTableProvider(output, Set.of(),
                List.of(new LootTableProvider.SubProviderEntry(SWBlockLoot::new, LootContextParamSets.BLOCK))));
        generator.addProvider(server, new SWGlobalLootModifierProvider(output));
    }
}
