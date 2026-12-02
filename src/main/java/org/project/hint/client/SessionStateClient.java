package org.project.hint.client;

import lombok.RequiredArgsConstructor;
import org.project.hint.model.SessionState;
import org.springframework.stereotype.Component;

// Получает состояние игрока от сервера игры (§14.2, вариант B).
// Поддерживает два режима, переключаемых через hint.state_source:
//   server  — GET /internal/game-sessions/{sessionId}/players/{playerId}/state (§14.4)
//   request — возвращает state из тела запроса (разработка без сервера)
// Таймаут ~1 с. Коды ошибок сервера преобразуются:
//   404 → SessionNotFoundException (клиенту 404)
//   409 → SessionNotInProgressException (клиенту 409)
//   недоступен → GameServerUnavailableException (клиенту 503)
// Принадлежность сессии игроку проверяет сервер (ответ 404 или 403) — этот сервис не проверяет сам (§14.5).
@Component
@RequiredArgsConstructor
public class SessionStateClient {

    private final GameServerProperties properties;

    // TODO: добавить RestClient и инъекцию SettingsService для чтения hint.state_source
    // TODO: в режиме server добавить заголовок Authorization с межсервисным секретом

    public SessionState getState(String sessionId, String playerId) {
        // TODO: реализовать HTTP-вызов или возврат из запроса в зависимости от hint.state_source
        throw new UnsupportedOperationException("TODO");
    }
}