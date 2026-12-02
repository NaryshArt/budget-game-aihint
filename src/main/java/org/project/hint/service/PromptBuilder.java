package org.project.hint.service;

import lombok.RequiredArgsConstructor;
import org.project.hint.model.ScoredAction;
import org.project.hint.model.SessionState;
import org.project.hint.rag.RetrievedChunk;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class PromptBuilder {

    private final PromptService promptService;
    private final SettingsService settingsService;

    // Собирает промпт для LLM (§8):
    //   системная часть — активная версия из promptService
    //   пользовательская часть — три секции:
    //     [1] «Справочные знания» (chunks, если непусто): дедупликация по id,
    //         не более 2 фрагментов от одного документа,
    //         лимиты rag.max_chars_per_chunk и rag.max_total_chars из settingsService (§15)
    //     [2] «Состояние игрока» — stats, job, currentEvent в JSON (без playerId, sessionId, никнейма — §12)
    //     [3] «Ходы с оценками» — scoredActions в JSON
    // currentLocationId нужен только для текста объяснения, на выбор хода не влияет (§4).
    public String build(SessionState state, String currentLocationId,
                        List<ScoredAction> scoredActions, List<RetrievedChunk> chunks) {
        // TODO: взять активный промпт из promptService.getActivePrompt()
        // TODO: сериализовать через ObjectMapper
        throw new UnsupportedOperationException("TODO");
    }
}
