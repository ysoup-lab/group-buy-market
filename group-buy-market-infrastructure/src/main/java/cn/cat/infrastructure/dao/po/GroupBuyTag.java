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
     * 标签描述
     */
    private String tagDesc;

    /**
     * 规则类型（0:手动、1:自动）
     */
    private Integer ruleType;

    /**
     * 规则表达式
     */
    private String ruleExpr;

    /**
     * 状态（0:禁用、1:启用）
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

}