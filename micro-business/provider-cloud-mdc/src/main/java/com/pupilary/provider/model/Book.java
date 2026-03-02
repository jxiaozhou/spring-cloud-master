package com.pupilary.provider.model;

import com.baomidou.mybatisplus.annotation.TableName;
import com.pupilary.mybatis.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 预约
 *
 * @author takesi
 * @date 2025-3-31
 */
@Data
@TableName(value = "mt_book")
@EqualsAndHashCode(callSuper = false)
public class Book extends BaseEntity {

    private String name;

    private Long merchantId;

    private Long storeId;

    private String type;

    private String logo;

    private Long goodsId;

    private Long cateId;

    private String serviceDates;

    private String serviceTimes;

    private String serviceStaffIds;

    private String description;

    private String operator;

    private Integer sort;

    private String status;

}
