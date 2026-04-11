package com.pupilary.provider.service;

import com.pupilary.provider.query.RegionQuery;
import com.pupilary.provider.vo.RegionVo;

import java.util.List;

/**
 * @author takesi
 */
public interface RegionService {

    /**
     * getRegion
     *
     * @param id id
     * @return region
     */
    RegionVo getRegionById(Long id);

    /**
     * 根据parentId查询所有Region
     *
     * @param parentId parentId
     * @return List
     */
    List<RegionVo> getRegionByParentId(Long parentId);

    /**
     * 根据type查询Region
     *
     * @param type type
     * @return List
     */
    List<RegionVo> getRegionByType(RegionQuery.Type type);
}
