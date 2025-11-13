package com.example.shipgate.service;

import com.example.shipgate.entity.CargoEntrust;
import java.util.List;

public interface CargoEntrustService {
    boolean addEntrust(CargoEntrust entrust);
    List<CargoEntrust> getEntrustsByCargoOwnerId(Long cargoOwnerId);
    List<CargoEntrust> getEntrustsByShipId(Long shipId);
    List<CargoEntrust> getAllEntrusts(String status);
    boolean updateEntrustStatus(Long id, String status);
    boolean acceptEntrust(Long id, Long shipId);
}