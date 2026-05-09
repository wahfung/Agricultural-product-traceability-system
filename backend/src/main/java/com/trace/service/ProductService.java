package com.trace.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.trace.dto.ProductDTO;
import com.trace.entity.Product;
import com.trace.mapper.ProductMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Random;

@Service
public class ProductService {

    private static final Logger log = LoggerFactory.getLogger(ProductService.class);

    private final ProductMapper productMapper;

    public ProductService(ProductMapper productMapper) {
        this.productMapper = productMapper;
    }

    public IPage<Product> findHot(int page, int size) {
        Page<Product> pageParam = new Page<>(page, size);
        QueryWrapper<Product> wrapper = new QueryWrapper<>();
        wrapper.eq("is_hot", 1);
        return productMapper.selectPage(pageParam, wrapper);
    }

    public Product findByTraceCode(String code) {
        QueryWrapper<Product> wrapper = new QueryWrapper<>();
        wrapper.eq("trace_code", code);
        return productMapper.selectOne(wrapper);
    }

    public IPage<Product> findByFarmerId(Long farmerId, int page, int size) {
        Page<Product> pageParam = new Page<>(page, size);
        QueryWrapper<Product> wrapper = new QueryWrapper<>();
        wrapper.eq("farmer_id", farmerId);
        return productMapper.selectPage(pageParam, wrapper);
    }

    public IPage<Product> findAll(int page, int size) {
        Page<Product> pageParam = new Page<>(page, size);
        return productMapper.selectPage(pageParam, null);
    }

    public Product create(ProductDTO dto, Long farmerId) {
        Product product = new Product();
        product.setName(dto.getName());
        product.setCategory(dto.getCategory());
        product.setOrigin(dto.getOrigin());
        product.setProduceDate(
                dto.getProduceDate() != null ? LocalDate.parse(dto.getProduceDate()) : null
        );
        product.setShelfLife(dto.getShelfLife());
        product.setTraceCode(generateTraceCode(dto.getTraceCode()));
        product.setDescription(dto.getDescription());
        product.setIsHot(dto.getIsHot() != null ? dto.getIsHot() : false);
        product.setFarmerId(farmerId);
        product.setCreatedAt(LocalDateTime.now());
        product.setUpdatedAt(LocalDateTime.now());
        productMapper.insert(product);

        log.info("Product created: traceCode={}", product.getTraceCode());
        return product;
    }

    public void deleteById(Long id) {
        productMapper.deleteById(id);
        log.info("Product deleted: id={}", id);
    }

    private String generateTraceCode(String existing) {
        if (existing != null && !existing.isEmpty()) {
            return existing;
        }
        Random random = new Random();
        int randomDigits = random.nextInt(900) + 100;
        return "TRACE" + System.currentTimeMillis() + randomDigits;
    }
}