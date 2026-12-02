package org.project.hint.repository;

import org.project.hint.domain.KnowledgeDocument;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface KnowledgeDocumentRepository extends JpaRepository<KnowledgeDocument, Long> {

    List<KnowledgeDocument> findByActiveTrue();

    Optional<KnowledgeDocument> findBySourceHash(String sourceHash);
}