package com.naterbobber.darkerdepths.common.data.tags;

import com.naterbobber.darkerdepths.DarkerDepths;
import com.naterbobber.darkerdepths.common.util.DDResourceKeys;
import com.naterbobber.darkerdepths.common.util.DDTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.BiomeTagsProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class DDBiomeTagsProvider extends BiomeTagsProvider {
    public DDBiomeTagsProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> completableFuture, @Nullable ExistingFileHelper existingFileHelper) {
        super(packOutput, completableFuture, DarkerDepths.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        DDResourceKeys.Biomes.BIOMES.forEach(this::addDefaultOverworldBiomeTags);
        DDResourceKeys.Biomes.BIOMES.forEach(biome ->
                this.tag(DDTags.Biomes.DARKER_DEPTHS_BIOMES).addOptional(biome.location()));

        this.tag(Tags.Biomes.IS_HOT_OVERWORLD).addOptional(DDResourceKeys.Biomes.MOLTEN_CAVERN.location());
        this.tag(Tags.Biomes.IS_DRY_OVERWORLD).addOptional(DDResourceKeys.Biomes.SANDY_CATACOMBS.location());
        this.tag(Tags.Biomes.IS_COLD_OVERWORLD).addOptional(DDResourceKeys.Biomes.GLOWSHROOM_FOREST.location());

        this.tag(DDTags.Biomes.CATACOMBS).addOptional(DDResourceKeys.Biomes.SANDY_CATACOMBS.location());

        this.tag(DDTags.Biomes.HAS_ROPE_MINE_FOREST).add(
                Biomes.PLAINS,
                Biomes.FOREST,
                Biomes.DARK_FOREST,
                Biomes.BIRCH_FOREST,
                Biomes.JUNGLE,
                Biomes.MANGROVE_SWAMP);

        this.tag(DDTags.Biomes.HAS_ROPE_MINE_DESERT).add(Biomes.DESERT);

        this.tag(BiomeTags.HAS_MINESHAFT).addOptional(DDResourceKeys.Biomes.GLOWSHROOM_FOREST.location());
        this.tag(BiomeTags.MINESHAFT_BLOCKING)
                .addOptional(DDResourceKeys.Biomes.MOLTEN_CAVERN.location())
                .addOptional(DDResourceKeys.Biomes.SANDY_CATACOMBS.location());

        this.tag(DDTags.Biomes.HAS_PETRIFIED_MINESHAFT).addOptional(DDResourceKeys.Biomes.MOLTEN_CAVERN.location());
        this.tag(DDTags.Biomes.HAS_PETRIFIED_MINESHAFT).addOptional(DDResourceKeys.Biomes.SANDY_CATACOMBS.location());
    }

    private void addDefaultOverworldBiomeTags(ResourceKey<Biome> biome) {
        this.tag(BiomeTags.HAS_RUINED_PORTAL_STANDARD).addOptional(biome.location());
        this.tag(BiomeTags.STRONGHOLD_BIASED_TO).addOptional(biome.location());
        this.tag(BiomeTags.IS_OVERWORLD).addOptional(biome.location());
        this.tag(Tags.Biomes.IS_UNDERGROUND).addOptional(biome.location());
        this.tag(Tags.Biomes.IS_CAVE).addOptional(biome.location());
    }
}
