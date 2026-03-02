package com.pupilary.provider.model;

import com.baomidou.mybatisplus.annotation.TableName;
import com.pupilary.mybatis.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * 余额变化
 *
 * @author takesi
 * @date 2025-3-31
 */
@Data
@TableName(value = "mt_balance")
@EqualsAndHashCode(callSuper = false)
public class Balance extends BaseEntity {

    private Long merchantId;

    private Long storeId;

    private String mobile;

    private Long userId;

    private String orderSn;

    private BigDecimal amount;

    private String description;

    private String operator;

    private String status;

}
