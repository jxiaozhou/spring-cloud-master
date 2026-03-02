package com.pupilary.provider.model;

import com.baomidou.mybatisplus.annotation.TableName;
import com.pupilary.mybatis.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 购物车
 *
 * @author takesi
 * @date 2025-4-4
 */
@Data
@TableName(value = "mt_cart")
@EqualsAndHashCode(callSuper = false)
public class Cart extends BaseEntity {

    private Long userId;

    private Long merchantId;

    private Long storeId;

    private String isVisitor;

    private String hangNo;

    private Long skuId;

    private Long goodsId;

    private Integer num;

    private String status;

}
