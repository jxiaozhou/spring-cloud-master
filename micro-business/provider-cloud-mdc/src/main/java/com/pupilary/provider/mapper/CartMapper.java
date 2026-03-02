package com.pupilary.provider.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.pupilary.provider.model.Cart;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
 * @author takesi
 */
@Repository
public interface CartMapper extends BaseMapper<Cart> {

    /**
     *
     * @param userId userId
     * @param goodsId goodsId
     * @param skuId skuId
     * @return int
     */
    int deleteCartItem(@Param("userId") Integer userId, @Param("goodsId") Integer goodsId, @Param("skuId") Integer skuId);

    /**
     *
     * @param userId userId
     * @return int
     */
    int clearCart(@Param("userId") Integer userId);

    /**
     *
     * @param hangNo hangNo
     * @return int
     */
    int deleteCartByHangNo(@Param("hangNo") String hangNo);

}
