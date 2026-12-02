package org.project.hint.model;

import lombok.AllArgsConstructor;
import lombok.Data;

// Результат оценки хода ActionScorer'ом: ход + числовая оценка выгодности (§6).
// Оценка нужна для двух вещей: выбор запасного варианта при сбое LLM и проверка отрыва (rag.override_top_n).
@Data
@AllArgsConstructor
public class ScoredAction {
    private GameAction action;
    private double score;
}