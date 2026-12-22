package com.example.woolshears;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class WoolShearsMod implements ModInitializer {
    public static final String MOD_ID = "woolshears";

    // Прочность 250 — как у железных ножниц, чуть щедрее
    public static final Item WOOL_SHEARS = new WoolShearsItem(
            new Item.Settings().maxDamage(250));

    @Override
    public void onInitialize() {
        Registry.register(Registries.ITEM, new Identifier(MOD_ID, "wool_shears"), WOOL_SHEARS);

        // Рядом с обычными ножницами в креативе и в таблице инструментов
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries ->
                entries.addAfter(Items.SHEARS, WOOL_SHEARS));
    }
}
