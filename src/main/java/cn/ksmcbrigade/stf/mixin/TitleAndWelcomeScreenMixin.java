package cn.ksmcbrigade.stf.mixin;

import cn.ksmcbrigade.stf.StartupToneFabric;
import net.minecraft.client.gui.screens.AccessibilityOnboardingScreen;
import net.minecraft.client.gui.screens.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;




@Mixin({TitleScreen.class, AccessibilityOnboardingScreen.class})
public class TitleAndWelcomeScreenMixin {
    @Inject(method = "init",at = @At("HEAD"))
    private void stf$notify(CallbackInfo ci) {
        StartupToneFabric.playOnce();
    }
}
