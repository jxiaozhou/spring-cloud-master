package com.pupilary.provider.service.impl;

import com.pupilary.provider.mapper.ProvinceMapper;
import com.pupilary.provider.model.Province;
import com.pupilary.provider.service.ProvinceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

/**
 * @author takesi
 */
@Service
@RequiredArgsConstructor
public class ProvinceServiceImpl implements ProvinceService {

    private final ProvinceMapper provinceMapper;

    @Override
    public List<Province> getAllProvinces() {
        try {
            return provinceMapper.getProvinces();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
