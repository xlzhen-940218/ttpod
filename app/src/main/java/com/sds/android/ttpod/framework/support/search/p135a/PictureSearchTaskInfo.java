package com.sds.android.ttpod.framework.support.search.p135a;

import com.sds.android.ttpod.framework.support.search.SearchTaskType;

/* renamed from: com.sds.android.ttpod.framework.support.search.a.c */
/* loaded from: classes.dex */
public class PictureSearchTaskInfo extends LyrPicSearchTaskBaseInfo {

    /* renamed from: a */
    private int targetWidth;

    /* renamed from: b */
    private int targetHeight;

    /* renamed from: c */
    private int searchType;

    @Override // com.sds.android.ttpod.framework.support.search.p135a.LyrPicSearchTaskBaseInfo
    /* renamed from: d */
    public SearchTaskType getSearchTaskType() {
        return SearchTaskType.PICTURE_SEARCH_TASK_TYPE;
    }

    /* renamed from: l */
    public int getSearchType() {
        return this.searchType;
    }

    /* renamed from: a */
    public void setSearchType(int i) {
        this.searchType = i;
    }

    /* renamed from: b */
    public void setTargetWidth(int i) {
        this.targetWidth = i;
    }

    /* renamed from: c */
    public void setTargetHeight(int i) {
        this.targetHeight = i;
    }
}
