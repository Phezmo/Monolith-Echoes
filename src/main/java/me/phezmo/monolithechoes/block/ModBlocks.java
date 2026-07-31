package me.phezmo.monolithechoes.block;

import me.phezmo.monolithechoes.Monolithechoes;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

public class ModBlocks {

  private static final Block TEST_BLOCK = register("test_block", Block::new, BlockBehaviour.Properties.of().sound(SoundType.AMETHYST).ignitedByLava(), true);

  public static <T extends Block> T register(String name, Function<Block.Properties, T> blockFactory, BlockBehaviour.Properties settings, boolean shouldRegisterItem) {
    ResourceKey<Block> blockKey = keyOfBlock(name);
    T block = blockFactory.apply(settings.setId(blockKey));

    if(shouldRegisterItem) {
      ResourceKey<Item> itemKey = keyOfItem(name);

      BlockItem blockItem = new BlockItem(block, new Item.Properties().setId(itemKey).useBlockDescriptionPrefix());
      Registry.register(BuiltInRegistries.ITEM, itemKey, blockItem);
    }

    Registry.register(BuiltInRegistries.BLOCK, blockKey, block);

    return block;
  }

  private static ResourceKey<Block> keyOfBlock(String name) {
    return ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Monolithechoes.MOD_ID, name));
  }

  private static ResourceKey<Item> keyOfItem(String name) {
    return ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Monolithechoes.MOD_ID, name));
  }

  public static void initialize() {
    ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.BUILDING_BLOCKS)
            .register(itemGroup -> itemGroup.accept(ModBlocks.TEST_BLOCK.asItem()));
  }

}
