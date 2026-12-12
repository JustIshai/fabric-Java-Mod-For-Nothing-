
package com.example.myfabricmod;

import net.fabricmc.api.ModInitializer;

public class MyFabricMod implements ModInitializer {

    public static final String MOD_ID = "myfabricmod";

    @Override
    public void onInitialize() {
        ModItems.initialize();

        System.out.println("MyFabricMod loaded!");
    }
}
