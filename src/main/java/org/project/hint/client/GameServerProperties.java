package org.project.hint.client;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

// Конфигурация подключения к серверу игры (§14).
// Межсервисный секрет только из переменной окружения GAME_SERVER_SECRET — не в репозитории (§12).
@Data
@Component
@ConfigurationProperties(prefix = "game-server")
public class GameServerProperties {
    private String baseUrl;
    private String secret;       // переменная окружения GAME_SERVER_SECRET
    private int timeoutSeconds;  // около 1 с (§12): при таймауте → 503, игра не блокируется
}