package com.example.ironman;

import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(IronManMod.MODID);

    public static final DeferredHolder<Item, Item> ARC_REACTOR =
            ITEMS.register("arc_reactor", () -> new Item(new Item.Properties().stacksTo(1)));

    public static final DeferredHolder<Item, Item> REACTOR_UPGRADE_MK1 =
            ITEMS.register("reactor_upgrade_mk1", () -> new Item(new Item.Properties()));

    public static final DeferredHolder<Item, Item> REACTOR_UPGRADE_MK2 =
            ITEMS.register("reactor_upgrade_mk2", () -> new Item(new Item.Properties()));
}
