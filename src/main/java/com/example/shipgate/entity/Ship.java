package com.example.shipgate.entity;

import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Ship implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;
    private Long userId;
    private String shipName;
    private BigDecimal tonnage;
    private BigDecimal draft;
    private String homePort;
    private Integer status;
    private LocalDateTime createTime;
}