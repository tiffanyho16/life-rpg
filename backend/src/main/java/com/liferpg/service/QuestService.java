package com.liferpg.service;

import com.liferpg.config.RpgConfig;
import com.liferpg.model.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class QuestService {

    private final CsvService csv;
    private final RpgConfig config;

    public QuestService(CsvService csv, RpgConfig config) {
        this.csv = csv;
        this.config = config;
    }

    public List<QuestStatus> getDailyQuests(String date) {
        List<Quest> pool = csv.readQuestPool().stream()
                .filter(q -> "daily".equals(q.getType()))
                .collect(Collectors.toList());

        // Deterministic shuffle seeded by date so the same quests show all day
        long seed = date.chars().asLongStream().sum();
        Collections.shuffle(pool, new Random(seed));

        int count = Math.min(config.getDailyQuestCount(), pool.size());
        Set<String> completed = csv.readCompletedQuestKeys();

        return pool.subList(0, count).stream()
                .map(q -> new QuestStatus(q, completed.contains(date + "|" + q.getId()), 0))
                .collect(Collectors.toList());
    }

    public List<QuestStatus> getWeeklyQuests(String date) {
        LocalDate d = LocalDate.parse(date);
        LocalDate weekStart = d.minusDays(d.getDayOfWeek().getValue() - 1); // Monday
        String weekKey = weekStart.toString();

        List<Quest> pool = csv.readQuestPool().stream()
                .filter(q -> "weekly".equals(q.getType()))
                .collect(Collectors.toList());

        long seed = weekKey.chars().asLongStream().sum();
        Collections.shuffle(pool, new Random(seed));
        if (pool.isEmpty()) return List.of();

        Quest weekly = pool.get(0);
        Set<String> completed = csv.readCompletedQuestKeys();

        // Count matching activities logged this week
        long progress = csv.readActivities().stream()
                .filter(a -> {
                    LocalDate ad = LocalDate.parse(a.getDate());
                    return !ad.isBefore(weekStart) && !ad.isAfter(d)
                            && (weekly.getCategory().isBlank() || weekly.getCategory().equals(a.getCategory()));
                })
                .count();

        boolean done = completed.contains(weekKey + "|" + weekly.getId())
                || progress >= weekly.getTargetCount();

        return List.of(new QuestStatus(weekly, done, (int) progress));
    }

    public List<QuestStatus> getMilestones() {
        List<Quest> milestones = csv.readQuestPool().stream()
                .filter(q -> "milestone".equals(q.getType()))
                .collect(Collectors.toList());

        Set<String> completed = csv.readCompletedQuestKeys();
        List<ActivityEntry> activities = csv.readActivities();

        return milestones.stream().map(q -> {
            long progress = activities.stream()
                    .filter(a -> q.getCategory().isBlank() || q.getCategory().equals(a.getCategory()))
                    .count();
            boolean done = completed.contains("milestone|" + q.getId())
                    || progress >= q.getTargetCount();
            return new QuestStatus(q, done, (int) progress);
        }).collect(Collectors.toList());
    }

    public void completeQuest(String questId, String date) throws Exception {
        // Determine the key prefix based on quest type
        List<Quest> all = csv.readQuestPool();
        Quest quest = all.stream().filter(q -> q.getId().equals(questId)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unknown quest: " + questId));

        String keyDate = switch (quest.getType()) {
            case "daily" -> date;
            case "weekly" -> {
                LocalDate d = LocalDate.parse(date);
                yield d.minusDays(d.getDayOfWeek().getValue() - 1).toString();
            }
            case "milestone" -> "milestone";
            default -> date;
        };

        csv.appendQuestLog(keyDate, questId, true);

        // Award XP by logging an activity entry
        ActivityEntry xpEntry = new ActivityEntry(
                date, "Quest: " + quest.getName(), quest.getCategory(),
                quest.getXpReward(), "Quest reward");
        csv.appendActivity(xpEntry);
    }
}
