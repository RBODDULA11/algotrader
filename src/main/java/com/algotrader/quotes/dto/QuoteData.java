package com.algotrader.quotes.dto;

import lombok.Data;

@Data
public class QuoteData {
    private Long instrumentToken;
    private Double lastPrice;
    private Ohlc ohlc;
}

