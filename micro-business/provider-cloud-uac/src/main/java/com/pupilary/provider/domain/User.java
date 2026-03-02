package com.pupilary.provider.domain;

import com.pupilary.core.base.BaseEntity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.io.Serializable;
import java.util.Set;

/**
 * @author takesi
 */
@Data
@Entity
@Table(name = "user")
@EqualsAndHashCode(callSuper = true)
public class User extends BaseEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * name
     */
    @Column(name = "name", unique = true, nullable = false, length = 50)
    private String username;

    /**
     * password
     */
    @Column(name = "password", nullable = false)
    private String password;

    /**
     * nick_name
     */
    @Column(name = "nick_name")
    private String nickName;

    @Column(name = "email", unique = true, nullable = false)
    private String email;

    @Column(name = "email_verified", nullable = false, columnDefinition = "default 0")
    private Boolean emailVerified;

    /**
     * phone
     */
    @Column(name = "phone", unique = true)
    private String phone;

    @Column(name = "phone_verified", nullable = false, columnDefinition = "default 0")
    private Boolean phoneVerified;

    /**
     * depart_id
     */
    @Column(name = "depart_id")
    private Long departmentId;

    /**
     * avatar_url
     */
    @Column(name = "avatar_url")
    private String avatarUrl;

    /**
     * roles
     */
    @ManyToMany
    @JoinTable(name = "user_role", joinColumns = @JoinColumn(name = "user_id"),
    inverseJoinColumns = @JoinColumn(name = "role_id"))
    private Set<Role> roles;

    /**
     * enabled
     */
    @Column(name = "enabled")
    private Integer enabled;

}
