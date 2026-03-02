package com.pupilary.provider.model;

import com.baomidou.mybatisplus.annotation.TableName;
import com.pupilary.mybatis.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 核销记录
 *
 * @author takesi
 * @date 2025-4-22
 */
@Data
@TableName(value = "mt_confirm_log")
@EqualsAndHashCode(callSuper = false)
public class ConfirmLog extends BaseEntity {

    /**
     * '编码'
     */
    private String code;

    /**
     * '核销金额'
     */
    private BigDecimal amount;

    /**
     * '卡券ID'
     */
    private Long couponId;

    /**
     * '用户券ID'
     */
    private Long userCouponId;

    /**
     * '订单ID'
     */
    private Long orderId;

    /**
     * '卡券所属用户ID'
     */
    private Long userId;

    /**
     * '核销者用户ID'
     */
    private Long operatorUserId;

    /**
     * '商户ID
     */
    private Long merchantId;

    /**
     * '核销店铺ID'
     */
    private Long storeId;

    /**
     * '状态，A正常核销；D：撤销使用'
     */
    private String status;

    /**
     * '撤销时间'
     */
    private Date cancelTime;

    /**
     * '最后操作人'
     */
    private String operator;

    /**
     * '操作来源user_id对应表t_account 还是 mt_user'
     */
    private String operator_from;

    /**
     * '备注信息'
     */
    private String remark;

}
