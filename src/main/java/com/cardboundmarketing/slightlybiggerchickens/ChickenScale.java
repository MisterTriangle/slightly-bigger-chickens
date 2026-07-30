package com.cardboundmarketing.slightlybiggerchickens;

final class ChickenScale
{
	private static final int BASE_SHELL_RADIUS = 60;

	private ChickenScale()
	{
	}

	static int scaleUnits(int baseUnits, int percent)
	{
		return Math.round(baseUnits * (percent / 100.0f));
	}

	static int shellRadius(int percent)
	{
		long scaledRadius = BASE_SHELL_RADIUS * (long) percent / 100L;
		return (int) Math.max(BASE_SHELL_RADIUS, scaledRadius);
	}
}
