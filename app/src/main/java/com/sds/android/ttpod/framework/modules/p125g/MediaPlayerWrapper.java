package com.sds.android.ttpod.framework.modules.p125g;

import android.media.MediaPlayer;

/* renamed from: com.sds.android.ttpod.framework.modules.g.a */
/* loaded from: classes.dex */
final class MediaPlayerWrapper {

    /* renamed from: a */
    private static MediaPlayerWrapper f6275a;

    /* renamed from: b */
    private MediaPlayer f6276b;

    /* renamed from: c */
    private OnPlaybackCompleteListener f6277c;

    /* renamed from: d */
    private MediaPlayer.OnCompletionListener f6278d = new MediaPlayer.OnCompletionListener() { // from class: com.sds.android.ttpod.framework.modules.g.a.1
        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            MediaPlayerWrapper.this.stopAndRelease();
        }
    };

    /* renamed from: e */
    private MediaPlayer.OnErrorListener f6279e = new MediaPlayer.OnErrorListener() { // from class: com.sds.android.ttpod.framework.modules.g.a.2
        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            MediaPlayerWrapper.this.stopAndRelease();
            return true;
        }
    };

    /* renamed from: f */
    private MediaPlayer.OnPreparedListener f6280f = new MediaPlayer.OnPreparedListener() { // from class: com.sds.android.ttpod.framework.modules.g.a.3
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
        MediaPlayerWrapper mediaPlayerWrapper;
        synchronized (MediaPlayerWrapper.class) {
            if (f6275a == null) {
                f6275a = new MediaPlayerWrapper();
            }
            mediaPlayerWrapper = f6275a;
        }
        return mediaPlayerWrapper;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void playAudio(String str) {
        if (this.f6276b == null) {
            this.f6276b = new MediaPlayer();
        }
        try {
            this.f6276b.setDataSource(str);
            this.f6276b.prepareAsync();
            this.f6276b.setOnErrorListener(this.f6279e);
            this.f6276b.setOnCompletionListener(this.f6278d);
            this.f6276b.setOnPreparedListener(this.f6280f);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public synchronized void stopAndRelease() {
        if (this.f6276b != null) {
            this.f6276b.stop();
            this.f6276b.release();
            this.f6276b = null;
            this.f6277c.onPlaybackComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void setVolume(float f, float f2) {
        if (this.f6276b != null) {
            this.f6276b.setVolume(0.0f, 0.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean isPlaying() {
        return this.f6276b != null && this.f6276b.isPlaying();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void setOnPlaybackCompleteListener(OnPlaybackCompleteListener interfaceC1953a) {
        this.f6277c = interfaceC1953a;
    }
}
