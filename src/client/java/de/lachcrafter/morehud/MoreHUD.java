package de.lachcrafter.morehud;

import de.lachcrafter.morehud.config.ConfigData;
import de.lachcrafter.morehud.element.HudElements;
import net.fabricmc.api.ClientModInitializer;

public class MoreHUD implements ClientModInitializer {
	public static ConfigData configData;

	@Override
	public void onInitializeClient() {
		configData = new ConfigData();

		HudElements.register();
	}
}