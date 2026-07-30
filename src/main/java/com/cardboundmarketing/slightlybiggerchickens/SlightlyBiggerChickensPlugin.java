package com.cardboundmarketing.slightlybiggerchickens;

import javax.inject.Inject;
import lombok.extern.slf4j.Slf4j;
import net.runelite.api.GameState;
import net.runelite.api.events.GameStateChanged;
import net.runelite.api.events.GameTick;
import net.runelite.api.events.NpcChanged;
import net.runelite.api.events.NpcDespawned;
import net.runelite.api.events.NpcSpawned;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.callback.ClientThread;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;

@Slf4j
@PluginDescriptor(
	name = "Slightly Bigger Chickens",
	description = "Makes ordinary chickens look slightly bigger with an animated cosmetic overlay",
	tags = {"chicken", "cosmetic"}
)
public class SlightlyBiggerChickensPlugin extends Plugin
{
	@Inject
	private FixedChickenController controller;

	@Inject
	private ClientThread clientThread;

	@Override
	protected void startUp()
	{
		log.debug("Starting Slightly Bigger Chickens");
		clientThread.invokeLater(controller::enableForCurrentScene);
	}

	@Override
	protected void shutDown()
	{
		clientThread.invokeLater(controller::disable);
		log.debug("Stopped Slightly Bigger Chickens");
	}

	@Subscribe
	public void onGameStateChanged(GameStateChanged event)
	{
		if (event.getGameState() == GameState.LOGGED_IN)
		{
			controller.enableForCurrentScene();
		}
		else
		{
			controller.disable();
		}
	}

	@Subscribe
	public void onNpcSpawned(NpcSpawned event)
	{
		controller.onNpcSpawned(event.getNpc());
	}

	@Subscribe
	public void onNpcDespawned(NpcDespawned event)
	{
		controller.onNpcDespawned(event.getNpc());
	}

	@Subscribe
	public void onNpcChanged(NpcChanged event)
	{
		controller.onNpcChanged(event.getNpc());
	}

	@Subscribe
	public void onGameTick(GameTick event)
	{
		controller.onGameTick();
	}

}
