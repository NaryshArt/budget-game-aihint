package org.project.hint.api;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// Внутренний API для сервера игры (§14.7).
// DELETE /internal/v1/players/{playerId}/data — удаляет все записи игрока из hint_request_log.
// Вызывается процедурой очистки сервера до удаления самого игрока.
// Доступен только серверу игры (межсервисный секрет), не игрокам (§5, §12).
@RestController
@RequestMapping("/internal/v1")
@RequiredArgsConstructor
public class InternalDataController {

    // TODO: инжектировать HintRequestLogRepository

    // TODO: добавить GET /internal/v1/sessions/{sessionId}/players/{playerId}/hint-stats (§14.7)
    //       для пост-игрового анализа ai_analyses на стороне сервера

    @DeleteMapping("/players/{playerId}/data")
    public ResponseEntity<Void> deletePlayerData(@PathVariable String playerId) {
        // TODO: hintRequestLogRepository.deleteByPlayerId(playerId); записать в audit_log
        throw new UnsupportedOperationException("TODO");
    }
}