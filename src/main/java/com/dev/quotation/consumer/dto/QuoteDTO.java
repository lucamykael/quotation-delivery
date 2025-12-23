package com.dev.quotation.consumer.dto;

import lombok.Data;

@Data
public class QuoteDTO {
  private String code;
  private String codein;
  private String name;
  private String high;
  private String low;
  private String varBid;
  private String pctChange;
  private String bid;
  private String ask;
  private String timestamp;
}
