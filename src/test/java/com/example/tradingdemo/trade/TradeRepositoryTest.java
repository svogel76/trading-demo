package com.example.tradingdemo.trade;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.Disabled;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(SpringExtension.class)
@DataJpaTest
@Testcontainers
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Disabled("Requires Docker / Testcontainers; disable temporarily")
class TradeRepositoryTest {

    @Container
    static PostgreSQLContainer<?> postgres =
            new PostgreSQLContainer<>("postgres:16")
                    .withDatabaseName("testdb")
                    .withUsername("test")
                    .withPassword("test");

    @DynamicPropertySource
    static void configureDataSource(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
        registry.add("spring.datasource.driver-class-name", postgres::getDriverClassName);
    }

    @Autowired
    TradeRepository tradeRepository;

    @Test
    void saveAndFindByIsin_works() {
        // Arrange
        Trade t1 = new Trade("DE0001234567", new BigDecimal("10"), new BigDecimal("99.99"));
        Trade t2 = new Trade("DE0001234567", new BigDecimal("20"), new BigDecimal("100.01"));
        Trade tOther = new Trade("US0000000001", new BigDecimal("5"), new BigDecimal("50.00"));

        tradeRepository.save(t1);
        tradeRepository.save(t2);
        tradeRepository.save(tOther);

        // Act
        List<Trade> trades = tradeRepository.findByIsin("DE0001234567");

        // Assert
        assertThat(trades).hasSize(2);
        assertThat(trades)
                .extracting(Trade::getIsin)
                .containsOnly("DE0001234567");
    }
}
