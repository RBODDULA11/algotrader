package com.algotrader.quotes.service;

import com.algotrader.quotes.dto.QuoteResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

@Service
public class QuoteService {

    private final RestTemplate restTemplate;
    private final String apiKey;
    private final String accessToken;
    private final String baseUrl;

    public QuoteService(RestTemplate restTemplate,
                        @Value("${zerodha.api.key}") String apiKey,
                        @Value("${zerodha.access.token}") String accessToken,
                        @Value("${zerodha.base.url}") String baseUrl) {
        this.restTemplate = restTemplate;
        this.apiKey = apiKey;
        this.accessToken = accessToken;
        this.baseUrl = baseUrl;
    }

    public QuoteResponse getQuote(String instrument) {
        String url = baseUrl + "/quote?i=" + instrument;

        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Kite-Version", "3");
        headers.set("Authorization", "token " + apiKey + ":" + accessToken);

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        try {
            ResponseEntity<QuoteResponse> response = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    entity,
                    QuoteResponse.class
            );
            return response.getBody();
        } catch (HttpClientErrorException e) {
            if (e.getStatusCode() == HttpStatus.UNAUTHORIZED || e.getStatusCode() == HttpStatus.FORBIDDEN) {
                throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Authentication with Zerodha failed");
            } else if (e.getStatusCode().is4xxClientError()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid instrument or request");
            }
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error calling Zerodha API");
        }
    }
}

