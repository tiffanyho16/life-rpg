# Life RPG

A local gamified habit tracker. Log activities, earn XP, level up your character, and complete quests.

## Requirements

- Java 17+ — [adoptium.net](https://adoptium.net)
- Node.js 18+ — [nodejs.org](https://nodejs.org)

## Launch

**Terminal 1 — backend**
```bash
cd backend
./mvnw spring-boot:run
```

**Terminal 2 — frontend**
```bash
cd frontend
npm install   # first time only
npm run dev
```

Then open [http://localhost:5173](http://localhost:5173).

## Data

All data lives in `data/` as plain CSV files. Safe to edit by hand.

| File | Contents |
|---|---|
| `character.csv` | Your character name and class |
| `activity_log.csv` | Every logged activity |
| `activities_config.csv` | Preset activities and their base XP — edit to add your own |
| `quests_pool.csv` | All daily, weekly, and milestone quests — edit to customize |
| `quest_log.csv` | Quest completion history |

## Configuration

Edit `backend/src/main/resources/application.properties` to tune:

```properties
life-rpg.xp-curve-base=100        # XP to reach level 2
life-rpg.xp-curve-multiplier=1.6  # how much harder each level gets
life-rpg.daily-quest-count=3      # daily quests shown per day
```

Restart the backend after changing this file.
