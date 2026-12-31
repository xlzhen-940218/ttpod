package com.sds.android.sdk.lib.p061c.p062a.p063a;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface Field {
    int order() default 0;

    int version();

    boolean primaryKey() default false;

    boolean nullable() default false;

    boolean autoIncrement() default false;

    String defaultValue() default "";

    String comment() default "";
}
