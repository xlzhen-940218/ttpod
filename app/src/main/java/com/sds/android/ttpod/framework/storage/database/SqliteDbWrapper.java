package com.sds.android.ttpod.framework.storage.database;

import android.content.Context;
import com.sds.android.ttpod.framework.support.download.DownloadTaskInfo;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.sds.android.ttpod.framework.storage.database.c */
/* loaded from: classes.dex */
public class SqliteDbWrapper {
    /* renamed from: a */
    public void insert(DownloadTaskInfo downloadTaskInfo) {
        SqliteDb.insert(downloadTaskInfo);
    }

    /* renamed from: b */
    public List<DownloadTaskInfo> query(DownloadTaskInfo downloadTaskInfo) {
        List<DownloadTaskInfo> query = SqliteDb.query(downloadTaskInfo);
        return query == null ? new ArrayList() : query;
    }

    /* renamed from: a */
    public void init(Context context) {
        SqliteDb.init(context);
    }

    /* renamed from: a */
    public void update(DownloadTaskInfo downloadTaskInfo, DownloadTaskInfo downloadTaskInfo2) {
        SqliteDb.update(downloadTaskInfo, downloadTaskInfo2);
    }

    /* renamed from: c */
    public void delete(DownloadTaskInfo downloadTaskInfo) {
        SqliteDb.delete(downloadTaskInfo);
    }
}
