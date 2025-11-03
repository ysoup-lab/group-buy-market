package cn.cat.infrastructure.dao;

import cn.cat.infrastructure.dao.po.GroupBuyAccount;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * @author cat
 * @description 拼团账户Dao
 */
@Mapper
public interface IGroupBuyAccountDao {

    @Select("SELECT * FROM group_buy_account")
    List<GroupBuyAccount> queryGroupBuyAccountList();

    @Select("SELECT * FROM group_buy_account WHERE id = #{id}")
    GroupBuyAccount queryGroupBuyAccountById(@Param("id") Long id);

    @Select("SELECT * FROM group_buy_account WHERE user_id = #{userId}")
    GroupBuyAccount queryGroupBuyAccountByUserId(@Param("userId") String userId);

    @Insert("INSERT INTO group_buy_account (user_id, participate_count, create_time, update_time) VALUES (#{userId}, #{participateCount}, #{createTime}, #{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertGroupBuyAccount(GroupBuyAccount groupBuyAccount);

    @Update("UPDATE group_buy_account SET participate_count = #{participateCount}, update_time = #{updateTime} WHERE id = #{id}")
    int updateGroupBuyAccount(GroupBuyAccount groupBuyAccount);

    @Delete("DELETE FROM group_buy_account WHERE id = #{id}")
    int deleteGroupBuyAccount(@Param("id") Long id);

}