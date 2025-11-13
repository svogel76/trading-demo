package com.example.tradingdemo.trade;

import com.example.tradingdemo.trade.dto.NewTradeRequest;
import com.example.tradingdemo.trade.dto.TradeResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Reiner Unit-Test ohne Spring-Context.
 */
@ExtendWith(MockitoExtension.class)
class TradeServiceTest {

    @Mock
    TradeRepository repository;

    @Mock
    KafkaTemplate<String, String> kafkaTemplate;

    @Captor
    ArgumentCaptor<String> kafkaMessageCaptor;

    @InjectMocks
    TradeService tradeService;

    @BeforeEach
    void setUp() {
        // tradesTopic wird in der echten App über @Value injiziert.
        // Im Test setzen wir es einfach per Reflection, um den Konstruktor nicht ändern zu müssen.
        // Alternativ könntest du einen expliziten Test-Konstruktor bauen.
        TestUtils.setField(tradeService, "tradesTopic", "trades-test");
    }

    @Test
    void createTrade_speichertEntityUndSendetKafkaEvent() {
        // Arrange
        NewTradeRequest req = new NewTradeRequest();
        req.setIsin("DE0001234567");
        req.setQuantity(new BigDecimal("100.5"));
        req.setPrice(new BigDecimal("99.95"));

        Trade saved = new Trade(req.getIsin(), req.getQuantity(), req.getPrice());
        // "simulierte" DB-ID
        TestUtils.setField(saved, "id", 42L);

        when(repository.save(any(Trade.class))).thenReturn(saved);

        // Act
        TradeResponse response = tradeService.createTrade(req);

        // Assert: Repository benutzt
        verify(repository, times(1)).save(any(Trade.class));

        // Assert: Kafka Event gesendet
        verify(kafkaTemplate).send(eq("trades-test"), eq("DE0001234567"), kafkaMessageCaptor.capture());
        String msg = kafkaMessageCaptor.getValue();
        assertThat(msg).contains("TRADE_CREATED").contains("DE0001234567");

        // Assert: Response
        assertThat(response.getId()).isEqualTo(42L);
        assertThat(response.getIsin()).isEqualTo("DE0001234567");
        assertThat(response.getQuantity()).isEqualByComparingTo("100.5");
        assertThat(response.getPrice()).isEqualByComparingTo("99.95");
    }
}
