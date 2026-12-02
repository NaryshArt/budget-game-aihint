package org.project.hint.rag;

import org.springframework.stereotype.Component;

import java.util.List;

// Используется только при rag.vectors_enabled = true (шаг 10 в §15)
@Component
public class EmbeddingClient {

    // Запрос: один текст, таймаут ~500 мс, ошибка → пустая выдача у Retriever
    // Размерность результата должна совпадать с rag.embedding_dim и vector(N) в схеме
    public float[] embed(String text) {
        // TODO: HTTP-вызов модели эмбеддингов (модель и провайдер не выбраны), префикс query: для e5/bge
        // TODO: ключ только из переменной окружения, нормализация вектора до длины 1
        throw new UnsupportedOperationException("TODO");
    }

    // Индексация: пакет текстов, таймаут ~30 с, ошибка → index_status = FAILED у документа
    public List<float[]> embedBatch(List<String> texts) {
        // TODO: пакетный вызов, префикс passage: для e5/bge, нормализация
        throw new UnsupportedOperationException("TODO");
    }
}
