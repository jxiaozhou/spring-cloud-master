package com.pupilary.provider.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.pupilary.provider.model.Coupon;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author takesi
 * @date 2025-4-22
 */
@Repository
public interface CouponMapper extends BaseMapper<Coupon> {

    /**
     * @param groupId groupId
     * @return long
     */
    Long queryNumByGroupId(@Param("groupId") Integer groupId);

    /**
     * @param groupId groupId
     * @return List<Coupon>
     */
    List<Coupon> queryByGroupId(@Param("groupId") Integer groupId);

}
