package cn.cat.infrastructure.dao;

import cn.cat.infrastructure.dao.po.GroupBuyActivity;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * @author cat
 * @description 拼团活动Dao
 */
@Mapper
public interface IGroupBuyActivityDao {

    @Select("SELECT * FROM group_buy_activity")
    List<GroupBuyActivity> queryGroupBuyActivityList();

    @Select("SELECT * FROM group_buy_activity WHERE id = #{id}")
    GroupBuyActivity queryGroupBuyActivityById(@Param("id") Long id);

    @Select("SELECT * FROM group_buy_activity WHERE activity_id = #{activityId}")
    GroupBuyActivity queryGroupBuyActivityByActivityId(@Param("activityId") String activityId);

    @Insert("INSERT INTO group_buy_activity (activity_id, activity_name, source, channel, goods_id, discount_id, group_type, take_limit_count, target, valid_time, status, start_time, end_time, tag_id, tag_scope, create_time, update_time) VALUES (#{activityId}, #{activityName}, #{source}, #{channel}, #{goodsId}, #{discountId}, #{groupType}, #{takeLimitCount}, #{target}, #{validTime}, #{status}, #{startTime}, #{endTime}, #{tagId}, #{tagScope}, #{createTime}, #{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertGroupBuyActivity(GroupBuyActivity groupBuyActivity);

    @Update("UPDATE group_buy_activity SET activity_name = #{activityName}, source = #{source}, channel = #{channel}, goods_id = #{goodsId}, discount_id = #{discountId}, group_type = #{groupType}, take_limit_count = #{takeLimitCount}, target = #{target}, valid_time = #{validTime}, status = #{status}, start_time = #{startTime}, end_time = #{endTime}, tag_id = #{tagId}, tag_scope = #{tagScope}, update_time = #{updateTime} WHERE id = #{id}")
    int updateGroupBuyActivity(GroupBuyActivity groupBuyActivity);

    @Delete("DELETE FROM group_buy_activity WHERE id = #{id}")
    int deleteGroupBuyActivity(@Param("id") Long id);

}
