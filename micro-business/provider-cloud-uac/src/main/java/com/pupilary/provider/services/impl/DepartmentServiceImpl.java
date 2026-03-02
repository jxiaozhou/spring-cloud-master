package com.pupilary.provider.services.impl;

import com.pupilary.provider.repository.DepartmentRepository;
import com.pupilary.provider.services.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * @author takesi
 */
@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

}
