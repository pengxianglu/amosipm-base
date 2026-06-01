package com.amosipm.cloud.core.annotation;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/**
 * 多数据源
 *
 * @author Amos
 */
@Retention(RetentionPolicy.RUNTIME)
public @interface MultiDBS {

    String value() default "master";
}
