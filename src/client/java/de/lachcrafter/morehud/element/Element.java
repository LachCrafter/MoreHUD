package de.lachcrafter.morehud.element;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NonNull;

public record Element(Identifier identifier, int width, int height, Renderable renderable) implements HudElement {

    @Override
    public void extractRenderState(@NonNull GuiGraphicsExtractor graphics) {

        renderable.extractRenderState(graphics);
    }
}
