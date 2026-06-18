package com.liferpg.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CharacterStatus {
    private Character character;
    private int level;
    private String title;
    private int totalXp;
    private int xpIntoCurrentLevel;
    private int xpRequiredForNextLevel;
}
