package de.lachcrafter.morehud;

import net.fabricmc.api.ClientModInitializer;

public class MoreHUD implements ClientModInitializer {


	@Override
	public void onInitializeClient() {

		HudElements.register();
	}
}