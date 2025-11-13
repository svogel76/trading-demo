package com.example.tradingdemo.trade;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class TradeEventListener {

    private static final Logger log = LoggerFactory.getLogger(TradeEventListener.class);

    @KafkaListener(topics = "${app.trades-topic}", groupId = "trading-demo-listener")
    public void onTradeEvent(String message) {
        log.info("Kafka-Event empfangen: {}", message);
    }
}
