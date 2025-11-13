package com.example.shipgate.controller;

import com.example.shipgate.entity.StatusUpdate;
import com.example.shipgate.service.StatusUpdateService;
import com.example.shipgate.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/status")
public class StatusUpdateController {

    @Autowired
    private StatusUpdateService statusUpdateService;

    /**
     * 添加状态更新记录
     */
    @PostMapping("/add")
    public Result<Boolean> add(@RequestBody StatusUpdate statusUpdate) {
        try {
            boolean success = statusUpdateService.addStatusUpdate(statusUpdate);
            if (success) {
                return Result.success("状态更新记录添加成功", true);
            } else {
                return Result.error("状态更新记录添加失败");
            }
        } catch (Exception e) {
            return Result.error("状态更新记录添加失败: " + e.getMessage());
        }
    }

    /**
     * 获取委托单的状态历史
     */
    @GetMapping("/history")
    public Result<List<StatusUpdate>> history(@RequestParam Long entrustId) {
        try {
            List<StatusUpdate> history = statusUpdateService.getStatusHistoryByEntrustId(entrustId);
            return Result.success("获取状态历史成功", history);
        } catch (Exception e) {
            return Result.error("获取状态历史失败: " + e.getMessage());
        }
    }
}