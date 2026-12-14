package com.ajinomen;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(AjinomenMod.MOD_ID)
public class AjinomenMod {
    public static final String MOD_ID = "ajinomen";

    public AjinomenMod() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.ITEMS.register(modBus);
        ModTabs.TABS.register(modBus);
    }
}
