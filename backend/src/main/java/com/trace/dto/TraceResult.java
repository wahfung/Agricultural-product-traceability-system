package com.trace.dto;

import com.trace.entity.Logistics;
import com.trace.entity.Product;
import lombok.Data;

import java.util.List;

@Data
public class TraceResult {

    private Product product;

    private List<Logistics> logisticsList;
}
