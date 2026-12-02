package org.project.hint.repository;

import org.project.hint.domain.HintRequestLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.time.Instant;
import java.util.List;

public interface HintRequestLogRepository extends JpaRepository<HintRequestLog, Long> {

    // Подсчёт подсказок игрока в сессии — основа проверки лимита (§14.7)
    long countBySessionIdAndPlayerId(String sessionId, String playerId);

    // Удаление данных конкретного игрока по запросу сервера (InternalDataController, §14.7)
    @Modifying
    void deleteByPlayerId(String playerId);

    // Удаление старых записей по сроку хранения (HintLogCleanupJob, §14.7)
    @Modifying
    @Query("DELETE FROM HintRequestLog l WHERE l.createdAt < :before")
    void deleteByCreatedAtBefore(Instant before);
}