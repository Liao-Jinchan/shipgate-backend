package com.example.shipgate.mapper;

import com.example.shipgate.entity.LockApplication;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface LockApplicationMapper {

    @Insert("INSERT INTO lock_application (ship_id, estimated_arrival_time, cargo_type, cargo_description, status) " +
            "VALUES (#{shipId}, #{estimatedArrivalTime}, #{cargoType}, #{cargoDescription}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(LockApplication application);

    @Select("<script>" +
            "SELECT a.id, a.ship_id as shipId, a.estimated_arrival_time as estimatedArrivalTime, " +
            "a.cargo_type as cargoType, a.cargo_description as cargoDescription, a.status, " +
            "a.reject_reason as rejectReason, a.create_time as createTime, a.update_time as updateTime, " +
            "s.ship_name as shipName, u.real_name as userName, s.user_id as userId " +
            "FROM lock_application a " +
            "LEFT JOIN ship s ON a.ship_id = s.id " +
            "LEFT JOIN user u ON s.user_id = u.id " +
            "WHERE 1=1 " +
            "<if test='shipId != null'> AND a.ship_id = #{shipId} </if>" +
            "<if test='status != null'> AND a.status = #{status} </if>" +
            "ORDER BY a.create_time DESC" +
            "</script>")
    List<LockApplication> selectApplications(@Param("shipId") Long shipId, @Param("status") String status);

    @Select("SELECT a.id, a.ship_id as shipId, a.estimated_arrival_time as estimatedArrivalTime, " +
            "a.cargo_type as cargoType, a.cargo_description as cargoDescription, a.status, " +
            "a.reject_reason as rejectReason, a.create_time as createTime, a.update_time as updateTime, " +
            "s.ship_name as shipName, u.real_name as userName, s.user_id as userId " +
            "FROM lock_application a " +
            "LEFT JOIN ship s ON a.ship_id = s.id " +
            "LEFT JOIN user u ON s.user_id = u.id " +
            "WHERE a.id = #{id}")
    LockApplication selectById(Long id);

    @Update("UPDATE lock_application SET status = #{status}, reject_reason = #{rejectReason} WHERE id = #{id}")
    int updateStatus(@Param("id") Long id, @Param("status") String status, @Param("rejectReason") String rejectReason);
}