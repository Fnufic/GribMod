package com.example.item;

import com.example.GribMod;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class ModItems {

    public static final Item GRIB_AMULET = registerItem(
            "grib_amulet",
            new GribAmuletItem(new Item.Properties().setId(createItemKey("grib_amulet")))
    );

    private static ResourceKey<Item> createItemKey(String name) {
        return ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(GribMod.MOD_ID, name));
    }

    private static Item registerItem(String name, Item item) {
        return Registry.register(
                BuiltInRegistries.ITEM,
                Identifier.fromNamespaceAndPath(GribMod.MOD_ID, name),
                item
        );
    }

    public static void registerModItems() {
        GribMod.LOGGER.info("Registering items for " + GribMod.MOD_ID);
    }
}