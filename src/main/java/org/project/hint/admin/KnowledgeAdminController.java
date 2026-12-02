package org.project.hint.admin;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.project.hint.admin.dto.KnowledgeChunkView;
import org.project.hint.admin.dto.KnowledgeDocumentView;
import org.project.hint.admin.dto.KnowledgePreviewResponse;
import org.project.hint.admin.dto.KnowledgeTagView;
import org.project.hint.admin.dto.KnowledgeUploadRequest;
import org.project.hint.api.dto.HintRequest;
import org.project.hint.rag.KnowledgeIngestionService;
import org.project.hint.rag.SituationAnalyzer;
import org.project.hint.rag.TagRetriever;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// База знаний (§15): все изменения пишутся в audit_log
@RestController
@RequestMapping("/api/v1/admin/knowledge")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class KnowledgeAdminController {

    private final KnowledgeIngestionService ingestionService;
    private final SituationAnalyzer situationAnalyzer;
    private final TagRetriever tagRetriever;

    @GetMapping
    public ResponseEntity<List<KnowledgeDocumentView>> listDocuments() {
        return null; // TODO: список активных документов
    }

    @PostMapping
    public ResponseEntity<KnowledgeDocumentView> uploadDocument(@Valid @RequestBody KnowledgeUploadRequest request) {
        return null; // TODO: 202 Accepted + index_status, индексация асинхронно
    }

    @GetMapping("/{id}/chunks")
    public ResponseEntity<List<KnowledgeChunkView>> getChunks(@PathVariable Long id) {
        return null; // TODO: как нарезался документ
    }

    @PostMapping("/{id}/deactivate")
    public ResponseEntity<Void> deactivateDocument(@PathVariable Long id) {
        return null; // TODO: выключить без удаления
    }

    @PostMapping("/reindex")
    public ResponseEntity<Void> reindex() {
        return null; // TODO: пересчёт эмбеддингов (при смене модели), 202 Accepted
    }

    @GetMapping("/tags")
    public ResponseEntity<List<KnowledgeTagView>> listTags() {
        return null; // TODO: словарь тегов
    }

    @PostMapping("/preview")
    public ResponseEntity<KnowledgePreviewResponse> preview(@Valid @RequestBody HintRequest testState) {
        return null; // TODO: тестовое состояние → теги ситуации и найденные фрагменты
    }
}
