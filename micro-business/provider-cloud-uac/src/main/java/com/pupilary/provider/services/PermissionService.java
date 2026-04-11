package com.pupilary.provider.services;

import java.util.List;

/**
 * @author takesi
 */
public interface PermissionService {

    List<String> getUserPermissions(Long userId);

}
