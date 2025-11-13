package com.example.shipgate.service;

import com.example.shipgate.entity.LockApplication;
import java.util.List;

public interface LockApplicationService {
    boolean addApplication(LockApplication application);
    List<LockApplication> getApplicationsByShipId(Long shipId);
    List<LockApplication> getAllApplications(String status);
    LockApplication getApplicationById(Long id);
    boolean updateApplicationStatus(Long id, String status, String rejectReason);
}