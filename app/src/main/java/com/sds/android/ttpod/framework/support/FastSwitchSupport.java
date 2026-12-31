package com.sds.android.ttpod.framework.support;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.support.p134a.MediaSelector;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.mediastore.MediaStorage;
import com.sds.android.ttpod.media.player.PlayStatus;
import java.util.Iterator;

/* renamed from: com.sds.android.ttpod.framework.support.a */
/* loaded from: classes.dex */
public final class FastSwitchSupport extends Support {

    /* renamed from: k */
    private MediaSelector mediaSelector;

    /* renamed from: l */
    private PlayStatus playStatus;

    /* renamed from: m */
    private Handler handler;

    /* renamed from: n */
    private Runnable playRunnable;

    public FastSwitchSupport(Context context) {
        super(context);
        this.handler = new Handler(Looper.getMainLooper());
        this.playRunnable = new Runnable() { // from class: com.sds.android.ttpod.framework.support.a.1
            @Override // java.lang.Runnable
            public void run() {
                FastSwitchSupport.this.startServiceCommand(new Intent(FastSwitchSupport.this.context, SupportService.class).putExtra("command", "play_command").putExtras(FastSwitchSupport.this.createFastSwitchBundle()));
            }
        };
    }

    @Override // com.sds.android.ttpod.framework.support.Support
    /* renamed from: a */
    public void bindSupportService(SupportCallback supportCallback) {
        super.bindSupportService(supportCallback);
        if (this.mediaSelector == null) {
            this.mediaSelector = new MediaSelector(this.context);
        }
    }

    @Override // com.sds.android.ttpod.framework.support.Support
    /* renamed from: a */
    public void initMediaSelector() {
        if (this.iSupportService == null) {
            try {
                this.context.bindService(new Intent(this.context, SupportService.class), this.serviceConnection, Context.BIND_AUTO_CREATE);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            LogUtils.info("Support", "音效：重现绑定service");
        }
        if (MediaStorage.queryMediaItem(BaseApplication.getApplication(), Preferences.getLocalGroupId(), Preferences.getMediaId()) == null) {
            this.mediaSelector.selectAutoNext();
        }
        Iterator<SupportCallback> it = this.callbacks.iterator();
        while (it.hasNext()) {
            it.next().onMediaItemChanged(this.mediaSelector.getMediaItem());
        }
        startServiceCommand(createCommandIntent("start_command").putExtras(createFastSwitchBundle()));
    }

    @Override // com.sds.android.ttpod.framework.support.Support
    /* renamed from: a */
    public void playMedia(String str, String str2) {
        this.mediaSelector.selectMedia(str, str2);
        this.playStatus = PlayStatus.STATUS_PLAYING;
        startServiceCommand(new Intent(this.context, SupportService.class).putExtra("command", "play_command").putExtra("group", str).putExtra("media_source", str2).putExtras(createFastSwitchBundle()));
    }

    @Override // com.sds.android.ttpod.framework.support.Support
    /* renamed from: b */
    public void syncMedia(String str, String str2) {
        this.mediaSelector.selectMedia(str, str2);
        startServiceCommand(new Intent(this.context, SupportService.class).putExtra("command", "sync_command").putExtra("group", str).putExtra("media_source", str2).putExtras(createFastSwitchBundle()));
    }

    @Override // com.sds.android.ttpod.framework.support.Support
    /* renamed from: c */
    public void syncMediaSource(String str, String str2) {
        MediaSelector mediaSelector = this.mediaSelector;
        if (str2 == null) {
            str2 = Preferences.getMediaId();
        }
        mediaSelector.selectMedia(str, str2);
    }

    @Override // com.sds.android.ttpod.framework.support.Support
    /* renamed from: b */
    public void playPrevious() {
        this.mediaSelector.selectPrevious();
        scheduleFastSwitchPlay();
        Iterator<SupportCallback> it = this.callbacks.iterator();
        while (it.hasNext()) {
            it.next().onMediaItemChanged(this.mediaSelector.getMediaItem());
        }
        this.handler.removeCallbacks(this.playRunnable);
        this.handler.postDelayed(this.playRunnable, 300L);
    }

    @Override // com.sds.android.ttpod.framework.support.Support
    /* renamed from: c */
    public void playNext() {
        this.mediaSelector.selectNext();
        scheduleFastSwitchPlay();
        Iterator<SupportCallback> it = this.callbacks.iterator();
        while (it.hasNext()) {
            it.next().onMediaItemChanged(this.mediaSelector.getMediaItem());
        }
        this.handler.removeCallbacks(this.playRunnable);
        this.handler.postDelayed(this.playRunnable, 300L);
    }

    @Override // com.sds.android.ttpod.framework.support.Support
    /* renamed from: a */
    protected void onMediaItemChangedIntent(Intent intent) {
        MediaItem mediaItem = (MediaItem) intent.getExtras().get("mediaItem");
        this.mediaSelector.setCurrentMediaItem(mediaItem);
        Iterator<SupportCallback> it = this.callbacks.iterator();
        while (it.hasNext()) {
            it.next().onMediaItemChanged(mediaItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.framework.support.Support
    /* renamed from: b */
    public void onPlayStatusChangedIntent(Intent intent) {
        this.playStatus = PlayStatus.values()[intent.getIntExtra("play_status", PlayStatus.STATUS_STOPPED.ordinal())];
        super.onPlayStatusChangedIntent(intent);
    }

    /* renamed from: z */
    private void scheduleFastSwitchPlay() {
        if (this.playStatus == PlayStatus.STATUS_PLAYING) {
            stopPlay();
            this.playStatus = PlayStatus.STATUS_STOPPED;
        }
    }

    @Override
    public PlayStatus getPlayStatus() {
        if (this.playStatus != null) {
            return this.playStatus;
        }
        return super.getPlayStatus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A */
    public Bundle createFastSwitchBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("mediaItem", this.mediaSelector.getMediaItem());
        return bundle;
    }
}
