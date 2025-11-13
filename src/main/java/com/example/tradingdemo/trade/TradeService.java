package com.example.tradingdemo.trade;

import com.example.tradingdemo.trade.dto.NewTradeRequest;
import com.example.tradingdemo.trade.dto.TradeResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TradeService {

    private static final Logger log = LoggerFactory.getLogger(TradeService.class);

    private final TradeRepository repository;
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final String tradesTopic;

    public TradeService(TradeRepository repository,
                        KafkaTemplate<String, String> kafkaTemplate,
                        @Value("${app.trades-topic}") String tradesTopic) {
        this.repository = repository;
        this.kafkaTemplate = kafkaTemplate;
        this.tradesTopic = tradesTopic;
    }

    @Transactional
    public TradeResponse createTrade(NewTradeRequest req) {
        Trade trade = new Trade(req.getIsin(), req.getQuantity(), req.getPrice());
        Trade saved = repository.save(trade);

        String eventPayload = "TRADE_CREATED id=%d isin=%s qty=%s price=%s"
                .formatted(saved.getId(), saved.getIsin(), saved.getQuantity(), saved.getPrice());

        log.info("Sende Kafka-Event: {}", eventPayload);
        kafkaTemplate.send(tradesTopic, saved.getIsin(), eventPayload);

        return TradeResponse.fromEntity(saved);
    }

    @Transactional(readOnly = true)
    public List<TradeResponse> listTrades(String isin) {
        if (isin == null || isin.isBlank()) {
            return repository.findAll().stream()
                    .map(TradeResponse::fromEntity)
                    .toList();
        }

        return repository.findByIsin(isin).stream()
                .map(TradeResponse::fromEntity)
                .toList();
    }

    public TradeResponse getTradeById(long id) {
        Trade trade = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Trade not found: " + id));

        return TradeResponse.fromEntity(trade);
    }
}
