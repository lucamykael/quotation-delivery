package com.dev.quotation.consumer.controller;

import com.dev.quotation.consumer.dto.QuoteDTO;
import com.dev.quotation.consumer.service.SseQuoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class QuoteController {

  private final SseQuoteService service;

  @GetMapping("/quotes/stream")
  public SseEmitter stream() {
    return service.register();
  }

  @GetMapping("/quotes/snapshot")
  public Map<String, QuoteDTO> snapshot() {
    return service.snapshot();
  }

}
