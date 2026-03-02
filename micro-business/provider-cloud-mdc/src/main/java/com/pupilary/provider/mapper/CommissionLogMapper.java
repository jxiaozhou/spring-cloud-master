package com.pupilary.provider.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.pupilary.provider.model.CommissionLog;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
 * @author takesi
 * @date 2025-4-6
 */
@Repository
public interface CommissionLogMapper extends BaseMapper<CommissionLog> {

    /**
     * @param merchantId merchantId
     * @param uuid       uuid
     * @param operator   operator
     * @return int
     */
    int confirmCommissionLog(@Param("merchantId") Integer merchantId, @Param("uuid") String uuid, @Param("operator") String operator);

    /**
     * @param merchantId merchantId
     * @param uuid       uuid
     * @param operator   operator
     * @return int
     */
    int cancelCommissionLog(@Param("merchantId") Integer merchantId, @Param("uuid") String uuid, @Param("operator") String operator);


}
