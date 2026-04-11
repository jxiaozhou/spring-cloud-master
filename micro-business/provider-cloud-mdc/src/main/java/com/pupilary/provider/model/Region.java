package com.pupilary.provider.model;

import com.baomidou.mybatisplus.annotation.TableName;
import com.pupilary.mybatis.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author takesi
 */
@Data
@TableName(value = "region")
@EqualsAndHashCode(callSuper = false)
public class Region extends BaseEntity {

    private String name;

    private Long parentId;

    private Integer type;

    private Integer agency;

}
