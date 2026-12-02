package org.project.hint.repository;

import org.project.hint.domain.KnowledgeTag;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface KnowledgeTagRepository extends JpaRepository<KnowledgeTag, String> {

    List<KnowledgeTag> findByActiveTrue();
}