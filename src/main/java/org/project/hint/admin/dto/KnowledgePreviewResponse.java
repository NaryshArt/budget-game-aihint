package org.project.hint.admin.dto;

import org.project.hint.rag.RetrievedChunk;

import java.util.List;
import java.util.Set;

// Тестовое состояние → какие теги получила ситуация и какие фрагменты нашлись (с similarity)
public record KnowledgePreviewResponse(
        Set<String> tags,
        List<RetrievedChunk> chunks
) {
}
