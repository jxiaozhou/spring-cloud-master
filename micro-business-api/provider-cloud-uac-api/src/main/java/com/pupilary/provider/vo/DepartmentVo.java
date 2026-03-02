package com.pupilary.provider.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * @author takesi
 * @date 2025-1-24
 */
@Data
public class DepartmentVo implements Serializable {

    /**
     * 部门名称
     */
    private String name;

    /**
     * 上级ID
     */
    private Long parentId;

    /**
     * 子节点数目
     */
    private Integer subCount;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 状态
     */
    private Boolean status;

}
