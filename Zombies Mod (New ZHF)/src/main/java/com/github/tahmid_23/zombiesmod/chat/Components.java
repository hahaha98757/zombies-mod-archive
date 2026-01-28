package com.github.tahmid_23.zombiesmod.chat;

import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;

public class Components {

	private Components() {
		throw new UnsupportedOperationException();
	}

	public static <TComponent extends IChatComponent> TComponent setColor(TComponent component,
			EnumChatFormatting color) {

		component.setChatStyle(component.getChatStyle().setColor(color));

		return component;
	}

	public static ChatComponentText text(String message) {
		return new ChatComponentText(message);
	}

	public static ChatComponentText text(String message, EnumChatFormatting color) {
		return setColor(text(message), color);
	}

	public static ChatComponentTranslation translatable(String key, Object... args) {
		return new ChatComponentTranslation(key, args);
	}

	public static ChatComponentTranslation translatable(String key, EnumChatFormatting color, Object... args) {
		return setColor(translatable(key, args), color);
	}

}
