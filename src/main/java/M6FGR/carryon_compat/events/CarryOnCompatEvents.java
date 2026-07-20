package M6FGR.carryon_compat.events;

import M6FGR.carryon_compat.animation.CarryOnCompatMotions;
import M6FGR.carryon_compat.gameassets.CarryOnCompatAnimations;
import M6FGR.carryon_compat.main.CarryOnCompat;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;
import tschipp.carryon.common.carry.CarryOnData;
import tschipp.carryon.common.carry.CarryOnData.CarryType;
import tschipp.carryon.common.carry.CarryOnDataManager;
import yesman.epicfight.api.client.forgeevent.UpdatePlayerMotionEvent;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;

public class CarryOnCompatEvents {

    @EventBusSubscriber(modid = CarryOnCompat.MODID, bus = Bus.FORGE)
    public static class ForgeEvents {
        @SubscribeEvent
        public static void onModifyCompositeMotion(UpdatePlayerMotionEvent.CompositeLayer event) {
            CarryOnData carryOnData = CarryOnDataManager.getCarryData(event.getPlayerPatch().getOriginal());
            boolean isCarryingAnotherPlayer = false;
            if (carryOnData.isCarrying(CarryType.PLAYER)) {
                event.setMotion(CarryOnCompatMotions.CARRY_PLAYER);
                Entity carriedEntity = carryOnData.getEntity(event.getPlayerPatch().getOriginal().level());
                if (carriedEntity instanceof Player player) {
                    PlayerPatch<?> carriedPlayerPatch = EpicFightCapabilities.getPlayerPatch(player);
                    carriedPlayerPatch.playAnimationSynchronized(CarryOnCompatAnimations.PLAYER_CARRIED, 0);
                    isCarryingAnotherPlayer = true;
                }
            } else if (carryOnData.isCarrying() && !carryOnData.isCarrying(CarryType.PLAYER)) {
                event.setMotion(CarryOnCompatMotions.CARRY);
            }
            Minecraft.getInstance().gui.setOverlayMessage(
                    Component.literal(
                            "Is carrying another player?: " + isCarryingAnotherPlayer
                    ),
                    false);
        }
    }



    @EventBusSubscriber(modid = CarryOnCompat.MODID, bus = Bus.MOD)
    public static class ModEvents {

    }
}