package com.pupilary.provider.controller;

import com.pupilary.provider.model.Product;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * @author takesi
 */
@RestController
@AllArgsConstructor
@RequestMapping(value = "/product")
public class ProductController {

    @GetMapping(value = "/iot/list")
    public ResponseEntity iotProductList() {
        // Todo 产品分页列表
        return ResponseEntity.ok().build();
    }

    @GetMapping(value = "/iot/shortList")
    public ResponseEntity iotProductShortList() {
        // Todo 产品简短列表
        return ResponseEntity.ok().build();
    }

    @GetMapping(value = "/iot/{productId}")
    public ResponseEntity iotProductDetail(@PathVariable Long productId) {
        // Todo 产品详情
        return ResponseEntity.ok().build();
    }

    @PostMapping(value = "/iot")
    public ResponseEntity add(@RequestBody Product product) {
        // Todo 新增产品
        return ResponseEntity.ok().build();
    }

    @DeleteMapping(value = "/iot/{productId}")
    public ResponseEntity delete(@PathVariable Long productId) {
        // Todo 删除产品
        return ResponseEntity.ok().build();
    }

    @PutMapping(value = "/iot/status")
    public ResponseEntity updateStatus(@RequestBody Product product) {
        // Todo 发布/下架产品
        return ResponseEntity.ok().build();
    }

    @PostMapping(value = "/iot/copy")
    public ResponseEntity copyProduct(@RequestBody Product product) {
        // Todo 复制产品
        return ResponseEntity.ok().build();
    }

}
