package M6FGR.carryon_compat.animation;

import yesman.epicfight.api.animation.LivingMotion;

public enum CarryOnCompatMotions implements LivingMotion {
    CARRY_PLAYER,
    CARRY;

    private final int universalID;
    CarryOnCompatMotions() {
        this.universalID = LivingMotion.ENUM_MANAGER.assign(this);
    }

    @Override
    public int universalOrdinal() {
        return this.universalID;
    }
}
