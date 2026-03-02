package com.pupilary.provider.mapper;

import com.pupilary.provider.model.Province;

import java.io.IOException;
import java.util.List;

/**
 * @author takesi
 */
public interface ProvinceMapper {

    /**
     * getProvinces
     *
     * @return
     * @throws IOException
     */
    List<Province> getProvinces() throws IOException;

}
