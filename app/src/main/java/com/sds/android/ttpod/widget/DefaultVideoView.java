package com.sds.android.ttpod.widget;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.sds.android.sdk.lib.util.LogUtils;

import java.io.IOException;

/* loaded from: classes.dex */
public class DefaultVideoView extends SurfaceView implements MediaController.LapseChangedListener, MediaController.ActionCallback14 {

    /* renamed from: A */
    private MediaPlayer.OnPreparedListener onPreparedListener;

    /* renamed from: B */
    private MediaPlayer.OnCompletionListener onCompletionListener;

    /* renamed from: C */
    private MediaPlayer.OnErrorListener onErrorListener;

    /* renamed from: D */
    private MediaPlayer.OnInfoListener onInfoListener;

    /* renamed from: E */
    private MediaPlayer.OnBufferingUpdateListener onBufferingUpdateListener;

    /* renamed from: F */
    private SurfaceHolder.Callback callback;

    /* renamed from: a */
    private Context context;

    /* renamed from: b */
    private Uri uri;

    /* renamed from: c */
    private int stateValue17;

    /* renamed from: d */
    private int stateValue18;

    /* renamed from: e */
    private int stateValue19;

    /* renamed from: f */
    private SurfaceHolder surfaceHolder;

    /* renamed from: g */
    private MediaPlayer mediaPlayer;

    /* renamed from: h */
    private int width2;

    /* renamed from: i */
    private int height2;

    /* renamed from: j */
    private int stateValue20;

    /* renamed from: k */
    private int stateValue21;

    /* renamed from: l */
    private MediaController mediaController;

    /* renamed from: m */
    private MediaPlayer.OnCompletionListener onCompletionListener1;

    /* renamed from: n */
    private MediaPlayer.OnPreparedListener onPreparedListener2;

    /* renamed from: o */
    private MediaPlayer.OnBufferingUpdateListener onBufferingUpdateListener2;

    /* renamed from: p */
    private MediaPlayer.OnErrorListener onErrorListener2;

    /* renamed from: q */
    private MediaPlayer.OnInfoListener onInfoListener2;

    /* renamed from: r */
    private View.OnClickListener onClickListener5;

    /* renamed from: s */
    private int stateValue22;

    /* renamed from: t */
    private long timeMs4;

    /* renamed from: u */
    private boolean isEnabled29;

    /* renamed from: v */
    private boolean isEnabled30;

    /* renamed from: w */
    private boolean isEnabled31;

    /* renamed from: x */
    private MediaTitleBanner mediaTitleBanner;

    /* renamed from: y */
    private MediaController.LapseChangedListener lapseChangedListener;

    /* renamed from: z */
    private MediaPlayer.OnVideoSizeChangedListener onVideoSizeChangedListener;

    public DefaultVideoView(Context context) {
        super(context);
        this.stateValue18 = 0;
        this.stateValue19 = 0;
        this.surfaceHolder = null;
        this.mediaPlayer = null;
        this.onVideoSizeChangedListener = new MediaPlayer.OnVideoSizeChangedListener() { // from class: com.sds.android.ttpod.widget.DefaultVideoView.1
            @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
            public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
                DefaultVideoView.this.width2 = mediaPlayer.getVideoWidth();
                DefaultVideoView.this.height2 = mediaPlayer.getVideoHeight();
                if (DefaultVideoView.this.width2 != 0 && DefaultVideoView.this.height2 != 0) {
                    DefaultVideoView.this.getHolder().setFixedSize(DefaultVideoView.this.width2, DefaultVideoView.this.height2);
                }
            }
        };
        this.onPreparedListener = new MediaPlayer.OnPreparedListener() { // from class: com.sds.android.ttpod.widget.DefaultVideoView.2
            @Override // android.media.MediaPlayer.OnPreparedListener
            public void onPrepared(MediaPlayer mediaPlayer) {
                LogUtils.error("DefaultVideoView", "onPrepared");
                DefaultVideoView.this.stateValue18 = 2;
                DefaultVideoView.this.isEnabled29 = true;
                DefaultVideoView.this.isEnabled30 = true;
                DefaultVideoView.this.isEnabled31 = true;
                if (DefaultVideoView.this.onPreparedListener2 != null) {
                    DefaultVideoView.this.onPreparedListener2.onPrepared(DefaultVideoView.this.mediaPlayer);
                }
                if (DefaultVideoView.this.mediaController != null) {
                    DefaultVideoView.this.mediaController.setEnabled(true);
                }
                DefaultVideoView.this.width2 = mediaPlayer.getVideoWidth();
                DefaultVideoView.this.height2 = mediaPlayer.getVideoHeight();
                long j = DefaultVideoView.this.timeMs4;
                if (j != 0) {
                    DefaultVideoView.this.updateContent42(j);
                }
                if (DefaultVideoView.this.width2 == 0 || DefaultVideoView.this.height2 == 0) {
                    if (DefaultVideoView.this.stateValue19 == 3) {
                        LogUtils.error("DefaultVideoView", "inner onPrepared call start 2");
                        DefaultVideoView.this.performAction66();
                        return;
                    }
                    return;
                }
                DefaultVideoView.this.getHolder().setFixedSize(DefaultVideoView.this.width2, DefaultVideoView.this.height2);
                if (DefaultVideoView.this.stateValue20 == DefaultVideoView.this.width2 && DefaultVideoView.this.stateValue21 == DefaultVideoView.this.height2) {
                    if (DefaultVideoView.this.stateValue19 == 3) {
                        LogUtils.error("DefaultVideoView", "inner onPrepared call start 1");
                        DefaultVideoView.this.performAction66();
                        if (DefaultVideoView.this.mediaController != null) {
                            DefaultVideoView.this.mediaController.performAction51();
                        }
                        if (DefaultVideoView.this.mediaTitleBanner != null) {
                            DefaultVideoView.this.mediaTitleBanner.performAction2();
                        }
                    } else if (!DefaultVideoView.this.checkCondition22()) {
                        if ((j != 0 || DefaultVideoView.this.getCurrentPosition() > 0) && DefaultVideoView.this.mediaController != null) {
                            DefaultVideoView.this.mediaController.updateContent34(0, true);
                        }
                    }
                }
            }
        };
        this.onCompletionListener = new MediaPlayer.OnCompletionListener() { // from class: com.sds.android.ttpod.widget.DefaultVideoView.3
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer) {
                DefaultVideoView.this.stateValue18 = 5;
                DefaultVideoView.this.stateValue19 = 5;
                if (DefaultVideoView.this.mediaController != null) {
                    DefaultVideoView.this.mediaController.performAction50();
                }
                if (DefaultVideoView.this.mediaTitleBanner != null) {
                    DefaultVideoView.this.mediaTitleBanner.performAction3();
                }
                if (DefaultVideoView.this.onCompletionListener1 != null) {
                    DefaultVideoView.this.onCompletionListener1.onCompletion(DefaultVideoView.this.mediaPlayer);
                }
            }
        };
        this.onErrorListener = new MediaPlayer.OnErrorListener() { // from class: com.sds.android.ttpod.widget.DefaultVideoView.4
            @Override // android.media.MediaPlayer.OnErrorListener
            public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                DefaultVideoView.this.stateValue18 = -1;
                DefaultVideoView.this.stateValue19 = -1;
                if (DefaultVideoView.this.mediaController != null) {
                    DefaultVideoView.this.mediaController.performAction50();
                }
                if (DefaultVideoView.this.mediaTitleBanner != null) {
                    DefaultVideoView.this.mediaTitleBanner.performAction3();
                }
                if (DefaultVideoView.this.onErrorListener2 == null || DefaultVideoView.this.onErrorListener2.onError(DefaultVideoView.this.mediaPlayer, i, i2)) {
                }
                return true;
            }
        };
        this.onInfoListener = new MediaPlayer.OnInfoListener() { // from class: com.sds.android.ttpod.widget.DefaultVideoView.5
            @Override // android.media.MediaPlayer.OnInfoListener
            public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
                if (DefaultVideoView.this.onInfoListener2 != null) {
                    DefaultVideoView.this.onInfoListener2.onInfo(mediaPlayer, i, i2);
                    return true;
                }
                return true;
            }
        };
        this.onBufferingUpdateListener = new MediaPlayer.OnBufferingUpdateListener() { // from class: com.sds.android.ttpod.widget.DefaultVideoView.6
            @Override // android.media.MediaPlayer.OnBufferingUpdateListener
            public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
                DefaultVideoView.this.stateValue22 = i;
                if (DefaultVideoView.this.onBufferingUpdateListener2 != null) {
                    DefaultVideoView.this.onBufferingUpdateListener2.onBufferingUpdate(mediaPlayer, i);
                }
            }
        };
        this.callback = new SurfaceHolder.Callback() { // from class: com.sds.android.ttpod.widget.DefaultVideoView.7
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
                boolean z = true;
                LogUtils.error("DefaultVideoView", "surfaceChanged");
                DefaultVideoView.this.stateValue20 = i2;
                DefaultVideoView.this.stateValue21 = i3;
                boolean z2 = DefaultVideoView.this.stateValue19 == 3;
                if (DefaultVideoView.this.width2 != i2 || DefaultVideoView.this.height2 != i3) {
                    z = false;
                }
                if (DefaultVideoView.this.mediaPlayer != null && z2 && z) {
                    if (DefaultVideoView.this.timeMs4 != 0) {
                        DefaultVideoView.this.updateContent42(DefaultVideoView.this.timeMs4);
                    }
                    LogUtils.error("DefaultVideoView", "surfaceChanged call start");
                    DefaultVideoView.this.performAction66();
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder surfaceHolder) {
                LogUtils.error("DefaultVideoView", "surfaceCreated");
                DefaultVideoView.this.surfaceHolder = surfaceHolder;
                DefaultVideoView.this.performAction55();
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                LogUtils.error("DefaultVideoView", "surfaceDestroyed");
                DefaultVideoView.this.surfaceHolder = null;
                if (DefaultVideoView.this.mediaController != null) {
                    DefaultVideoView.this.mediaController.performAction50();
                }
                if (DefaultVideoView.this.mediaTitleBanner != null) {
                    DefaultVideoView.this.mediaTitleBanner.performAction3();
                }
                DefaultVideoView.this.updateContent35(true);
            }
        };
        handleContext7(context);
    }

    public DefaultVideoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DefaultVideoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.stateValue18 = 0;
        this.stateValue19 = 0;
        this.surfaceHolder = null;
        this.mediaPlayer = null;
        this.onVideoSizeChangedListener = new MediaPlayer.OnVideoSizeChangedListener() { // from class: com.sds.android.ttpod.widget.DefaultVideoView.1
            @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
            public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i2, int i22) {
                DefaultVideoView.this.width2 = mediaPlayer.getVideoWidth();
                DefaultVideoView.this.height2 = mediaPlayer.getVideoHeight();
                if (DefaultVideoView.this.width2 != 0 && DefaultVideoView.this.height2 != 0) {
                    DefaultVideoView.this.getHolder().setFixedSize(DefaultVideoView.this.width2, DefaultVideoView.this.height2);
                }
            }
        };
        this.onPreparedListener = new MediaPlayer.OnPreparedListener() { // from class: com.sds.android.ttpod.widget.DefaultVideoView.2
            @Override // android.media.MediaPlayer.OnPreparedListener
            public void onPrepared(MediaPlayer mediaPlayer) {
                LogUtils.error("DefaultVideoView", "onPrepared");
                DefaultVideoView.this.stateValue18 = 2;
                DefaultVideoView.this.isEnabled29 = true;
                DefaultVideoView.this.isEnabled30 = true;
                DefaultVideoView.this.isEnabled31 = true;
                if (DefaultVideoView.this.onPreparedListener2 != null) {
                    DefaultVideoView.this.onPreparedListener2.onPrepared(DefaultVideoView.this.mediaPlayer);
                }
                if (DefaultVideoView.this.mediaController != null) {
                    DefaultVideoView.this.mediaController.setEnabled(true);
                }
                DefaultVideoView.this.width2 = mediaPlayer.getVideoWidth();
                DefaultVideoView.this.height2 = mediaPlayer.getVideoHeight();
                long j = DefaultVideoView.this.timeMs4;
                if (j != 0) {
                    DefaultVideoView.this.updateContent42(j);
                }
                if (DefaultVideoView.this.width2 == 0 || DefaultVideoView.this.height2 == 0) {
                    if (DefaultVideoView.this.stateValue19 == 3) {
                        LogUtils.error("DefaultVideoView", "inner onPrepared call start 2");
                        DefaultVideoView.this.performAction66();
                        return;
                    }
                    return;
                }
                DefaultVideoView.this.getHolder().setFixedSize(DefaultVideoView.this.width2, DefaultVideoView.this.height2);
                if (DefaultVideoView.this.stateValue20 == DefaultVideoView.this.width2 && DefaultVideoView.this.stateValue21 == DefaultVideoView.this.height2) {
                    if (DefaultVideoView.this.stateValue19 == 3) {
                        LogUtils.error("DefaultVideoView", "inner onPrepared call start 1");
                        DefaultVideoView.this.performAction66();
                        if (DefaultVideoView.this.mediaController != null) {
                            DefaultVideoView.this.mediaController.performAction51();
                        }
                        if (DefaultVideoView.this.mediaTitleBanner != null) {
                            DefaultVideoView.this.mediaTitleBanner.performAction2();
                        }
                    } else if (!DefaultVideoView.this.checkCondition22()) {
                        if ((j != 0 || DefaultVideoView.this.getCurrentPosition() > 0) && DefaultVideoView.this.mediaController != null) {
                            DefaultVideoView.this.mediaController.updateContent34(0, true);
                        }
                    }
                }
            }
        };
        this.onCompletionListener = new MediaPlayer.OnCompletionListener() { // from class: com.sds.android.ttpod.widget.DefaultVideoView.3
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer) {
                DefaultVideoView.this.stateValue18 = 5;
                DefaultVideoView.this.stateValue19 = 5;
                if (DefaultVideoView.this.mediaController != null) {
                    DefaultVideoView.this.mediaController.performAction50();
                }
                if (DefaultVideoView.this.mediaTitleBanner != null) {
                    DefaultVideoView.this.mediaTitleBanner.performAction3();
                }
                if (DefaultVideoView.this.onCompletionListener1 != null) {
                    DefaultVideoView.this.onCompletionListener1.onCompletion(DefaultVideoView.this.mediaPlayer);
                }
            }
        };
        this.onErrorListener = new MediaPlayer.OnErrorListener() { // from class: com.sds.android.ttpod.widget.DefaultVideoView.4
            @Override // android.media.MediaPlayer.OnErrorListener
            public boolean onError(MediaPlayer mediaPlayer, int i2, int i22) {
                DefaultVideoView.this.stateValue18 = -1;
                DefaultVideoView.this.stateValue19 = -1;
                if (DefaultVideoView.this.mediaController != null) {
                    DefaultVideoView.this.mediaController.performAction50();
                }
                if (DefaultVideoView.this.mediaTitleBanner != null) {
                    DefaultVideoView.this.mediaTitleBanner.performAction3();
                }
                if (DefaultVideoView.this.onErrorListener2 == null || DefaultVideoView.this.onErrorListener2.onError(DefaultVideoView.this.mediaPlayer, i2, i22)) {
                }
                return true;
            }
        };
        this.onInfoListener = new MediaPlayer.OnInfoListener() { // from class: com.sds.android.ttpod.widget.DefaultVideoView.5
            @Override // android.media.MediaPlayer.OnInfoListener
            public boolean onInfo(MediaPlayer mediaPlayer, int i2, int i22) {
                if (DefaultVideoView.this.onInfoListener2 != null) {
                    DefaultVideoView.this.onInfoListener2.onInfo(mediaPlayer, i2, i22);
                    return true;
                }
                return true;
            }
        };
        this.onBufferingUpdateListener = new MediaPlayer.OnBufferingUpdateListener() { // from class: com.sds.android.ttpod.widget.DefaultVideoView.6
            @Override // android.media.MediaPlayer.OnBufferingUpdateListener
            public void onBufferingUpdate(MediaPlayer mediaPlayer, int i2) {
                DefaultVideoView.this.stateValue22 = i2;
                if (DefaultVideoView.this.onBufferingUpdateListener2 != null) {
                    DefaultVideoView.this.onBufferingUpdateListener2.onBufferingUpdate(mediaPlayer, i2);
                }
            }
        };
        this.callback = new SurfaceHolder.Callback() { // from class: com.sds.android.ttpod.widget.DefaultVideoView.7
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i22, int i3) {
                boolean z = true;
                LogUtils.error("DefaultVideoView", "surfaceChanged");
                DefaultVideoView.this.stateValue20 = i22;
                DefaultVideoView.this.stateValue21 = i3;
                boolean z2 = DefaultVideoView.this.stateValue19 == 3;
                if (DefaultVideoView.this.width2 != i22 || DefaultVideoView.this.height2 != i3) {
                    z = false;
                }
                if (DefaultVideoView.this.mediaPlayer != null && z2 && z) {
                    if (DefaultVideoView.this.timeMs4 != 0) {
                        DefaultVideoView.this.updateContent42(DefaultVideoView.this.timeMs4);
                    }
                    LogUtils.error("DefaultVideoView", "surfaceChanged call start");
                    DefaultVideoView.this.performAction66();
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder surfaceHolder) {
                LogUtils.error("DefaultVideoView", "surfaceCreated");
                DefaultVideoView.this.surfaceHolder = surfaceHolder;
                DefaultVideoView.this.performAction55();
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                LogUtils.error("DefaultVideoView", "surfaceDestroyed");
                DefaultVideoView.this.surfaceHolder = null;
                if (DefaultVideoView.this.mediaController != null) {
                    DefaultVideoView.this.mediaController.performAction50();
                }
                if (DefaultVideoView.this.mediaTitleBanner != null) {
                    DefaultVideoView.this.mediaTitleBanner.performAction3();
                }
                DefaultVideoView.this.updateContent35(true);
            }
        };
        handleContext7(context);
    }

    public void setLapseChangedListener(MediaController.LapseChangedListener lapseChangedListener) {
        this.lapseChangedListener = lapseChangedListener;
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onMeasure(int i, int i2) {
        int defaultSize = getDefaultSize(this.width2, i);
        int defaultSize2 = getDefaultSize(this.height2, i2);
        if (this.width2 > 0 && this.height2 > 0) {
            if (this.width2 * defaultSize2 > this.height2 * defaultSize) {
                defaultSize2 = (this.height2 * defaultSize) / this.width2;
            } else if (this.width2 * defaultSize2 < this.height2 * defaultSize) {
                defaultSize = (this.width2 * defaultSize2) / this.height2;
            }
        }
        setMeasuredDimension(defaultSize, defaultSize2);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(DefaultVideoView.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(DefaultVideoView.class.getName());
    }

    /* renamed from: a */
    private void handleContext7(Context context) {
        this.context = context;
        this.width2 = 0;
        this.height2 = 0;
        getHolder().addCallback(this.callback);
        getHolder().setType(3);
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
        this.stateValue18 = 0;
        this.stateValue19 = 0;
    }

    public void setVideoPath(String str) {
        setVideoURI(Uri.parse(str));
    }

    public void setVideoURI(Uri uri) {
        this.uri = uri;
        this.timeMs4 = 0L;
        performAction55();
        requestLayout();
        invalidate();
    }

    /* renamed from: a */
    public void performAction58() {
        if (this.mediaController != null) {
            this.mediaController.performAction50();
        }
        if (this.mediaTitleBanner != null) {
            this.mediaTitleBanner.performAction3();
        }
        updateContent35(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void performAction55() {
        if (this.uri != null && this.surfaceHolder != null) {
            updateContent35(false);
            try {
                this.mediaPlayer = new MediaPlayer();
                this.mediaPlayer.setAudioAttributes(new AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .setContentType(AudioAttributes.CONTENT_TYPE_MOVIE)
                        .build());
                this.mediaPlayer.setOnPreparedListener(this.onPreparedListener);
                this.mediaPlayer.setOnVideoSizeChangedListener(this.onVideoSizeChangedListener);
                this.mediaPlayer.setOnCompletionListener(this.onCompletionListener);
                this.mediaPlayer.setOnErrorListener(this.onErrorListener);
                this.mediaPlayer.setOnBufferingUpdateListener(this.onBufferingUpdateListener);
                this.mediaPlayer.setOnInfoListener(this.onInfoListener);
                this.mediaPlayer.setDataSource(this.context, this.uri);
                this.mediaPlayer.setDisplay(this.surfaceHolder);
                this.mediaPlayer.setScreenOnWhilePlaying(true);
                this.mediaPlayer.prepareAsync();
                this.stateValue18 = 1;
                this.stateValue17 = -1;
                this.stateValue22 = 0;
                performAction54();
            } catch (IOException e) {
                this.stateValue18 = -1;
                this.stateValue19 = -1;
                LogUtils.debug("DefaultVideoView", "View: onError: IOException");
                this.onErrorListener.onError(this.mediaPlayer, 2, 0);
            } catch (IllegalArgumentException e2) {
                this.stateValue18 = -1;
                this.stateValue19 = -1;
                LogUtils.debug("DefaultVideoView", "View: onError: IllegalArgumentException");
                this.onErrorListener.onError(this.mediaPlayer, 2, 0);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    public void setMediaController(MediaController mediaController) {
        if (this.mediaController != null) {
            this.mediaController.performAction50();
        }
        this.mediaController = mediaController;
        performAction54();
    }

    /* renamed from: i */
    private void performAction54() {
        if (this.mediaPlayer != null && this.mediaController != null) {
            this.mediaController.setMediaPlayer(this);
            this.mediaController.setAnchorView(getAnchorView());
            this.mediaController.setEnabled(checkCondition18());
            this.mediaController.setLapseChangedListener(this);
        }
    }

    public void setOnPreparedListener(MediaPlayer.OnPreparedListener onPreparedListener) {
        this.onPreparedListener2 = onPreparedListener;
    }

    public void setOnCompletionListener(MediaPlayer.OnCompletionListener onCompletionListener) {
        this.onCompletionListener1 = onCompletionListener;
    }

    public void setOnErrorListener(MediaPlayer.OnErrorListener onErrorListener) {
        this.onErrorListener2 = onErrorListener;
    }

    public void setOnInfoListener(MediaPlayer.OnInfoListener onInfoListener) {
        this.onInfoListener2 = onInfoListener;
    }

    public void setOnBufferingUpdateListener(MediaPlayer.OnBufferingUpdateListener onBufferingUpdateListener) {
        this.onBufferingUpdateListener2 = onBufferingUpdateListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void updateContent35(boolean z) {
        try {
            if (this.mediaPlayer != null) {
                this.mediaPlayer.release();
                this.mediaPlayer = null;
                this.stateValue18 = 0;
                if (z) {
                    this.stateValue19 = 0;
                }
            }
        } catch (IllegalStateException e) {
            e.printStackTrace();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (checkCondition18() && this.mediaController != null) {
            performAction53();
            return false;
        }
        return false;
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (checkCondition18() && this.mediaController != null) {
            performAction53();
            return false;
        }
        return false;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        boolean z = (i == 4 || i == 24 || i == 25 || i == 164 || i == 82 || i == 5 || i == 6) ? false : true;
        if (checkCondition18() && z && this.mediaController != null) {
            if (i == 79 || i == 85) {
                if (this.mediaPlayer.isPlaying()) {
                    performAction65();
                    this.mediaController.performAction51();
                    this.mediaTitleBanner.performAction2();
                    return true;
                }
                performAction66();
                this.mediaController.performAction50();
                this.mediaTitleBanner.performAction2();
                return true;
            } else if (i == 126) {
                if (this.mediaPlayer.isPlaying()) {
                    return true;
                }
                performAction66();
                this.mediaController.performAction50();
                return true;
            } else if (i == 86 || i == 127) {
                if (this.mediaPlayer.isPlaying()) {
                    performAction65();
                    this.mediaController.performAction51();
                    this.mediaTitleBanner.performAction2();
                    return true;
                }
                return true;
            } else {
                performAction53();
            }
        }
        if (i == 82) {
            performAction53();
            return true;
        } else if (i == 4) {
            this.onClickListener5.onClick(this);
            return true;
        } else if (i == 24 || i == 25) {
            this.mediaController.performAction52();
            return false;
        } else {
            return super.onKeyDown(i, keyEvent);
        }
    }

    /* renamed from: j */
    private void performAction53() {
        if (this.mediaController.isEnabled33()) {
            this.mediaController.performAction50();
            this.mediaTitleBanner.performAction3();
            return;
        }
        this.mediaController.performAction51();
        this.mediaTitleBanner.performAction2();
    }

    @Override // com.sds.android.ttpod.widget.MediaController.InterfaceC2200b
    /* renamed from: b */
    public void performAction66() {
        LogUtils.error("DefaultVideoView", "try start");
        if (checkCondition18() && !this.mediaPlayer.isPlaying()) {
            LogUtils.error("DefaultVideoView", "real start");
            this.mediaPlayer.start();
            this.stateValue18 = 3;
        }
        this.stateValue19 = 3;
    }

    @Override // com.sds.android.ttpod.widget.MediaController.InterfaceC2200b
    /* renamed from: c */
    public void performAction65() {
        if (checkCondition18() && this.mediaPlayer.isPlaying()) {
            this.mediaPlayer.pause();
            this.stateValue18 = 4;
        }
        this.stateValue19 = 4;
    }

    /* renamed from: d */
    public void performAction57() {
        LogUtils.error("DefaultVideoView", "resume");
        performAction55();
    }

    @Override // com.sds.android.ttpod.widget.MediaController.InterfaceC2200b
    public long getDuration() {
        if (checkCondition18()) {
            if (this.stateValue17 <= 0) {
                this.stateValue17 = this.mediaPlayer.getDuration();
            }
        } else {
            this.stateValue17 = -1;
        }
        return this.stateValue17;
    }

    @Override // com.sds.android.ttpod.widget.MediaController.InterfaceC2200b
    public long getCurrentPosition() {
        if (checkCondition18()) {
            return this.mediaPlayer.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.sds.android.ttpod.widget.MediaController.InterfaceC2200b
    /* renamed from: a */
    public void updateContent42(long j) {
        LogUtils.error("DefaultVideoView", "seekTo");
        if (checkCondition18()) {
            this.mediaPlayer.seekTo((int) j);
            this.timeMs4 = 0L;
            return;
        }
        this.timeMs4 = j;
    }

    @Override // com.sds.android.ttpod.widget.MediaController.InterfaceC2200b
    /* renamed from: e */
    public boolean checkCondition22() {
        return checkCondition18() && this.mediaPlayer.isPlaying();
    }

    @Override // com.sds.android.ttpod.widget.MediaController.InterfaceC2200b
    public int getBufferPercentage() {
        if (this.mediaPlayer != null) {
            return this.stateValue22;
        }
        return 0;
    }

    /* renamed from: k */
    private boolean checkCondition18() {
        return (this.mediaPlayer == null || this.stateValue18 == -1 || this.stateValue18 == 0 || this.stateValue18 == 1) ? false : true;
    }

    @Override // com.sds.android.ttpod.widget.MediaController.InterfaceC2200b
    /* renamed from: f */
    public boolean isEnabled29() {
        return this.isEnabled29;
    }

    private View getAnchorView() {
        return getParent() instanceof View ? (View) getParent() : this;
    }

    public void setMediaTitleBanner(MediaTitleBanner mediaTitleBanner) {
        this.mediaTitleBanner = mediaTitleBanner;
        if (this.mediaTitleBanner != null) {
            this.mediaTitleBanner.performAction3();
        }
        this.mediaTitleBanner.handleView(getAnchorView());
    }

    public void setOnBackEventListener(View.OnClickListener onClickListener) {
        this.onClickListener5 = onClickListener;
        this.mediaTitleBanner.setupClickListeners(onClickListener);
    }

    public void setVideoTitle(CharSequence charSequence) {
        if (this.mediaTitleBanner != null) {
            this.mediaTitleBanner.updateContent(charSequence);
        }
    }

    @Override // com.sds.android.ttpod.widget.MediaController.InterfaceC2199a
    public void onLapseChanged(MediaPlayer mediaPlayer) {
        if (this.lapseChangedListener != null) {
            this.lapseChangedListener.onLapseChanged(this.mediaPlayer);
        }
    }

    /* renamed from: g */
    public void performAction56() {
        if (this.mediaTitleBanner != null) {
            this.mediaTitleBanner.performAction3();
        }
        if (this.mediaController != null) {
            this.mediaController.performAction50();
        }
    }
}
