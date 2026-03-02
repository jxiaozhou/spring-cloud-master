package com.pupilary.provider.controller;

import com.pupilary.provider.query.DepartmentQuery;
import com.pupilary.provider.services.DepartmentService;
import com.pupilary.provider.vo.DepartmentVo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author takesi
 */
@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/depart")
public class DepartmentController {

    private final DepartmentService departmentService;

    /**
     * 查询部门
     *
     * @param query 查询条件
     * @return DepartmentVo
     */
    @GetMapping("/list")
    public ResponseEntity<DepartmentVo> queryDepart(DepartmentQuery query) {
        
        return null;
    }

}
