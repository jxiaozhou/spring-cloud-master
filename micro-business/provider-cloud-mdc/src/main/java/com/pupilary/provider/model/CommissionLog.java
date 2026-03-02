package com.pupilary.provider.model;

import com.baomidou.mybatisplus.annotation.TableName;
import com.pupilary.mybatis.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 佣金记录
 *
 * @author takesi
 * @date 2025-4-6
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName(value = "mt_commission_log")
public class CommissionLog extends BaseEntity {

    private Long merchantId;

    private String target;

    private String type;

    private Integer level;

    private Long userId;

    private Long storeId;

    private Long staffId;

    private Long orderId;

    private BigDecimal amount;

    private Long ruleId;

    private Long ruleItemId;

    private String description;

    private String settleUuid;

    private Long cashId;

    private String isCash;

    private Date cashTime;

    private String status;

    private String operator;

}
