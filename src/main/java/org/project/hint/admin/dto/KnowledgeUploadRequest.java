package org.project.hint.admin.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class KnowledgeUploadRequest {

    @NotBlank
    private String title;

    // TODO: лимит размера текста
    @NotBlank
    private String text;

    // TODO: только язык из списка допустимых
    @NotBlank
    private String language;

    // TODO: только теги из словаря knowledge_tag
    @NotEmpty
    private List<String> tags;
}
