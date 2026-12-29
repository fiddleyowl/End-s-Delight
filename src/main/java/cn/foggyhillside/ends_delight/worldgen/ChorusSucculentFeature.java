package cn.foggyhillside.ends_delight.worldgen;

import cn.foggyhillside.ends_delight.block.ChorusSucculentBlock;
import cn.foggyhillside.ends_delight.registry.ModBlocks;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.IntProviders;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;

public record ChorusSucculentFeature(IntProvider count) implements Feature {

    public static final MapCodec<ChorusSucculentFeature> CODEC = IntProviders.codec(0, 256)
            .fieldOf("count").xmap(ChorusSucculentFeature::new, ChorusSucculentFeature::count);

    @Override
    public MapCodec<ChorusSucculentFeature> codec() {
        return CODEC;
    }

    @Override
    public boolean place(WorldGenLevel worldgenlevel, ChunkGenerator chunkGenerator, RandomSource randomsource, BlockPos blockpos) {
        int i = 0;
        int j = count.sample(randomsource);

        for (int k = 0; k < j; ++k) {
            int l = randomsource.nextInt(8) - randomsource.nextInt(8);
            int i1 = randomsource.nextInt(8) - randomsource.nextInt(8);
            int j1 = worldgenlevel.getHeight(Heightmap.Types.WORLD_SURFACE, blockpos.getX() + l, blockpos.getZ() + i1);
            BlockPos blockpos1 = new BlockPos(blockpos.getX() + l, j1, blockpos.getZ() + i1);
            BlockState blockstate = ModBlocks.CHORUS_SUCCULENT.get().defaultBlockState().setValue(ChorusSucculentBlock.SUCCULENT, Integer.valueOf(randomsource.nextInt(3) + 1));
            if (blockstate.canSurvive(worldgenlevel, blockpos1)) {
                worldgenlevel.setBlock(blockpos1, blockstate, 2);
                ++i;
            }
        }

        return i > 0;

    }

}
