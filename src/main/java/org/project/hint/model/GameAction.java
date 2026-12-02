package org.project.hint.model;

import lombok.Data;

// Один доступный ход игрока (§14.4, availableActions).
// id — стабильный ключ "<kind>:<id>": ACTION:12, PROGRAM:3, JOB:5.
// Числовые id из разных таблиц пересекаются — одного числа недостаточно (§4).
// locationId берётся из actions.building_type_id → building_types.title; null означает главный экран.
// Список доступных ходов определяет сервер игры, сервис их не фильтрует (§14.5).
@Data
public class GameAction {
    private String id;           // "<kind>:<id>"
    private String kind;         // ACTION | PROGRAM | JOB
    private String locationId;   // building_types.title или null
    private String label;        // actions.title, до 20 символов
    private String timeCost;     // ISO-8601: PT30M; null для курсов
    private Effects effects;

    // Только для kind = PROGRAM
    private Integer lessonCount;
    private Integer unlocksJobGradeId;
}