package com.pupilary.provider.query;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author takesi
 */
@Data
public class DepartmentQuery implements Serializable {

    private String name;

    private Date[] createTime;

    private Date[] updateTime;

}
