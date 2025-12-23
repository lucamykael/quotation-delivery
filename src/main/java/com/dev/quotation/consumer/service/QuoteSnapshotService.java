package com.dev.quotation.consumer.service;

import com.dev.quotation.consumer.dto.QuoteDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;
import java.util.Optional;

@Service
public class QuoteSnapshotService {

  private final RestTemplate rest = new RestTemplate();

  public Optional<Map<String, QuoteDTO>> loadSnapshotSafe() {
    try {
      return Optional.ofNullable(
              rest.getForObject(
                      "http://localhost:8081/cache/lastquotes",
                      Map.class
              )
      );
    } catch (Exception e) {
      return Optional.empty();
    }
  }
}

