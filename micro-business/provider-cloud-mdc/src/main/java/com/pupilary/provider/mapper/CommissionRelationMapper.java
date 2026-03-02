package com.pupilary.provider.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.pupilary.provider.model.CommissionRelation;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
 * @author takesi
 * @date 2025-4-18
 */
@Repository
public interface CommissionRelationMapper extends BaseMapper<CommissionRelation> {

    /**
     * @param merchantId merchantId
     * @param userId     userId
     * @return record
     */
    Integer getCommissionUserId(@Param("merchantId") Integer merchantId, @Param("userId") Integer userId);

}
