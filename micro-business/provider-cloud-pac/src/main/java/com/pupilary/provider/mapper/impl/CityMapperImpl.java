package com.pupilary.provider.mapper.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pupilary.provider.mapper.CityMapper;
import com.pupilary.provider.model.City;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Repository;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/**
 * @author takesi
 */
@Repository
public class CityMapperImpl implements CityMapper {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public List<City> getAll() throws IOException {
        ClassPathResource resource = new ClassPathResource("mock/cities.json");
        InputStream inputStream = resource.getInputStream();
        return objectMapper.readValue(inputStream, List.class);
    }
}
