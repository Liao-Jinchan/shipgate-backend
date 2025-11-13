package com.example.shipgate.entity;

import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class LockApplication implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;
    private Long shipId;
    private LocalDateTime estimatedArrivalTime;
    private String cargoType;
    private String cargoDescription;
    private String status; // PENDING, APPROVED, REJECTED, SCHEDULED
    private String rejectReason;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    // 关联字段 - 必须与Mapper中的别名完全一致
    private String shipName;
    private String userName;
    private Long userId;
}