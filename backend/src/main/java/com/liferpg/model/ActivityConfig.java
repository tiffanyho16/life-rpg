package com.liferpg.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ActivityConfig {
    private String activityName;
    private String category;
    private int baseXp;
}
