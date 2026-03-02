package com.pupilary.provider.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.pupilary.mybatis.base.PageEntity;
import com.pupilary.provider.mapper.ProductMapper;
import com.pupilary.provider.model.Product;
import com.pupilary.provider.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * @author takesi
 */
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductMapper productMapper;

    @Override
    public PageEntity<Product> getProductsByPage(Long current, Long size) {
        LambdaQueryWrapper<Product> queryWrapper = new LambdaQueryWrapper<>();
        IPage<Product> page = new Page<>(current, size);
        IPage<Product> result = productMapper.selectPage(page, queryWrapper);
        return new PageEntity<>(result);
    }
}
