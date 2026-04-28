package com.stock.stock_ex.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity // 이 클래스가 DB 테이블과 매핑됨을 알림
@Getter // Lombok: getter 메서드 자동 생성
@NoArgsConstructor // Lombok: 기본 생성자 자동 생성
public class Stock {

    @Id // 기본키(PK) 설정
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 번호 자동 증가 (PostgreSQL SERIAL)
    private Long id;

    @Column(nullable = false)
    private String stockCode; // 종목코드 (예: 005930)

    @Column(nullable = false)
    private String stockName; // 종목명 (예: 삼성전자)

    private Long currentPrice; // 현재가

    // 데이터를 넣을 때 사용할 생성자
    public Stock(String stockCode, String stockName, Long currentPrice) {
        this.stockCode = stockCode;
        this.stockName = stockName;
        this.currentPrice = currentPrice;
    }
}