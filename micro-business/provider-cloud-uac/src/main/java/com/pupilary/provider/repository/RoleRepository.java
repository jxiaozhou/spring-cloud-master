package com.pupilary.provider.repository;

import com.pupilary.provider.domain.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Set;

/**
 * @author takesi
 */
@Repository
public interface RoleRepository extends JpaRepository<Role, Long>, JpaSpecificationExecutor<Role> {

    /**
     * 集合查询角色信息
     * @param ids ids
     * @return Set
     */
    Set<Role> findRolesInIds(Set<Long> ids);

}
