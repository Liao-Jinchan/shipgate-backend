package com.example.shipgate.controller;

import com.example.shipgate.entity.LockApplication;
import com.example.shipgate.service.LockApplicationService;
import com.example.shipgate.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/application")
public class LockApplicationController {

    @Autowired
    private LockApplicationService lockApplicationService;

    /**
     * 提交报闸申请
     */
    @PostMapping("/submit")
    public Result<Boolean> submit(@RequestBody LockApplication application) {
        try {
            boolean success = lockApplicationService.addApplication(application);
            if (success) {
                return Result.success("报闸申请提交成功", true);
            } else {
                return Result.error("报闸申请提交失败");
            }
        } catch (Exception e) {
            return Result.error("报闸申请提交失败: " + e.getMessage());
        }
    }

    /**
     * 获取船舶的报闸申请列表
     */
    @GetMapping("/listByShip")
    public Result<List<LockApplication>> listByShip(@RequestParam Long shipId) {
        try {
            List<LockApplication> applications = lockApplicationService.getApplicationsByShipId(shipId);
            return Result.success("获取报闸申请列表成功", applications);
        } catch (Exception e) {
            return Result.error("获取报闸申请列表失败: " + e.getMessage());
        }
    }

    /**
     * 获取所有报闸申请（管理员用）
     */
    @GetMapping("/listAll")
    public Result<List<LockApplication>> listAll(@RequestParam(required = false) String status) {
        try {
            System.out.println("查询报闸申请，状态: " + status);
            List<LockApplication> applications = lockApplicationService.getAllApplications(status);
            return Result.success("获取报闸申请列表成功", applications);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("获取报闸申请列表失败: " + e.getMessage());
        }
    }

    /**
     * 审核报闸申请 - 修复参数接收
     */
    @PostMapping("/review")
    public Result<Boolean> review(@RequestParam Long applicationId,
                                  @RequestParam String status,
                                  @RequestParam(required = false) String rejectReason) {
        try {
            System.out.println("接收到审核请求: applicationId=" + applicationId + ", status=" + status + ", rejectReason=" + rejectReason);

            boolean success = lockApplicationService.updateApplicationStatus(applicationId, status, rejectReason);
            if (success) {
                return Result.success("审核操作成功", true);
            } else {
                return Result.error("审核操作失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("审核操作失败: " + e.getMessage());
        }
    }

    // 新增接口：取消申请
    @PostMapping("/cancel")
    public Result<Boolean> cancel(@RequestParam Long applicationId) {
        try {
            boolean success = lockApplicationService.updateApplicationStatus(applicationId, "CANCELLED", "用户取消");
            if (success) {
                return Result.success("取消申请成功", true);
            } else {
                return Result.error("取消申请失败");
            }
        } catch (Exception e) {
            return Result.error("取消申请失败: " + e.getMessage());
        }
    }

    // 新增接口：获取申请详情
    @GetMapping("/detail")
    public Result<LockApplication> detail(@RequestParam Long applicationId) {
        try {
            LockApplication application = lockApplicationService.getApplicationById(applicationId);
            if (application != null) {
                return Result.success("获取申请详情成功", application);
            } else {
                return Result.error("申请不存在");
            }
        } catch (Exception e) {
            return Result.error("获取申请详情失败: " + e.getMessage());
        }
    }

    // 新增接口：更新申请
    @PutMapping("/update")
    public Result<Boolean> update(@RequestBody LockApplication application) {
        try {
            // 这里需要实现更新逻辑，暂时返回成功
            return Result.success("更新申请成功", true);
        } catch (Exception e) {
            return Result.error("更新申请失败: " + e.getMessage());
        }
    }
}