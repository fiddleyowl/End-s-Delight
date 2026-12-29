package cn.foggyhillside.ends_delight.utility;

import cn.foggyhillside.ends_delight.registry.ModItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.fox.Fox;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;

public class Utils {
    public static void ItemChorusFruitTeleport(ItemStack pStack, Level pLevel, LivingEntity pEntityLiving) {
        chorusFruitTeleport(pStack, pLevel, pEntityLiving, true);
    }

    public static void BlockChorusFruitTeleport(Level level, LivingEntity consumer) {
        chorusFruitTeleport(new ItemStack(ModItems.CHORUS_FRUIT_PIE_SLICE.get()), level, consumer, false);
    }

    private static void chorusFruitTeleport(ItemStack pStack, Level pLevel, LivingEntity pEntityLiving, boolean itemCooldown) {
        if (!pLevel.isClientSide()) {
            for (int i = 0; i < 16; i++) {
                double d0 = pEntityLiving.getX() + (pEntityLiving.getRandom().nextDouble() - 0.5) * 16.0;
                double d1 = Math.clamp(
                        pEntityLiving.getY() + (double) (pEntityLiving.getRandom().nextInt(16) - 8),
                        (double) pLevel.getMinY(),
                        (double) (pLevel.getMinY() + ((ServerLevel) pLevel).getLogicalHeight() - 1)
                );
                double d2 = pEntityLiving.getZ() + (pEntityLiving.getRandom().nextDouble() - 0.5) * 16.0;
                if (pEntityLiving.isPassenger()) {
                    pEntityLiving.stopRiding();
                }

                Vec3 vec3 = pEntityLiving.position();
                net.neoforged.neoforge.event.entity.EntityTeleportEvent.ItemConsumption event = net.neoforged.neoforge.event.EventHooks.onItemConsumptionTeleport(pEntityLiving, pStack, d0, d1, d2);
                if (event.isCanceled()) return;
                if (pEntityLiving.randomTeleport(event.getTargetX(), event.getTargetY(), event.getTargetZ(), true, BlockTags.CONSUMABLE_DOES_NOT_TELEPORT_TO)) {
                    pLevel.gameEvent(GameEvent.TELEPORT, vec3, GameEvent.Context.of(pEntityLiving));
                    SoundSource soundsource;
                    SoundEvent soundevent;
                    if (pEntityLiving instanceof Fox) {
                        soundevent = SoundEvents.FOX_TELEPORT;
                        soundsource = SoundSource.NEUTRAL;
                    } else {
                        soundevent = SoundEvents.CHORUS_FRUIT_TELEPORT;
                        soundsource = SoundSource.PLAYERS;
                    }

                    pLevel.playSound(null, pEntityLiving.getX(), pEntityLiving.getY(), pEntityLiving.getZ(), soundevent, soundsource);
                    pEntityLiving.resetFallDistance();
                    break;
                }
            }

            if (itemCooldown && pEntityLiving instanceof Player player) {
                player.resetCurrentImpulseContext();
                player.getCooldowns().addCooldown(pStack, 20);
            }
        }
    }

}
