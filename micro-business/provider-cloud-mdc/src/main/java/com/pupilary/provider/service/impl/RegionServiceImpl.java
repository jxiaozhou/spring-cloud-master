package com.pupilary.provider.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.pupilary.provider.mapper.RegionMapper;
import com.pupilary.provider.model.Region;
import com.pupilary.provider.query.RegionQuery;
import com.pupilary.provider.service.RegionService;
import com.pupilary.provider.vo.RegionVo;
import lombok.AllArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author takesi
 */
@Service
@AllArgsConstructor
public class RegionServiceImpl implements RegionService {

    private final RegionMapper regionMapper;

    /**
     * @param id id
     * @return region
     */
    @Override
    public RegionVo getRegionById(Long id) {
        Region region = regionMapper.selectById(id);

        if (!Objects.isNull(region)) {
            RegionVo regionVo = new RegionVo();
            BeanUtils.copyProperties(region, regionVo);
            return regionVo;
        }
        return null;
    }

    /**
     * @param parentId parentId
     * @return
     */
    @Override
    public List<RegionVo> getRegionByParentId(Long parentId) {
        LambdaQueryWrapper<Region> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Region::getParentId, parentId);
        List<Region> result = regionMapper.selectList(queryWrapper);

        List<RegionVo> regionVoList = new ArrayList<>();
        if (!result.isEmpty()) {
            result.forEach(region -> {
                RegionVo regionVo = new RegionVo();
                BeanUtils.copyProperties(region, regionVo);
                regionVoList.add(regionVo);
            });
        }
        return regionVoList;
    }

    /**
     * @param type type
     * @return
     */
    @Override
    public List<RegionVo> getRegionByType(RegionQuery.Type type) {
        LambdaQueryWrapper<Region> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Region::getType, type.getI());
        List<Region> result = regionMapper.selectList(queryWrapper);
        List<RegionVo> regionVoList = new ArrayList<>();

        if (!result.isEmpty()) {
            result.forEach(region -> {
                RegionVo regionVo = new RegionVo();
                BeanUtils.copyProperties(region, regionVo);
                regionVoList.add(regionVo);
            });
        }
        return regionVoList;
    }
}
