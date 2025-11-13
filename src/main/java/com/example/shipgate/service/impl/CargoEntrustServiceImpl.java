package com.example.shipgate.service.impl;

import com.example.shipgate.entity.CargoEntrust;
import com.example.shipgate.mapper.CargoEntrustMapper;
import com.example.shipgate.service.CargoEntrustService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CargoEntrustServiceImpl implements CargoEntrustService {

    @Autowired
    private CargoEntrustMapper cargoEntrustMapper;

    @Override
    public boolean addEntrust(CargoEntrust entrust) {
        entrust.setStatus("PENDING");
        entrust.setCreateTime(LocalDateTime.now());
        int result = cargoEntrustMapper.insert(entrust);
        return result > 0;
    }

    @Override
    public List<CargoEntrust> getEntrustsByCargoOwnerId(Long cargoOwnerId) {
        return cargoEntrustMapper.selectEntrusts(cargoOwnerId, null, null);
    }

    @Override
    public List<CargoEntrust> getEntrustsByShipId(Long shipId) {
        return cargoEntrustMapper.selectEntrusts(null, shipId, null);
    }

    @Override
    public List<CargoEntrust> getAllEntrusts(String status) {
        return cargoEntrustMapper.selectEntrusts(null, null, status);
    }

    @Override
    public boolean updateEntrustStatus(Long id, String status) {
        int result = cargoEntrustMapper.updateStatus(id, status);
        return result > 0;
    }

    @Override
    public boolean acceptEntrust(Long id, Long shipId) {
        int result = cargoEntrustMapper.acceptEntrust(id, shipId);
        return result > 0;
    }
}