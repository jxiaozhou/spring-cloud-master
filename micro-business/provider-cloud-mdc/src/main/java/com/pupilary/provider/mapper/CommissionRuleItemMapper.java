package com.pupilary.provider.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.pupilary.provider.model.CommissionRuleItem;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;

/**
 * @author takesi
 * @date 2025-4-18
 */
@Repository
public interface CommissionRuleItemMapper extends BaseMapper<CommissionRuleItem> {

    /**
     * @param ruleId     ruleId
     * @param updateTime updateTime
     * @return record
     */
    Integer deleteByRuleId(@Param("ruleId") Integer ruleId, @Param("updateTime") Date updateTime);

}
