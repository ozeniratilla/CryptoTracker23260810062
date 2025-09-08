package com.example.cryptotracker.service;

import com.example.cryptotracker.model.CryptoPrice;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class CryptoService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final String API_URL = "https://api.coingecko.com/api/v3/simple/price";

    public List<CryptoPrice> getPrices(List<String> coins) {
        String ids = String.join(",", coins);
        String url = API_URL + "?ids=" + ids + "&vs_currencies=usd";

        Map<String, Map<String, Object>> response =
                restTemplate.getForObject(url, Map.class);

        List<CryptoPrice> result = new ArrayList<>();
        if (response != null) {
            for (String coin : response.keySet()) {
                Object usdObj = response.get(coin).get("usd");
                double usd = usdObj instanceof Integer
                        ? ((Integer) usdObj).doubleValue()
                        : (Double) usdObj;
                result.add(new CryptoPrice(coin, usd));
            }
        }
        return result;
    }
}