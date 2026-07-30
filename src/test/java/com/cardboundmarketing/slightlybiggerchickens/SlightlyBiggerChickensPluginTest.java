package com.cardboundmarketing.slightlybiggerchickens;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class SlightlyBiggerChickensPluginTest
{
	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(SlightlyBiggerChickensPlugin.class);
		RuneLite.main(args);
	}
}
