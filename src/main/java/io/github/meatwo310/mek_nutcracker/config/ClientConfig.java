package io.github.meatwo310.mek_nutcracker.config;

import net.minecraftforge.common.ForgeConfigSpec;

public class ClientConfig {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    public static final ForgeConfigSpec.BooleanValue ENABLE = BUILDER
            .comment("Set to true to enable this mod.")
            .define("enable", true);

    public static final ForgeConfigSpec SPEC = BUILDER.build();
}
