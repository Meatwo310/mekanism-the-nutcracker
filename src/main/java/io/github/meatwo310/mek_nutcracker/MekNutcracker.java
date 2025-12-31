package io.github.meatwo310.mek_nutcracker;

import io.github.meatwo310.mek_nutcracker.config.ClientConfig;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(MekNutcracker.MODID)
public class MekNutcracker {
    public static final String MODID = "mek_nutcracker";

    public MekNutcracker(FMLJavaModLoadingContext ctx) {
        ctx.registerConfig(ModConfig.Type.CLIENT, ClientConfig.SPEC);
    }
}
