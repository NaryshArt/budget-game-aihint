package org.project.hint.service;

import lombok.RequiredArgsConstructor;
import org.project.hint.model.Catalog;
import org.project.hint.model.GameAction;
import org.project.hint.model.ScoredAction;
import org.project.hint.model.SessionState;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ActionScorer {

    private final SettingsService settingsService;

    // Оценивает каждый ход из state.availableActions и возвращает список с оценками.
    // Catalog нужен для оценки вложений: курс → следующий грейд → разница зарплат (§14.6).
    // Если каталог пустой — оценка вложений не выполняется, остальные критерии работают.
    // Арифметику считает код, не модель: модель получает готовые числа (§2).
    // Параметры (веса, пороги) берутся из settingsService (§5).
    // TODO: реализовать формулы после получения ответов от сервера (§9 вопросы 2, 3, 4)
    public List<ScoredAction> score(SessionState state, Catalog catalog) {
        // TODO: учитывать stats, job, горизонт партии (clock [TBD]), effects, scoring [TBD]
        throw new UnsupportedOperationException("TODO");
    }

    // Возвращает ход с максимальным score — запасной вариант при сбое LLM (§2, §3 шаг 7)
    public ScoredAction bestByScore(List<ScoredAction> scoredActions) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }
}
