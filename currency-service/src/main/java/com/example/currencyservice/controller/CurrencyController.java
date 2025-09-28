package com.example.currencyservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@RestController
public class CurrencyController {

    // Taxas de câmbio simuladas
    private final Map<String, BigDecimal> exchangeRates = new HashMap<>();

    public CurrencyController() {
        exchangeRates.put("USD", BigDecimal.ONE);
        exchangeRates.put("EUR", new BigDecimal("0.85"));
        exchangeRates.put("BRL", new BigDecimal("5.20"));
        exchangeRates.put("GBP", new BigDecimal("0.73"));
        exchangeRates.put("JPY", new BigDecimal("110.00"));
    }

    @GetMapping("/currency-exchange/from/{from}/to/{to}")
    public Map<String, Object> getExchangeRate(
            @PathVariable String from,
            @PathVariable String to) {
        
        BigDecimal fromRate = exchangeRates.get(from.toUpperCase());
        BigDecimal toRate = exchangeRates.get(to.toUpperCase());
        
        if (fromRate == null || toRate == null) {
            throw new RuntimeException("Moeda não suportada: " + from + " ou " + to);
        }
        
        BigDecimal conversionMultiple = toRate.divide(fromRate, 4, BigDecimal.ROUND_HALF_UP);
        
        Map<String, Object> response = new HashMap<>();
        response.put("from", from.toUpperCase());
        response.put("to", to.toUpperCase());
        response.put("conversionMultiple", conversionMultiple);
        response.put("environment", "Development");
        
        return response;
    }

    @GetMapping("/")
    public String home() {
        return "Currency Service está funcionando! Acesse /currency-exchange/from/{from}/to/{to} para conversão.";
    }
}
