package com.trace.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.trace.dto.ApiResponse;
import com.trace.dto.TraceResult;
import com.trace.entity.Logistics;
import com.trace.entity.Product;
import com.trace.service.LogisticsService;
import com.trace.service.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    private static final Logger log = LoggerFactory.getLogger(ProductController.class);

    private final ProductService productService;
    private final LogisticsService logisticsService;

    public ProductController(ProductService productService,
                             LogisticsService logisticsService) {
        this.productService = productService;
        this.logisticsService = logisticsService;
    }

    @GetMapping("/hot")
    public ApiResponse<List<Product>> hot(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        try {
            IPage<Product> result = productService.findHot(page, size);
            return ApiResponse.success(result.getRecords(), result.getTotal());
        } catch (Exception e) {
            log.error("Failed to fetch hot products: {}", e.getMessage());
            return ApiResponse.error("Failed to fetch hot products");
        }
    }

    @GetMapping("/trace/{code}")
    public ApiResponse<TraceResult> trace(@PathVariable String code) {
        try {
            Product product = productService.findByTraceCode(code);
            if (product == null) {
                return ApiResponse.error("Product not found for trace code: " + code);
            }
            List<Logistics> logisticsList = logisticsService.findByTraceCode(code);

            TraceResult traceResult = new TraceResult();
            traceResult.setProduct(product);
            traceResult.setLogisticsList(logisticsList);

            return ApiResponse.success(traceResult);
        } catch (Exception e) {
            log.error("Failed to trace product: {}", e.getMessage());
            return ApiResponse.error("Failed to trace product");
        }
    }
}