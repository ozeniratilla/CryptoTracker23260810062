package com.example.cryptotracker.model;

public class CryptoPrice {
    private String name;
    private double usd;

    public CryptoPrice(String name, double usd) {
        this.name = name;
        this.usd = usd;
    }

    public String getName() {
        return name;
    }

    public double getUsd() {
        return usd;
    }
}
