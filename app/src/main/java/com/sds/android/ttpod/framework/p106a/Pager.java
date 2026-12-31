package com.sds.android.ttpod.framework.p106a;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.sds.android.ttpod.framework.a.n */
/* loaded from: classes.dex */
public class Pager {

    /* renamed from: a */
    private int startPage = 1;

    /* renamed from: b */
    private int currentPage = this.startPage;

    /* renamed from: c */
    private int totalPages = 1;

    /* renamed from: d */
    private boolean isFirstLoad = true;

    /* renamed from: a */
    public void setStartPage(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("startIndex must >= 0");
        }
        this.startPage = i;
    }

    /* renamed from: b */
    public void setTotalPages(int i) {
        if (i < 1) {
            throw new IllegalArgumentException("total must >= 1");
        }
        this.totalPages = i;
    }

    /* renamed from: c */
    public void setCurrentPage(int i) {
        if (i < this.startPage || i > getLastPage()) {
            throw new IllegalArgumentException("currentIndex must be >= PageStart and <= pageEnd");
        }
        this.currentPage = i;
    }

    /* renamed from: a */
    public int getCurrentPage() {
        return this.currentPage;
    }

    /* renamed from: b */
    public int getStartPage() {
        return this.startPage;
    }

    /* renamed from: c */
    public int getTotalPages() {
        return this.totalPages;
    }

    /* renamed from: d */
    public int getNextPage() {
        this.isFirstLoad = false;
        return this.currentPage + 1;
    }

    /* renamed from: e */
    public void incrementPage() {
        this.currentPage++;
        this.isFirstLoad = false;
    }

    /* renamed from: d */
    public boolean isBeyondLastPage(int i) {
        return i > getLastPage();
    }

    /* renamed from: f */
    public boolean isFirstPage() {
        return this.isFirstLoad && this.currentPage == this.startPage;
    }

    /* renamed from: g */
    public int getLastPage() {
        return (this.startPage + this.totalPages) - 1;
    }

    /* renamed from: h */
    public boolean hasMorePages() {
        return this.currentPage < this.totalPages;
    }

    /* renamed from: a */
    public static <Data> List<List<Data>> partitionList(List<Data> list, int i) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("invalid datas");
        }
        if (i <= 0) {
            throw new IllegalArgumentException("pageSize must be > 0");
        }
        int size = list.size();
        int ceil = (int) Math.ceil(size / i);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < ceil - 1; i2++) {
            arrayList.add(list.subList(i2 * i, (i2 + 1) * i));
        }
        arrayList.add(list.subList((ceil - 1) * i, size));
        return arrayList;
    }
}
