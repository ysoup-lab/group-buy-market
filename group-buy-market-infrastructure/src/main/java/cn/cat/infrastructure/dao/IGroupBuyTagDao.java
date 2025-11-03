package cn.cat.infrastructure.dao;

import cn.cat.infrastructure.dao.po.GroupBuyTag;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @author cat
 * @description 人群标签Dao
 */
@Mapper
public interface IGroupBuyTagDao {

    List<GroupBuyTag> queryGroupBuyTagList();

}
