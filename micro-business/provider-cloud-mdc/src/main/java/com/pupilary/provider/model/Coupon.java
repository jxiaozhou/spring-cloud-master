package com.pupilary.provider.model;

import com.baomidou.mybatisplus.annotation.TableName;
import com.pupilary.mybatis.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 卡券信息
 *
 * @author takesi
 * @date 2025-4-22
 */
@Data
@TableName(value = "mt_coupon")
@EqualsAndHashCode(callSuper = false)
public class Coupon extends BaseEntity {

    /**
     * '商户ID'
     */
    private Long merchant_id;

    /**
     * '店铺ID'
     */
    private Long storeId;

    /**
     * '券组ID'
     */
    private Long groupId;

    /**
     * '券类型，C优惠券；P预存卡；T集次卡'
     */
    private String type;

    /**
     * '券名称
     */
    private String name;

    /**
     * '是否允许转赠'
     */
    private Boolean isGive;

    /**
     * '适用会员等级'
     */
    private String gradeIds;

    /**
     * '获得卡券所消耗积分'
     */
    private Integer point;

    /**
     * '适用商品：allGoods、parkGoods'
     */
    private String applyGoods;

    /**
     * '领取码'
     */
    private String receiveCode;

    /**
     * '使用专项'
     */
    private String useFor;

    /**
     * '过期类型
     */
    private String expireType;

    /**
     * '有效期，单位：天'
     */
    private Integer expireTime;

    /**
     * '开始有效期'
     */
    private Date beginTime;

    /**
     * '结束有效期
     */
    private Date endTime;

    /**
     * '面额
     */
    private BigDecimal amount;

    /**
     * '发放方式'
     */
    private String sendWay;

    /**
     * '每次发放数量'
     */
    private Integer sendNum;

    /**
     * '发行数量'
     */
    private Integer total;

    /**
     * '每人拥有数量限制'
     */
    private Integer limitNum;

    /**
     * '不可用日期，逗号隔开。周末：weekend；其他：2019-01-02_2019-02-09'
     */
    private String exceptTime;

    /**
     * '所属店铺ID,逗号隔开'
     */
    private String storeIds;

    /**
     * '描述信息
     */
    private String description;

    /**
     * '效果图片'
     */
    private String image;

    /**
     * '后台备注'
     */
    private String remarks;

    /**
     * '获取券的规则'
     */
    private String inRule;

    /**
     * '核销券的规则'
     */
    private String outRule;

    /**
     * '最后操作人'
     */
    private String operator;

    /**
     * 'A：正常；D：删除'
     */
    private String status;

}
