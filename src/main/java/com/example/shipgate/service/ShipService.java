package com.example.shipgate.service;

import com.example.shipgate.entity.Ship;
import java.util.List;

public interface ShipService {

    List<Ship> getShipsByUserId(Long userId);
    boolean addShip(Ship ship);
    boolean deleteShip(Long shipId, Long userId);
    List<Ship> searchShipsByName(String shipName);
    Ship getById(Long shipId);
}