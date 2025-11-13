package com.example.shipgate.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;

@RestController
public class HomeController {

    @GetMapping("/")
    public Map<String, Object> home() {
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "西江航运船闸报闸与货物状态跟踪平台 API 服务运行正常");
        result.put("timestamp", System.currentTimeMillis());
        result.put("endpoints", new String[]{
                "GET /ship/list?userId=1",
                "POST /ship/add",
                "POST /ship/delete",
                "GET /ship/search?shipName=测试",
                "GET /ship/detail?shipId=1",
                // 新增接口
                "POST /application/submit",
                "GET /application/listByShip?shipId=1",
                "GET /application/listAll?status=PENDING",
                "POST /application/review?applicationId=1&status=APPROVED",
                "POST /entrust/create",
                "GET /entrust/listByOwner?cargoOwnerId=2",
                "GET /entrust/listByShip?shipId=1",
                "POST /entrust/accept?entrustId=1&shipId=1",
                "POST /entrust/updateStatus?entrustId=1&status=LOADING",
                "POST /status/add",
                "GET /status/history?entrustId=1",
                "GET /stats/dashboard"
        });
        return result;
    }

    @GetMapping("/stats/dashboard")
    public Map<String, Object> getDashboardStats() {
        Map<String, Object> result = new HashMap<>();

        // 模拟真实数据
        result.put("shipCount", 15);
        result.put("pendingApplicationCount", 8);
        result.put("pendingEntrustCount", 12);
        result.put("unreadMessageCount", 5);
        result.put("todayLockCount", 23);
        result.put("pendingEventCount", 3);
        result.put("completedEntrustCount", 45);

        // 图表数据
        Map<String, Object> charts = new HashMap<>();

        // 报闸申请状态分布
        Map<String, Integer> applicationStatus = new HashMap<>();
        applicationStatus.put("PENDING", 8);
        applicationStatus.put("APPROVED", 15);
        applicationStatus.put("REJECTED", 2);
        applicationStatus.put("SCHEDULED", 10);
        charts.put("applicationStatus", applicationStatus);

        // 货物运输状态分布
        Map<String, Integer> cargoStatus = new HashMap<>();
        cargoStatus.put("PENDING", 12);
        cargoStatus.put("ACCEPTED", 8);
        cargoStatus.put("LOADING", 5);
        cargoStatus.put("TRANSPORTING", 15);
        cargoStatus.put("DELIVERED", 45);
        charts.put("cargoStatus", cargoStatus);

        result.put("charts", charts);

        return result;
    }
}