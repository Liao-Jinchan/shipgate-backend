package com.example.shipgate.entity;

import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class CargoEntrust implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;
    private Long cargoOwnerId;
    private Long shipId;
    private String cargoType;
    private BigDecimal weight;
    private String packaging;
    private String startPort;
    private String destinationPort;
    private String status; // PENDING, ACCEPTED, LOADING, TRANSPORTING, DELIVERED
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    // 关联字段 - 必须与Mapper中的别名完全一致
    private String shipName;
    private String cargoOwnerName;
    private String userName;
}