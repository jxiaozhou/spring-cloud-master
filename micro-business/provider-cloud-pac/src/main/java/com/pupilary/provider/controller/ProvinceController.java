package com.pupilary.provider.controller;

import com.pupilary.provider.model.Province;
import com.pupilary.provider.service.ProvinceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/province")
public class ProvinceController {


    private final ProvinceService provinceService;

    @GetMapping(value = "/list")
    public List<Province> getAllProvinces() {
        return provinceService.getAllProvinces();
    }

}
