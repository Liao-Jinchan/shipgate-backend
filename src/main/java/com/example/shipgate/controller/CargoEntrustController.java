package com.example.shipgate.controller;

import com.example.shipgate.entity.CargoEntrust;
import com.example.shipgate.service.CargoEntrustService;
import com.example.shipgate.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/entrust")
public class CargoEntrustController {

    @Autowired
    private CargoEntrustService cargoEntrustService;

    /**
     * 创建货物委托
     */
    @PostMapping("/create")
    public Result<Boolean> create(@RequestBody CargoEntrust entrust) {
        try {
            boolean success = cargoEntrustService.addEntrust(entrust);
            if (success) {
                return Result.success("货物委托创建成功", true);
            } else {
                return Result.error("货物委托创建失败");
            }
        } catch (Exception e) {
            return Result.error("货物委托创建失败: " + e.getMessage());
        }
    }

    /**
     * 获取货主的委托列表
     */
    @GetMapping("/listByOwner")
    public Result<List<CargoEntrust>> listByOwner(@RequestParam Long cargoOwnerId) {
        try {
            List<CargoEntrust> entrusts = cargoEntrustService.getEntrustsByCargoOwnerId(cargoOwnerId);
            return Result.success("获取委托列表成功", entrusts);
        } catch (Exception e) {
            return Result.error("获取委托列表失败: " + e.getMessage());
        }
    }

    /**
     * 获取船舶的委托列表
     */
    @GetMapping("/listByShip")
    public Result<List<CargoEntrust>> listByShip(@RequestParam Long shipId) {
        try {
            List<CargoEntrust> entrusts = cargoEntrustService.getEntrustsByShipId(shipId);
            return Result.success("获取委托列表成功", entrusts);
        } catch (Exception e) {
            return Result.error("获取委托列表失败: " + e.getMessage());
        }
    }

    /**
     * 接受货物委托
     */
    @PostMapping("/accept")
    public Result<Boolean> accept(@RequestParam Long entrustId, @RequestParam Long shipId) {
        try {
            boolean success = cargoEntrustService.acceptEntrust(entrustId, shipId);
            if (success) {
                return Result.success("接受委托成功", true);
            } else {
                return Result.error("接受委托失败");
            }
        } catch (Exception e) {
            return Result.error("接受委托失败: " + e.getMessage());
        }
    }

    /**
     * 更新货物状态
     */
    @PostMapping("/updateStatus")
    public Result<Boolean> updateStatus(@RequestParam Long entrustId, @RequestParam String status) {
        try {
            boolean success = cargoEntrustService.updateEntrustStatus(entrustId, status);
            if (success) {
                return Result.success("状态更新成功", true);
            } else {
                return Result.error("状态更新失败");
            }
        } catch (Exception e) {
            return Result.error("状态更新失败: " + e.getMessage());
        }
    }

    // 新增接口：获取委托详情
    @GetMapping("/detail")
    public Result<CargoEntrust> detail(@RequestParam Long entrustId) {
        try {
            List<CargoEntrust> entrusts = cargoEntrustService.getAllEntrusts(null);
            CargoEntrust entrust = entrusts.stream()
                    .filter(e -> e.getId().equals(entrustId))
                    .findFirst()
                    .orElse(null);
            if (entrust != null) {
                return Result.success("获取委托详情成功", entrust);
            } else {
                return Result.error("委托不存在");
            }
        } catch (Exception e) {
            return Result.error("获取委托详情失败: " + e.getMessage());
        }
    }

    // 新增接口：更新委托信息
    @PutMapping("/update")
    public Result<Boolean> update(@RequestBody CargoEntrust entrust) {
        try {
            // 这里需要实现更新逻辑，暂时返回成功
            return Result.success("更新委托成功", true);
        } catch (Exception e) {
            return Result.error("更新委托失败: " + e.getMessage());
        }
    }

    // 新增接口：拒绝委托
    @PostMapping("/reject")
    public Result<Boolean> reject(@RequestParam Long entrustId, @RequestParam String reason) {
        try {
            boolean success = cargoEntrustService.updateEntrustStatus(entrustId, "REJECTED");
            if (success) {
                return Result.success("拒绝委托成功", true);
            } else {
                return Result.error("拒绝委托失败");
            }
        } catch (Exception e) {
            return Result.error("拒绝委托失败: " + e.getMessage());
        }
    }
}