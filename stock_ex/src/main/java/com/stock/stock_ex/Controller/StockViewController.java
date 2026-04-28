package com.stock.stock_ex.Controller;

import com.stock.stock_ex.Service.StockService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class StockViewController {

    private final StockService stockService;

    @GetMapping("/") // 브라우저에서 http://localhost:8085 접속 시 실행
    public String main(Model model) {
        // 1. DB에서 모든 주식 데이터를 가져옵니다.
        var stocks = stockService.getAllStocks();
        
        // 2. HTML(index.html)로 데이터를 전달합니다.
        model.addAttribute("stocks", stocks);
        
        // 3. templates/index.html 파일을 보여줍니다.
        return "main";
    }
}