package com.stock.stock_ex;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.stock.stock_ex"}) // 이 줄을 추가해서 전체를 다 훑으라고 명시합니다.
public class StockExApplication {
    public static void main(String[] args) {
        SpringApplication.run(StockExApplication.class, args);
    }
}