package cn.cat.infrastructure.dao.po;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * @author cat
 * @description 用户拼单表
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GroupBuyOrder {

    /**
     * 自增ID
     */
    private Long id;

    /**
     * 拼单ID
     */
    private String orderId;

    /**
     * 活动ID
     */
    private String activityId;

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 拼单状态（0:待成团, 1:已成团, 2:已过期）
     */
    private Integer status;

    /**
     * 所需人数
     */
    private Integer requiredNum;

    /**
     * 当前人数
     */
    private Integer currentNum;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;

}