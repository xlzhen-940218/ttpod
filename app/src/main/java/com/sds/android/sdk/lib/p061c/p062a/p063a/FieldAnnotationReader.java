package com.sds.android.sdk.lib.p061c.p062a.p063a;

import com.sds.android.sdk.lib.p061c.p062a.FieldDescriptor;
import java.lang.reflect.Method;

public abstract class FieldAnnotationReader {
    public abstract boolean read(FieldDescriptor fieldDescriptor, Method method);

    public static FieldAnnotationReader createDefault() {
        return new FieldAnnotationReader() {
            @Override
            public boolean read(FieldDescriptor fieldDescriptor, Method method) {
                Field field = (Field) method.getAnnotation(Field.class);
                if (field != null) {
                    fieldDescriptor.setOrder(field.order());
                    fieldDescriptor.setVersion(field.version());
                    fieldDescriptor.setPrimaryKey(field.primaryKey());
                    fieldDescriptor.setNullable(field.nullable());
                    fieldDescriptor.setAutoIncrement(field.autoIncrement());
                    fieldDescriptor.setDefaultValue(field.defaultValue());
                    fieldDescriptor.setComment(field.comment());
                }
                return field != null;
            }
        };
    }
}
