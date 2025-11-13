package com.example.shipgate.service.impl;

import com.example.shipgate.entity.StatusUpdate;
import com.example.shipgate.mapper.StatusUpdateMapper;
import com.example.shipgate.service.StatusUpdateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class StatusUpdateServiceImpl implements StatusUpdateService {

    @Autowired
    private StatusUpdateMapper statusUpdateMapper;

    @Override
    public boolean addStatusUpdate(StatusUpdate statusUpdate) {
        statusUpdate.setUpdateTime(LocalDateTime.now());
        int result = statusUpdateMapper.insert(statusUpdate);
        return result > 0;
    }

    @Override
    public List<StatusUpdate> getStatusHistoryByEntrustId(Long entrustId) {
        return statusUpdateMapper.selectByEntrustId(entrustId);
    }
}