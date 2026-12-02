package org.project.hint.rag;

import org.project.hint.model.SessionState;
import org.springframework.stereotype.Component;

// Нужен только при rag.vectors_enabled=true (шаг 10 в §15 — делать последним).
// TagRetriever игнорирует queryText и не использует этот класс.
@Component
public class QueryBuilder {

    // Состояние → короткий текст для векторного поиска (§15).
    // Пример: «У игрока 200 монет, образование 5, счастье 20, осталось работы на …»
    public String build(SessionState state) {
        // TODO: реализовать вместе с HybridRetriever (шаг 10)
        throw new UnsupportedOperationException("TODO");
    }
}
