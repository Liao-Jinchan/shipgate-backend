package com.example.shipgate.service.impl;

import com.example.shipgate.entity.LockApplication;
import com.example.shipgate.mapper.LockApplicationMapper;
import com.example.shipgate.service.LockApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class LockApplicationServiceImpl implements LockApplicationService {

    @Autowired
    private LockApplicationMapper lockApplicationMapper;

    @Override
    public boolean addApplication(LockApplication application) {
        application.setStatus("PENDING");
        application.setCreateTime(LocalDateTime.now());
        int result = lockApplicationMapper.insert(application);
        return result > 0;
    }

    @Override
    public List<LockApplication> getApplicationsByShipId(Long shipId) {
        return lockApplicationMapper.selectApplications(shipId, null);
    }

    @Override
    public List<LockApplication> getAllApplications(String status) {
        return lockApplicationMapper.selectApplications(null, status);
    }

    @Override
    public LockApplication getApplicationById(Long id) {
        return lockApplicationMapper.selectById(id);
    }

    @Override
    public boolean updateApplicationStatus(Long id, String status, String rejectReason) {
        int result = lockApplicationMapper.updateStatus(id, status, rejectReason);
        return result > 0;
    }
}