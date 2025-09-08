package com.example.cryptotracker.controller;

import com.example.cryptotracker.model.CryptoPrice;
import com.example.cryptotracker.service.CryptoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class CryptoController {

    private final CryptoService cryptoService;

    public CryptoController(CryptoService cryptoService) {
        this.cryptoService = cryptoService;
    }

    // JSON endpoint (Postman ile test edebilirsin)
    @GetMapping("/api/prices")
    @ResponseBody
    public List<CryptoPrice> getPrices(@RequestParam List<String> coins) {
        return cryptoService.getPrices(coins);
    }

    // HTML sayfası (tarayıcıdan göreceksin)
    @GetMapping("/")
    public String home(Model model) {
        List<String> coins = List.of("bitcoin", "ethereum", "dogecoin");
        List<CryptoPrice> prices = cryptoService.getPrices(coins);
        model.addAttribute("prices", prices);
        return "index";
    }
}