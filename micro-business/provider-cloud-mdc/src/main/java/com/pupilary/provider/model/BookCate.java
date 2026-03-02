package com.pupilary.provider.model;

import com.baomidou.mybatisplus.annotation.TableName;
import com.pupilary.mybatis.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 预约分类
 *
 * @author takesi
 * @date 2025-4-4
 */
@Data
@TableName(value = "mt_book_cate")
@EqualsAndHashCode(callSuper = false)
public class BookCate extends BaseEntity {

    private Long merchantId;

    private Long storeId;

    private String name;

    private String logo;

    private String description;

    private Integer sort;

    private String operator;

    private String status;

}
