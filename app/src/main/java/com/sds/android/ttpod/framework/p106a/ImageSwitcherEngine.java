package com.sds.android.ttpod.framework.p106a;

import android.content.Intent;
import android.os.Handler;
import android.os.Message;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.framework.base.Action;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.base.ReceiverUtils;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.storage.environment.PreferencesID;
import com.sds.android.ttpod.framework.support.p134a.Player;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.mediastore.MediaStorage;
import com.sds.android.ttpod.media.player.PlayStatus;
import java.util.ArrayList;

/* renamed from: com.sds.android.ttpod.framework.a.g */
/* loaded from: classes.dex */
public class ImageSwitcherEngine {

    /* renamed from: b */
    private static ImageSwitcherEngine instance = new ImageSwitcherEngine();

    /* renamed from: c */
    private String currentArtist;

    /* renamed from: d */
    private int currentIndex;

    /* renamed from: a */
    private ArrayList<String> imagePaths = new ArrayList<>();

    /* renamed from: e */
    private boolean isRunning = true;

    /* renamed from: f */
    private Handler handler = new Handler() { // from class: com.sds.android.ttpod.framework.a.g.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 2) {
                if (!BaseApplication.getApplication().isAppInForeground() && ImageSwitcherEngine.this.isRunning && Player.getInstance().getPlayStatus() == PlayStatus.STATUS_PLAYING) {
                    ImageSwitcherEngine.this.switchNextImage();
                }
                ImageSwitcherEngine.this.stopSwitching();
            }
        }
    };

    /* renamed from: g */
    private Preferences.OnPreferenceChangeListener preferenceListener = new Preferences.OnPreferenceChangeListener() { // from class: com.sds.android.ttpod.framework.a.g.2
        @Override // com.sds.android.ttpod.framework.storage.environment.Preferences.OnPreferenceChangeListener
        /* renamed from: a */
        public void onPreferenceChanged(PreferencesID preferencesID) {
            boolean isArtistPicPlay = Preferences.isArtistPicPlay();
            LogUtils.debug("ImageSwitcherEngine", "onPreferencesChanged artistPic artistPicPlay=%b", Boolean.valueOf(isArtistPicPlay));
            if (isArtistPicPlay) {
                ImageSwitcherEngine.this.stopSwitching();
            } else {
                ImageSwitcherEngine.this.handler.removeCallbacksAndMessages(null);
            }
        }
    };

    /* renamed from: a */
    public void resume() {
        this.isRunning = true;
    }

    /* renamed from: b */
    public void pause() {
        this.isRunning = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void switchNextImage() {
        this.currentIndex++;
        int size = this.imagePaths.size();
        if (this.currentIndex >= size) {
            this.currentIndex = 0;
        }
        String str = this.currentIndex < size ? this.imagePaths.get(this.currentIndex) : null;
        Intent intent = new Intent(Action.SWITCH_ARTIST_BITMAP);
        intent.putExtra("media_id", this.currentArtist);
        intent.putExtra("path", str);
        ReceiverUtils.sendBroadcast(BaseApplication.getApplication(), intent);
    }

    /* renamed from: c */
    public synchronized void clearImages() {
        this.imagePaths.clear();
        this.handler.removeCallbacksAndMessages(null);
    }

    /* renamed from: d */
    public static ImageSwitcherEngine getInstance() {
        return instance;
    }

    /* renamed from: a */
    public synchronized void setImages(String str, ArrayList<String> arrayList) {
        boolean z = false;
        synchronized (this) {
            MediaItem queryMediaItem = MediaStorage.queryMediaItem(BaseApplication.getApplication(), Preferences.getLocalGroupId(), Preferences.getMediaId());
            if (queryMediaItem != null && !queryMediaItem.isNull() && StringUtils.equals(str, queryMediaItem.getID()) && (!this.imagePaths.isEmpty() || (arrayList != null && !arrayList.isEmpty()))) {
                if (StringUtils.equals(this.currentArtist, str) && arrayList != null && !this.imagePaths.isEmpty() && arrayList.containsAll(this.imagePaths)) {
                    z = true;
                }
                this.currentArtist = str;
                this.imagePaths.clear();
                if (arrayList != null) {
                    this.imagePaths.addAll(arrayList);
                }
                boolean isArtistPicPlay = Preferences.isArtistPicPlay();
                if (z) {
                    if (!this.handler.hasMessages(2) && isArtistPicPlay) {
                        stopSwitching();
                    }
                } else {
                    this.currentIndex = 0;
                    if (isArtistPicPlay) {
                        stopSwitching();
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void stopSwitching() {
        this.handler.removeCallbacksAndMessages(null);
        if (this.imagePaths.size() > 1 && PlatformUtils.sdkThan14()) {
            this.handler.sendMessageDelayed(this.handler.obtainMessage(2), 15000L);
        }
    }

    /* renamed from: e */
    public void registerPreferenceListener() {
        Preferences.registerPreferenceChangeListener(PreferencesID.ARTIST_PIC_PLAY, this.preferenceListener);
    }

    /* renamed from: f */
    public void unregisterPreferenceListener() {
        Preferences.unregisterPreferenceChangeListener(PreferencesID.ARTIST_PIC_PLAY, this.preferenceListener);
    }
}
