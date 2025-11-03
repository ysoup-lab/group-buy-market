package cn.cat.infrastructure.dao.po;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * @author cat
 * @description 人群标签明细表
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GroupBuyTagDetail {

    /**
     * 自增ID
     */
    private Long id;

    /**
     * 标签ID
     */
    private String tagId;

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;

}