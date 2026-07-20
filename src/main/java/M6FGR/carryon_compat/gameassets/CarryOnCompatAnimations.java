package M6FGR.carryon_compat.gameassets;

import M6FGR.carryon_compat.main.CarryOnCompat;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;
import yesman.epicfight.api.animation.AnimationManager.AnimationAccessor;
import yesman.epicfight.api.animation.AnimationManager.AnimationBuilder;
import yesman.epicfight.api.animation.AnimationManager.AnimationRegistryEvent;
import yesman.epicfight.api.animation.types.StaticAnimation;
import yesman.epicfight.gameasset.Armatures;
import yesman.epicfight.gameasset.Armatures.ArmatureAccessor;
import yesman.epicfight.model.armature.HumanoidArmature;

@EventBusSubscriber(
        modid = CarryOnCompat.MODID,
        bus = Bus.MOD
)
public class CarryOnCompatAnimations {

    public static AnimationAccessor<StaticAnimation> CARRY;
    public static AnimationAccessor<StaticAnimation> PLAYER_CARRIED;
    public static AnimationAccessor<StaticAnimation> PLAYER_CARRY;

    @SubscribeEvent
    public static void registerAnimations(AnimationRegistryEvent event) {
        event.newBuilder(CarryOnCompat.MODID, CarryOnCompatAnimations::build);
        CarryOnCompat.LOGGER.info("Registered Carry on Animations");
    }

    private static String living(String name) {
        return "biped/living/" + name;
    }

    private static void build(AnimationBuilder builder) {
        ArmatureAccessor<HumanoidArmature> biped = Armatures.BIPED;
        CARRY = builder.nextAccessor(living("carry"), accessor ->
            new StaticAnimation(true, accessor, biped)
        );
        PLAYER_CARRIED = builder.nextAccessor(living("player_carried"), accessor ->
                new StaticAnimation(0.1F, true, accessor, biped)
        );
        PLAYER_CARRY = builder.nextAccessor(living("player_carry"), accessor ->
                new StaticAnimation(0.1F, true, accessor, biped)
        );
    }

}
