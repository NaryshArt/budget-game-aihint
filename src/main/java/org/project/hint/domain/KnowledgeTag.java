package org.project.hint.domain;

import jakarta.persistence.*;
import lombok.Data;

// Словарь тегов базы знаний (§15).
// SituationAnalyzer и загрузка документов обязаны брать теги только из этого словаря:
// иначе low_money и money_low молча не найдут друг друга.
// Стартовый набор: low_money, low_happiness, education_gap, experience_gap,
// grade_unlockable, course_available, event_active, coop, late_game, general.
@Data
@Entity
@Table(name = "knowledge_tag")
public class KnowledgeTag {

    @Id
    private String code;         // уникальный код тега, например low_money

    private String description;

    private double weight;       // 1.0 по умолчанию; редкий точный тег выше (grade_unlockable 1.5)

    private boolean active;
}