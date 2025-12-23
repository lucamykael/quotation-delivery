package com.dev.quotation.consumer.kafka;

import com.dev.quotation.consumer.dto.QuoteDTO;
import com.dev.quotation.consumer.service.SseQuoteService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class QuoteConsumer {

  private final SseQuoteService sseQuoteService;
  private final ObjectMapper mapper = new ObjectMapper();

  @KafkaListener(topics = "quotes.updated", containerFactory = "kafkaListenerContainerFactory")
  public void consume(String message) throws Exception {
    QuoteDTO dto = mapper.readValue(message, QuoteDTO.class);
    sseQuoteService.onQuoteUpdate(dto);
  }
}
