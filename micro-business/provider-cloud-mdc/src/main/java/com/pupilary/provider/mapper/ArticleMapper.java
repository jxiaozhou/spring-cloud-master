package com.pupilary.provider.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.pupilary.provider.model.Article;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
 * @author takesi
 * @date 2025-3-31
 */
@Repository
public interface ArticleMapper extends BaseMapper<Article> {

    /**
     * 点击文章
     *
     * @param id id
     * @return int
     */
    int increaseClick(@Param("id") Long id);

}
