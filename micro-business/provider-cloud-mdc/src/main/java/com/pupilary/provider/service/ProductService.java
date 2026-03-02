package com.pupilary.provider.service;

import com.pupilary.mybatis.base.PageEntity;
import com.pupilary.provider.model.Product;

/**
 * @author takesi
 */
public interface ProductService {

    /**
     *
     * @param current 页码
     * @param size 页大小
     * @return Product
     */
    PageEntity<Product> getProductsByPage(Long current, Long size);

}
