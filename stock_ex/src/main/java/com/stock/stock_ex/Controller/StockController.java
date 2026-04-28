package com.stock.stock_ex.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Arrays;
import java.util.List;

@RestController
public class StockController {

    @GetMapping("/api/stocks")
    public List<String> getStockList() {
        // 우선은 DB 대신 가짜 데이터를 돌려줘볼게요!
        return Arrays.asList("삼성전자", "SK하이닉스", "애플", "테슬라");
    }
}