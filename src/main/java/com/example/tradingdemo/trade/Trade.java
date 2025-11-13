package com.example.tradingdemo.trade;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "trades")
public class Trade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 12)
    private String isin;

    @Column(nullable = false)
    private BigDecimal quantity;

    @Column(nullable = false)
    private BigDecimal price;

    @Column(nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    protected Trade() {
        // JPA
    }

    public Trade(String isin, BigDecimal quantity, BigDecimal price) {
        this.isin = isin;
        this.quantity = quantity;
        this.price = price;
    }

    public Long getId() { return id; }

    public String getIsin() { return isin; }

    public BigDecimal getQuantity() { return quantity; }

    public BigDecimal getPrice() { return price; }

    public Instant getCreatedAt() { return createdAt; }
}
