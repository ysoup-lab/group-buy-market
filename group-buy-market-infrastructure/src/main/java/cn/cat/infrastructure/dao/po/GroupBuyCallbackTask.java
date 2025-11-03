package cn.cat.infrastructure.dao.po;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * @author cat
 * @description 回调任务表
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GroupBuyCallbackTask {

    /**
     * 自增ID
     */
    private Long id;
    
    /**
     * 任务ID
     */
    private String taskId;
    
    /**
     * 拼单ID
     */
    private String orderId;
    
    /**
     * 回调URL
     */
    private String callbackUrl;
    
    /**
     * 回调参数
     */
    private String callbackParams;
    
    /**
     * 回调状态（0: 待处理, 1: 处理中, 2: 处理成功, 3: 处理失败）
     */
    private Integer status;
    
    /**
     * 重试次数
     */
    private Integer retryCount;
    
    /**
     * 最大重试次数
     */
    private Integer maxRetryCount;
    
    /**
     * 下一次重试时间
     */
    private Date nextRetryTime;
    
    /**
     * 处理结果
     */
    private String result;
    
    /**
     * 创建时间
     */
    private Date createTime;
    
    /**
     * 更新时间
     */
    private Date updateTime;
}
