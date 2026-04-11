package com.pupilary.core.annotation;

import java.lang.annotation.*;

/**
 * @author takesi
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.METHOD, ElementType.TYPE})
public @interface RequirePermission {

    // 需要的权限编码（如 "user:delete", "order:create"）
    String[] value() default {};

    // 逻辑关系：AND 需要同时满足所有权限，OR 满足任意一个即可
    Logical logical() default Logical.AND;

    // 是否需要租户隔离
    boolean requireTenant() default false;

    public enum Logical {
        AND, OR
    }

}
