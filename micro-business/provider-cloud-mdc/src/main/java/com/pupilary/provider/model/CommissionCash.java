package com.pupilary.provider.model;

import com.baomidou.mybatisplus.annotation.TableName;
import com.pupilary.mybatis.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * 分佣提现记录
 *
 * @author takesi
 * @date 2025-4-6
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName(value = "mt_commission_cash")
public class CommissionCash extends BaseEntity {

    private String settleNo;

    private String uuid;

    private Long merchantId;

    private Long storeId;

    private Long userId;

    private Long staffId;

    private BigDecimal amount;

    private String description;

    private String operator;

    private String status;

}
