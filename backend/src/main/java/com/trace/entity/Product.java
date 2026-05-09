package com.trace.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("product")
public class Product {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String name;

    private String category;

    private String origin;

    private LocalDate produceDate;

    private String shelfLife;

    private String traceCode;

    private String description;

    private Boolean isHot;

    private Long farmerId;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
