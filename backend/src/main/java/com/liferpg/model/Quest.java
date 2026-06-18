package com.liferpg.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Quest {
    private String id;
    private String name;
    private String description;
    private String category;
    private int xpReward;
    /** "daily", "weekly", or "milestone" */
    private String type;
    /** For weekly/milestone quests: how many activities are required */
    private int targetCount;
    /** For milestone chains: the id of the quest that must be completed first */
    private String prerequisiteId;
}
