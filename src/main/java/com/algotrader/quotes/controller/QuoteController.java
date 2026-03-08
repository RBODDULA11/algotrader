package com.algotrader.quotes.controller;

import com.algotrader.quotes.dto.QuoteResponse;
import com.algotrader.quotes.service.QuoteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/quotes")
public class QuoteController {

    private final QuoteService quoteService;

    public QuoteController(QuoteService quoteService) {
        this.quoteService = quoteService;
    }

    @GetMapping
    public ResponseEntity<QuoteResponse> getQuote(@RequestParam("instrument") String instrument) {
        QuoteResponse response = quoteService.getQuote(instrument);
        return ResponseEntity.ok(response);
    }
}

