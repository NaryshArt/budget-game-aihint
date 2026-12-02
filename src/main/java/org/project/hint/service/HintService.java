package org.project.hint.service;

import lombok.RequiredArgsConstructor;
import org.project.hint.api.dto.HintRequest;
import org.project.hint.api.dto.HintResponse;
import org.project.hint.client.CatalogClient;
import org.project.hint.client.SessionStateClient;
import org.project.hint.exception.TooManyHintsException;
import org.project.hint.llm.LlmClient;
import org.project.hint.llm.LlmChoice;
import org.project.hint.model.Catalog;
import org.project.hint.model.ScoredAction;
import org.project.hint.model.SessionState;
import org.project.hint.rag.HybridRetriever;
import org.project.hint.rag.RetrievedChunk;
import org.project.hint.rag.Retriever;
import org.project.hint.rag.SituationAnalyzer;
import org.project.hint.rag.TagRetriever;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

// Оркестратор подсказки (§3, §6).
// Порядок: лимит → состояние → каталог → оценка ходов → RAG → промпт → LLM → проверка → лог → ответ.
// Любой сбой на шагах LLM/RAG: запасной вариант по правилам (source="rules"), клиент получает 200.
@Service
@RequiredArgsConstructor
public class HintService {

    private final SessionStateClient sessionStateClient;
    private final CatalogClient catalogClient;
    private final ActionScorer actionScorer;
    private final PromptBuilder promptBuilder;
    private final LlmClient llmClient;
    private final SettingsService settingsService;
    private final SituationAnalyzer situationAnalyzer;
    private final TagRetriever tagRetriever;
    private final HybridRetriever hybridRetriever;

    // TODO: добавить HintRequestLogRepository после появления domain/HintRequestLog

    public HintResponse getHint(HintRequest request, String playerId) {
        checkHintLimit(request.getSessionId(), playerId);

        // TODO: получить state через sessionStateClient.getState(sessionId, playerId)
        //       (в режиме request брать из request.getState())
        SessionState state = null; // TODO

        Catalog catalog = catalogClient.getCatalog();
        List<ScoredAction> scoredActions = actionScorer.score(state, catalog);

        if (!settingsService.isLlmEnabled()) {
            return fallback(scoredActions, state);
        }

        List<RetrievedChunk> chunks = retrieveChunks(state, catalog);

        try {
            String prompt = promptBuilder.build(state, request.getCurrentLocationId(), scoredActions, chunks);
            List<String> allowedIds = scoredActions.stream()
                    .map(sa -> sa.getAction().getId()).toList();

            LlmChoice choice = llmClient.call(prompt, allowedIds);
            validateActionId(choice.getActionId(), allowedIds);
            // TODO: проверка отрыва — actionId обязан быть в top-N по score (rag.override_top_n),
            //       иначе fallback; включить вместе с реальными формулами ActionScorer (§15)

            String locationId = resolveLocationId(choice.getActionId(), scoredActions);
            // TODO: записать в hint_request_log (§14.7)
            return new HintResponse(locationId, choice.getActionId(), choice.getReason(), "llm");
        } catch (Exception e) {
            return fallback(scoredActions, state);
        }
    }

    // Фрагменты знаний по ситуации; пустая выдача и сбой поиска — валидный сценарий (§15)
    private List<RetrievedChunk> retrieveChunks(SessionState state, Catalog catalog) {
        if (!settingsService.isRagEnabled()) return List.of();
        try {
            Set<String> tags = situationAnalyzer.analyze(state, catalog);
            // TODO: добавить QueryBuilder для hybridRetriever
            return retriever().retrieve(tags, null, settingsService.getRagTopK());
        } catch (Exception e) {
            // TODO: залогировать
            return List.of();
        }
    }

    // Выбор ретривера на каждый запрос, чтобы rag.vectors_enabled переключался без перезапуска
    private Retriever retriever() {
        return settingsService.isVectorsEnabled() ? hybridRetriever : tagRetriever;
    }

    private void checkHintLimit(String sessionId, String playerId) {
        // TODO: COUNT(*) FROM hint_request_log WHERE session_id=? AND player_id=? (§14.7)
        //       Сейчас заглушка — лимит не проверяется
        int limit = settingsService.getHintLimit();
        // throw new TooManyHintsException(sessionId) если превышен
    }

    private void validateActionId(String actionId, List<String> allowedIds) {
        if (!allowedIds.contains(actionId)) {
            throw new IllegalStateException("LLM returned unknown actionId: " + actionId);
        }
    }

    // locationId берётся из выбранного хода, никогда из ответа модели (§4)
    private String resolveLocationId(String actionId, List<ScoredAction> scoredActions) {
        return scoredActions.stream()
                .map(ScoredAction::getAction)
                .filter(a -> a.getId().equals(actionId))
                .map(a -> a.getLocationId())
                .findFirst()
                .orElse(null);
    }

    private HintResponse fallback(List<ScoredAction> scoredActions, SessionState state) {
        ScoredAction best = actionScorer.bestByScore(scoredActions);
        String locationId = best.getAction().getLocationId();
        return new HintResponse(locationId, best.getAction().getId(), null, "rules");
    }
}
