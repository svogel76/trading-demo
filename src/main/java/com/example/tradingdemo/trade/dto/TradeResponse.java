package com.example.tradingdemo.trade.dto;

import com.example.tradingdemo.trade.Trade;

import java.math.BigDecimal;
import java.time.Instant;

public class TradeResponse {

    private Long id;
    private String isin;
    private BigDecimal quantity;
    private BigDecimal price;
    private Instant createdAt;

    public static TradeResponse fromEntity(Trade trade) {
        TradeResponse resp = new TradeResponse();
        resp.id = trade.getId();
        resp.isin = trade.getIsin();
        resp.quantity = trade.getQuantity();
        resp.price = trade.getPrice();
        resp.createdAt = trade.getCreatedAt();
        return resp;
    }

    public Long getId() {
        return id;
    }

    public String getIsin() {
        return isin;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
