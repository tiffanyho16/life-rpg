package com.liferpg.controller;

import com.liferpg.model.ActivityConfig;
import com.liferpg.model.ActivityEntry;
import com.liferpg.service.CsvService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activities")
public class ActivityController {

    private final CsvService csv;

    public ActivityController(CsvService csv) {
        this.csv = csv;
    }

    @GetMapping
    public List<ActivityEntry> getActivities() {
        return csv.readActivities();
    }

    @GetMapping("/config")
    public List<ActivityConfig> getActivityConfigs() {
        return csv.readActivityConfigs();
    }

    @PostMapping
    public ResponseEntity<?> logActivity(@RequestBody ActivityEntry entry) {
        try {
            csv.appendActivity(entry);
            return ResponseEntity.ok(entry);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }
}
