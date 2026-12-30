package de.lachcrafter.morehud.screen;

import de.lachcrafter.morehud.MoreHUD;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.toasts.SystemToast;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.jspecify.annotations.NonNull;

import static de.lachcrafter.morehud.Util.MC;

public class HUDEditorScreen extends Screen {

    public HUDEditorScreen() {
        super(MC, MC.font, Component.literal("HUD Editor"));
    }

    @Override
    protected void init() {
        Button doneButton = Button.builder(Component.literal("Done"), (_ -> onClose()))
                .bounds((width / 2) - 92,  height - 25, 90, 20)
                .build();

        Button resetPosButton = Button.builder(Component.literal("Reset positions"), _ -> resetPositions())
                .bounds((width / 2) + 2,  height - 25, 90, 20)
                .build();

        addRenderableWidget(doneButton);
        addRenderableWidget(resetPosButton);
    }

    private void resetPositions() {

        MoreHUD.configData.getHoldingItemElement().setPositionX(20);
        MoreHUD.configData.getHoldingItemElement().setPositionY(20);

        MC.gui.toastManager().addToast(new SystemToast(
                new SystemToast.SystemToastId(2000L),
                Component.literal("Positions reset"),
                Component.literal("The positions have been reset.")));
    }

    @Override
    public void extractRenderState(@NonNull GuiGraphicsExtractor graphics) {
        var title = "HUD Editor";
        var textWidth = MC.font.width(title);

        super.extractRenderState(graphics);

        graphics.text(MC.font, "HUD Editor", width / 2 - textWidth / 2, 20, 0xFFFFFFFF);
    }

    @Override
    public boolean canInterruptWithAnotherScreen() {

        return false;
    }

    @Override
    public boolean shouldCloseOnEsc() {

        return true;
    }
}
