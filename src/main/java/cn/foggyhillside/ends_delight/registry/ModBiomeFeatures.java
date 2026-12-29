package cn.foggyhillside.ends_delight.registry;

import cn.foggyhillside.ends_delight.EndsDelight;
import cn.foggyhillside.ends_delight.worldgen.ChorusSucculentFeature;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBiomeFeatures {

    public static final DeferredRegister<MapCodec<? extends Feature>> FEATURES = DeferredRegister.create(Registries.FEATURE_TYPE,
            EndsDelight.MODID);
    public static final Supplier<MapCodec<ChorusSucculentFeature>> CHORUS_SUCCULENT = FEATURES.register("chorus_succulent",
            () -> ChorusSucculentFeature.CODEC);

}
