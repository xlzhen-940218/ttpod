package com.sds.android.ttpod.framework.modules.p122d;

import android.text.TextUtils;
import com.sds.android.sdk.lib.p065e.TaskScheduler;
import com.sds.android.ttpod.framework.storage.p133a.Cache;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.sds.android.ttpod.framework.modules.d.a */
/* loaded from: classes.dex */
public class History<D> {

    /* renamed from: a */
    private List<D> dataList;

    /* renamed from: b */
    private OnLoadListener<List<D>> onLoadListener;

    /* renamed from: c */
    private String historyName;

    /* renamed from: d */
    private int loadCount;

    public History(String historyName, int loadCount, OnLoadListener<List<D>> onLoadListener) {
        this.dataList = new ArrayList();
        this.onLoadListener = onLoadListener;
        this.historyName = historyName;
        this.loadCount = loadCount;
        if (TextUtils.isEmpty(historyName) || loadCount <= 0) {
            throw new IllegalArgumentException("storePath must be valid, maxSize must be big than 0");
        }
        TaskScheduler.execute(new TaskScheduler.SchedulerAsyncTask<String, List<D>>(this.historyName) { // from class: com.sds.android.ttpod.framework.modules.d.a.1


            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.sds.android.sdk.lib.p065e.TaskScheduler.AbstractAsyncTaskC0595a
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public List<D> inBackground(String str2) {
                return History.this.loadHistoryFromCache(str2);
            }

            @Override
            protected void postExecute(List<D> ds) {
                onHistoryLoaded(ds);
            }

            /* renamed from: a */
            protected void onHistoryLoaded(List<D> list) {
                History.this.dataList = list;
                if (History.this.onLoadListener != null) {
                    History.this.onLoadListener.loaded(History.this.dataList);
                }
            }
        });
    }

    public History(String str, int i) {
        this.dataList = new ArrayList();
        this.historyName = str;
        this.loadCount = i;
        this.dataList = loadHistoryFromCache(this.historyName);
    }

    /* renamed from: a */
    public void addRecord(D d) {
        if (this.dataList.contains(d)) {
            this.dataList.remove(d);
        }
        this.dataList.add(0, d);
        trimToMaxSize(this.loadCount);
        saveHistoryToCache(this.historyName);
    }

    /* renamed from: b */
    public void removeRecord(D d) {
        if (this.dataList.contains(d)) {
            this.dataList.remove(d);
            saveHistoryToCache(this.historyName);
        }
    }

    /* renamed from: a */
    public void clearHistory() {
        this.dataList.clear();
        saveHistoryToCache(this.historyName);
    }

    /* renamed from: b */
    public List<D> getHistoryList() {
        return this.dataList;
    }

    /* renamed from: c */
    public int getHistoryCount() {
        return this.dataList.size();
    }

    /* renamed from: a */
    private void trimToMaxSize(int i) {
        int size = this.dataList.size();
        if (size > i) {
            for (int i2 = size - 1; i2 >= i; i2--) {
                this.dataList.remove(i2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public List<D> loadHistoryFromCache(String str) {
        return Cache.getInstance().getHistoryPrefixDataList(str);
    }

    /* renamed from: b */
    private void saveHistoryToCache(String str) {
        Cache.getInstance().getHistoryPrefix(str, this.dataList);
    }
}
