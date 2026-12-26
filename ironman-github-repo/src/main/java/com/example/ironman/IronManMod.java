package com.example.ironman;

import com.example.ironman.events.ReactorEvents;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;

@Mod(IronManMod.MODID)
public class IronManMod {
    public static final String MODID = "ironman";

    public IronManMod(IEventBus modBus) {
        ModItems.ITEMS.register(modBus);
        ModAttachments.TYPES.register(modBus);
        NeoForge.EVENT_BUS.register(new ReactorEvents());
    }
}
