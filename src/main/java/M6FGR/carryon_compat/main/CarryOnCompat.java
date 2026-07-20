package M6FGR.carryon_compat.main;

import M6FGR.carryon_compat.animation.CarryOnCompatMotions;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import yesman.epicfight.api.animation.LivingMotion;

@Mod(CarryOnCompat.MODID)
public class CarryOnCompat {
    public static final String MODID = "carryon_compat";
    public static final String MOD_NAME = "Carry On X EFM";
    public static final Logger LOGGER = LogManager.getLogger(MOD_NAME);

    public CarryOnCompat(FMLJavaModLoadingContext context) {
        LivingMotion.ENUM_MANAGER.registerEnumCls(MODID, CarryOnCompatMotions.class);
    }

}
