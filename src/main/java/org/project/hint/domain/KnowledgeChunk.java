package org.project.hint.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

// Фрагмент документа базы знаний (§15).
// Создаётся Chunker'ом: одна мысль = один фрагмент, 300–800 символов, без overlap.
// embedding — производные данные: можно пересчитать из text; NULL не мешает теговому поиску.
// embedding_model хранится рядом с вектором: векторы от разных моделей несравнимы.
// Уникальность: (document_id, ord).
@Data
@Entity
@Table(name = "knowledge_chunk")
public class KnowledgeChunk {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "document_id", nullable = false)
    private Long documentId;

    private Integer ord;          // порядок фрагмента в документе

    @Column(nullable = false, columnDefinition = "text")
    private String text;          // заголовок документа подставлен в начало

    @Column(columnDefinition = "text[]")
    private List<String> tags;    // теги фрагмента (подмножество тегов документа)

    // embedding VECTOR(N) — pgvector; NULL пока rag.vectors_enabled=false
    // TODO: добавить через нативный SQL или pgvector-расширение при включении векторов (шаг 10 §15)
    @Column(name = "embedding_model")
    private String embeddingModel;

    private boolean active;
}