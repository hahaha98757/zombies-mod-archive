package com.github.tahmid_23.zombiesmod.mod;

import com.github.tahmid_23.zombiesmod.event.ClientJoinServerEvent;
import com.github.tahmid_23.zombiesmod.event.TickEvent;
import io.netty.channel.Channel;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;

@Mod(modid = "zombiesmod", name = "Zombies Mod", version = "1.0", clientSideOnly = true, acceptedMinecraftVersions = "[1.8.9]")

public class ZombiesModPlatform {

	private final ZombiesMod zombiesMod = new ZombiesMod();

	public ZombiesModPlatform() {

	}

	@Mod.EventHandler
	public void onFMLInitialization(FMLInitializationEvent event) {

		setupPlatformEvents();

		zombiesMod.initializeKeybinds();
		zombiesMod.initializeEvents();
	}

	private void setupPlatformEvents() {

		MinecraftForge.EVENT_BUS.register(new Object() {

			@SubscribeEvent
			public void onPlayerRender(net.minecraftforge.client.event.RenderPlayerEvent.Pre event) {
				AbstractClientPlayer player;

				player = (AbstractClientPlayer) event.entityPlayer;

			}

			@SubscribeEvent
			public void onPlayerConnect(

					FMLNetworkEvent.ClientConnectedToServerEvent event

			) {
				Channel channel;

				channel = event.manager.channel();

				ClientJoinServerEvent.EVENT.getInvoker().onJoin(channel);
			}

			@SubscribeEvent
			public void onClientTick(net.minecraftforge.fml.common.gameevent.TickEvent.ClientTickEvent event) {
				if (event.phase == net.minecraftforge.fml.common.gameevent.TickEvent.Phase.END) {
					TickEvent.EVENT.getInvoker().run();
				}
			}

		});

	}

}
