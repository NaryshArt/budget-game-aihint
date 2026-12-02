package org.project.hint.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.time.Instant;
import java.util.List;

// Документ базы знаний (§15).
// Версионируется как промпт: правка = новая строка, старая active=false, вместо удаления — деактивация.
// source_text хранится обязательно: при смене Chunker фрагменты пересобираются без повторной загрузки.
// source_hash защищает от повторной загрузки того же текста.
@Data
@Entity
@Table(name = "knowledge_document")
public class KnowledgeDocument {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, length = 10)
    private String language;     // например "ru"

    @Column(name = "source_text", nullable = false, columnDefinition = "text")
    private String sourceText;

    @Column(name = "source_hash", nullable = false)
    private String sourceHash;   // SHA-256 от sourceText

    @Column(columnDefinition = "text[]")
    private List<String> tags;   // только коды из knowledge_tag

    private Integer version;

    @Column(name = "supersedes_id")
    private Long supersedesId;   // id предыдущей версии

    private boolean active;

    @Column(name = "index_status")
    private String indexStatus;  // PENDING | INDEXED | FAILED (для эмбеддингов)

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "created_by")
    private String createdBy;
}