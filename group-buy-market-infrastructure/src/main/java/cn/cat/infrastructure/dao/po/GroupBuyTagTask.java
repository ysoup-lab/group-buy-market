package cn.cat.infrastructure.dao.po;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * @author cat
 * @description 人群标签任务表
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GroupBuyTagTask {

    /**
     * 自增ID
     */
    private Long id;
    
    /**
     * 任务ID
     */
    private String taskId;
    
    /**
     * 标签ID
     */
    private String tagId;
    
    /**
     * 任务名称
     */
    private String taskName;
    
    /**
     * 任务类型（0: 全量计算, 1: 增量计算）
     */
    private Integer taskType;
    
    /**
     * 任务状态（0: 待执行, 1: 执行中, 2: 执行成功, 3: 执行失败）
     */
    private Integer status;
    
    /**
     * 执行开始时间
     */
    private Date startTime;
    
    /**
     * 执行结束时间
     */
    private Date endTime;
    
    /**
     * 处理结果（成功或失败的原因）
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
