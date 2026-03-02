package com.pupilary.core.base;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author takesi
 */
@Data
public abstract class BaseDTO implements Serializable {

    private Long id;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;

    /**
     * 版本号
     */
    private Integer version;

}
