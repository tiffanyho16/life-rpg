package com.liferpg.controller;

import com.liferpg.model.Character;
import com.liferpg.model.CharacterStatus;
import com.liferpg.service.CsvService;
import com.liferpg.service.XpService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/character")
public class CharacterController {

    private final CsvService csv;
    private final XpService xp;

    public CharacterController(CsvService csv, XpService xp) {
        this.csv = csv;
        this.xp = xp;
    }

    @GetMapping
    public ResponseEntity<?> getCharacter() {
        return csv.readCharacter()
                .map(c -> {
                    int totalXp = csv.readActivities().stream().mapToInt(a -> a.getXpEarned()).sum();
                    return ResponseEntity.ok(xp.buildStatus(c, totalXp));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> createCharacter(@RequestBody Character character) {
        if (csv.readCharacter().isPresent()) {
            return ResponseEntity.badRequest().body("Character already exists");
        }
        character.setCreatedAt(LocalDate.now().toString());
        try {
            csv.writeCharacter(character);
            int totalXp = 0;
            return ResponseEntity.ok(xp.buildStatus(character, totalXp));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }
}
