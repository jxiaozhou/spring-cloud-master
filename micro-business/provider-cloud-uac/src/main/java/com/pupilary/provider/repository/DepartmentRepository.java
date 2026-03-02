package com.pupilary.provider.repository;

import com.pupilary.provider.domain.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

/**
 * @author takesi
 */
@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long>, JpaSpecificationExecutor<Department> {

    /**
     *  queryDepartmentById
     * @param id id
     * @return Department
     */
    Department queryDepartmentById(Long id);

}
