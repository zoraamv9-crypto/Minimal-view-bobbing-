package com.example.minimalbob;

import net.minecraftforge.client.ClientCommandHandler;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

@Mod(
    modid = MinimalViewBobbing.MODID,
    name = MinimalViewBobbing.NAME,
    version = MinimalViewBobbing.VERSION,
    clientSideOnly = true,
    acceptedMinecraftVersions = "[1.8.9]"
)
public class MinimalViewBobbing {

    public static final String MODID = "minimalviewbobbing";
    public static final String NAME = "Minimal View Bobbing";
    public static final String VERSION = "1.0.0";

    /** When true, the world camera no longer bobs. The held item still does. */
    public static volatile boolean enabled = true;

    private static Configuration config;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        config = new Configuration(event.getSuggestedConfigurationFile());
        enabled = config.getBoolean("enabled", "general", true,
            "Remove camera bobbing while walking but keep the hand/item bobbing.");
        if (config.hasChanged()) {
            config.save();
        }
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        ClientCommandHandler.instance.registerCommand(new BobCommand());
    }

    public static void setEnabled(boolean value) {
        enabled = value;
        if (config != null) {
            config.get("general", "enabled", true).set(value);
            config.save();
        }
    }
}
