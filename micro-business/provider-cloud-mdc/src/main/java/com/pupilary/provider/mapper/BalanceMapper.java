package com.pupilary.provider.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.pupilary.provider.model.Balance;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 余额变化表 Mapper 接口
 *
 * @author takesi
 * @date 2025-3-31
 */
@Repository
public interface BalanceMapper extends BaseMapper<Balance> {

    /**
     * @param orderSn orderSn
     * @return List<Balance>
     */
    List<Balance> queryBalanceByOrderSn(@Param("orderSn") String orderSn);

}
