package com.example.shipgate.mapper;

import com.example.shipgate.entity.Ship;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface ShipMapper {

    /**
     * 根据用户ID查询船舶列表
     */
    @Select("SELECT " +
            "id, " +
            "user_id as userId, " +
            "ship_name as shipName, " +
            "tonnage, " +
            "draft, " +
            "home_port as homePort, " +
            "status, " +
            "create_time as createTime " +
            "FROM ship WHERE user_id = #{userId} AND status = 1 ORDER BY create_time DESC")
    List<Ship> selectByUserId(Long userId);

    /**
     * 根据船名模糊查询
     */
    @Select("SELECT " +
            "id, " +
            "user_id as userId, " +
            "ship_name as shipName, " +
            "tonnage, " +
            "draft, " +
            "home_port as homePort, " +
            "status, " +
            "create_time as createTime " +
            "FROM ship WHERE ship_name LIKE CONCAT('%', #{shipName}, '%') AND status = 1")
    List<Ship> selectByShipName(String shipName);

    /**
     * 根据ID查询船舶
     */
    @Select("SELECT " +
            "id, " +
            "user_id as userId, " +
            "ship_name as shipName, " +
            "tonnage, " +
            "draft, " +
            "home_port as homePort, " +
            "status, " +
            "create_time as createTime " +
            "FROM ship WHERE id = #{id}")
    Ship selectById(Long id);

    /**
     * 插入船舶
     */
    @Insert("INSERT INTO ship (user_id, ship_name, tonnage, draft, home_port, status, create_time) " +
            "VALUES (#{userId}, #{shipName}, #{tonnage}, #{draft}, #{homePort}, #{status}, #{createTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Ship ship);

    /**
     * 更新船舶状态
     */
    @Update("UPDATE ship SET status = #{status} WHERE id = #{id} AND user_id = #{userId}")
    int updateStatus(@Param("id") Long id, @Param("userId") Long userId, @Param("status") Integer status);
}