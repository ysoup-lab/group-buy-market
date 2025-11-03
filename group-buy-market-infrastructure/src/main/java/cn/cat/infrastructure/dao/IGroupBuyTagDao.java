package cn.cat.infrastructure.dao;

import cn.cat.infrastructure.dao.po.GroupBuyTag;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * @author cat
 * @description 人群标签Dao
 */
@Mapper
public interface IGroupBuyTagDao {

    @Select("SELECT * FROM group_buy_tag")
    List<GroupBuyTag> queryGroupBuyTagList();

    @Select("SELECT * FROM group_buy_tag WHERE id = #{id}")
    GroupBuyTag queryGroupBuyTagById(@Param("id") Long id);

    @Select("SELECT * FROM group_buy_tag WHERE tag_id = #{tagId}")
    GroupBuyTag queryGroupBuyTagByTagId(@Param("tagId") String tagId);

    @Insert("INSERT INTO group_buy_tag (tag_id, tag_name, tag_desc, rule_type, rule_expr, status, create_time, update_time) VALUES (#{tagId}, #{tagName}, #{tagDesc}, #{ruleType}, #{ruleExpr}, #{status}, #{createTime}, #{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertGroupBuyTag(GroupBuyTag groupBuyTag);

    @Update("UPDATE group_buy_tag SET tag_name = #{tagName}, tag_desc = #{tagDesc}, rule_type = #{ruleType}, rule_expr = #{ruleExpr}, status = #{status}, update_time = #{updateTime} WHERE id = #{id}")
    int updateGroupBuyTag(GroupBuyTag groupBuyTag);

    @Delete("DELETE FROM group_buy_tag WHERE id = #{id}")
    int deleteGroupBuyTag(@Param("id") Long id);

}