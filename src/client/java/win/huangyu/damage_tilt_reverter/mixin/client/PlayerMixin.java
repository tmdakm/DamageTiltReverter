package win.huangyu.damage_tilt_reverter.mixin.client;

import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import win.huangyu.damage_tilt_reverter.DamageTiltReverterConfigManager;

@Mixin(Player.class)
public abstract class PlayerMixin {
    @Shadow
    protected float hurtDir;

    @Inject(method = "animateHurt", at = @At("RETURN"))
    private void damageTiltReverter$clearTilt(float yaw, CallbackInfo callbackInfo) {
        if (DamageTiltReverterConfigManager.get().enabled) {
            this.hurtDir = 0.0F;
        }
    }
}
