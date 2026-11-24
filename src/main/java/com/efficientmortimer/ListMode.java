package com.efficientmortimer;

import java.util.Set;

public enum ListMode
{
	MAIN(Set.of("warped-creatures", "hydra")),
	IRONMAN(Set.of("cave-horror", "hydra")),
	IRONMAN_BARRAGE(Set.of("cave-horror", "hydra")),
	CUSTOM(Set.of());

	private final Set<String> skipOnlyTasks;

	ListMode(Set<String> skipOnlyTasks)
	{
		this.skipOnlyTasks = skipOnlyTasks;
	}

	Set<String> getSkipOnlyTasks()
	{
		return skipOnlyTasks;
	}
}
