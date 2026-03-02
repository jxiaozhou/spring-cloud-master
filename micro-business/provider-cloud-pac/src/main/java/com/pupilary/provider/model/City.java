package com.pupilary.provider.model;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author takesi
 */
@Data
public class City implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private Long id;

    private String name;

    private String code;

    private Long provinceId;
}
