package com.dev.quotation.consumer.service;

import com.dev.quotation.consumer.dto.HistoryDTO;
import com.dev.quotation.consumer.dto.QuoteDTO;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class QuoteSnapshotService {
  private static final String INGESTION_BASE_URL = "http://ingestion:8080";
  private final RestTemplate rest = new RestTemplate();

  public Optional<Map<String, QuoteDTO>> loadSnapshotSafe() {
    try {
      return Optional.ofNullable(
              rest.getForObject(
                      INGESTION_BASE_URL + "/cache/lastquotes",
                      Map.class
              )
      );
    } catch (Exception e) {
      return Optional.empty();
    }
  }

  public Optional<List<HistoryDTO>> loadUsdHistorySafe() {
    try {
      return Optional.ofNullable(
              rest.exchange(
                      INGESTION_BASE_URL + "/cache/history/USD-BRL",
                      HttpMethod.GET,
                      null,
                      new ParameterizedTypeReference<List<HistoryDTO>>() {}
              ).getBody()
      );
    } catch (Exception e) {
      return Optional.empty();
    }
  }
}

