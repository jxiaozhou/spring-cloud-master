package com.pupilary.provider.model;

import com.baomidou.mybatisplus.annotation.TableName;
import com.pupilary.mybatis.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 会员端焦点图
 *
 * @author takesi
 * @date 2025-3-31
 */
@Data
@TableName(value = "mt_banner")
@EqualsAndHashCode(callSuper = false)
public class Banner extends BaseEntity {

    private String title;

    private Long merchantId;

    private Long storeId;

    private String url;

    private String image;

    private String description;

    private String operator;

    private Integer sort;

    private String status;

}
