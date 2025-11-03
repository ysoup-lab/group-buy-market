package cn.cat.infrastructure.dao;

import cn.cat.infrastructure.dao.po.GroupBuyDiscount;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * @author cat
 * @description 拼团折扣Dao
 */
@Mapper
public interface IGroupBuyDiscountDao {

    @Select("SELECT * FROM group_buy_discount")
    List<GroupBuyDiscount> queryGroupBuyDiscountList();

    @Select("SELECT * FROM group_buy_discount WHERE id = #{id}")
    GroupBuyDiscount queryGroupBuyDiscountById(@Param("id") Long id);

    @Select("SELECT * FROM group_buy_discount WHERE discount_id = #{discountId}")
    GroupBuyDiscount queryGroupBuyDiscountByDiscountId(@Param("discountId") Integer discountId);

    @Insert("INSERT INTO group_buy_discount (discount_id, discount_name, discount_desc, discount_type, market_plan, market_expr, tag_id, create_time, update_time) VALUES (#{discountId}, #{discountName}, #{discountDesc}, #{discountType}, #{marketPlan}, #{marketExpr}, #{tagId}, #{createTime}, #{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertGroupBuyDiscount(GroupBuyDiscount groupBuyDiscount);

    @Update("UPDATE group_buy_discount SET discount_name = #{discountName}, discount_desc = #{discountDesc}, discount_type = #{discountType}, market_plan = #{marketPlan}, market_expr = #{marketExpr}, tag_id = #{tagId}, update_time = #{updateTime} WHERE id = #{id}")
    int updateGroupBuyDiscount(GroupBuyDiscount groupBuyDiscount);

    @Delete("DELETE FROM group_buy_discount WHERE id = #{id}")
    int deleteGroupBuyDiscount(@Param("id") Long id);

}
