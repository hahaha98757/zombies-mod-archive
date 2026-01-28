package com.github.tahmid_23.zombiesmod.mod;

import com.github.tahmid_23.zombiesmod.event.ClientJoinServerEvent;
import com.github.tahmid_23.zombiesmod.event.TickEvent;
import com.github.tahmid_23.zombiesmod.event.PacketEvents;
import com.github.tahmid_23.zombiesmod.keybind.ToggleKeybindingAction;
import com.github.tahmid_23.zombiesmod.network.PacketChannelHandler;
import com.github.tahmid_23.zombiesmod.zhf.ZHFPacketHandler;
import io.netty.channel.ChannelHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import org.lwjgl.input.Keyboard;
import net.minecraftforge.fml.client.registry.ClientRegistry;

public class ZombiesMod {

	private final KeyBinding zhfKeybind = new KeyBinding("Toggle ZHF", Keyboard.KEY_J, "Zombies Mod");

	public void initializeKeybinds() {
		ClientRegistry.registerKeyBinding(zhfKeybind);
	}

	public void initializeEvents() {
		Minecraft minecraft = Minecraft.getMinecraft();
		
		ClientJoinServerEvent.EVENT.register(channel -> {
			ChannelHandler channelHandler = PacketChannelHandler.forEvents(PacketEvents.PACKET_IN,
					PacketEvents.PACKET_OUT);
			channel.pipeline().addBefore("packet_handler", "zombies_mod", channelHandler);
		});
		ZHFPacketHandler zhfPacketHandler = new ZHFPacketHandler(minecraft);
		PacketEvents.PACKET_OUT.register(zhfPacketHandler);
		TickEvent.EVENT.register(new ToggleKeybindingAction(zhfKeybind, minecraft, zhfPacketHandler));
	}
}
