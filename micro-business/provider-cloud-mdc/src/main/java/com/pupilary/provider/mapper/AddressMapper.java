package com.pupilary.provider.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.pupilary.provider.model.Address;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
 * @author takesi
 * @date 2025-3-31
 */
@Repository
public interface AddressMapper extends BaseMapper<Address> {

    /**
     * 设置默认收货地址
     *
     * @param id     primary key
     * @param userId userId
     * @return int
     */
    int setDefault(@Param("id") Long id, @Param("userId") Long userId);

}
