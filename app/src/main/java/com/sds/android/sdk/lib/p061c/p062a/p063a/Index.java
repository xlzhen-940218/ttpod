package com.sds.android.sdk.lib.p061c.p062a.p063a;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface Index {
    String name();

    String[] columns();
}
