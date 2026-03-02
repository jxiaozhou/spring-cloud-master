package com.pupilary.provider.mapper;

import com.pupilary.provider.model.City;

import java.io.IOException;
import java.util.List;

/**
 * @author takesi
 */
public interface CityMapper {

    List<City> getAll() throws IOException;

}
