package net.zywiolak.bonedrake;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BoneDrake implements ModInitializer {
	public static final String MOD_ID = "bonedrake";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("[BoneDrake] Mod initialized successfully!");
	}
}
