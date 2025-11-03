package cn.cat.infrastructure.dao;

import cn.cat.infrastructure.dao.po.GroupBuyCallbackTask;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author cat
 * @description 回调任务Dao
 */
@Mapper
public interface IGroupBuyCallbackTaskDao {

    List<GroupBuyCallbackTask> queryGroupBuyCallbackTaskList();

    GroupBuyCallbackTask queryGroupBuyCallbackTaskById(@Param("id") Long id);

    GroupBuyCallbackTask queryGroupBuyCallbackTaskByTaskId(@Param("taskId") String taskId);

    List<GroupBuyCallbackTask> queryGroupBuyCallbackTaskByOrderId(@Param("orderId") String orderId);

    List<GroupBuyCallbackTask> queryGroupBuyCallbackTaskByStatus(@Param("status") Integer status);

    int insertGroupBuyCallbackTask(GroupBuyCallbackTask groupBuyCallbackTask);

    int updateGroupBuyCallbackTask(GroupBuyCallbackTask groupBuyCallbackTask);

    int deleteGroupBuyCallbackTask(@Param("id") Long id);

}