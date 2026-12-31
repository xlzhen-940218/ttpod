package com.sds.android.ttpod.framework.storage.database;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import com.sds.android.sdk.lib.p061c.SqliteStorageImpl;
import com.sds.android.ttpod.framework.modules.search.SearchContentProvider;
import com.sds.android.ttpod.framework.modules.search.SearchMediaLinkInfo;

import java.util.List;

/* renamed from: com.sds.android.ttpod.framework.storage.database.a */
/* loaded from: classes.dex */
public class SearchSqliteDb {

    /* renamed from: a */
    private static SqliteStorageImpl sqliteStorage;

    /* renamed from: b */
    private static final String[] COLUMNS = {"media_id", "lyric_path", "lyric_search_time", "artist", "artist_search_time"};

    /* renamed from: a */
    public static void init(Context context) {
        if (sqliteStorage == null) {
            sqliteStorage = new SqliteStorageImpl(context, "search.db", 16777217, new SqliteStorageImpl.OnUpgradeListener() { // from class: com.sds.android.ttpod.framework.storage.database.a.1
                @Override // com.sds.android.sdk.lib.p061c.SqliteStorageImpl.OnUpgradeListener
                /* renamed from: a */
                public void onUpgrade(int i, int i2) {
                }
            });
            sqliteStorage.registerEntity(SearchMediaLinkInfo.class);
            sqliteStorage.initAsync();
        }
    }

    /* renamed from: a */
    public static void insert(SearchMediaLinkInfo searchMediaLinkInfo) {
        sqliteStorage.insert(searchMediaLinkInfo);
    }

    /* renamed from: a */
    public static void insertViaProvider(ContentResolver contentResolver, SearchMediaLinkInfo searchMediaLinkInfo) {
        contentResolver.insert(SearchContentProvider.CONTENT_URI, toContentValues(searchMediaLinkInfo));
    }

    /* renamed from: a */
    public static SearchMediaLinkInfo queryByMediaId(String str) {
        SearchMediaLinkInfo searchMediaLinkInfo = new SearchMediaLinkInfo();
        searchMediaLinkInfo.setMediaId(str);
        List query = sqliteStorage.query(searchMediaLinkInfo, false);
        if (query == null || query.isEmpty()) {
            return null;
        }
        return (SearchMediaLinkInfo) query.get(0);
    }

    /* renamed from: a */
    public static SearchMediaLinkInfo queryViaProvider(ContentResolver contentResolver, String str) {
        return fromCursor(contentResolver.query(SearchContentProvider.CONTENT_URI, null, str, null, null));
    }

    /* renamed from: a */
    public static void updateByMediaId(SearchMediaLinkInfo searchMediaLinkInfo, String str) {
        SearchMediaLinkInfo searchMediaLinkInfo2 = new SearchMediaLinkInfo();
        searchMediaLinkInfo2.setMediaId(str);
        sqliteStorage.update(searchMediaLinkInfo, searchMediaLinkInfo2);
    }

    /* renamed from: a */
    public static void updateViaProvider(ContentResolver contentResolver, SearchMediaLinkInfo searchMediaLinkInfo, String str) {
        contentResolver.update(SearchContentProvider.CONTENT_URI, toContentValues(searchMediaLinkInfo), str, null);
    }

    /* renamed from: b */
    public static Cursor toCursor(SearchMediaLinkInfo searchMediaLinkInfo) {
        if (searchMediaLinkInfo == null) {
            return null;
        }
        MatrixCursor matrixCursor = new MatrixCursor(COLUMNS);
        matrixCursor.addRow(new Object[]{searchMediaLinkInfo.getMediaId(), searchMediaLinkInfo.getLyricPath(), searchMediaLinkInfo.getLyricSearchTime(), searchMediaLinkInfo.getArtist(), searchMediaLinkInfo.getArtistSearchTime()});
        return matrixCursor;
    }

    /* renamed from: a */
    @SuppressLint("Range")
    private static SearchMediaLinkInfo fromCursor(Cursor cursor) {
        if (cursor == null || !cursor.moveToFirst()) {
            return null;
        }
        SearchMediaLinkInfo searchMediaLinkInfo = new SearchMediaLinkInfo();
        searchMediaLinkInfo.setMediaId(cursor.getString(cursor.getColumnIndex("media_id")));
        searchMediaLinkInfo.setLyricPath(cursor.getString(cursor.getColumnIndex("lyric_path")));
        searchMediaLinkInfo.setLyricSearchTime(Long.valueOf(cursor.getLong(cursor.getColumnIndex("lyric_search_time"))));
        searchMediaLinkInfo.setArtist(cursor.getString(cursor.getColumnIndex("artist")));
        searchMediaLinkInfo.setArtistSearchTime(Long.valueOf(cursor.getLong(cursor.getColumnIndex("artist_search_time"))));
        cursor.close();
        return searchMediaLinkInfo;
    }

    /* renamed from: c */
    public static ContentValues toContentValues(SearchMediaLinkInfo searchMediaLinkInfo) {
        if (searchMediaLinkInfo == null) {
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("media_id", searchMediaLinkInfo.getMediaId());
        contentValues.put("lyric_path", searchMediaLinkInfo.getLyricPath());
        contentValues.put("lyric_search_time", searchMediaLinkInfo.getLyricSearchTime());
        contentValues.put("artist", searchMediaLinkInfo.getArtist());
        contentValues.put("artist_search_time", searchMediaLinkInfo.getArtistSearchTime());
        return contentValues;
    }

    /* renamed from: a */
    public static SearchMediaLinkInfo fromContentValues(ContentValues contentValues) {
        if (contentValues == null) {
            return null;
        }
        SearchMediaLinkInfo searchMediaLinkInfo = new SearchMediaLinkInfo();
        searchMediaLinkInfo.setMediaId(contentValues.getAsString("media_id"));
        searchMediaLinkInfo.setLyricPath(contentValues.getAsString("lyric_path"));
        searchMediaLinkInfo.setLyricSearchTime(contentValues.getAsLong("lyric_search_time"));
        searchMediaLinkInfo.setArtist(contentValues.getAsString("artist"));
        searchMediaLinkInfo.setArtistSearchTime(contentValues.getAsLong("artist_search_time"));
        return searchMediaLinkInfo;
    }
}
