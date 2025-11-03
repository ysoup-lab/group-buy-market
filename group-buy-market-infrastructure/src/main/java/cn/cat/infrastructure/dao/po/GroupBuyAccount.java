package cn.cat.infrastructure.dao.po;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * @author cat
 * @description 拼团账户表
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GroupBuyAccount {

    /**
     * 自增ID
     */
    private Long id;
    
    /**
     * 用户ID
     */
    private String userId;
    
    /**
     * 已参与拼团次数
     */
    private Integer participatedCount;
    
    /**
     * 成功拼团次数
     */
    private Integer successCount;
    
    /**
     * 失败拼团次数
     */
    private Integer failedCount;
    
    /**
     * 拼团履约率（成功次数/参与次数）
     */
    private Double fulfillmentRate;
    
    /**
     * 创建时间
     */
    private Date createTime;
    
    /**
     * 更新时间
     */
    private Date updateTime;
}
