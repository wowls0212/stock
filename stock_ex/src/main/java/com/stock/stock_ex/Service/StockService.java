package com.stock.stock_ex.Service;

import com.stock.stock_ex.entity.Stock;
import com.stock.stock_ex.Repository.StockRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor // Repository를 자동으로 주입받습니다.
public class StockService {

    private final StockRepository stockRepository;

    // DB에 있는 모든 주식 목록을 가져오는 로직
    @Transactional(readOnly = true)
    public List<Stock> getAllStocks() {
        return stockRepository.findAll();
    }

    // 테스트용 데이터를 저장하는 로직 (필요시 사용)
    @Transactional
    public Stock saveStock(Stock stock) {
        return stockRepository.save(stock);
    }
}