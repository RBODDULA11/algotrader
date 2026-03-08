package com.algotrader.quotes.dto;

import java.util.Map;
import lombok.Data;

@Data
public class QuoteResponse {
    private String status;
    /**
     * Zerodha returns a map keyed by instrument identifier (e.g. NSE:RELIANCE or token).
     */
    private Map<String, QuoteData> data;
}

