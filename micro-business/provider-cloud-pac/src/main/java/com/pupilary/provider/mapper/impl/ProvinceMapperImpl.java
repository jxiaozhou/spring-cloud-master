package com.pupilary.provider.mapper.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pupilary.provider.mapper.ProvinceMapper;
import com.pupilary.provider.model.Province;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Repository;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/**
 * @author takesi
 */
@Repository
public class ProvinceMapperImpl implements ProvinceMapper {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public List<Province> getProvinces() throws IOException {
        ClassPathResource resource = new ClassPathResource("mock/provinces.json");
        InputStream inputStream = resource.getInputStream();
        return objectMapper.readValue(inputStream, List.class);
    }

}
