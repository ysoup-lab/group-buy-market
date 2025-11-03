package cn.cat.infrastructure.dao;

import cn.cat.infrastructure.dao.po.GroupBuyTagTask;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @author cat
 * @description 人群标签任务Dao
 */
@Mapper
public interface IGroupBuyTagTaskDao {

    List<GroupBuyTagTask> queryGroupBuyTagTaskList();

}
