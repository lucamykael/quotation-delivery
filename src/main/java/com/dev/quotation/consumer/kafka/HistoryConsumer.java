package com.dev.quotation.consumer.kafka;

import com.dev.quotation.consumer.dto.HistoryDTO;
import com.dev.quotation.consumer.service.SseQuoteService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class HistoryConsumer {

  private final ObjectMapper objectMapper = new ObjectMapper();
  private final SseQuoteService sseQuoteService;

  @KafkaListener(topics = "quotes.history", containerFactory = "kafkaListenerContainerFactory")
  public void consumeHistory(String message) throws Exception {
    HistoryDTO dto = objectMapper.readValue(message, HistoryDTO.class);
    sseQuoteService.sendHistory(dto);
  }
}
