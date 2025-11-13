package com.example.tradingdemo.trade;

import com.example.tradingdemo.trade.dto.NewTradeRequest;
import com.example.tradingdemo.trade.dto.TradeResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trades")
public class TradeController {

    private final TradeService service;

    public TradeController(TradeService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TradeResponse create(@Valid @RequestBody NewTradeRequest request) {
        return service.createTrade(request);
    }

    @GetMapping
    public List<TradeResponse> list(@RequestParam(required = false) String isin) {
        return service.listTrades(isin);
    }

    @GetMapping("/{id}")
    public TradeResponse getTradeById(@PathVariable long id) {
        return service.getTradeById(id);
    }
}
