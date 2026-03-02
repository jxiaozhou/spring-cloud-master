package com.pupilary.provider.model;

import com.baomidou.mybatisplus.annotation.TableName;
import com.pupilary.mybatis.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * 优惠券组
 *
 * @author takesi
 * @date 2025-4-27
 */
@Data
@TableName(value = "mt_coupon_group")
@EqualsAndHashCode(callSuper = false)
public class CouponGroup extends BaseEntity {

    /**
     * '商户ID'
     */
    private Long merchantId;

    /**
     * '店铺ID'
     */
    private Long storeId;

    /**
     * '券组名称'
     */
    private String name;

    /**
     * '价值金额'
     */
    private BigDecimal money;

    /**
     * '券种类数量'
     */
    private Integer num;

    /**
     * '发行数量'
     */
    private Integer total;

    /**
     * '备注
     */
    private String description;

    /**
     * '最后操作人'
     */
    private String operator;

    /**
     * 'A：正常；D：删除'
     */
    private String status;

}
