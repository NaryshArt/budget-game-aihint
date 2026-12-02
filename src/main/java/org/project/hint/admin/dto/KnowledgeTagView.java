package org.project.hint.admin.dto;

public record KnowledgeTagView(
        String code,
        String description,
        double weight,
        boolean active
) {
}
