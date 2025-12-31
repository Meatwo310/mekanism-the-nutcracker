package io.github.meatwo310.mek_nutcracker.mixin.mekanism;

import io.github.meatwo310.mek_nutcracker.config.ClientConfig;
import mekanism.common.base.HolidayManager;
import mekanism.common.registration.impl.SoundEventRegistryObject;
import net.minecraft.sounds.SoundEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = HolidayManager.class, remap = false)
public abstract class HolidayManagerMixin {
    @Inject(method = "filterSound", at = @At("RETURN"), cancellable = true)
    private static void injectFilterSound(SoundEventRegistryObject<SoundEvent> sound, CallbackInfoReturnable<SoundEventRegistryObject<SoundEvent>> cir) {
        if (!ClientConfig.ENABLE.get()) return;
        var result = HolidayManager.CHRISTMAS.filterSound(sound);
        if (result == sound) return;
        cir.setReturnValue(result);
    }
}
