package com.example.shipgate.entity;

import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class StatusUpdate implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;
    private Long entrustId;
    private String status;
    private String description;
    private LocalDateTime updateTime;
    private Long operatorId;

    // 关联字段 - 必须与Mapper中的别名完全一致
    private String operatorName;
}