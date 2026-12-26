package de.lachcrafter.morehud;

import com.mojang.datafixers.util.Pair;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class HudElements {
    private static final Minecraft MC = Minecraft.getInstance();

    public static void register() {

        HudElementRegistry.addFirst(holdingItemDurability().getFirst(), holdingItemDurability().getSecond());
    }

    public static Pair<Identifier, HudElement> holdingItemDurability() {
        return Pair.of(Identifier.parse("morehud:holding_item_durability"), (graphics -> {
            var currentItemStack = MC.player.getMainHandItem();

            if (currentItemStack.getMaxDamage() != 0) {
                var itemDamage = Util.getItemDurability(currentItemStack);

                graphics.item(currentItemStack, 25, 25);
                graphics.text(MC.font,
                        Component.literal(String.valueOf(itemDamage))
                                .withColor(Util.getSeverityColor(itemDamage, currentItemStack.getMaxDamage())),
                        21,
                        25,
                        0xFFFFFFFF);
            }
        }));
    }
}
