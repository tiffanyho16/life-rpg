package com.liferpg.controller;

import com.liferpg.model.QuestStatus;
import com.liferpg.service.QuestService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/quests")
public class QuestController {

    private final QuestService questService;

    public QuestController(QuestService questService) {
        this.questService = questService;
    }

    @GetMapping("/today")
    public List<QuestStatus> getTodayQuests() {
        String today = LocalDate.now().toString();
        return questService.getDailyQuests(today);
    }

    @GetMapping("/weekly")
    public List<QuestStatus> getWeeklyQuests() {
        String today = LocalDate.now().toString();
        return questService.getWeeklyQuests(today);
    }

    @GetMapping("/milestones")
    public List<QuestStatus> getMilestones() {
        return questService.getMilestones();
    }

    @PostMapping("/{questId}/complete")
    public ResponseEntity<?> completeQuest(@PathVariable String questId,
                                            @RequestBody(required = false) Map<String, String> body) {
        String date = (body != null && body.containsKey("date")) ? body.get("date") : LocalDate.now().toString();
        try {
            questService.completeQuest(questId, date);
            return ResponseEntity.ok(Map.of("message", "Quest completed", "questId", questId));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }
}
