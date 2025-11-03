package cn.cat.infrastructure.dao;

import cn.cat.infrastructure.dao.po.GroupBuyOrder;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * @author cat
 * @description 用户拼单Dao
 */
@Mapper
public interface IGroupBuyOrderDao {

    @Select("SELECT * FROM group_buy_order")
    List<GroupBuyOrder> queryGroupBuyOrderList();

    @Select("SELECT * FROM group_buy_order WHERE id = #{id}")
    GroupBuyOrder queryGroupBuyOrderById(@Param("id") Long id);

    @Select("SELECT * FROM group_buy_order WHERE order_id = #{orderId}")
    GroupBuyOrder queryGroupBuyOrderByOrderId(@Param("orderId") String orderId);

    @Select("SELECT * FROM group_buy_order WHERE user_id = #{userId}")
    List<GroupBuyOrder> queryGroupBuyOrderByUserId(@Param("userId") String userId);

    @Select("SELECT * FROM group_buy_order WHERE activity_id = #{activityId}")
    List<GroupBuyOrder> queryGroupBuyOrderByActivityId(@Param("activityId") String activityId);

    @Select("SELECT * FROM group_buy_order WHERE status = #{status}")
    List<GroupBuyOrder> queryGroupBuyOrderByStatus(@Param("status") Integer status);

    @Insert("INSERT INTO group_buy_order (order_id, activity_id, user_id, status, required_num, current_num, create_time, update_time) VALUES (#{orderId}, #{activityId}, #{userId}, #{status}, #{requiredNum}, #{currentNum}, #{createTime}, #{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertGroupBuyOrder(GroupBuyOrder groupBuyOrder);

    @Update("UPDATE group_buy_order SET order_id = #{orderId}, activity_id = #{activityId}, user_id = #{userId}, status = #{status}, required_num = #{requiredNum}, current_num = #{currentNum}, update_time = #{updateTime} WHERE id = #{id}")
    int updateGroupBuyOrder(GroupBuyOrder groupBuyOrder);

    @Delete("DELETE FROM group_buy_order WHERE id = #{id}")
    int deleteGroupBuyOrder(@Param("id") Long id);

}