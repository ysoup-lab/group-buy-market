package cn.cat.infrastructure.dao;

import cn.cat.infrastructure.dao.po.GroupBuyCallbackTask;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @author cat
 * @description 回调任务Dao
 */
@Mapper
public interface IGroupBuyCallbackTaskDao {

    List<GroupBuyCallbackTask> queryGroupBuyCallbackTaskList();

}
