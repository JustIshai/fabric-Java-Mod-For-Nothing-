
package com.example.myfabricmod;

import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {

    public static final Item RUBY = Registry.register(
        Registries.ITEM,
        Identifier.of(MyFabricMod.MOD_ID, "ruby"),
        new Item(new Item.Settings())
    );

    public static void initialize() {
        System.out.println("Ruby registered!");
    }
}
