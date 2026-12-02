package org.project.hint.service;

import org.springframework.stereotype.Service;

@Service
public class SettingsService {

    // TODO: при наличии БД — читать из таблицы setting, кэшировать в памяти
    // TODO: пока настройки живут в application.yml через LlmProperties

    public boolean isLlmEnabled() {
        // TODO: аварийный выключатель
        return true;
    }

    public int getHintLimit() {
        // TODO
        return 10;
    }

    public double getScorerWeight(String key) {
        // TODO: веса для ActionScorer
        return 1.0;
    }

    // --- RAG ---

    public boolean isRagEnabled() {
        // TODO: аварийный выключатель RAG (rag.enabled)
        return true;
    }

    public boolean isVectorsEnabled() {
        // TODO: rag.vectors_enabled — выбор HybridRetriever вместо TagRetriever
        return false;
    }

    public int getRagTopK() {
        // TODO: rag.top_k
        return 4;
    }

    public int getRagMaxCharsPerChunk() {
        // TODO: rag.max_chars_per_chunk
        return 800;
    }

    public int getRagMaxTotalChars() {
        // TODO: rag.max_total_chars
        return 3000;
    }

    public double getRagMinSimilarity() {
        // TODO: rag.min_similarity (только для векторов)
        return 0.3;
    }

    public String getEmbeddingModel() {
        // TODO: rag.embedding_model
        return "";
    }

    public int getEmbeddingDim() {
        // TODO: rag.embedding_dim
        return 1024;
    }

    public int getRagOverrideTopN() {
        // TODO: rag.override_top_n — выбор модели обязан быть в top-N по score
        return 3;
    }

    public void set(String key, String value, String updatedBy) {
        // TODO: валидация диапазона, сохранение, запись в audit_log
        throw new UnsupportedOperationException("TODO");
    }
}
