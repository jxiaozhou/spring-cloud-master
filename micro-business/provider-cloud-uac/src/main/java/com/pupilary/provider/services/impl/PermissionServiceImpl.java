package com.pupilary.provider.services.impl;

import com.pupilary.provider.services.PermissionService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author takesi
 */
@Service
public class PermissionServiceImpl implements PermissionService {

    /**
     * @param userId userId
     * @return
     */
    @Override
    public List<String> getUserPermissions(Long userId) {

        if (userId == 1L) {
            return List.of("user:list", "user:create", "user:update", "user:delete", "order:list", "order:create");
        } else if (userId == 2L) {
            return List.of("user:list", "order:list", "order:create");
        }
        return List.of();
    }

}
