package cn.cat.infrastructure.dao;

import cn.cat.infrastructure.dao.po.GroupBuyOrder;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @author cat
 * @description 用户拼单Dao
 */
@Mapper
public interface IGroupBuyOrderDao {

    List<GroupBuyOrder> queryGroupBuyOrderList();

}
