package cn.cat.infrastructure.dao.po;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * @author cat
 * @description 人群标签表
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GroupBuyTag {

    /**
     * 自增ID
     */
    private Long id;
    
    /**
     * 标签ID
     */
    private String tagId;
    
    /**
     * 标签名称
     */
    private String tagName;
    
    /**
     * 标签规则（例如：用户等级>=3 AND 消费金额>=1000）
     */
    private String tagRule;
    
    /**
     * 标签类型（0: 系统标签, 1: 自定义标签）
     */
    private Integer tagType;
    
    /**
     * 标签状态（0: 禁用, 1: 启用）
     */
    private Integer status;
    
    /**
     * 创建时间
     */
    private Date createTime;
    
    /**
     * 更新时间
     */
    private Date updateTime;
    
    /**
     * 描述
     */
    private String description;
}
