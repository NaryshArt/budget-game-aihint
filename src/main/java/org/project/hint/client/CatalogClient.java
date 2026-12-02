package org.project.hint.client;

import lombok.RequiredArgsConstructor;
import org.project.hint.model.Catalog;
import org.springframework.stereotype.Component;

// Загружает справочники сервера игры и кэширует их в памяти (§14.6).
// GET /internal/catalog → { version, buildingTypes, jobGrades, educationPrograms, actions, typeEvents }
// Загружает при старте и обновляет по расписанию или при смене поля version.
// random_game_events.image (BYTEA) не запрашивается и не передаётся (§12).
// Если каталог не загрузился — возвращает пустой Catalog; ActionScorer работает без оценки вложений (§14.6).
@Component
@RequiredArgsConstructor
public class CatalogClient {

    private final GameServerProperties properties;

    // TODO: добавить RestClient, кэш в памяти (ConcurrentHashMap или volatile), @Scheduled обновление
    // TODO: добавить заголовок Authorization с межсервисным секретом

    public Catalog getCatalog() {
        // TODO: вернуть кэшированный Catalog; при пустом кэше — попытка загрузить, при неудаче — пустой Catalog
        throw new UnsupportedOperationException("TODO");
    }

    // Принудительная перезагрузка (например, при смене version в ответе сервера)
    public void refresh() {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }
}