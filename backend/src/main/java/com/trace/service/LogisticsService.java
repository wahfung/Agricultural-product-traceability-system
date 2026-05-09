package com.trace.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.trace.dto.LogisticsDTO;
import com.trace.entity.Logistics;
import com.trace.mapper.LogisticsMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class LogisticsService {

    private static final Logger log = LoggerFactory.getLogger(LogisticsService.class);

    private final LogisticsMapper logisticsMapper;

    public LogisticsService(LogisticsMapper logisticsMapper) {
        this.logisticsMapper = logisticsMapper;
    }

    public List<Logistics> findByTraceCode(String code) {
        QueryWrapper<Logistics> wrapper = new QueryWrapper<>();
        wrapper.eq("trace_code", code).orderByAsc("created_at");
        return logisticsMapper.selectList(wrapper);
    }

    public IPage<Logistics> findByOperatorId(Long operatorId, int page, int size) {
        Page<Logistics> pageParam = new Page<>(page, size);
        QueryWrapper<Logistics> wrapper = new QueryWrapper<>();
        wrapper.eq("operator_id", operatorId);
        return logisticsMapper.selectPage(pageParam, wrapper);
    }

    public IPage<Logistics> findAll(int page, int size) {
        Page<Logistics> pageParam = new Page<>(page, size);
        return logisticsMapper.selectPage(pageParam, null);
    }

    public Logistics create(LogisticsDTO dto, Long operatorId) {
        Logistics logistics = new Logistics();
        logistics.setTraceCode(dto.getTraceCode());
        logistics.setCompany(dto.getCompany());
        logistics.setStatus(dto.getStatus());
        logistics.setLocation(dto.getLocation());
        logistics.setDescription(dto.getDescription());
        logistics.setOperatorId(operatorId);
        logistics.setCreatedAt(LocalDateTime.now());
        logistics.setUpdatedAt(LocalDateTime.now());
        logisticsMapper.insert(logistics);

        log.info("Logistics created: traceCode={}", dto.getTraceCode());
        return logistics;
    }

    public void deleteById(Long id) {
        logisticsMapper.deleteById(id);
        log.info("Logistics deleted: id={}", id);
    }
}