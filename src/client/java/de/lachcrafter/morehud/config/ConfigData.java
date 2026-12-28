package de.lachcrafter.morehud.config;

import de.lachcrafter.morehud.element.ScreenAnchor;

public class ConfigData {
    private final ElementData holdingItemElementData;

    public ConfigData() {
        this.holdingItemElementData = new ElementData(true, 20, 20, ScreenAnchor.NONE);

    }

    public ElementData getHoldingItemElement() {

        return holdingItemElementData;
    }
}

