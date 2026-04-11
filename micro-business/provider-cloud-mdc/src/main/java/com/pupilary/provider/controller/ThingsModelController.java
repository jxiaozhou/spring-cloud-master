package com.pupilary.provider.controller;

import com.pupilary.provider.model.Product;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/thingsModel")
public class ThingsModelController {

    @GetMapping(value = "/iot/list")
    public ResponseEntity list() {
        // Todo 物模型列表
        return ResponseEntity.ok().build();
    }

    @PostMapping(value = "/iot")
    public ResponseEntity add(@RequestBody Product product) {
        // Todo 新增物模型
        return ResponseEntity.ok().build();
    }

    @PutMapping(value = "/iot")
    public ResponseEntity update(@RequestBody Product product) {
        // Todo 修改物模型
        return ResponseEntity.ok().build();
    }

    @DeleteMapping(value = "/iot/{modelId}")
    public ResponseEntity delete(@PathVariable Long modelId) {
        // Todo 删除物模型
        return ResponseEntity.ok().build();
    }

    @PostMapping(value = "/iot/sync")
    public ResponseEntity sync(@RequestBody Product product) {
        // Todo 同步到设备
        return ResponseEntity.ok().build();
    }

}
