package com.naterbobber.darkerdepths.common.init;

import com.mojang.datafixers.util.Pair;
import com.naterbobber.darkerdepths.DarkerDepths;
import com.naterbobber.darkerdepths.common.config.DDConfig;
import com.naterbobber.darkerdepths.common.util.DDResourceKeys;
import com.naterbobber.darkerdepths.common.worldgen.BiomeParameters;
import com.naterbobber.darkerdepths.common.worldgen.surfacerules.DDSurfaceRules;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;
import terrablender.api.Region;
import terrablender.api.RegionType;
import terrablender.api.Regions;
import terrablender.api.SurfaceRuleManager;

import java.util.function.Consumer;

public class DDTerrablenderIntegration {

    public static void init() {
        Regions.register(new DDCaveBiomeRegion());

        SurfaceRuleManager.addSurfaceRules(
                SurfaceRuleManager.RuleCategory.OVERWORLD,
                DarkerDepths.MOD_ID,
                DDSurfaceRules.makeRules()
        );
    }

    private static class DDCaveBiomeRegion extends Region {
        public DDCaveBiomeRegion() {
            super(DarkerDepths.id("overworld"), RegionType.OVERWORLD, DDConfig.CONFIG.OVERWORLD_BIOME_WEIGHT_TERRABLENDER.get());
        }

        @Override
        public void addBiomes(Registry<Biome> registry, Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper) {
            addModifiedVanillaOverworldBiomes(mapper, b -> {});

            boolean useDefaults = DDConfig.CONFIG.USE_DEFAULTS_TERRABLENDER.get();
            addBiome(BiomeParameters.fromConfigWithMapper(mapper, DDConfig.CONFIG.GLOWSHROOM_FOREST,
                    DDResourceKeys.Biomes.GLOWSHROOM_FOREST, useDefaults));
            addBiome(BiomeParameters.fromConfigWithMapper(mapper, DDConfig.CONFIG.SANDY_CATACOMBS,
                    DDResourceKeys.Biomes.SANDY_CATACOMBS, useDefaults));
            addBiome(BiomeParameters.fromConfigWithMapper(mapper, DDConfig.CONFIG.MOLTEN_CAVERN,
                    DDResourceKeys.Biomes.MOLTEN_CAVERN, useDefaults));
        }

        private void addBiome(BiomeParameters parameters) {
            if (parameters.mapper() == null || !parameters.enabled()) {
                return;
            }

            this.addBiome(parameters.mapper(),
                    parameters.temperature(),
                    parameters.humidity(),
                    parameters.continentalness(),
                    parameters.erosion(),
                    parameters.weirdness(),
                    parameters.depth(),
                    parameters.offset(),
                    parameters.biomeResourceKey()
            );
        }
    }
}
