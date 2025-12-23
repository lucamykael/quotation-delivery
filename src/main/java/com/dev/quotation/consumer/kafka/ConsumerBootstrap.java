package com.dev.quotation.consumer.kafka;

import com.dev.quotation.consumer.service.QuoteSnapshotService;
import com.dev.quotation.consumer.service.SseQuoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ConsumerBootstrap {

  private final QuoteSnapshotService snapshotService;
  private final SseQuoteService sseService;

  @EventListener(ApplicationReadyEvent.class)
  public void init() {
    snapshotService.loadSnapshotSafe()
            .ifPresent(sseService::loadInitialState);
  }
}
