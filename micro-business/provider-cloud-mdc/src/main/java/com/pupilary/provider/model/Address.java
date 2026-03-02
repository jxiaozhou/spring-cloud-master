package com.pupilary.provider.model;

import com.baomidou.mybatisplus.annotation.TableName;
import com.pupilary.mybatis.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 会员地址
 *
 * @author takesi
 * @date 2025-3-31
 */
@Data
@TableName(value = "mt_address")
@EqualsAndHashCode(callSuper = false)
public class Address extends BaseEntity {

    /**
     * 用户Id
     */
    private Long userId;

    /**
     * 收货人姓名
     */
    private String userName;

    /**
     * 收货人联系方式
     */
    private String mobile;

    /**
     * 省份id
     */
    private Long provinceId;

    /**
     * 城市id
     */
    private Long cityId;

    /**
     * 区/县id
     */
    private Long regionId;

    /**
     * 详细地址
     */
    private String detail;

    /**
     * 是否默认
     */
    private Boolean isDefault;

    /**
     * 状态
     */
    private String status;

}
