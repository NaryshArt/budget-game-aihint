package org.project.hint.repository;

import org.project.hint.domain.KnowledgeChunk;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface KnowledgeChunkRepository extends JpaRepository<KnowledgeChunk, Long> {

    List<KnowledgeChunk> findByDocumentIdAndActiveTrue(Long documentId);

    // Теговый поиск вынесен в нативный SQL в TagRetriever (§15, раздел «Поиск по тегам»)
}