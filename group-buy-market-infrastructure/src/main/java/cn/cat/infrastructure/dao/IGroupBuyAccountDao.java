package cn.cat.infrastructure.dao;

import cn.cat.infrastructure.dao.po.GroupBuyAccount;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @author cat
 * @description 拼团账户Dao
 */
@Mapper
public interface IGroupBuyAccountDao {

    List<GroupBuyAccount> queryGroupBuyAccountList();

}
