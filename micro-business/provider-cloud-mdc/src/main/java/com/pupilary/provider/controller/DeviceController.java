package com.pupilary.provider.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/device")
public class DeviceController {

    @GetMapping(value = "/list")
    public ResponseEntity list() {
        // Todo 设备分页列表
        return ResponseEntity.ok().build();
    }

    @GetMapping(value = "/shortList")
    public ResponseEntity shortList() {
        // Todo 设备简短列表（首页）
        return ResponseEntity.ok().build();
    }

    @GetMapping(value = "/all")
    public ResponseEntity all() {
        // Todo 所有设备简短列表
        return ResponseEntity.ok().build();
    }

    @GetMapping(value = "/{deviceId}")
    public ResponseEntity detail(@PathVariable String deviceId) {
        // Todo 设备详情
        return ResponseEntity.ok().build();
    }

    @GetMapping(value = "/getDeviceBySerialNumber/{sn}")
    public ResponseEntity getDeviceBySerialNumber(@PathVariable String sn) {
        // Todo 按序列号查询
        return ResponseEntity.ok().build();
    }

    @PostMapping
    public ResponseEntity add() {
        // Todo 添加设备
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity edit() {
        // Todo 修改设备
        return ResponseEntity.ok().build();
    }

    @Deprecated
    public ResponseEntity delete() {
        // Todo 删除设备
        return ResponseEntity.ok().build();
    }

    @PostMapping(value = "/export")
    public ResponseEntity export() {
        // Todo 导出 Excel
        return ResponseEntity.ok().build();
    }

    @PostMapping(value = "/assignment")
    public ResponseEntity assignment() {
        // Todo 分配设备给机构
        return ResponseEntity.ok().build();
    }

    @PostMapping(value = "/user/assignment")
    public ResponseEntity userAssignment() {
        // Todo 分配设备给用户
        return ResponseEntity.ok().build();
    }

    @PostMapping(value = "/recovery")
    public ResponseEntity recovery() {
        // Todo 回收设备
        return ResponseEntity.ok().build();
    }

    @GetMapping(value = "/runningStatus")
    public ResponseEntity runningStatus() {
        // Todo 运行状态
        return ResponseEntity.ok().build();
    }

    @GetMapping(value = "/thingsModelValue/{deviceId}")
    public ResponseEntity thingsModelValue(@PathVariable String deviceId) {
        // Todo 物模型实时值
        return ResponseEntity.ok().build();
    }

    @GetMapping(value = "/statistic")
    public ResponseEntity statistic() {
        // Todo 监测数据统计
        return ResponseEntity.ok().build();
    }

}
