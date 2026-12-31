package com.sds.android.ttpod.framework.modules.p125g;

import android.media.MediaPlayer;

/* renamed from: com.sds.android.ttpod.framework.modules.g.a */
/* loaded from: classes.dex */
final class MediaPlayerWrapper {

    /* renamed from: a */
    private static MediaPlayerWrapper mediaPlayerWrapper;

    /* renamed from: b */
    private MediaPlayer mediaPlayer;

    /* renamed from: c */
    private OnPlaybackCompleteListener onPlaybackCompleteListener;

    /* renamed from: d */
    private MediaPlayer.OnCompletionListener onCompletionListener = new MediaPlayer.OnCompletionListener() { // from class: com.sds.android.ttpod.framework.modules.g.a.1
        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            MediaPlayerWrapper.this.stopAndRelease();
        }
    };

    /* renamed from: e */
    private MediaPlayer.OnErrorListener onErrorListener = new MediaPlayer.OnErrorListener() { // from class: com.sds.android.ttpod.framework.modules.g.a.2
        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            MediaPlayerWrapper.this.stopAndRelease();
            return true;
        }
    };

    /* renamed from: f */
    private MediaPlayer.OnPreparedListener onPreparedListener = new MediaPlayer.OnPreparedListener() { // from class: com.sds.android.ttpod.framework.modules.g.a.3
        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            mediaPlayer.start();
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MediaPlayerWrapper.java */
    /* renamed from: com.sds.android.ttpod.framework.modules.g.a$a */
    /* loaded from: classes.dex */
    public interface OnPlaybackCompleteListener {
        /* renamed from: a */
        void onPlaybackComplete();
    }

    private MediaPlayerWrapper() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static synchronized MediaPlayerWrapper getInstance() {
        MediaPlayerWrapper instance;
        synchronized (MediaPlayerWrapper.class) {
            if (mediaPlayerWrapper == null) {
                mediaPlayerWrapper = new MediaPlayerWrapper();
            }
            instance = mediaPlayerWrapper;
        }
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void playAudio(String str) {
        if (this.mediaPlayer == null) {
            this.mediaPlayer = new MediaPlayer();
        }
        try {
            this.mediaPlayer.setDataSource(str);
            this.mediaPlayer.prepareAsync();
            this.mediaPlayer.setOnErrorListener(this.onErrorListener);
            this.mediaPlayer.setOnCompletionListener(this.onCompletionListener);
            this.mediaPlayer.setOnPreparedListener(this.onPreparedListener);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public synchronized void stopAndRelease() {
        if (this.mediaPlayer != null) {
            this.mediaPlayer.stop();
            this.mediaPlayer.release();
            this.mediaPlayer = null;
            this.onPlaybackCompleteListener.onPlaybackComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void setVolume(float f, float f2) {
        if (this.mediaPlayer != null) {
            this.mediaPlayer.setVolume(0.0f, 0.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean isPlaying() {
        return this.mediaPlayer != null && this.mediaPlayer.isPlaying();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void setOnPlaybackCompleteListener(OnPlaybackCompleteListener interfaceC1953a) {
        this.onPlaybackCompleteListener = interfaceC1953a;
    }
}
