package com.cardboundmarketing.slightlybiggerchickens;

import javax.inject.Inject;
import lombok.extern.slf4j.Slf4j;
import net.runelite.api.Client;
import net.runelite.api.Model;
import net.runelite.api.ModelData;
import net.runelite.api.NPC;
import net.runelite.api.NPCComposition;

@Slf4j
final class ChickenModelFactory
{
	private final Client client;

	@Inject
	ChickenModelFactory(Client client)
	{
		this.client = client;
	}

	Model createScaledUprightModel(NPC chicken, int percent)
	{
		NPCComposition composition = chicken.getTransformedComposition();
		if (composition == null)
		{
			composition = chicken.getComposition();
		}

		if (composition == null)
		{
			return null;
		}

		int[] modelIds = composition.getModels();
		if (modelIds == null || modelIds.length == 0)
		{
			return null;
		}

		ModelData[] parts = new ModelData[modelIds.length];
		for (int i = 0; i < modelIds.length; i++)
		{
			parts[i] = client.loadModelData(modelIds[i]);
			if (parts[i] == null)
			{
				return null;
			}
		}

		ModelData modelData = modelIds.length == 1
			? parts[0].shallowCopy()
			: client.mergeModels(parts, parts.length);
		if (modelData == null)
		{
			return null;
		}

		modelData.cloneVertices();
		applyRecolors(modelData, composition);

		int width = ChickenScale.scaleUnits(composition.getWidthScale(), percent);
		int height = ChickenScale.scaleUnits(composition.getHeightScale(), percent);
		modelData.scale(width, height, width);
		log.debug(
			"Built fixed upright chicken shell at {}%, scaleUnits={}x{}, vertexSpans={}x{}x{}",
			percent,
			width,
			height,
			span(modelData.getVerticesX()),
			span(modelData.getVerticesY()),
			span(modelData.getVerticesZ()));
		return modelData.light();
	}

	private static int span(float[] vertices)
	{
		if (vertices == null || vertices.length == 0)
		{
			return 0;
		}

		float minimum = vertices[0];
		float maximum = vertices[0];
		for (int i = 1; i < vertices.length; i++)
		{
			minimum = Math.min(minimum, vertices[i]);
			maximum = Math.max(maximum, vertices[i]);
		}
		return Math.round(maximum - minimum);
	}

	private static void applyRecolors(ModelData modelData, NPCComposition composition)
	{
		short[] colorsToReplace = composition.getColorToReplace();
		short[] replacementColors = composition.getColorToReplaceWith();
		if (colorsToReplace == null || replacementColors == null)
		{
			return;
		}

		modelData.cloneColors();
		int count = Math.min(colorsToReplace.length, replacementColors.length);
		for (int i = 0; i < count; i++)
		{
			modelData.recolor(colorsToReplace[i], replacementColors[i]);
		}
	}
}
