package com.liferpg.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class QuestStatus {
    private Quest quest;
    private boolean completed;
    /** For weekly/milestone quests: how many activities have been logged toward the target */
    private int progress;
}
