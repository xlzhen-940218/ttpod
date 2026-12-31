package com.sds.android.sdk.lib.p061c.p062a;

import android.content.ContentValues;
import android.database.Cursor;
import com.sds.android.sdk.lib.p061c.p062a.p063a.Entity;
import com.sds.android.sdk.lib.p061c.p062a.p063a.FieldAnnotationReader;
import com.sds.android.sdk.lib.p061c.p062a.p063a.Index;
import com.sds.android.sdk.lib.util.StringUtils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class EntityDescriptor {

    private Class entityClass;

    private FieldAnnotationReader annotationReader;

    private Entity entityAnnotation;

    private LinkedHashMap<String, FieldDescriptor> fieldDescriptors = new LinkedHashMap<>();

    private boolean bindSetter(String setterName, Method[] methods, FieldDescriptor fieldDescriptor) throws Exception {
        Class<?>[] parameterTypes;
        for (Method method : methods) {
            if (setterName.equals(method.getName()) && (parameterTypes = method.getParameterTypes()) != null && parameterTypes.length == 1 && parameterTypes[0] == fieldDescriptor.getFieldType()) {
                int modifiers = method.getModifiers();
                if (!Modifier.isPublic(modifiers) || Modifier.isStatic(modifiers)) {
                    throw new Exception("EntityDescriptor: Invalid Language Modifier " + setterName);
                }
                fieldDescriptor.setSetter(method);
                return true;
            }
        }
        return false;
    }

    public EntityDescriptor(Class cls) throws Exception {
        Class<?>[] parameterTypes;
        this.annotationReader = null;
        this.entityAnnotation = null;
        this.entityClass = cls;
        this.entityAnnotation = (Entity) this.entityClass.getAnnotation(Entity.class);
        this.annotationReader = FieldAnnotationReader.createDefault();
        Method[] methods = cls.getMethods();
        for (Method method : methods) {
            if (method.getDeclaringClass().isAssignableFrom(cls)) {
                String name = method.getName();
                if (name.startsWith("get")) {
                    String fieldName = name.substring("get".length());
                    if (fieldName.length() > 0 && (parameterTypes = method.getParameterTypes()) != null && parameterTypes.length <= 0) {
                        Class<?> returnType = method.getReturnType();
                        if (MappingPolicy.isSupportedType(returnType)) {
                            int modifiers = method.getModifiers();
                            if (!Modifier.isPublic(modifiers) || Modifier.isStatic(modifiers)) {
                                throw new Exception("EntityDescriptor: Invalid Language Modifiers " + name);
                            }
                            FieldDescriptor fieldDescriptor = new FieldDescriptor();
                            if (this.annotationReader.read(fieldDescriptor, method)) {
                                fieldDescriptor.setGetter(method);
                                fieldDescriptor.setFieldType(returnType);
                                if (fieldDescriptor.isAutoIncrement() && fieldDescriptor.getFieldType() != Long.class && fieldDescriptor.getFieldType() != Integer.class && fieldDescriptor.getFieldType() != Short.class) {
                                    throw new Exception("EntityDescriptor: AutoIncrement Field must be Long, Short or Integer !!");
                                }
                                String setterName = "set" + fieldName;
                                if (!bindSetter(setterName, methods, fieldDescriptor)) {
                                    throw new Exception("EntityDescriptor: Invalid Setter " + setterName);
                                }
                                this.fieldDescriptors.put(fieldName, fieldDescriptor);
                            }
                        }
                    }
                }
            }
        }
        Object[] entries = this.fieldDescriptors.entrySet().toArray();
        Arrays.sort(entries, new Comparator<Object>() {
            @Override
            public int compare(Object obj, Object obj2) {
                int order1 = ((FieldDescriptor) ((Map.Entry) obj).getValue()).getOrder();
                int order2 = ((FieldDescriptor) ((Map.Entry) obj2).getValue()).getOrder();
                return Integer.compare(order1, order2);
            }
        });
        this.fieldDescriptors.clear();
        for (Object obj : entries) {
            Map.Entry entry = (Map.Entry) obj;
            this.fieldDescriptors.put((String) entry.getKey(), (FieldDescriptor) entry.getValue());
        }
    }

    public String getTableName() {
        return (this.entityAnnotation == null || this.entityAnnotation.tableName().length() <= 0) ? this.entityClass.getSimpleName() : this.entityAnnotation.tableName();
    }

    private Object getFieldValue(Object entity, String fieldName) throws ClassNotFoundException, NoSuchFieldException, InvocationTargetException {
        validateEntityType(entity);
        Method getter = getGetter(fieldName);
        if (getter == null) {
            throw new NoSuchFieldException("No Such Getter " + fieldName);
        }
        try {
            return getter.invoke(entity, new Object[0]);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return null;
        }
    }

    private void setFieldValue(Object entity, String fieldName, Object value) throws ClassNotFoundException, NoSuchFieldException, InvocationTargetException {
        validateEntityType(entity);
        Method setter = getSetter(fieldName);
        if (setter == null) {
            throw new NoSuchFieldException("No Such Setter " + fieldName);
        }
        try {
            setter.invoke(entity, MappingPolicy.convertValue(value, getFieldType(fieldName)));
        } catch (ClassCastException e) {
            e.printStackTrace();
            throw new IllegalArgumentException("Illegal Argument Cast " + fieldName);
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
        }
    }

    public Object fromCursor(Cursor cursor) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        Object instance = this.entityClass.newInstance();
        int columnCount = cursor.getColumnCount();
        for (int i = 0; i < columnCount; i++) {
            try {
                setFieldValue(instance, cursor.getColumnName(i), cursor.getString(i));
            } catch (ClassNotFoundException | NoSuchFieldException | InvocationTargetException e) {
                e.printStackTrace();
            }
        }
        return instance;
    }

    public ContentValues toContentValues(Object entity, boolean includeNulls) throws ClassNotFoundException {
        ContentValues contentValues = new ContentValues();
        fillContentValues(contentValues, entity, includeNulls);
        return contentValues;
    }

    void fillContentValues(ContentValues contentValues, Object entity, boolean includeNulls) throws ClassNotFoundException {
        validateEntityType(entity);
        for (Map.Entry<String, FieldDescriptor> entry : this.fieldDescriptors.entrySet()) {
            try {
                String key = entry.getKey();
                Object value = getFieldValue(entity, key);
                if (value != null || includeNulls) {
                    MappingPolicy.putContentValue(contentValues, key, value);
                }
            } catch (IllegalArgumentException | NoSuchFieldException | InvocationTargetException e) {
                e.printStackTrace();
            }
        }
    }

    public String buildCreateTableSql() {
        String primaryKeyClause;
        StringBuilder sb = new StringBuilder();
        if (this.entityAnnotation == null || this.entityAnnotation.primaryKey().columns().length <= 0) {
            primaryKeyClause = null;
        } else {
            sb.replace(0, sb.length(), "PRIMARY KEY (");
            sb.append(StringUtils.spliceStringAndArray(", ", (Object[]) this.entityAnnotation.primaryKey().columns()));
            sb.append(")");
            primaryKeyClause = sb.toString();
        }
        ArrayList<String> indexClauses = new ArrayList<>();
        if (this.entityAnnotation != null) {
            for (Index index : this.entityAnnotation.indices()) {
                if (index.columns().length > 0) {
                    sb.replace(0, sb.length(), "INDEX ").append(index.name()).append(" (");
                    sb.append(StringUtils.spliceStringAndArray(", ", (Object[]) index.columns()));
                    sb.append(")");
                    indexClauses.add(sb.toString());
                }
            }
        }
        ArrayList<String> columnDefs = new ArrayList<>();
        for (Map.Entry<String, FieldDescriptor> entry : this.fieldDescriptors.entrySet()) {
            FieldDescriptor descriptor = entry.getValue();
            sb.replace(0, sb.length(), entry.getKey()).append(" ").append(MappingPolicy.getSqlType(descriptor.getFieldType()));
            if (descriptor.isPrimaryKey() && primaryKeyClause == null) {
                sb.append(" PRIMARY KEY");
            }
            if (descriptor.isAutoIncrement()) {
                sb.append(" AUTOINCREMENT");
            }
            if (descriptor.getDefaultValue() != null && descriptor.getDefaultValue().length() > 0) {
                sb.append(" DEFAULT ").append(descriptor.getDefaultValue());
            }
            if (descriptor.getComment() != null && descriptor.getComment().length() > 0) {
                sb.append(" COMMENT ").append("'").append(descriptor.getComment()).append("'");
            }
            columnDefs.add(sb.toString());
        }
        sb.replace(0, sb.length(), "CREATE TABLE IF NOT EXISTS ").append(getTableName()).append(" (").append(StringUtils.arrayToString(", ", columnDefs));
        if (primaryKeyClause != null) {
            sb.append(", ").append(primaryKeyClause);
        }
        if (indexClauses.size() > 0) {
            sb.append(", ").append(StringUtils.arrayToString(", ", indexClauses));
        }
        sb.append(")");
        return sb.toString();
    }

    public String buildDropTableSql() {
        return "DROP TABLE IF EXISTS " + getTableName();
    }

    public boolean isVersionCompatible(int dbVersion) {
        for (String key : this.fieldDescriptors.keySet()) {
            if (this.fieldDescriptors.get(key).getVersion() > dbVersion) {
                return false;
            }
        }
        return true;
    }

    public List<String> buildUpgradeSqlList(int oldVersion, int newVersion) {
        ArrayList<String> sqlList = new ArrayList<>();
        for (String key : this.fieldDescriptors.keySet()) {
            FieldDescriptor descriptor = this.fieldDescriptors.get(key);
            if (descriptor.getVersion() > oldVersion) {
                StringBuilder sb = new StringBuilder();
                sb.append("ALTER TABLE ").append(getTableName()).append(" ADD COLUMN ").append(key).append(" ").append(MappingPolicy.getSqlType(descriptor.getFieldType()));
                if (descriptor.isPrimaryKey()) {
                    sb.append(" PRIMARY KEY");
                }
                if (descriptor.isAutoIncrement()) {
                    sb.append(" AUTOINCREMENT");
                }
                if (descriptor.getDefaultValue() != null && descriptor.getDefaultValue().length() > 0) {
                    sb.append(" DEFAULT ").append(descriptor.getDefaultValue());
                }
                if (descriptor.getComment() != null && descriptor.getComment().length() > 0) {
                    sb.append(" COMMENT ").append("'").append(descriptor.getComment()).append("'");
                }
                sqlList.add(sb.toString());
            }
        }
        return sqlList;
    }

    protected boolean validateEntityType(Object entity) throws ClassNotFoundException {
        if (entity.getClass() != this.entityClass) {
            throw new ClassNotFoundException();
        }
        return true;
    }

    protected Method getGetter(String fieldName) {
        if (this.fieldDescriptors.containsKey(fieldName)) {
            return this.fieldDescriptors.get(fieldName).getGetter();
        }
        return null;
    }

    protected Method getSetter(String fieldName) {
        if (this.fieldDescriptors.containsKey(fieldName)) {
            return this.fieldDescriptors.get(fieldName).getSetter();
        }
        return null;
    }

    protected Class getFieldType(String fieldName) {
        if (this.fieldDescriptors.containsKey(fieldName)) {
            return this.fieldDescriptors.get(fieldName).getFieldType();
        }
        return null;
    }
}
