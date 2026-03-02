package com.pupilary.provider.repository;

import com.pupilary.provider.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * @author takesi
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long>, JpaSpecificationExecutor<User> {

    /**
     * queryUserByUsername
     * @param username username
     * @return User
     */
    Optional<User> queryUserByUsername(String username);
}
