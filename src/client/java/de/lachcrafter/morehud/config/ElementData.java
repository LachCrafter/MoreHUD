package de.lachcrafter.morehud.config;

import de.lachcrafter.morehud.element.ScreenAnchor;

public class ElementData {
    boolean enabled;
    int positionX;
    int positionY;
    ScreenAnchor anchor;

    public ElementData(boolean enabled, int positionX, int positionY, ScreenAnchor anchor) {
        this.enabled = enabled;
        this.positionX = positionX;
        this.positionY = positionY;
        this.anchor = anchor;
    }

    public boolean isEnabled() {

        return enabled;
    }

    public int getPositionX() {

        return positionX;
    }

    public int getPositionY() {

        return positionY;
    }

    public ScreenAnchor getAnchor() {

        return anchor;
    }

    public void setEnabled(boolean enabled) {

        this.enabled = enabled;
    }

    public void setPositionX(int positionX) {

        this.positionX = positionX;
    }

    public void setPositionY(int positionY) {

        this.positionY = positionY;
    }

    public void setAnchor(ScreenAnchor anchor) {

        this.anchor = anchor;
    }
}
