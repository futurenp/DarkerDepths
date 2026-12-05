package com.naterbobber.darkerdepths.common.worldgen;

import com.mojang.datafixers.util.Pair;
import com.naterbobber.darkerdepths.common.config.builders.DDBiomeConfigBuilder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;
import net.neoforged.neoforge.common.ModConfigSpec;

import javax.annotation.Nullable;
import java.util.function.Consumer;

public record BiomeParameters(
        @Nullable Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper,
        Climate.Parameter temperature,
        Climate.Parameter humidity,
        Climate.Parameter continentalness,
        Climate.Parameter erosion,
        Climate.Parameter weirdness,
        Climate.Parameter depth,
        float offset,
        @Nullable ResourceKey<Biome> biomeResourceKey,
        boolean enabled
) {
    public static BiomeParameters fromConfigWithMapper(@Nullable Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper, DDBiomeConfigBuilder config, @Nullable ResourceKey<Biome> biomeResourceKey) {
        return fromConfigWithMapper(mapper, config, biomeResourceKey, false);
    }

    public static BiomeParameters fromConfigWithMapper(@Nullable Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper,
                                                       DDBiomeConfigBuilder config, @Nullable ResourceKey<Biome> biomeResourceKey,
                                                       boolean useDefaults) {
        return new BiomeParameters(
                mapper,
                span(config.tempMin(), config.tempMax(), useDefaults),
                span(config.humidityMin(), config.humidityMax(), useDefaults),
                span(config.continentalnessMin(), config.continentalnessMax(), useDefaults),
                span(config.erosionMin(), config.erosionMax(), useDefaults),
                span(config.weirdnessMin(), config.weirdnessMax(), useDefaults),
                span(config.depthMin(), config.depthMax(), useDefaults),
                value(config.offset(), useDefaults),
                biomeResourceKey,
                config.enabled().get()
        );
    }

    private static Climate.Parameter span(ModConfigSpec.DoubleValue min, ModConfigSpec.DoubleValue max, boolean useDefaults) {
        return Climate.Parameter.span(value(min, useDefaults), value(max, useDefaults));
    }

    private static float value(ModConfigSpec.DoubleValue config, boolean useDefaults) {
        return (useDefaults ? config.getDefault() : config.get()).floatValue();
    }

    public static BiomeParameters fromConfig(DDBiomeConfigBuilder config, ResourceKey<Biome> biomeResourceKey) {
        return BiomeParameters.fromConfigWithMapper(null, config, biomeResourceKey);
    }

    public static BiomeParameters fromConfig(DDBiomeConfigBuilder config) {
        return BiomeParameters.fromConfig(config, null);
    }

    public static Climate.ParameterPoint parametersFromConfig(DDBiomeConfigBuilder config) {
        return BiomeParameters.fromConfig(config).toParameterPoints();
    }

    public Climate.ParameterPoint toParameterPoints() {
        return Climate.parameters(
                temperature,
                humidity,
                continentalness,
                erosion,
                depth,
                weirdness,
                offset
        );
    }
}
