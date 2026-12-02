package org.project.hint.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

// Ответ POST /api/v1/hint (§4).
// recommendedLocationId берётся из выбранного хода (actions.building_type_id → building_types.title),
// никогда из ответа модели. Null означает кнопку на главном экране.
@Data
@AllArgsConstructor
public class HintResponse {

    private String recommendedLocationId; // building_types.title или null
    private String recommendedActionId;   // ключ "<kind>:<id>", например ACTION:12
    private String reason;
    private String source;                // "llm" или "rules"
}
