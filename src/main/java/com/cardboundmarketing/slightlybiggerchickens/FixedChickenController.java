package com.cardboundmarketing.slightlybiggerchickens;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import net.runelite.api.Client;
import net.runelite.api.GameState;
import net.runelite.api.Model;
import net.runelite.api.NPC;
import net.runelite.api.WorldView;

@Singleton
final class FixedChickenController
{
	private final Client client;
	private final ChickenModelFactory chickenModelFactory;
	private final Set<NPC> chickens = Collections.newSetFromMap(new IdentityHashMap<>());
	private final Map<NPC, ActorModelShell> scaledShells = new IdentityHashMap<>();

	private Model scaledBaseModel;
	private boolean active;

	@Inject
	FixedChickenController(Client client, ChickenModelFactory chickenModelFactory)
	{
		this.client = client;
		this.chickenModelFactory = chickenModelFactory;
	}

	void enableForCurrentScene()
	{
		clearShellsAndTracking();
		active = client.getGameState() == GameState.LOGGED_IN;
		if (!active)
		{
			return;
		}

		WorldView worldView = client.getTopLevelWorldView();
		if (worldView != null)
		{
			worldView.npcs().forEach(this::trackChicken);
		}
		ensureShells();
	}

	void disable()
	{
		active = false;
		clearShellsAndTracking();
	}

	void onNpcSpawned(NPC npc)
	{
		if (!active)
		{
			return;
		}

		trackChicken(npc);
		ensureShells();
	}

	void onNpcDespawned(NPC npc)
	{
		untrackChicken(npc);
	}

	void onNpcChanged(NPC npc)
	{
		if (!active)
		{
			return;
		}

		untrackChicken(npc);
		trackChicken(npc);
		ensureShells();
	}

	void onGameTick()
	{
		if (active)
		{
			ensureShells();
		}
	}

	private void trackChicken(NPC npc)
	{
		if (ChickenScope.includes(npc))
		{
			chickens.add(npc);
		}
	}

	private void untrackChicken(NPC npc)
	{
		chickens.remove(npc);
		ActorModelShell shell = scaledShells.remove(npc);
		unregister(shell);
		if (chickens.isEmpty())
		{
			scaledBaseModel = null;
		}
	}

	private void ensureShells()
	{
		if (chickens.isEmpty())
		{
			return;
		}

		if (scaledBaseModel == null)
		{
			NPC modelSource = chickens.iterator().next();
			scaledBaseModel = chickenModelFactory.createScaledUprightModel(
				modelSource,
				FixedScale.PERCENT);
			if (scaledBaseModel == null)
			{
				return;
			}
		}

		for (NPC chicken : chickens)
		{
			if (!scaledShells.containsKey(chicken))
			{
				addShell(chicken);
			}
		}
	}

	private void addShell(NPC chicken)
	{
		ChickenAnimationModel animatedChicken = new ChickenAnimationModel(
			client,
			scaledBaseModel,
			() -> chicken);
		ActorModelShell shell = new ActorModelShell(
			client,
			() -> chicken,
			animatedChicken);
		shell.setRadius(ChickenScale.shellRadius(FixedScale.PERCENT));
		if (shell.syncTransform())
		{
			client.registerRuneLiteObject(shell);
			scaledShells.put(chicken, shell);
		}
	}

	private void unregister(ActorModelShell shell)
	{
		if (shell != null)
		{
			client.removeRuneLiteObject(shell);
		}
	}

	private void clearShellsAndTracking()
	{
		scaledShells.values().forEach(this::unregister);
		scaledShells.clear();
		chickens.clear();
		scaledBaseModel = null;
	}
}
