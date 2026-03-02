package com.pupilary.provider.model;

import com.baomidou.mybatisplus.annotation.TableName;
import com.pupilary.mybatis.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 卡券商品
 *
 * @author takesi
 * @date 2025-4-27
 */
@Data
@TableName(value = "mt_coupon_goods")
@EqualsAndHashCode(callSuper = false)
public class CouponGoods extends BaseEntity {

    /**
     * '卡券ID'
     */
    private Long couponId;

    /**
     * '商品ID'
     */
    private Long goodsId;

    /**
     * '状态'
     */
    private String status;

}
