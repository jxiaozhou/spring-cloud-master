package com.pupilary.provider.model;

import com.baomidou.mybatisplus.annotation.TableName;
import com.pupilary.mybatis.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * @author takesi
 * @date 2025-4-18
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName(value = "mt_commission_rule_item")
public class CommissionRuleItem extends BaseEntity {

    /**
     * '分佣类型
     */
    private String type;

    /**
     * '规则ID
     */
    private String ruleId;

    /**
     * '商户ID
     */
    private Long merchantId;

    /**
     * '适用店铺'
     */
    private Long storeId;

    /**
     * '分佣对象'
     */
    private String target;

    /**
     * '对象ID
     */
    private Long targetId;

    /**
     * '提成方式（按比例/固定金额）'
     */
    private String method;

    /**
     * '适用店铺'
     */
    private String storeIds;

    /**
     * '散客佣金'
     */
    private BigDecimal guest;

    /**
     * '二级散客佣金'
     */
    private BigDecimal subGuest;

    /**
     * '会员佣金
     */
    private BigDecimal member;

    /**
     * '二级会员佣金'
     */
    private BigDecimal subMember;

    /**
     * '最后操作人'
     */
    private String operator;

    /**
     * '状态，A：激活；N：禁用；D：删除'
     */
    private String status;

}
