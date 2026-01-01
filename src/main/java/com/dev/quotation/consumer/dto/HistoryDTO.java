package com.dev.quotation.consumer.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record HistoryDTO(
        String bid,
        String ask,
        String high,
        String low,
        String varBid,
        String pctChange,
        String timestamp,
        String create_date) {
}
