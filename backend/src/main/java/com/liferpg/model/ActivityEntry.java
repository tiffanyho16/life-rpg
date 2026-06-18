package com.liferpg.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ActivityEntry {
    private String date;       // ISO format: yyyy-MM-dd
    private String activityName;
    private String category;
    private int xpEarned;
    private String notes;
}
