package cn.cat.infrastructure.dao;

import cn.cat.infrastructure.dao.po.GroupBuyOrderDetail;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @author cat
 * @description 用户拼单明细Dao
 */
@Mapper
public interface IGroupBuyOrderDetailDao {

    List<GroupBuyOrderDetail> queryGroupBuyOrderDetailList();

}
