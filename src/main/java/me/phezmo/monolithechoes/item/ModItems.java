package me.phezmo.monolithechoes.item;

import me.phezmo.monolithechoes.Monolithechoes;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

import java.util.function.Function;

public class ModItems {

  public static final Item TEST_ITEM = register("test", Item::new, new Item.Properties().stacksTo(1).enchantable(12));

  public static <T extends Item> T register(String name, Function<Item.Properties, T> itemFactory, Item.Properties settings) {
    ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Monolithechoes.MOD_ID, name));
    T item = itemFactory.apply(settings.setId(itemKey));
    Registry.register(BuiltInRegistries.ITEM, itemKey, item);

    return item;
  }

  public static void initialize() {
    ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
            .register((itemGroup) -> itemGroup.accept(ModItems.TEST_ITEM));
  }
}
