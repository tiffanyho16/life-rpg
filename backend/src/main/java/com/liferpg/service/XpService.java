package com.liferpg.service;

import com.liferpg.config.RpgConfig;
import com.liferpg.model.CharacterStatus;
import com.liferpg.model.Character;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class XpService {

    private static final List<String> TITLES = List.of(
            "Wanderer",     // 1
            "Wanderer",
            "Wanderer",
            "Wanderer",
            "Apprentice",   // 5
            "Apprentice",
            "Apprentice",
            "Apprentice",
            "Apprentice",
            "Journeyman",   // 10
            "Journeyman",
            "Journeyman",
            "Journeyman",
            "Journeyman",
            "Adventurer",   // 15
            "Adventurer",
            "Adventurer",
            "Adventurer",
            "Adventurer",
            "Champion"      // 20+
    );

    private final RpgConfig config;

    public XpService(RpgConfig config) {
        this.config = config;
    }

    /** XP required to go from level n to level n+1 */
    public int xpForLevel(int level) {
        return (int) Math.round(config.getXpCurveBase() * Math.pow(config.getXpCurveMultiplier(), level - 1));
    }

    /** Derive level and progress from total accumulated XP */
    public CharacterStatus buildStatus(Character character, int totalXp) {
        int level = 1;
        int remaining = totalXp;

        while (true) {
            int threshold = xpForLevel(level);
            if (remaining < threshold) break;
            remaining -= threshold;
            level++;
        }

        int xpForNext = xpForLevel(level);
        String title = level <= TITLES.size() ? TITLES.get(level - 1) : "Legend";

        return new CharacterStatus(character, level, title, totalXp, remaining, xpForNext);
    }
}
