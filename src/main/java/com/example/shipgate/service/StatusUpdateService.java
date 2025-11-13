package com.example.shipgate.service;

import com.example.shipgate.entity.StatusUpdate;
import java.util.List;

public interface StatusUpdateService {
    boolean addStatusUpdate(StatusUpdate statusUpdate);
    List<StatusUpdate> getStatusHistoryByEntrustId(Long entrustId);
}