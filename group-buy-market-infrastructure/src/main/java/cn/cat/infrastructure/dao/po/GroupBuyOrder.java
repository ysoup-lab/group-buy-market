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
    private Long activityId;
    
    /**
     * 发起用户ID
     */
    private String initiatorId;
    
    /**
     * 当前参与人数
     */
    private Integer currentCount;
    
    /**
     * 目标人数
     */
    private Integer targetCount;
    
    /**
     * 拼团状态（0: 拼团中, 1: 拼团成功, 2: 拼团失败）
     */
    private Integer status;
    
    /**
     * 拼团开始时间
     */
    private Date startTime;
    
    /**
     * 拼团截止时间
     */
    private Date endTime;
    
    /**
     * 回调接口URL
     */
    private String callbackUrl;
    
    /**
     * 回调状态（0: 未回调, 1: 回调成功, 2: 回调失败）
     */
    private Integer callbackStatus;
    
    /**
     * 创建时间
     */
    private Date createTime;
    
    /**
     * 更新时间
     */
    private Date updateTime;
}
