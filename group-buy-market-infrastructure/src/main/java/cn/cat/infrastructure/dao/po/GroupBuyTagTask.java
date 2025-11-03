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
     * 任务状态（0:创建、1:执行中、2:完成、3:失败）
     */
    private Integer status;

    /**
     * 任务类型（0:全量更新、1:增量更新）
     */
    private Integer taskType;

    /**
     * 执行时间
     */
    private Date executeTime;

    /**
     * 完成时间
     */
    private Date finishTime;

    /**
     * 执行结果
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