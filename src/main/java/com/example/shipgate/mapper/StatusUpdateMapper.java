package com.example.shipgate.mapper;

import com.example.shipgate.entity.StatusUpdate;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface StatusUpdateMapper {

    @Insert("INSERT INTO status_update (entrust_id, status, description, operator_id) " +
            "VALUES (#{entrustId}, #{status}, #{description}, #{operatorId})")
    int insert(StatusUpdate statusUpdate);

    @Select("SELECT s.id, s.entrust_id as entrustId, s.status, s.description, " +
            "s.update_time as updateTime, s.operator_id as operatorId, " +
            "u.real_name as operatorName " +
            "FROM status_update s " +
            "LEFT JOIN user u ON s.operator_id = u.id " +
            "WHERE s.entrust_id = #{entrustId} " +
            "ORDER BY s.update_time DESC")
    List<StatusUpdate> selectByEntrustId(Long entrustId);
}