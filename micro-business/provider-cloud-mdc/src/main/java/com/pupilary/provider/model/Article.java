package com.pupilary.provider.model;

import com.baomidou.mybatisplus.annotation.TableName;
import com.pupilary.mybatis.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 文章
 *
 * @author takesi
 * @date 2025-3-31
 */
@Data
@TableName(value = "mt_article")
@EqualsAndHashCode(callSuper = false)
public class Article extends BaseEntity {

    private Long storeId;

    private Long merchantId;

    private String title;

    private String brief;

    private String url;

    private String image;

    private String description;

    private Integer click;

    private String operator;

    private String status;

}
