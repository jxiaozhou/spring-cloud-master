package com.pupilary.provider.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.pupilary.provider.model.CouponGoods;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author takesi
 * @date 2025-4-27
 */
@Repository
public interface CouponGoodsMapper extends BaseMapper<CouponGoods> {

    /**
     * @param couponId couponId
     * @return List<CouponGoods>
     */
    List<CouponGoods> getCouponGoods(@Param("couponId") Integer couponId);

}
