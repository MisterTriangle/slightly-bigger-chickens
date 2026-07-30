package com.cardboundmarketing.slightlybiggerchickens;

import net.runelite.api.NPC;
import net.runelite.api.gameval.NpcID;

final class ChickenScope
{
	private ChickenScope()
	{
	}

	static boolean includes(NPC npc)
	{
		return npc != null && includesNpcId(npc.getId());
	}

	static boolean includesNpcId(int npcId)
	{
		return npcId == NpcID.CHICKEN;
	}
}
