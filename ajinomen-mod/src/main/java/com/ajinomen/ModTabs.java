package com.ajinomen;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, AjinomenMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> AJINOMEN_TAB = TABS.register("ajinomen_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.ajinomen"))
                    .icon(() -> ModItems.AJINOMEN_ORIENTAL.get().getDefaultInstance())
                    .displayItems((params, output) ->
                            ModItems.ITEMS.getEntries().forEach(item -> output.accept(item.get())))
                    .build());
}
