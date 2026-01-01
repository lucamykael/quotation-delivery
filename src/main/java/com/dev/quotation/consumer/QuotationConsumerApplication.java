package com.dev.quotation.consumer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class QuotationConsumerApplication {

  public static void main(String[] args) {
    SpringApplication.run(QuotationConsumerApplication.class, args);
  }

}
