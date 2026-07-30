package com.cardboundmarketing.slightlybiggerchickens;

import java.util.function.Supplier;
import net.runelite.api.Animation;
import net.runelite.api.Client;
import net.runelite.api.Model;
import net.runelite.api.NPC;

final class ChickenAnimationModel implements Supplier<Model>
{
	private static final int NO_ANIMATION = -1;

	private final Client client;
	private final Model baseModel;
	private final Supplier<NPC> animationSourceSupplier;

	private int cachedActionId = NO_ANIMATION;
	private Animation cachedAction;
	private int cachedPoseId = NO_ANIMATION;
	private Animation cachedPose;

	ChickenAnimationModel(Client client, Model baseModel, Supplier<NPC> animationSourceSupplier)
	{
		this.client = client;
		this.baseModel = baseModel;
		this.animationSourceSupplier = animationSourceSupplier;
	}

	@Override
	public Model get()
	{
		NPC source = animationSourceSupplier.get();
		if (source == null)
		{
			return baseModel;
		}

		Animation action = actionAnimation(source.getAnimation());
		Animation pose = poseAnimation(source.getPoseAnimation());
		if (action == null && pose == null)
		{
			return baseModel;
		}

		int actionFrame = Math.max(0, source.getAnimationFrame());
		int poseFrame = Math.max(0, source.getPoseAnimationFrame());
		return client.applyTransformations(baseModel, action, actionFrame, pose, poseFrame);
	}

	private Animation actionAnimation(int animationId)
	{
		if (animationId == NO_ANIMATION)
		{
			cachedActionId = NO_ANIMATION;
			cachedAction = null;
			return null;
		}

		if (animationId != cachedActionId)
		{
			cachedActionId = animationId;
			cachedAction = client.loadAnimation(animationId);
		}
		return cachedAction;
	}

	private Animation poseAnimation(int animationId)
	{
		if (animationId == NO_ANIMATION)
		{
			cachedPoseId = NO_ANIMATION;
			cachedPose = null;
			return null;
		}

		if (animationId != cachedPoseId)
		{
			cachedPoseId = animationId;
			cachedPose = client.loadAnimation(animationId);
		}
		return cachedPose;
	}
}
