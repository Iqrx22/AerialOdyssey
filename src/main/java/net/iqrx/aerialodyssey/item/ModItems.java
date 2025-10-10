package net.iqrx.aerialodyssey.item;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.iqrx.aerialodyssey.AerialOdyssey;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
    public static final Item EAGLE_FEATHER = registerItem("eagle_feather", new Item(new Item.Settings()));
    public static final Item RAW_EAGLE = registerItem("raw_eagle", new Item(new Item.Settings()));
    public static final Item COOKED_EAGLE = registerItem("cooked_eagle", new Item(new Item.Settings()));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(AerialOdyssey.MOD_ID, name), item);
    }

    public static void registerModItems() {
        AerialOdyssey.LOGGER.info("Registering mod items for " + AerialOdyssey.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
           entries.add(EAGLE_FEATHER);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {
            entries.add(RAW_EAGLE);
            entries.add(COOKED_EAGLE);
        });
    }
}
