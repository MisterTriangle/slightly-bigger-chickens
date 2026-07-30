package com.cardboundmarketing.slightlybiggerchickens;

import net.runelite.api.gameval.NpcID;
import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class ChickenScopeTest
{
	@Test
	public void includesOnlyCanonicalOrdinaryChicken()
	{
		assertTrue(ChickenScope.includesNpcId(NpcID.CHICKEN));
		assertFalse(ChickenScope.includesNpcId(NpcID.CHICKEN_BROWN));
	}
}
