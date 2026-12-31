package com.sds.android.sdk.lib.p061c;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.sds.android.sdk.lib.p061c.p062a.EntityDescriptor;
import com.sds.android.sdk.lib.util.LogUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SqliteStorageImpl extends SqliteStorage {

    private Map<String, EntityDescriptor> entityDescriptors = new HashMap<>();

    private Context context;

    private String dbName;

    private int dbVersion;

    private OnUpgradeListener upgradeListener;

    private SQLiteDatabase database;

    public interface OnUpgradeListener {
        void onUpgrade(int oldVersion, int newVersion);
    }

    public void registerEntity(Class entityClass) {
        if (!this.entityDescriptors.containsValue(entityClass)) {
            try {
                EntityDescriptor entityDescriptor = new EntityDescriptor(entityClass);
                if (!entityDescriptor.isVersionCompatible(this.dbVersion)) {
                    throw new RuntimeException("SqliteStroageImpl Field version must be less than current database version !!");
                }
                this.entityDescriptors.put(entityClass.getSimpleName(), entityDescriptor);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    private EntityDescriptor getEntityDescriptor(String className) {
        if (this.entityDescriptors.containsKey(className)) {
            return this.entityDescriptors.get(className);
        }
        return null;
    }

    private SQLiteDatabase getWritableDatabase() {
        SQLiteDatabase db;
        synchronized (this.context) {
            if (this.database == null) {
                this.database = new DatabaseHelper(this.context).getWritableDatabase();
            }
            db = this.database;
        }
        return db;
    }

    public SqliteStorageImpl(Context context, String dbName, int dbVersion, OnUpgradeListener upgradeListener) {
        this.context = context;
        this.dbName = dbName;
        this.dbVersion = dbVersion;
        this.upgradeListener = upgradeListener;
    }

    public void initAsync() {
        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                SqliteStorageImpl.this.getWritableDatabase();
            }
        });
        thread.setDaemon(true);
        thread.setPriority(10);
        thread.start();
    }

    public boolean isOpen() {
        return getWritableDatabase().isOpen();
    }

    public <Entity> List<Entity> query(Entity condition, boolean distinct) {
        EntityDescriptor descriptor;
        Cursor cursor = null;
        if (isOpen() && (descriptor = getEntityDescriptor(condition.getClass().getSimpleName())) != null) {
            String tableName = descriptor.getTableName();
            try {
                Map.Entry<String, String[]> whereClause = buildWhereClause(descriptor, condition);
                cursor = getWritableDatabase().query(distinct, tableName, null, whereClause.getKey(), whereClause.getValue(), null, null, null, null);
                ArrayList<Entity> results = new ArrayList<>();
                if (cursor == null || !cursor.moveToFirst()) {
                    return results;
                }
                do {
                    try {
                        results.add((Entity) descriptor.fromCursor(cursor));
                    } catch (InstantiationException e) {
                        e.printStackTrace();
                    }
                } while (cursor.moveToNext());
                return results;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            } finally {
                if (cursor != null) {
                    cursor.close();
                }
            }
        }
        return null;
    }

    public <Entity> long insert(Entity entity) {
        EntityDescriptor descriptor;
        if (isOpen() && (descriptor = getEntityDescriptor(entity.getClass().getSimpleName())) != null) {
            try {
                return getWritableDatabase().insertOrThrow(descriptor.getTableName(), null, descriptor.toContentValues(entity, false));
            } catch (SQLException | ClassNotFoundException e) {
                e.printStackTrace();
                return -1L;
            }
        }
        return -1L;
    }

    public <Entity> long update(Entity entity, Entity condition) {
        EntityDescriptor descriptor;
        if (isOpen() && entity.getClass() == condition.getClass() && (descriptor = getEntityDescriptor(entity.getClass().getSimpleName())) != null) {
            String tableName = descriptor.getTableName();
            try {
                Map.Entry<String, String[]> whereClause = buildWhereClause(descriptor, condition);
                return getWritableDatabase().update(tableName, descriptor.toContentValues(entity, false), whereClause.getKey(), whereClause.getValue());
            } catch (Exception e) {
                e.printStackTrace();
                return -1L;
            }
        }
        return -1L;
    }

    public <Entity> long delete(Entity condition) {
        EntityDescriptor descriptor;
        if (isOpen() && (descriptor = getEntityDescriptor(condition.getClass().getSimpleName())) != null) {
            String tableName = descriptor.getTableName();
            try {
                Map.Entry<String, String[]> whereClause = buildWhereClause(descriptor, condition);
                return getWritableDatabase().delete(tableName, whereClause.getKey(), whereClause.getValue());
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
                return -1L;
            }
        }
        return -1L;
    }

    private static Map.Entry<String, String[]> buildWhereClause(EntityDescriptor entityDescriptor, Object condition) throws ClassNotFoundException {
        ContentValues values = entityDescriptor.toContentValues(condition, false);
        if (values.size() <= 0) {
            return new Pair(null, null);
        }
        String[] selectionArgs = new String[values.size()];
        int index = 0;
        StringBuilder selection = new StringBuilder();
        for (Map.Entry<String, Object> entry : values.valueSet()) {
            Object value = entry.getValue();
            if (value instanceof Boolean) {
                selectionArgs[index++] = ((Boolean) value).booleanValue() ? "1" : "0";
            } else {
                selectionArgs[index++] = value.toString();
            }
            selection.append(entry.getKey()).append("=? ");
            if (index < values.size()) {
                selection.append("AND ");
            }
        }
        return new Pair(selection.toString(), selectionArgs);
    }

    private class DatabaseHelper extends SQLiteOpenHelper {
        public DatabaseHelper(Context context) {
            super(context, SqliteStorageImpl.this.dbName, (SQLiteDatabase.CursorFactory) null, SqliteStorageImpl.this.dbVersion);
        }

        @Override
        public void onCreate(SQLiteDatabase db) {
            try {
                for (Map.Entry<String, EntityDescriptor> entry : SqliteStorageImpl.this.entityDescriptors.entrySet()) {
                    db.execSQL(entry.getValue().buildCreateTableSql());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override
        public void onOpen(SQLiteDatabase db) {
            super.onOpen(db);
            onCreate(db);
        }

        @Override
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            try {
                for (Map.Entry<String, EntityDescriptor> entry : SqliteStorageImpl.this.entityDescriptors.entrySet()) {
                    List<String> upgradeSqls = entry.getValue().buildUpgradeSqlList(oldVersion, newVersion);
                    for (int i = 0; i < upgradeSqls.size(); i++) {
                        db.execSQL(upgradeSqls.get(i));
                    }
                }
                onCreate(db);
                if (SqliteStorageImpl.this.upgradeListener != null) {
                    SqliteStorageImpl.this.upgradeListener.onUpgrade(oldVersion, newVersion);
                }
            } catch (Exception e) {
                LogUtils.error("SqliteStorageImpl", "Upgrade Database error! drop and reCreate!");
                dropAndRecreateTables(db);
                e.printStackTrace();
            }
        }

        private void dropAndRecreateTables(SQLiteDatabase db) {
            for (Map.Entry<String, EntityDescriptor> entry : SqliteStorageImpl.this.entityDescriptors.entrySet()) {
                db.execSQL(entry.getValue().buildDropTableSql());
            }
            onCreate(db);
        }

        @Override
        public void onDowngrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            dropAndRecreateTables(db);
        }
    }
}
