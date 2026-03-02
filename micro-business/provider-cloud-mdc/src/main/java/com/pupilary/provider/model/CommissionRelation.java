package com.pupilary.provider.model;

import com.baomidou.mybatisplus.annotation.TableName;
import com.pupilary.mybatis.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 会员分销关系
 *
 * @author takesi
 * @date 2025-4-18
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName(value = "mt_commission_relation")
public class CommissionRelation extends BaseEntity {

    /**
     * '商户ID'
     */
    private Long merchantId;

    /**
     * '邀请会员ID'
     */
    private Long userId;

    /**
     * '等级
     */
    private Integer level;

    /**
     * '邀请码'
     */
    private String inviteCode;

    /**
     * '被邀请会员ID'
     */
    private Long subUserId;

    /**
     * '说明'
     */
    private String description;

    /**
     * 状态，A：激活；D：删除
     */
    private String status;

    /**
     * '最后操作人
     */
    private String operator;

}
