package de.lachcrafter.morehud;

import com.mojang.datafixers.util.Pair;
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
            var currentItemStack = Util.MC.player.getMainHandItem();

            if (currentItemStack.getMaxDamage() != 0) {
                var itemDamage = Util.getItemDurability(currentItemStack);

                graphics.item(currentItemStack, 25, 25);
                graphics.text(Util.MC.font,
                        Component.literal(String.valueOf(itemDamage))
                                .withColor(Util.getSeverityColor(itemDamage, currentItemStack.getMaxDamage())),
                        21,
                        25,
                        0xFFFFFFFF);
            }
        }));
    }
}
