package org.project.hint.rag;

import org.project.hint.model.Catalog;
import org.project.hint.model.SessionState;
import org.springframework.stereotype.Component;

import java.util.Set;

// Переводит состояние партии в теги ситуации (§15, стартовый набор тегов).
// Теги описывают данные, а не правила — «что делать» остаётся за ActionScorer и базой знаний.
// Теги берутся только из словаря knowledge_tag (§15): low_money, low_happiness,
// education_gap, experience_gap, grade_unlockable, course_available, event_active, coop, late_game, general.
// Пороги («мало денег» = X) хранятся в SettingsService и меняются без перезапуска.
// Catalog нужен для тегов education_gap, experience_gap, grade_unlockable (требования следующего грейда).
@Component
public class SituationAnalyzer {

    // TODO: инжектировать SettingsService для порогов

    public Set<String> analyze(SessionState state, Catalog catalog) {
        // TODO: реализовать правила для каждого тега после уточнения правил игры (§9 вопросы 2, 3)
        // TODO: late_game зависит от state.clock [TBD]
        throw new UnsupportedOperationException("TODO");
    }
}
