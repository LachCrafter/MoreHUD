package de.lachcrafter.morehud;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.TextColor;
import net.minecraft.world.item.ItemStack;

public class Util {
    public static final Minecraft MC = Minecraft.getInstance();

    public static int getItemDurability(ItemStack itemStack) {
        assert itemStack.getMaxDamage() != 0;

        return (itemStack.getMaxDamage() - itemStack.getDamageValue());
    }

    public static int getRoundedPercent(int value, int maxValue) {

        return (int) (((double) value / (double) maxValue) * 100);
    }

    public static TextColor getSeverityColor(int value, int maxValue) {
        var percent = getRoundedPercent(value, maxValue);

        if (percent < 12) return TextColor.DARK_RED;
        if (percent < 30) return TextColor.RED;
        if (percent < 50) return TextColor.fromRgb(0xFFA500);
        if (percent < 75) return TextColor.YELLOW;
        else return TextColor.WHITE;
    }
}
