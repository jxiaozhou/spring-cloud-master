package com.pupilary.provider.model;

import com.baomidou.mybatisplus.annotation.TableName;
import com.pupilary.mybatis.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 预约详情
 *
 * @author takesi
 * @date 2025-4-4
 */
@Data
@TableName(value = "mt_book_item")
@EqualsAndHashCode(callSuper = false)
public class BookItem extends BaseEntity {

    /**
     * 所属商户ID
     */
    private Long merchantId;

    /**
     * 店铺ID
     */
    private Long storeId;

    /**
     * 预约分类ID
     */
    private Long cateId;

    /**
     * 预约ID
     */
    private Long bookId;

    /**
     * 预约用户ID
     */
    private Long userId;

    /**
     * 预约服务ID
     */
    private Long goodsId;

    /**
     * 核销码
     */
    private String verifyCode;

    /**
     * 预约联系人
     */
    private String contact;

    /**
     * 预约手机号
     */
    private String mobile;

    /**
     * 预约日期
     */
    private String serviceDate;

    /**
     * 预约时间段
     */
    private String serviceTime;

    /**
     * 预约员工ID
     */
    private Long serviceStaffId;

    /**
     * 预约说明
     */
    private String remark;

    /**
     * 最后操作人
     */
    private String operator;

    /**
     * 状态
     */
    private String status;

}
