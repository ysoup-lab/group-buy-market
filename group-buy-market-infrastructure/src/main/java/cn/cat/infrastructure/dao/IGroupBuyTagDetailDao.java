package cn.cat.infrastructure.dao;

import cn.cat.infrastructure.dao.po.GroupBuyTagDetail;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * @author cat
 * @description 人群标签明细Dao
 */
@Mapper
public interface IGroupBuyTagDetailDao {

    @Select("SELECT * FROM group_buy_tag_detail")
    List<GroupBuyTagDetail> queryGroupBuyTagDetailList();

    @Select("SELECT * FROM group_buy_tag_detail WHERE tag_id = #{tagId}")
    List<GroupBuyTagDetail> queryGroupBuyTagDetailByTagId(@Param("tagId") String tagId);

    @Select("SELECT * FROM group_buy_tag_detail WHERE user_id = #{userId}")
    List<GroupBuyTagDetail> queryGroupBuyTagDetailByUserId(@Param("userId") String userId);

    @Select("SELECT * FROM group_buy_tag_detail WHERE id = #{id}")
    GroupBuyTagDetail queryGroupBuyTagDetailById(@Param("id") Long id);

    @Insert("INSERT INTO group_buy_tag_detail (tag_id, user_id, create_time, update_time) VALUES (#{tagId}, #{userId}, #{createTime}, #{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertGroupBuyTagDetail(GroupBuyTagDetail groupBuyTagDetail);

    @Delete("DELETE FROM group_buy_tag_detail WHERE id = #{id}")
    int deleteGroupBuyTagDetail(@Param("id") Long id);

    @Delete("DELETE FROM group_buy_tag_detail WHERE tag_id = #{tagId}")
    int deleteGroupBuyTagDetailByTagId(@Param("tagId") String tagId);

    @Delete("DELETE FROM group_buy_tag_detail WHERE user_id = #{userId}")
    int deleteGroupBuyTagDetailByUserId(@Param("userId") String userId);

}