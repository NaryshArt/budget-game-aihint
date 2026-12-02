package org.project.hint.domain;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.Instant;
import java.util.List;

// Лог каждой выданной подсказки (§14.7).
// Используется для: подсчёта лимита (COUNT по session_id+player_id), отладки промпта и наблюдаемости RAG.
// Содержит playerId и sessionId → удаляется по сроку хранения (HintLogCleanupJob) и
// по запросу DELETE /internal/v1/players/{playerId}/data (InternalDataController).
// Индекс на (session_id, player_id) обязателен для быстрого подсчёта лимита (§14.7).
@Data
@Entity
@Table(name = "hint_request_log")
public class HintRequestLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "session_id", nullable = false)
    private String sessionId;

    @Column(name = "player_id", nullable = false)
    private String playerId;

    @Column(name = "recommended_action_key")
    private String recommendedActionKey;   // "<kind>:<id>"

    @Column(name = "recommended_location_id")
    private String recommendedLocationId;  // building_types.title или null

    @Column(nullable = false)
    private String source;                 // "llm" | "rules"

    @Column(name = "llm_latency_ms")
    private Long llmLatencyMs;

    @Column(name = "retrieved_chunk_ids")
    private List<Long> retrievedChunkIds;  // какие фрагменты базы знаний повлияли на ответ

    @Column(name = "llm_agrees_with_top")
    private Boolean llmAgreesWithTop;      // совпадает ли выбор LLM с лучшим ходом по score

    @Column(name = "score_gap_to_best")
    private Double scoreGapToBest;         // разница score между выбором LLM и лучшим ходом

    @Column(name = "state_hash")
    private String stateHash;

    // Снимок состояния и ходов без никнейма и идентификаторов игрока (§12)
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "request_snapshot", columnDefinition = "jsonb")
    private String requestSnapshot;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;
}