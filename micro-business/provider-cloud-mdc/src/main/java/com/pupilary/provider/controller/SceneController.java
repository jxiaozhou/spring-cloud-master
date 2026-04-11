package com.pupilary.provider.controller;

import com.pupilary.provider.model.Product;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/scene")
public class SceneController {

    @GetMapping(value = "/iot/list")
    public ResponseEntity list() {
        // Todo 场景联动列表
        return ResponseEntity.ok().build();
    }

    @PostMapping(value = "/iot")
    public ResponseEntity add(@RequestBody Product product) {
        // Todo 新增场景
        return ResponseEntity.ok().build();
    }

    @PutMapping(value = "/iot")
    public ResponseEntity update(@RequestBody Product product) {
        // Todo 修改场景
        return ResponseEntity.ok().build();
    }

    @DeleteMapping(value = "/iot/{sceneId}")
    public ResponseEntity delete(@PathVariable Long sceneId) {
        // Todo 删除场景
        return ResponseEntity.ok().build();
    }

    @PostMapping(value = "/iot/trigger/{sceneId}")
    public ResponseEntity trigger(@PathVariable Long sceneId) {
        // Todo 手动触发
        return ResponseEntity.ok().build();
    }

}
