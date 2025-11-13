package com.example.shipgate.service.impl;

import com.example.shipgate.entity.Ship;
import com.example.shipgate.mapper.ShipMapper;
import com.example.shipgate.service.ShipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ShipServiceImpl implements ShipService {

    @Autowired
    private ShipMapper shipMapper;

    @Override
    public List<Ship> getShipsByUserId(Long userId) {
        return shipMapper.selectByUserId(userId);
    }

    @Override
    public boolean addShip(Ship ship) {
        try {
            // 确保数据类型正确
            if (ship.getTonnage() == null || ship.getTonnage().compareTo(java.math.BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("吨位必须大于0");
            }
            if (ship.getDraft() == null || ship.getDraft().compareTo(java.math.BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("吃水深度必须大于0");
            }

            ship.setStatus(1);
            ship.setCreateTime(LocalDateTime.now());
            int result = shipMapper.insert(ship);
            return result > 0;
        } catch (Exception e) {
            throw new RuntimeException("添加船舶失败: " + e.getMessage());
        }
    }

    @Override
    public boolean deleteShip(Long shipId, Long userId) {
        try {
            // 验证船舶存在且属于该用户
            Ship ship = shipMapper.selectById(shipId);
            if (ship == null || !ship.getUserId().equals(userId)) {
                return false;
            }
            int result = shipMapper.updateStatus(shipId, userId, 0);
            return result > 0;
        } catch (Exception e) {
            throw new RuntimeException("删除船舶失败: " + e.getMessage());
        }
    }

    @Override
    public List<Ship> searchShipsByName(String shipName) {
        return shipMapper.selectByShipName(shipName);
    }

    @Override
    public Ship getById(Long shipId) {
        return shipMapper.selectById(shipId);
    }
}