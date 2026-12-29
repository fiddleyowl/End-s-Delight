package cn.foggyhillside.ends_delight;

import cn.foggyhillside.ends_delight.block.entity.EndStoveBlockEntity;
import cn.foggyhillside.ends_delight.client.renderer.EndStoveRenderer;
import cn.foggyhillside.ends_delight.registry.ModBlockEntityTypes;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.registries.RegisterEvent;

import static cn.foggyhillside.ends_delight.registry.ModBiomeFeatures.FEATURES;
import static cn.foggyhillside.ends_delight.registry.ModBlockEntityTypes.TILES;
import static cn.foggyhillside.ends_delight.registry.ModBlocks.BLOCKS;
import static cn.foggyhillside.ends_delight.registry.ModCreativeTab.CREATIVE_MODE_TABS;
import static cn.foggyhillside.ends_delight.registry.ModItems.ITEMS;
import static cn.foggyhillside.ends_delight.registry.ModLootModifiers.LOOT_MODIFIERS;

@Mod(EndsDelight.MODID)
public class EndsDelight {
    public static final String MODID = "ends_delight";

    public EndsDelight(IEventBus modEventBus, ModContainer modContainer) {

        TILES.register(modEventBus);
        BLOCKS.register(modEventBus);
        FEATURES.register(modEventBus);
        ITEMS.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);
        LOOT_MODIFIERS.register(modEventBus);

        modContainer.registerConfig(ModConfig.Type.LOCAL, EDCommonConfigs.SPEC, MODID + "-common.toml");
    }

    @EventBusSubscriber(modid = MODID, value = Dist.CLIENT)
    public static class ClientSetupEvents
    {
        @SubscribeEvent
        public static void onRegisterRenderers(RegisterEvent event) {
            if (!event.getRegistryKey().equals(ClientRegistries.BLOCK_ENTITY_RENDERER)) return;
            event.register(ClientRegistries.BLOCK_ENTITY_RENDERER, BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntityTypes.END_STOVE.get()),
                    () -> (BlockEntityRendererProvider<EndStoveBlockEntity, EndStoveRenderer.RenderState>) EndStoveRenderer::new);
        }
    }
}
