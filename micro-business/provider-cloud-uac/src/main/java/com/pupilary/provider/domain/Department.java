package com.pupilary.provider.domain;

import com.pupilary.core.base.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.LastModifiedBy;

import java.util.Objects;

/**
 * @author takesi
 */
@Data
@Entity
@Table(name = "department")
public class Department extends BaseEntity {

    /**
     * 部门名称
     */
    @Column(name = "name")
    private String name;

    /**
     * 上级ID
     */
    @Column(name = "parent_id")
    private Long parentId;

    /**
     * 子节点数目
     */
    @Column(name = "sub_count")
    private Integer subCount;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 状态
     */
    private Boolean status;

    /**
     * 创建者Id
     */
    @CreatedBy
    @Column(name = "create_id")
    private Long createId;

    /**
     * 修改者Id
     */
    @LastModifiedBy
    @Column(name = "update_id")
    private Long updateId;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;

        Department that = (Department) o;
        return Objects.equals(name, that.name) && Objects.equals(getId(), that.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), name);
    }
}
