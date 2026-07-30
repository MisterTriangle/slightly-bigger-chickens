package com.cardboundmarketing.slightlybiggerchickens;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ChickenScaleTest
{
	@Test
	public void convertsPercentToRuneLiteScaleUnits()
	{
		assertEquals(128, ChickenScale.scaleUnits(128, 100));
		assertEquals(192, ChickenScale.scaleUnits(128, FixedScale.PERCENT));
	}

	@Test
	public void roundsFractionalScaleUnits()
	{
		assertEquals(224, ChickenScale.scaleUnits(128, 175));
	}

	@Test
	public void fixesRealBuildAtSelectedPercentage()
	{
		assertEquals(150, FixedScale.PERCENT);
	}

	@Test
	public void expandsShellRadiusForFixedModel()
	{
		assertEquals(90, ChickenScale.shellRadius(FixedScale.PERCENT));
	}
}
