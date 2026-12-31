package com.sds.android.sdk.lib.p061c.p062a.p063a;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface Entity {
    String tableName() default "";

    PrimaryKey primaryKey() default @PrimaryKey;

    Index[] indices() default {};
}
