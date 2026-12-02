package org.project.hint.api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.project.hint.model.SessionState;

// Запрос к POST /api/v1/hint (§4).
// В основном режиме (hint.state_source=server) содержит только sessionId и currentLocationId;
// состояние игрока сервис получает у сервера игры через SessionStateClient (§14.2).
// В режиме разработки (hint.state_source=request) дополнительно присылается поле state с полным состоянием.
@Data
public class HintRequest {

    @NotBlank
    private String sessionId;        // game_sessions.id (UUID)

    private String currentLocationId; // building_types.title текущего открытого здания или null (главный экран)

    // Только для hint.state_source=request (разработка без сервера игры). В production не используется.
    @Valid
    private SessionState state;
}
