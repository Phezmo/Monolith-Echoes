package me.phezmo.monolithechoes;

import me.phezmo.monolithechoes.block.ModBlocks;
import me.phezmo.monolithechoes.item.ModItems;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Monolithechoes implements ModInitializer {

  public static final String MOD_ID = "monolithechoes";
  public static final Logger LOGGER = LoggerFactory.getLogger("monolithechoes");

  @Override
  public void onInitialize() {

    LOGGER.info("monolithechoes has started up.");

    ModItems.initialize();
    ModBlocks.initialize();

  }
}
