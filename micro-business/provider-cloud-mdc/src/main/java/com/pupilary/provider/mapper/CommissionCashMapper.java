package com.pupilary.provider.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.pupilary.provider.model.CommissionCash;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
 * @author takesi
 * @date 2025-4-6
 */
@Repository
public interface CommissionCashMapper extends BaseMapper<CommissionCash> {

    /**
     *
     * @param merchantId merchantId
     * @param uuid uuid
     * @param operator operator
     * @return int
     */
    int confirmCommissionCash(@Param("merchantId") Integer merchantId, @Param("uuid") String uuid, @Param("operator") String operator);

    /**
     *
     * @param merchantId merchantId
     * @param uuid uuid
     * @param operator operator
     * @return int
     */
    int cancelCommissionCash(@Param("merchantId") Integer merchantId, @Param("uuid") String uuid, @Param("operator") String operator);

}
