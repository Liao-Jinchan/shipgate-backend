package com.example.shipgate.mapper;

import com.example.shipgate.entity.CargoEntrust;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface CargoEntrustMapper {

    @Insert("INSERT INTO cargo_entrust (cargo_owner_id, ship_id, cargo_type, weight, packaging, start_port, destination_port, status) " +
            "VALUES (#{cargoOwnerId}, #{shipId}, #{cargoType}, #{weight}, #{packaging}, #{startPort}, #{destinationPort}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(CargoEntrust entrust);

    @Select("<script>" +
            "SELECT e.id, e.cargo_owner_id as cargoOwnerId, e.ship_id as shipId, " +
            "e.cargo_type as cargoType, e.weight, e.packaging, e.start_port as startPort, " +
            "e.destination_port as destinationPort, e.status, e.create_time as createTime, " +
            "e.update_time as updateTime, s.ship_name as shipName, " +
            "u.real_name as cargoOwnerName, u2.real_name as userName " +
            "FROM cargo_entrust e " +
            "LEFT JOIN ship s ON e.ship_id = s.id " +
            "LEFT JOIN user u ON e.cargo_owner_id = u.id " +
            "LEFT JOIN user u2 ON s.user_id = u2.id " +
            "WHERE 1=1 " +
            "<if test='cargoOwnerId != null'> AND e.cargo_owner_id = #{cargoOwnerId} </if>" +
            "<if test='shipId != null'> AND e.ship_id = #{shipId} </if>" +
            "<if test='status != null'> AND e.status = #{status} </if>" +
            "ORDER BY e.create_time DESC" +
            "</script>")
    List<CargoEntrust> selectEntrusts(@Param("cargoOwnerId") Long cargoOwnerId,
                                      @Param("shipId") Long shipId,
                                      @Param("status") String status);

    @Update("UPDATE cargo_entrust SET status = #{status} WHERE id = #{id}")
    int updateStatus(@Param("id") Long id, @Param("status") String status);

    @Update("UPDATE cargo_entrust SET ship_id = #{shipId}, status = 'ACCEPTED' WHERE id = #{id}")
    int acceptEntrust(@Param("id") Long id, @Param("shipId") Long shipId);
}