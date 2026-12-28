package de.lachcrafter.morehud.element;

import com.mojang.datafixers.util.Pair;
import de.lachcrafter.morehud.MoreHUD;
import de.lachcrafter.morehud.Util;
import de.lachcrafter.morehud.screen.HUDEditorScreen;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class HudElements {

    public static void register() {

        HudElementRegistry.addFirst(holdingItemDurability().getFirst(), holdingItemDurability().getSecond());
    }

    public static Pair<Identifier, HudElement> holdingItemDurability() {
        return Pair.of(Identifier.parse("morehud:holding_item_durability"), (graphics -> {
            var elementData = MoreHUD.configData.getHoldingItemElement();

            if (elementData.isEnabled()) {
                var currentItemStack = Util.MC.player.getMainHandItem();
                Util.MC.setScreenAndShow(new HUDEditorScreen());

                if (currentItemStack.getMaxDamage() != 0) {
                    var itemDamage = Util.getItemDurability(currentItemStack);

                    graphics.item(currentItemStack, elementData.getPositionX(), elementData.getPositionY());
                    graphics.text(Util.MC.font,
                            Component.literal(String.valueOf(itemDamage))
                                    .withColor(Util.getSeverityColor(itemDamage, currentItemStack.getMaxDamage())),
                            elementData.getPositionX() - 4, // offset
                            elementData.getPositionY(),
                            0xFFFFFFFF);
                }
            }
        }));
    }
}
