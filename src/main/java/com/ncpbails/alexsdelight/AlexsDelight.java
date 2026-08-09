// SPDX-License-Identifier: MIT
package com.ncpbails.alexsdelight;

import com.ncpbails.alexsdelight.item.ModItems;
import com.ncpbails.alexsdelight.loot.ModLootTableModifiers;
import net.fabricmc.api.ModInitializer;

public class AlexsDelight implements ModInitializer {

    public static final String MOD_ID = "alexsdelight";

    @Override
    public void onInitialize() {
        ModItems.registerModItems();
        ModLootTableModifiers.modifyLootTables();
    }
}
