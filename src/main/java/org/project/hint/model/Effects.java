package org.project.hint.model;

import lombok.Data;

// Числовые эффекты хода или события на показатели игрока (§14.4).
// Значения уже разрешены сервером (например, зарплата текущего грейда) — сервис их не пересчитывает.
@Data
public class Effects {
    private int money;
    private int education;
    private int happiness;
    private int jobExperience;
}