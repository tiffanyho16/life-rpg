package com.liferpg.controller;

import com.liferpg.config.RpgConfig;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.nio.file.*;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final RpgConfig config;

    public AdminController(RpgConfig config) {
        this.config = config;
    }

    /** Wipe activities + quest log but keep the character. */
    @PostMapping("/reset-progress")
    public ResponseEntity<?> resetProgress() throws IOException {
        delete("activity_log.csv");
        delete("quest_log.csv");
        return ResponseEntity.ok(Map.of("message", "Progress reset"));
    }

    /** Wipe everything — next visit will prompt character creation. */
    @PostMapping("/reset-all")
    public ResponseEntity<?> resetAll() throws IOException {
        delete("activity_log.csv");
        delete("quest_log.csv");
        delete("character.csv");
        return ResponseEntity.ok(Map.of("message", "Full reset complete"));
    }

    private void delete(String filename) throws IOException {
        Path p = Paths.get(config.getDataDir()).resolve(filename);
        Files.deleteIfExists(p);
    }
}
