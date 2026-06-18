package com.liferpg.service;

import com.liferpg.config.RpgConfig;
import com.liferpg.model.*;
import com.liferpg.model.Character;
import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
import org.springframework.stereotype.Service;

import java.io.*;
import java.nio.file.*;
import java.util.*;

/**
 * Reads and writes all CSV files. Every method re-reads from disk so changes
 * to the files are always reflected immediately (same pattern as the spending tracker).
 */
@Service
public class CsvService {

    private final RpgConfig config;

    public CsvService(RpgConfig config) {
        this.config = config;
    }

    private Path dataPath(String filename) {
        return Paths.get(config.getDataDir()).resolve(filename);
    }

    // -------------------------------------------------------------------------
    // Character
    // -------------------------------------------------------------------------

    public Optional<Character> readCharacter() {
        Path path = dataPath("character.csv");
        if (!Files.exists(path)) return Optional.empty();
        try (CSVReader r = new CSVReader(new FileReader(path.toFile()))) {
            r.readNext(); // header
            String[] row = r.readNext();
            if (row == null) return Optional.empty();
            return Optional.of(new Character(row[0], row[1], row[2]));
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    public void writeCharacter(Character character) throws IOException {
        Path path = dataPath("character.csv");
        Files.createDirectories(path.getParent());
        try (CSVWriter w = new CSVWriter(new FileWriter(path.toFile()))) {
            w.writeNext(new String[]{"name", "class", "created_at"});
            w.writeNext(new String[]{character.getName(), character.getCharacterClass(), character.getCreatedAt()});
        }
    }

    // -------------------------------------------------------------------------
    // Activity log
    // -------------------------------------------------------------------------

    public List<ActivityEntry> readActivities() {
        Path path = dataPath("activity_log.csv");
        if (!Files.exists(path)) return List.of();
        List<ActivityEntry> result = new ArrayList<>();
        try (CSVReader r = new CSVReader(new FileReader(path.toFile()))) {
            r.readNext(); // header
            String[] row;
            while ((row = r.readNext()) != null) {
                result.add(new ActivityEntry(row[0], row[1], row[2], Integer.parseInt(row[3]), row.length > 4 ? row[4] : ""));
            }
        } catch (Exception e) {
            // return partial results on parse error
        }
        return result;
    }

    public void appendActivity(ActivityEntry entry) throws IOException {
        Path path = dataPath("activity_log.csv");
        Files.createDirectories(path.getParent());
        boolean exists = Files.exists(path);
        try (CSVWriter w = new CSVWriter(new FileWriter(path.toFile(), true))) {
            if (!exists) w.writeNext(new String[]{"date", "activity_name", "category", "xp_earned", "notes"});
            w.writeNext(new String[]{entry.getDate(), entry.getActivityName(), entry.getCategory(),
                    String.valueOf(entry.getXpEarned()), entry.getNotes()});
        }
    }

    // -------------------------------------------------------------------------
    // Activity config (preset list)
    // -------------------------------------------------------------------------

    public List<ActivityConfig> readActivityConfigs() {
        Path path = dataPath("activities_config.csv");
        if (!Files.exists(path)) return List.of();
        List<ActivityConfig> result = new ArrayList<>();
        try (CSVReader r = new CSVReader(new FileReader(path.toFile()))) {
            r.readNext(); // header
            String[] row;
            while ((row = r.readNext()) != null) {
                result.add(new ActivityConfig(row[0], row[1], Integer.parseInt(row[2])));
            }
        } catch (Exception e) {
            // ignore
        }
        return result;
    }

    // -------------------------------------------------------------------------
    // Quest pool
    // -------------------------------------------------------------------------

    public List<Quest> readQuestPool() {
        Path path = dataPath("quests_pool.csv");
        if (!Files.exists(path)) return List.of();
        List<Quest> result = new ArrayList<>();
        try (CSVReader r = new CSVReader(new FileReader(path.toFile()))) {
            r.readNext(); // header
            String[] row;
            while ((row = r.readNext()) != null) {
                Quest q = new Quest();
                q.setId(row[0]);
                q.setName(row[1]);
                q.setDescription(row[2]);
                q.setCategory(row[3]);
                q.setXpReward(Integer.parseInt(row[4]));
                q.setType(row[5]);
                q.setTargetCount(row.length > 6 && !row[6].isBlank() ? Integer.parseInt(row[6]) : 0);
                q.setPrerequisiteId(row.length > 7 ? row[7] : "");
                result.add(q);
            }
        } catch (Exception e) {
            // ignore
        }
        return result;
    }

    // -------------------------------------------------------------------------
    // Quest log
    // -------------------------------------------------------------------------

    /** Returns a set of "date|quest_id" strings for completed quests */
    public Set<String> readCompletedQuestKeys() {
        Path path = dataPath("quest_log.csv");
        if (!Files.exists(path)) return Set.of();
        Set<String> keys = new HashSet<>();
        try (CSVReader r = new CSVReader(new FileReader(path.toFile()))) {
            r.readNext(); // header
            String[] row;
            while ((row = r.readNext()) != null) {
                if ("true".equalsIgnoreCase(row[2])) {
                    keys.add(row[0] + "|" + row[1]);
                }
            }
        } catch (Exception e) {
            // ignore
        }
        return keys;
    }

    public void appendQuestLog(String date, String questId, boolean completed) throws IOException {
        Path path = dataPath("quest_log.csv");
        Files.createDirectories(path.getParent());
        boolean exists = Files.exists(path);
        try (CSVWriter w = new CSVWriter(new FileWriter(path.toFile(), true))) {
            if (!exists) w.writeNext(new String[]{"date", "quest_id", "completed"});
            w.writeNext(new String[]{date, questId, String.valueOf(completed)});
        }
    }
}
