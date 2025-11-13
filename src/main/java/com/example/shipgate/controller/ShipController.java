package com.example.shipgate.controller;

import com.example.shipgate.entity.Ship;
import com.example.shipgate.service.ShipService;
import com.example.shipgate.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/ship")
public class ShipController {

    @Autowired
    private ShipService shipService;

    /**
     * 获取用户的船舶列表
     */
    @GetMapping("/list")
    public Result<List<Ship>> list(@RequestParam Long userId) {
        try {
            List<Ship> ships = shipService.getShipsByUserId(userId);
            return Result.success("获取船舶列表成功", ships);
        } catch (Exception e) {
            return Result.error("获取船舶列表失败: " + e.getMessage());
        }
    }

    /**
     * 添加船舶
     */
    @PostMapping("/add")
    public Result<Boolean> add(@RequestBody Ship ship) {
        try {
            boolean success = shipService.addShip(ship);
            if (success) {
                return Result.success("添加船舶成功", true);
            } else {
                return Result.error("添加船舶失败");
            }
        } catch (Exception e) {
            return Result.error("添加船舶失败: " + e.getMessage());
        }
    }

    /**
     * 删除船舶（逻辑删除）
     */
    @PostMapping("/delete")
    public Result<Boolean> delete(@RequestParam Long shipId, @RequestParam Long userId) {
        try {
            boolean success = shipService.deleteShip(shipId, userId);
            if (success) {
                return Result.success("删除船舶成功", true);
            } else {
                return Result.error("删除船舶失败：船舶不存在或无权操作");
            }
        } catch (Exception e) {
            return Result.error("删除船舶失败: " + e.getMessage());
        }
    }

    /**
     * 根据船名搜索船舶
     */
    @GetMapping("/search")
    public Result<List<Ship>> search(@RequestParam String shipName) {
        try {
            List<Ship> ships = shipService.searchShipsByName(shipName);
            return Result.success("搜索成功", ships);
        } catch (Exception e) {
            return Result.error("搜索失败: " + e.getMessage());
        }
    }

    /**
     * 获取船舶详情
     */
    @GetMapping("/detail")
    public Result<Ship> detail(@RequestParam Long shipId) {
        try {
            Ship ship = shipService.getById(shipId);
            if (ship != null && ship.getStatus() == 1) {
                return Result.success("获取船舶详情成功", ship);
            } else {
                return Result.error("船舶不存在或已被删除");
            }
        } catch (Exception e) {
            return Result.error("获取船舶详情失败: " + e.getMessage());
        }
    }
}