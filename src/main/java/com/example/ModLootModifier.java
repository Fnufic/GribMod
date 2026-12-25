package com.example;

import com.example.item.ModItems;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

public class ModLootModifier {

    public static void register() {
        LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
            if (!source.isBuiltin()) return;

            String id = key.identifier().toString();

            if (id.equals("minecraft:chests/abandoned_mineshaft")) {
                addAmulet(tableBuilder, 0.5f);
            }
            if (id.equals("minecraft:chests/witch_hut")) {
                addAmulet(tableBuilder, 0.5f);
            }
            if (id.startsWith("minecraft:chests/village/")) {
                addAmulet(tableBuilder, 0.09f);
            }
            if (id.startsWith("minecraft:chests/trial_chambers/")) {
                addAmulet(tableBuilder, 0.15f);
            }
        });
    }

    private static void addAmulet(LootTable.Builder tableBuilder, float chance) {
        LootPool.Builder pool = LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1))
                .add(LootItem.lootTableItem(ModItems.GRIB_AMULET))
                .when(LootItemRandomChanceCondition.randomChance(chance));

        tableBuilder.withPool(pool);
    }
}