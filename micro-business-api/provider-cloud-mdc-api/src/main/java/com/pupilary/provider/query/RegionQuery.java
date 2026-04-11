package com.pupilary.provider.query;

import lombok.Data;
import lombok.Getter;

import java.io.Serializable;

/**
 * @author takesi
 */
@Data
public class RegionQuery implements Serializable {

    private Long current;

    private Long pageSize;

    private String name;

    private Long parentId;

    private Type type;

    @Getter
    public enum Type {

        /**
         * 国家
         */
        zero(0, "0"),
        /**
         * 省份
         */
        one(1, "1"),
        /**
         * 地市
         */
        two(2, "2"),
        /**
         * 区县
         */
        three(3, "3");

        private final Integer i;

        private final String s;

        Type(int i, String s) {
            this.i = i;
            this.s = s;
        }

        public static Type getInstance(int i) {
            for (Type type : Type.values()) {
                if (type.i == i) {
                    return type;
                }
            }
            throw new IllegalArgumentException("参数错误!");
        }
    }

}


