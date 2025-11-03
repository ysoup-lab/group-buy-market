package cn.cat.infrastructure.dao;

import cn.cat.infrastructure.dao.po.GroupBuyOrderDetail;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author cat
 * @description 用户拼单明细Dao
 */
@Mapper
public interface IGroupBuyOrderDetailDao {

    List<GroupBuyOrderDetail> queryGroupBuyOrderDetailList();

    GroupBuyOrderDetail queryGroupBuyOrderDetailById(@Param("id") Long id);

    List<GroupBuyOrderDetail> queryGroupBuyOrderDetailByOrderId(@Param("orderId") String orderId);

    List<GroupBuyOrderDetail> queryGroupBuyOrderDetailByUserId(@Param("userId") String userId);

    int insertGroupBuyOrderDetail(GroupBuyOrderDetail groupBuyOrderDetail);

    int deleteGroupBuyOrderDetail(@Param("id") Long id);

    int deleteGroupBuyOrderDetailByOrderId(@Param("orderId") String orderId);

}