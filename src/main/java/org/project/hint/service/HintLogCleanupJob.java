package org.project.hint.service;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

// Фоновая задача удаления устаревших записей лога подсказок (§14.7).
// Удаляет записи старше TTL, согласованного с сервером игры [TBD: срок хранения].
// Дополняет InternalDataController: тот удаляет по игроку, этот — по возрасту.
@Component
@RequiredArgsConstructor
public class HintLogCleanupJob {

    // TODO: инжектировать HintRequestLogRepository и SettingsService

    @Scheduled(cron = "0 0 3 * * *") // ежедневно в 3:00; интервал вынести в настройки
    public void cleanup() {
        // TODO: Instant cutoff = Instant.now().minus(settingsService.getHintLogRetentionDays(), DAYS);
        //       hintRequestLogRepository.deleteByCreatedAtBefore(cutoff);
        throw new UnsupportedOperationException("TODO");
    }
}