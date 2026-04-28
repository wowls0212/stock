package com.stock.stock_ex.Repository;

import com.stock.stock_ex.entity.Stock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StockRepository extends JpaRepository<Stock, Long> {
    // JpaRepository를 상속받는 것만으로 저장, 조회 기능이 자동으로 생깁니다!
}