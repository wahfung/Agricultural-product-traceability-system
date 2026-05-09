package com.trace.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("logistics")
public class Logistics {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String traceCode;

    private String company;

    private String status;

    private String location;

    private String description;

    private Long operatorId;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
