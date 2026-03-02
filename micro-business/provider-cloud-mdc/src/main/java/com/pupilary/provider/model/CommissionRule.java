package com.pupilary.provider.model;

import com.baomidou.mybatisplus.annotation.TableName;
import com.pupilary.mybatis.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 方案规则
 *
 * @author takesi
 * @date 2025-4-18
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName(value = "mt_commission_rule")
public class CommissionRule extends BaseEntity {

    /**
     * '规则名称
     */
    private String name;

    /**
     * '方案类型'
     */
    private String type;

    /**
     * 方案对象,member:会员分销；staff：员工提成
     */
    private String target;

    /**
     * '商户ID'
     */
    private Long merchantId;

    /**
     * '店铺ID'
     */
    private Long storeId;

    /**
     * '适用店铺'
     */
    private String storeIds;

    /**
     * '备注信息'
     */
    private String description;

    /**
     * '最后操作人'
     */
    private String operator;

    /**
     * '状态，A：激活；N：禁用；D：删除'
     */
    private String status;

}
