package com.example.currencyconvert;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController // get
@RequestMapping("/api")
public class CurrencyController {
    String apiKey = System.getenv("API_key");

    private final String api = "https://api.freecurrencyapi.com/v1/latest?apikey=" + apiKey;

    @GetMapping("/rates")
    public String getRates() {
        RestTemplate restTemplate = new RestTemplate();
        return restTemplate.getForObject(api, String.class); // get string

    }

    @GetMapping("/convert")
    public double Convert(String from, String to, double amount) {
        RestTemplate restTemplate = new RestTemplate();
        String response = restTemplate.getForObject(api, String.class);

        org.json.JSONObject json = new org.json.JSONObject(response);
        double entry = json.getJSONObject("data").getDouble(from.toUpperCase());
        double request = json.getJSONObject("data").getDouble(to.toUpperCase());

        return (amount / entry) * request;
    }

}