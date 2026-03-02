package com.pupilary.provider.model;

import lombok.Data;

import java.io.Serializable;

/**
 * 省级信息
 * @author takesi
 */
@Data
public class Province implements Serializable {

    private Long id;

    private String name;

    private String code;

}
