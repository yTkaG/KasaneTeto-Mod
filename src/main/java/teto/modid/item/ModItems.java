package teto.modid.item;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

import teto.modid.KasaneTeto;

public class ModItems {

    public static final Item BAGUETTE =
            Registry.register(
                    BuiltInRegistries.ITEM,
                    KasaneTeto.id("baguette"),
                    new BaguetteItem(
                            new Item.Properties().stacksTo(16)
                    )
            );

    public static void initialize() {

        ItemGroupEvents.modifyEntriesEvent(
                CreativeModeTabs.FOOD_AND_DRINKS
        ).register(entries -> entries.accept(BAGUETTE));
    }
}