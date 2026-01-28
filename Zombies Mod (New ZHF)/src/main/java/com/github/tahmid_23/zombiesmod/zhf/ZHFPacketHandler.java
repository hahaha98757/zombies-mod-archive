package com.github.tahmid_23.zombiesmod.zhf;

import com.github.tahmid_23.zombiesmod.chat.Components;
import com.github.tahmid_23.zombiesmod.event.PacketEvents;
import com.github.tahmid_23.zombiesmod.util.Toggleable;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;

import java.util.Objects;

public class ZHFPacketHandler implements PacketEvents.PacketOutListener, Toggleable {

	private static final IChatComponent DISPLAY_NAME = Components.text("ZHF", EnumChatFormatting.GOLD);

	private final Minecraft minecraft;

	private boolean enabled = true;

	public ZHFPacketHandler(Minecraft minecraft) {
		this.minecraft = Objects.requireNonNull(minecraft, "minecraft");
	}

	@Override
	public boolean writePacket(ChannelHandlerContext ctx, Packet<?> msg, ChannelPromise promise) {
		if (isEnabled() && msg instanceof C02PacketUseEntity) {
			C02PacketUseEntity packet = (C02PacketUseEntity) msg;
			C02PacketUseEntity.Action interactionType;

			interactionType = packet.getAction();

			if (interactionType != C02PacketUseEntity.Action.ATTACK) {
				WorldClient world = minecraft.theWorld;
				if (world != null) {
					Entity clicked;

					clicked = packet.getEntityFromWorld(world);

					if (clicked instanceof EntityArmorStand) {

						ctx.write(new C08PacketPlayerBlockPlacement(minecraft.thePlayer.inventory.getCurrentItem()),
								promise);

						return true;
					}
				}
			}
		}

		return false;
	}

	@Override
	public boolean isEnabled() {
		return enabled;
	}

	@Override
	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}

	@Override
	public IChatComponent getDisplayName() {
		return DISPLAY_NAME;
	}
}