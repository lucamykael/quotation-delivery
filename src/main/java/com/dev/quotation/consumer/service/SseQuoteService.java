package com.dev.quotation.consumer.service;

import com.dev.quotation.consumer.dto.HistoryDTO;
import com.dev.quotation.consumer.dto.QuoteDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
@RequiredArgsConstructor
public class SseQuoteService {

  private final List<SseEmitter> emitters = new CopyOnWriteArrayList<>();
  private final Map<String, QuoteDTO> state = new ConcurrentHashMap<>();
  private final Map<String, List<HistoryDTO>> history = new ConcurrentHashMap<>();

  public void loadInitialState(Map<String, QuoteDTO> snapshot) {
    state.clear();
    state.putAll(snapshot);
  }

  public Map<String, QuoteDTO> snapshot() {
    return new LinkedHashMap<>(state);
  }

  public Map<String, List<HistoryDTO>> getHistory() {
    return new LinkedHashMap<>(history);
  }

  public void onQuoteUpdate(QuoteDTO quote) {
    String key = quote.getCode() + "-" + quote.getCodein();
    state.put(key, quote);

    for (SseEmitter emitter : emitters) {
      try {
        emitter.send(quote);
      } catch (IOException e) {
        emitters.remove(emitter);
      }
    }
  }

  public SseEmitter register() {
    SseEmitter emitter = new SseEmitter(Long.MAX_VALUE);
    emitters.add(emitter);

    try {
      emitter.send(Map.of(
              "quotes", state,
              "history", history
      ));
    } catch (IOException e) {
      emitters.remove(emitter);
      return emitter;
    }

    emitter.onCompletion(() -> emitters.remove(emitter));
    emitter.onTimeout(() -> emitters.remove(emitter));
    emitter.onError(e -> emitters.remove(emitter));

    return emitter;
  }

  public void sendHistory(HistoryDTO dto) {
    history.put(
            "USD-BRL",
            List.of(dto)
    );
  }

  public void loadHistory(String pair, List<HistoryDTO> list) {
    history.put(pair, new CopyOnWriteArrayList<>(list));
  }

  private void broadcast() {
    for (SseEmitter emitter : emitters) {
      try {
        emitter.send(Map.of(
                "quotes", state,
                "history", history
        ));
      } catch (IOException e) {
        emitters.remove(emitter);
      }
    }
  }
}
