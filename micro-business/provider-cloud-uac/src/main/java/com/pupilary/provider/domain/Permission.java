package com.pupilary.provider.domain;

import com.pupilary.core.base.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * @#author takesi
 */
@Data
@Entity
@Table(name = "permission")
@EqualsAndHashCode(callSuper = true)
public class Permission extends BaseEntity implements Serializable {

    @Column(name = "name")
    private String name;

    @Column(name = "url")
    private String url;

    @Column(name = "parent_id")
    private Long parentId;

    @Column(name = "action")
    private String action;
}
