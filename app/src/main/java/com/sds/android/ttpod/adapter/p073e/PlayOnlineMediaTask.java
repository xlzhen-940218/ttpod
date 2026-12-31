package com.sds.android.ttpod.adapter.p073e;

import android.content.Context;
import android.view.View;
import android.view.animation.AnimationUtils;
import com.sds.android.cloudapi.ttpod.data.OnlineMediaItem;
import com.sds.android.cloudapi.ttpod.data.Post;
import com.sds.android.cloudapi.ttpod.api.OnlineMediaItemAPI;
import com.sds.android.cloudapi.ttpod.result.OnlineMediaItemsResult;
import com.sds.android.sdk.lib.p065e.TaskScheduler;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.adapter.BaseListAdapter;
import com.sds.android.ttpod.component.p086c.OnlinePlayingGroupUtils;
import com.sds.android.ttpod.framework.modules.p124f.PostUtils;
import com.sds.android.ttpod.framework.p106a.MediaItemUtils;
import com.sds.android.ttpod.framework.p106a.OnlineMediaUtils;
import com.sds.android.ttpod.framework.storage.p133a.Cache;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.sds.android.ttpod.adapter.e.d */
/* loaded from: classes.dex */
public class PlayOnlineMediaTask {

    /* renamed from: a */
    private List<MediaItem> mediaItemList;

    /* renamed from: b */
    private View view;

    /* renamed from: c */
    private BaseListAdapter baseListAdapter;

    /* renamed from: d */
    private OnlinePlayStatus onlinePlayStatus;

    /* renamed from: e */
    private Context context;

    public PlayOnlineMediaTask(Context context, View view, BaseListAdapter baseListAdapter, List<MediaItem> list, OnlinePlayStatus onlinePlayStatus) {
        this.mediaItemList = new ArrayList();
        this.context = context;
        this.baseListAdapter = baseListAdapter;
        this.view = view;
        this.mediaItemList = list;
        this.onlinePlayStatus = onlinePlayStatus;
    }

    /* renamed from: a */
    public void handlePost2(final Post post) {
        TaskScheduler.execute(new TaskScheduler.SchedulerAsyncTask<List<Long>, OnlineMediaItemsResult>(PostUtils.extractSongIds(post)) { // from class: com.sds.android.ttpod.adapter.e.d.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.sds.android.sdk.lib.p065e.TaskScheduler.AbstractAsyncTaskC0595a
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public OnlineMediaItemsResult inBackground(List<Long> list) {
                PlayOnlineMediaTask.this.view.post(new Runnable() { // from class: com.sds.android.ttpod.adapter.e.d.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        PlayOnlineMediaTask.this.handleView(PlayOnlineMediaTask.this.view, post, PlayOnlineMediaTask.this.baseListAdapter, PlayOnlineMediaTask.this.onlinePlayStatus);
                    }
                });
                return OnlineMediaItemAPI.getDownloadSongs(list).execute();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.sds.android.sdk.lib.p065e.TaskScheduler.AbstractAsyncTaskC0595a
            /* renamed from: a */
            public void postExecute(OnlineMediaItemsResult onlineMediaItemsResult) {
                ArrayList<OnlineMediaItem> dataList = onlineMediaItemsResult.getDataList();
                PlayOnlineMediaTask.this.mediaItemList.clear();
                Iterator<OnlineMediaItem> it = dataList.iterator();
                while (it.hasNext()) {
                    PlayOnlineMediaTask.this.mediaItemList.add(MediaItemUtils.fromOnlineMediaItem(it.next()));
                }
                PlayOnlineMediaTask.this.handlePost(post);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void handlePost(Post post) {
        if (!this.mediaItemList.isEmpty()) {
            OnlineMediaUtils.playOnlineMediaList(Cache.getInstance().getCurrentPlayMediaItem().getSongID().longValue(), this.mediaItemList, OnlinePlayingGroupUtils.buildText5(post));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void handleView(View view, Post post, BaseListAdapter baseListAdapter, OnlinePlayStatus onlinePlayStatus) {
        boolean z = false;
        if (checkCondition(post)) {
            if (onlinePlayStatus == OnlinePlayStatus.LOADING) {
                view.setEnabled(false);
                view.setSelected(true);
                view.startAnimation(AnimationUtils.loadAnimation(this.context, R.anim.unlimited_rotate));
                return;
            }
            view.setEnabled(true);
            view.clearAnimation();
            if (onlinePlayStatus == OnlinePlayStatus.PLAYING || (baseListAdapter.getData() != null && onlinePlayStatus == OnlinePlayStatus.STOP)) {
                z = true;
            }
            view.setSelected(z);
            return;
        }
        view.setEnabled(true);
        view.clearAnimation();
        view.setSelected(false);
    }

    /* renamed from: c */
    private boolean checkCondition(Post post) {
        return OnlinePlayingGroupUtils.checkCondition2(OnlinePlayingGroupUtils.buildText5(post), post);
    }
}
