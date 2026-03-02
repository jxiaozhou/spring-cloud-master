package com.pupilary.provider.model;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.pupilary.mybatis.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * @author takesi
 */
@Data
@TableName(value = "product")
@EqualsAndHashCode(callSuper = false)
public class Product extends BaseEntity {

    @TableId
    private Long id;

    private String name;

    private String code;

    private String description;

    private BigDecimal price;

    private Integer stock;

    private Long categoryId;

    private String status; // ONLINE, OFFLINE


}

