package cn.cat.infrastructure.dao;

import cn.cat.infrastructure.dao.po.GroupBuyTagTask;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * @author cat
 * @description 人群标签任务Dao
 */
@Mapper
public interface IGroupBuyTagTaskDao {

    @Select("SELECT * FROM group_buy_tag_task")
    List<GroupBuyTagTask> queryGroupBuyTagTaskList();

    @Select("SELECT * FROM group_buy_tag_task WHERE id = #{id}")
    GroupBuyTagTask queryGroupBuyTagTaskById(@Param("id") Long id);

    @Select("SELECT * FROM group_buy_tag_task WHERE task_id = #{taskId}")
    GroupBuyTagTask queryGroupBuyTagTaskByTaskId(@Param("taskId") String taskId);

    @Insert("INSERT INTO group_buy_tag_task (task_id, tag_id, status, task_type, execute_time, finish_time, result, create_time, update_time) VALUES (#{taskId}, #{tagId}, #{status}, #{taskType}, #{executeTime}, #{finishTime}, #{result}, #{createTime}, #{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertGroupBuyTagTask(GroupBuyTagTask groupBuyTagTask);

    @Update("UPDATE group_buy_tag_task SET tag_id = #{tagId}, status = #{status}, task_type = #{taskType}, execute_time = #{executeTime}, finish_time = #{finishTime}, result = #{result}, update_time = #{updateTime} WHERE id = #{id}")
    int updateGroupBuyTagTask(GroupBuyTagTask groupBuyTagTask);

    @Delete("DELETE FROM group_buy_tag_task WHERE id = #{id}")
    int deleteGroupBuyTagTask(@Param("id") Long id);

}