package com.minecraftunrestricted.boss;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;

/** Text styling shared by the boss name, boss bar and spawn egg. */
public final class BossText {
    private BossText() {
    }

    public static MutableComponent name(BossDefinition definition) {
        Style style = Style.EMPTY.withBold(definition.nameBold).withItalic(false);
        ChatFormatting color = ChatFormatting.getByName(definition.nameColor);
        if (color != null && color.isColor()) {
            style = style.withColor(color);
        }
        return Component.literal(definition.name).setStyle(style);
    }

    public static MutableComponent plain(String text, ChatFormatting color) {
        return Component.literal(text).setStyle(Style.EMPTY.withItalic(false).withColor(color));
    }
}
