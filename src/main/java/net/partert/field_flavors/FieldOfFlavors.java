package net.partert.field_flavors;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FieldOfFlavors implements ModInitializer {
	public static final String MOD_ID = "field_flavors";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {


		LOGGER.info("It's ALIVE!!!");
	}
}