package io.github.meatwo310.mek_nutcracker.config;

import net.minecraftforge.common.ForgeConfigSpec;

public class ClientConfig {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    public static final ForgeConfigSpec.EnumValue<Mode> MODE = BUILDER
            .comment("Determines when holiday sounds are enabled.",
                    "UNCHANGED - No changes to Mekanism's default behavior.",
                    "HOLIDAYS_ONLY - Holiday sounds are only enabled during the holiday periods defined by Mekanism.",
                    "ALWAYS - Holiday sounds are always enabled regardless of the date.",
                    "Note: Restart the game for changes to take effect."
            )
            .worldRestart()
            .defineEnum("mode", Mode.ALWAYS);

    public static final ForgeConfigSpec SPEC = BUILDER.build();

    public enum Mode {
        UNCHANGED,
        HOLIDAYS_ONLY,
        ALWAYS,
    }
}
