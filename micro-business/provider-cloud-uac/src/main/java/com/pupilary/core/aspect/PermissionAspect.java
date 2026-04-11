package com.pupilary.core.aspect;

import com.pupilary.core.annotation.RequirePermission;
import com.pupilary.core.aspect.exception.PermissionDeniedException;
import com.pupilary.provider.services.PermissionService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.Arrays;
import java.util.List;

@Aspect
@Component
@AllArgsConstructor
public class PermissionAspect {

    private final PermissionService permissionService;

    @Before("@annotation(requirePermission)")
    public void checkPermission(JoinPoint joinPoint, RequirePermission requirePermission) {
        // 1. 获取当前请求
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        assert attributes != null;
        HttpServletRequest request = attributes.getRequest();

        // 2. 从请求头中提取网关透传的用户信息
        String userId = request.getHeader("X-User-Id");
        String rolesStr = request.getHeader("X-Roles");
        String tenantId = request.getHeader("X-Tenant-Id");
        List<String> roles = rolesStr != null ? Arrays.asList(rolesStr.split(",")) : List.of();

        // 3. 校验租户隔离
        if (requirePermission.requireTenant()) {
            String requestTenantId = request.getHeader("X-Tenant-Id");
            if (requestTenantId == null || !requestTenantId.equals(tenantId)) {
                throw new PermissionDeniedException("Tenant mismatch");
            }
        }

        // 4. 获取需要的权限列表
        String[] requiredPermissions = requirePermission.value();
        if (requiredPermissions.length == 0) {
            return; // 没有指定权限，默认通过
        }

        // 5. 获取用户实际拥有的权限（从数据库或缓存中查询）
        List<String> userPermissions = permissionService.getUserPermissions(Long.valueOf(userId));

        // 6. 根据逻辑关系校验权限
        boolean hasPermission;
        if (requirePermission.logical() == RequirePermission.Logical.AND) {
            hasPermission = Arrays.stream(requiredPermissions)
                    .allMatch(userPermissions::contains);
        } else {
            hasPermission = Arrays.stream(requiredPermissions)
                    .anyMatch(userPermissions::contains);
        }

        if (!hasPermission) {
            throw new PermissionDeniedException(
                    String.format("Missing required permissions: %s (logical=%s)",
                            Arrays.toString(requiredPermissions), requirePermission.logical())
            );
        }
    }

}
