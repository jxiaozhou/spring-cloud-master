package com.pupilary.provider.controller;

import com.pupilary.mybatis.base.PageEntity;
import com.pupilary.provider.model.Product;
import com.pupilary.provider.service.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * @author takesi
 */
@RestController
@AllArgsConstructor
@RequestMapping(value = "/product")
public class ProductController{

    private final ProductService productService;

    @GetMapping(value = "/{id}/info")
    public ResponseEntity<Product> getProduct(@PathVariable(name = "id") Long id) {
        //TODO 查询商品详细信息
        return ResponseEntity.ok(null);
    }

    @GetMapping("/page")
    public ResponseEntity<PageEntity<Product>> getProductsByPage(@RequestParam(defaultValue = "1") Long current, @RequestParam(defaultValue = "10") Long size) {
        PageEntity<Product> pageResponse = productService.getProductsByPage(current, size);
        return new ResponseEntity<>(pageResponse, HttpStatus.OK);
    }

}
