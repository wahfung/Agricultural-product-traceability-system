package com.trace.dto;

import lombok.Data;

@Data
public class ProductDTO {

    private String name;

    private String category;

    private String origin;

    private String produceDate;

    private String shelfLife;

    private String traceCode;

    private String description;

    private Boolean isHot;
}
