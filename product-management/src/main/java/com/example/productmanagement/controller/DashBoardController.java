package com.example.productmanagement.controller;

import com.example.productmanagement.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.math.BigDecimal;
import java.util.List;

@Controller
@RequestMapping("/dashboard")
public class DashBoardController {

    private final ProductService productService;

    @Autowired
    public DashBoardController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public String showDashboard(Model model) {
        
        List<String> categories = productService.findAllCategories();
        
        int LOW_STOCK_THRESHOLD = 10; 

        BigDecimal totalValue = productService.calculateTotalInventoryValue();
        
        BigDecimal averagePrice = productService.calculateAverageProductPrice();
        
        List<com.example.productmanagement.entity.Product> lowStockProducts = 
            productService.findLowStockProducts(LOW_STOCK_THRESHOLD);
        
        model.addAttribute("categoryStats", getCategoryCounts(categories));
        
        model.addAttribute("totalValue", totalValue);
        model.addAttribute("averagePrice", averagePrice);
        model.addAttribute("lowStockProducts", lowStockProducts);
        model.addAttribute("lowStockThreshold", LOW_STOCK_THRESHOLD);

        return "dashboard"; 
    }

    private java.util.Map<String, Long> getCategoryCounts(List<String> categories) {
        java.util.Map<String, Long> stats = new java.util.HashMap<>();
        for (String category : categories) {
            stats.put(category, productService.countProductsByCategory(category));
        }
        return stats;
    }
}