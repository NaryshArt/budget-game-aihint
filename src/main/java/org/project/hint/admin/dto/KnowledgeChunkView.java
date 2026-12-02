package org.project.hint.admin.dto;

import java.util.List;

// Как нарезался документ: главный инструмент отладки Chunker
public record KnowledgeChunkView(
        Long id,
        int ord,
        String text,
        List<String> tags,
        boolean hasEmbedding,
        boolean active
) {
}
