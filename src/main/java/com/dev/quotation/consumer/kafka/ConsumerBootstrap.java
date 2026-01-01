package com.dev.quotation.consumer.kafka;

import com.dev.quotation.consumer.service.QuoteSnapshotService;
import com.dev.quotation.consumer.service.SseQuoteService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class ConsumerBootstrap {

  private final QuoteSnapshotService snapshotService;
  private final SseQuoteService sseService;

  private volatile boolean snapshotLoaded = false;
  private volatile boolean historyLoaded = false;


  @Scheduled(fixedDelay = 5000)
  public void init() {
//    snapshotService.loadSnapshotSafe()
//            .ifPresent(sseService::loadInitialState);

//    snapshotService.loadUsdHistorySafe()
//            .ifPresent(history -> {
//                      log.info("History bootstrap loaded: {}", history.size());
//                      sseService.loadHistory("USD-BRL", history);
//                    }
//            );

    if (!snapshotLoaded) {
      snapshotService.loadSnapshotSafe()
              .ifPresent(snapshot -> {
                log.info("Snapshot bootstrap loaded: {}", snapshot.size());
                sseService.loadInitialState(snapshot);
                snapshotLoaded = true;
              });
    }

    if (!historyLoaded) {
      snapshotService.loadUsdHistorySafe()
              .filter(list -> !list.isEmpty())
              .ifPresent(history -> {
                log.info("History bootstrap loaded: {}", history.size());
                sseService.loadHistory("USD-BRL", history);
                historyLoaded = true;
              });
    }

    if (snapshotLoaded && historyLoaded) {
      log.info("Bootstrap completed. Stopping scheduler.");
    }
  }
}
