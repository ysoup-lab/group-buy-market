package cn.cat.infrastructure.dao.po;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * @author cat
 * @description 用户拼单明细表
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GroupBuyOrderDetail {

    /**
     * 自增ID
     */
    private Long id;

    /**
     * 拼单ID
     */
    private String orderId;

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 加入时间
     */
    private Date joinTime;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;

}