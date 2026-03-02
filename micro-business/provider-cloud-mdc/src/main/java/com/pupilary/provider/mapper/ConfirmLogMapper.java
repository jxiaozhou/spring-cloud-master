package com.pupilary.provider.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.pupilary.provider.model.ConfirmLog;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

/**
 * @author takesi
 * @date 2025-4-22
 */
@Repository
public interface ConfirmLogMapper extends BaseMapper<ConfirmLog> {

    /**
     * @param userCouponId userCouponId
     * @return sum
     */
    Long getConfirmNum(@Param("userCouponId") Integer userCouponId);

    /**
     * @param merchantId merchantId
     * @param storeId    storeId
     * @param beginTime  beginTime
     * @param endTime    endTime
     * @return count
     */
    Long getConfirmLogCount(@Param("merchantId") Integer merchantId, @Param("storeId") Integer storeId, @Param("beginTime") Date beginTime, @Param("endTime") Date endTime);

    /**
     * @param orderId orderId
     * @return List<ConfirmLog>
     */
    List<ConfirmLog> getOrderConfirmLogList(@Param("orderId") Integer orderId);
}
