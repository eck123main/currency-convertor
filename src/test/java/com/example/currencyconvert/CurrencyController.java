package com.example.currencyconvert;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api")
public class CurrencyController {

    private final String API_URL = "https://api.freecurrencyapi.com/v1/latest?apikey=fca_live_BgFM4diIz3JEksKvtQiVMgGjfvanIAyEAuq2y5oW";

    @GetMapping("/rates")
    public String getRates() {
        RestTemplate restTemplate = new RestTemplate();
        return restTemplate.getForObject(API_URL, String.class);
    }
}
