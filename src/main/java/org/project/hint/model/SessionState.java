package org.project.hint.model;

import lombok.Data;

import java.util.List;

// Внутренняя модель состояния игрока (§14.4).
// Независима от формата HTTP-запроса: ActionScorer и PromptBuilder работают только с этим классом.
// Источник: SessionStateClient (режим server) или поле HintRequest.state (режим request для разработки).
// playerId и sessionId используются только для служебных нужд (лог, лимит) — в промпт и LLM не попадают (§12).
@Data
public class SessionState {

    private int schemaVersion;
    private String sessionId;
    private String playerId;
    private String mode;    // SOLO | COOP
    private String status;  // IN_PROGRESS | ...

    private Stats stats;
    private Job job;
    private Education education;
    private CurrentEvent currentEvent;
    private Object clock;   // [TBD] модель времени не определена (§9 вопрос 2)
    private List<GameAction> availableActions;
    private Object scoring; // [TBD] формула рейтинга не определена (§9 вопрос 3)

    // Показатели игрока: стартовые значения из players DEFAULT (§1)
    @Data
    public static class Stats {
        private int money;        // старт 10000
        private int education;    // старт 0
        private int happiness;    // старт 30
        private int jobExperience; // старт 0
    }

    // Текущая работа игрока [TBD пробел 2: players не содержит ссылку на job_grades]
    @Data
    public static class Job {
        private Integer gradeId;
        private String buildingType;
        private Integer level;
        private String title;
        private Integer salary;
    }

    // Прогресс обучения [TBD пробел 5: таблицы прогресса в схеме нет]
    @Data
    public static class Education {
        private List<Integer> completedProgramIds;
        private Object activeProgram;
    }

    // Текущее случайное событие (random_game_events).
    // random_game_events.image (BYTEA) не читается и не передаётся нигде (§12).
    @Data
    public static class CurrentEvent {
        private Integer id;
        private String typeEvent;
        private Effects effects;
    }
}