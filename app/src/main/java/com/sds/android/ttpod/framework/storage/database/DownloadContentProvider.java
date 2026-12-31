package com.sds.android.ttpod.framework.storage.database;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.sds.android.ttpod.framework.support.download.DownloadTaskInfo;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class DownloadContentProvider extends ContentProvider {

    /* renamed from: b */
    private static final String AUTHORITY = DownloadContentProvider.class.getName();

    /* renamed from: c */
    private static final String CONTENT_URI_PREFIX = "content://" + AUTHORITY;

    /* renamed from: d */
    private static final String TABLE_NAME = DownloadTaskInfo.class.getSimpleName();

    /* renamed from: a */
    public static final Uri CONTENT_URI = Uri.parse(CONTENT_URI_PREFIX + "/");

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        SqliteDb.init(getContext());
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        try {
            List arrayList = new ArrayList();
            int indexOf = str.indexOf("=");
            String substring = str.substring(0, indexOf);
            if (substring.equals("save_path")) {
                arrayList = SqliteDb.query(new DownloadTaskInfo(str.substring(indexOf + 1)));
            } else if (substring.equals("info_type")) {
                arrayList = SqliteDb.query(new DownloadTaskInfo(Integer.valueOf(str.substring(indexOf + 1))));
            }
            return SqliteDb.toCursor(arrayList);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return uri;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        try {
            SqliteDb.delete(new DownloadTaskInfo(str));
            return 0;
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 1;
    }
}
