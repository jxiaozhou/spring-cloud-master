package com.pupilary.provider.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.pupilary.provider.model.BookItem;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author takesi
 * @date 2025-4-4
 */
@Repository
public interface BookItemMapper extends BaseMapper<BookItem> {

    /**
     *
     * @param bookId bookId
     * @param date date
     * @param time time
     * @return List<String>
     */
    List<String> getServiceTimes(@Param("bookId") Long bookId, @Param("date") String date, @Param("time") String time);

}
