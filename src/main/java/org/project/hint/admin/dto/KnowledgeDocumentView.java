package org.project.hint.admin.dto;

import java.time.Instant;
import java.util.List;

// Документ базы знаний в ответах админки; source_text не отдаётся в списке
public record KnowledgeDocumentView(
        Long id,
        String title,
        String language,
        List<String> tags,
        int version,
        boolean active,
        String indexStatus,
        Instant createdAt,
        String createdBy
) {
}
