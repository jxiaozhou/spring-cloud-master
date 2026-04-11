package com.pupilary.provider.controller;

import com.pupilary.provider.query.RegionQuery;
import com.pupilary.provider.service.RegionService;
import com.pupilary.provider.vo.RegionVo;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author takesi
 */
@RestController
@AllArgsConstructor
@RequestMapping(value = "/region")
public class RegionController {

    private final RegionService regionService;

    /**
     * 分页查询
     *
     * @return RegionVo
     */
    @GetMapping(value = "/list")
    public ResponseEntity<RegionVo> queryRegion(RegionQuery regionQuery) {

        return ResponseEntity.ok(null);
    }

    /**
     * 查询地区信息
     *
     * @param id id
     * @return region
     */
    @GetMapping(value = "/{id}")
    public ResponseEntity<RegionVo> getRegionById(@PathVariable Long id) {
        RegionVo regionVo = regionService.getRegionById(id);
        return ResponseEntity.ok(regionVo);
    }

    /**
     * 地区列表
     *
     * @param parentId parentId
     * @return List
     */
    @GetMapping(value = "/list/parent/{parentId}")
    public ResponseEntity<List<RegionVo>> list(@PathVariable Long parentId) {
        List<RegionVo> result = regionService.getRegionByParentId(parentId);
        return ResponseEntity.ok(result);
    }

    @GetMapping(value = "/provinces")
    public ResponseEntity<List<RegionVo>> provinceList() {
        List<RegionVo> result = regionService.getRegionByType(RegionQuery.Type.one);
        return ResponseEntity.ok(result);
    }

}
