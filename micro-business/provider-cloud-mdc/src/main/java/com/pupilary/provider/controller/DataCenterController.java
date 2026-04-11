package com.pupilary.provider.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/datacenter")
public class DataCenterController {

    @GetMapping(value = "/iot/latestData")
    public ResponseEntity getLatestData() {
        // Todo 最新数据
        return ResponseEntity.ok().build();
    }

    @GetMapping(value = "/iot/historyData")
    public ResponseEntity getHistoryData() {
        // Todo 历史数据
        return ResponseEntity.ok().build();
    }

}
