package io.github.meatwo310.mek_nutcracker.mixin.mekanism;

import io.github.meatwo310.mek_nutcracker.config.ClientConfig;
import mekanism.common.base.HolidayManager;
import mekanism.common.registration.impl.SoundEventRegistryObject;
import net.minecraft.sounds.SoundEvent;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Set;

@Mixin(value = HolidayManager.class, remap = false)
public abstract class HolidayManagerMixin {
    @Shadow
    @Final
    private static Set<HolidayManager.Holiday> holidays;

    @Inject(method = "filterSound", at = @At("RETURN"), cancellable = true)
    private static void injectFilterSound(SoundEventRegistryObject<SoundEvent> sound, CallbackInfoReturnable<SoundEventRegistryObject<SoundEvent>> cir) {
        ClientConfig.Mode mode = ClientConfig.MODE.get();

        switch (mode) {
            case UNCHANGED -> {
                return;
            }
            case HOLIDAYS_ONLY -> {
                if (holidays.stream().noneMatch(HolidayManager.Holiday::isToday)) {
                    return;
                }
            }
            case ALWAYS -> {
                // Always replace the sound so do nothing here
            }
        }

        var result = HolidayManager.CHRISTMAS.filterSound(sound);
        if (result != sound) {
            cir.setReturnValue(result);
        }
    }
}
