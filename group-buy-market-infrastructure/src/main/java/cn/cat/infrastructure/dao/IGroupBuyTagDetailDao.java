package cn.cat.infrastructure.dao;

import cn.cat.infrastructure.dao.po.GroupBuyTagDetail;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @author cat
 * @description 人群标签明细Dao
 */
@Mapper
public interface IGroupBuyTagDetailDao {

    List<GroupBuyTagDetail> queryGroupBuyTagDetailList();

}
