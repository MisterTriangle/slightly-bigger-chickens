package com.cardboundmarketing.slightlybiggerchickens;

import java.util.function.Supplier;
import net.runelite.api.Actor;
import net.runelite.api.Client;
import net.runelite.api.Model;
import net.runelite.api.Perspective;
import net.runelite.api.RuneLiteObjectController;
import net.runelite.api.coords.LocalPoint;

final class ActorModelShell extends RuneLiteObjectController
{
	private final Client client;
	private final Supplier<? extends Actor> targetSupplier;
	private final Supplier<Model> modelSupplier;

	ActorModelShell(
		Client client,
		Supplier<? extends Actor> targetSupplier,
		Supplier<Model> modelSupplier)
	{
		this.client = client;
		this.targetSupplier = targetSupplier;
		this.modelSupplier = modelSupplier;
	}

	@Override
	public void tick(int ticksSinceLastFrame)
	{
		syncTransform();
	}

	@Override
	public Model getModel()
	{
		return targetSupplier.get() == null ? null : modelSupplier.get();
	}

	boolean syncTransform()
	{
		Actor target = targetSupplier.get();
		if (target == null)
		{
			return false;
		}

		LocalPoint location = target.getLocalLocation();
		if (location == null)
		{
			return false;
		}

		int plane = target.getWorldLocation().getPlane();
		setLocation(location, plane);
		setZ(Perspective.getTileHeight(client, location, plane));
		setOrientation(target.getCurrentOrientation());
		return true;
	}
}
