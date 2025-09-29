package com.example.backend;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import java.util.*;

@RestController
@RequestMapping("/stocks")
public class StockController {

    private final RestTemplate restTemplate = new RestTemplate();

    @GetMapping("/recommendations")
    public List<Map<String, String>> getRecommendations() {
        String url = "https://query1.finance.yahoo.com/v7/finance/quote?symbols=AAPL,MSFT,GOOG";
        Map<String, Object> response = restTemplate.getForObject(url, Map.class);

        List<Map<String, String>> result = new ArrayList<>();
        List<Map<String, Object>> quotes =
            (List<Map<String, Object>>)((Map)response.get("quoteResponse")).get("result");

        for (Map<String, Object> stock : quotes) {
            String symbol = (String) stock.get("symbol");
            double price = ((Number) stock.get("regularMarketPrice")).doubleValue();
            double changePercent = ((Number) stock.get("regularMarketChangePercent")).doubleValue();

            String advice;
            if (changePercent >= 5.0) advice = "SELL";
            else if (changePercent <= -5.0) advice = "BUY";
            else advice = "HOLD";

            result.add(Map.of(
                "symbol", symbol,
                "price", String.valueOf(price),
                "advice", advice
            ));
        }

        return result;
    }
}
