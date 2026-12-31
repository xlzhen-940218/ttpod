package com.sds.android.ttpod.widget;

import android.content.Context;
import android.graphics.Rect;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.framework.modules.skin.p130c.DateTimeUtils;


/* loaded from: classes.dex */
public class MediaController extends FrameLayout {

    /* renamed from: a */
    private ActionCallback14 actionCallback14;

    /* renamed from: b */
    private Context context4;

    /* renamed from: c */
    private PopupWindow popupWindow2;

    /* renamed from: d */
    private int stateValue23;

    /* renamed from: e */
    private View view3;

    /* renamed from: f */
    private View view4;

    /* renamed from: g */
    private ProgressBar mediacontrollerSeekbar;

    /* renamed from: h */
    private ProgressBar volumeSeekbar;

    /* renamed from: i */
    private TextView mediacontrollerTime;

    /* renamed from: j */
    private OutlineTextView outlineTextView;

    /* renamed from: k */
    private long timeMs7;

    /* renamed from: l */
    private boolean isEnabled33;

    /* renamed from: m */
    private boolean isEnabled34;

    /* renamed from: n */
    private boolean isEnabled35;

    /* renamed from: o */
    private boolean isEnabled36;

    /* renamed from: p */
    private ImageButton mediacontrollerPlayPause;

    /* renamed from: q */
    private AudioManager audioManager2;

    /* renamed from: r */
    private LapseChangedListener lapseChangedListener2;

    /* renamed from: s */
    private ActionCallback16 actionCallback16;

    /* renamed from: t */
    private ActionCallback15 actionCallback15;

    /* renamed from: u */
    private Handler handler3;

    /* renamed from: v */
    private View.OnClickListener onClickListener8;

    /* renamed from: w */
    private SeekBar.OnSeekBarChangeListener onSeekBarChangeListener;

    /* renamed from: com.sds.android.ttpod.widget.MediaController$a */
    /* loaded from: classes.dex */
    public interface LapseChangedListener {
        void onLapseChanged(MediaPlayer mediaPlayer);
    }

    /* renamed from: com.sds.android.ttpod.widget.MediaController$b */
    /* loaded from: classes.dex */
    public interface ActionCallback14 {
        /* renamed from: a */
        void updateContent42(long j);

        /* renamed from: b */
        void performAction66();

        /* renamed from: c */
        void performAction65();

        /* renamed from: e */
        boolean checkCondition22();

        /* renamed from: f */
        boolean isEnabled29();

        int getBufferPercentage();

        long getCurrentPosition();

        long getDuration();
    }

    /* renamed from: com.sds.android.ttpod.widget.MediaController$c */
    /* loaded from: classes.dex */
    public interface ActionCallback15 {
        /* renamed from: a */
        void performAction45();
    }

    /* renamed from: com.sds.android.ttpod.widget.MediaController$d */
    /* loaded from: classes.dex */
    public interface ActionCallback16 {
        /* renamed from: a */
        void performAction44();
    }

    public MediaController(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isEnabled35 = true;
        this.isEnabled36 = false;
        this.handler3 = new Handler() { // from class: com.sds.android.ttpod.widget.MediaController.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                switch (message.what) {
                    case 1:
                        MediaController.this.performAction50();
                        return;
                    case 2:
                        MediaController.this.computeValue15();
                        removeMessages(2);
                        sendMessageDelayed(obtainMessage(2), 500L);
                        if (!MediaController.this.isEnabled34 && MediaController.this.isEnabled33) {
                            MediaController.this.performAction47();
                            return;
                        }
                        return;
                    case 3:
                        MediaController.this.volumeSeekbar.setProgress(MediaController.this.getVolumeProgressValue());
                        return;
                    default:
                        return;
                }
            }
        };
        this.onClickListener8 = new View.OnClickListener() { // from class: com.sds.android.ttpod.widget.MediaController.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MediaController.this.performAction46();
                MediaController.this.updateContent34(3000, true);
            }
        };
        this.onSeekBarChangeListener = new SeekBar.OnSeekBarChangeListener() { // from class: com.sds.android.ttpod.widget.MediaController.4
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
                MediaController.this.isEnabled34 = true;
                MediaController.this.updateContent34(3600000, false);
                if (MediaController.this.isEnabled35) {
                    MediaController.this.audioManager2.setStreamMute(3, true);
                }
                if (MediaController.this.outlineTextView != null) {
                    MediaController.this.outlineTextView.setText("");
                    MediaController.this.outlineTextView.setVisibility(View.VISIBLE);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                if (z) {
                    long j = (MediaController.this.timeMs7 * i) / 1000;
                    String formatMillisWithPattern = DateTimeUtils.formatMillisWithPattern(j, ":");
                    if (MediaController.this.isEnabled35) {
                        MediaController.this.actionCallback14.updateContent42(j);
                    }
                    if (MediaController.this.outlineTextView != null) {
                        MediaController.this.outlineTextView.setText(formatMillisWithPattern);
                    }
                    MediaController.this.mediacontrollerTime.setText(formatMillisWithPattern + "/" + DateTimeUtils.formatMillisWithPattern(MediaController.this.timeMs7, ":"));
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                if (!MediaController.this.isEnabled35) {
                    MediaController.this.actionCallback14.updateContent42((MediaController.this.timeMs7 * seekBar.getProgress()) / 1000);
                }
                if (MediaController.this.outlineTextView != null) {
                    MediaController.this.outlineTextView.setText("");
                    MediaController.this.outlineTextView.setVisibility(View.GONE);
                }
                MediaController.this.updateContent34(3000, true);
                MediaController.this.audioManager2.setStreamMute(3, false);
                MediaController.this.isEnabled34 = false;
                MediaController.this.handler3.removeMessages(2);
                MediaController.this.handler3.sendEmptyMessageDelayed(2, 500L);
            }
        };
        this.view4 = this;
        this.isEnabled36 = true;
        checkCondition17(context);
    }

    public MediaController(Context context) {
        super(context);
        this.isEnabled35 = true;
        this.isEnabled36 = false;
        this.handler3 = new Handler() { // from class: com.sds.android.ttpod.widget.MediaController.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                switch (message.what) {
                    case 1:
                        MediaController.this.performAction50();
                        return;
                    case 2:
                        MediaController.this.computeValue15();
                        removeMessages(2);
                        sendMessageDelayed(obtainMessage(2), 500L);
                        if (!MediaController.this.isEnabled34 && MediaController.this.isEnabled33) {
                            MediaController.this.performAction47();
                            return;
                        }
                        return;
                    case 3:
                        MediaController.this.volumeSeekbar.setProgress(MediaController.this.getVolumeProgressValue());
                        return;
                    default:
                        return;
                }
            }
        };
        this.onClickListener8 = new View.OnClickListener() { // from class: com.sds.android.ttpod.widget.MediaController.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MediaController.this.performAction46();
                MediaController.this.updateContent34(3000, true);
            }
        };
        this.onSeekBarChangeListener = new SeekBar.OnSeekBarChangeListener() { // from class: com.sds.android.ttpod.widget.MediaController.4
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
                MediaController.this.isEnabled34 = true;
                MediaController.this.updateContent34(3600000, false);
                if (MediaController.this.isEnabled35) {
                    MediaController.this.audioManager2.setStreamMute(3, true);
                }
                if (MediaController.this.outlineTextView != null) {
                    MediaController.this.outlineTextView.setText("");
                    MediaController.this.outlineTextView.setVisibility(View.VISIBLE);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                if (z) {
                    long j = (MediaController.this.timeMs7 * i) / 1000;
                    String formatMillisWithPattern = DateTimeUtils.formatMillisWithPattern(j, ":");
                    if (MediaController.this.isEnabled35) {
                        MediaController.this.actionCallback14.updateContent42(j);
                    }
                    if (MediaController.this.outlineTextView != null) {
                        MediaController.this.outlineTextView.setText(formatMillisWithPattern);
                    }
                    MediaController.this.mediacontrollerTime.setText(formatMillisWithPattern + "/" + DateTimeUtils.formatMillisWithPattern(MediaController.this.timeMs7, ":"));
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                if (!MediaController.this.isEnabled35) {
                    MediaController.this.actionCallback14.updateContent42((MediaController.this.timeMs7 * seekBar.getProgress()) / 1000);
                }
                if (MediaController.this.outlineTextView != null) {
                    MediaController.this.outlineTextView.setText("");
                    MediaController.this.outlineTextView.setVisibility(View.GONE);
                }
                MediaController.this.updateContent34(3000, true);
                MediaController.this.audioManager2.setStreamMute(3, false);
                MediaController.this.isEnabled34 = false;
                MediaController.this.handler3.removeMessages(2);
                MediaController.this.handler3.sendEmptyMessageDelayed(2, 500L);
            }
        };
        if (!this.isEnabled36 && checkCondition17(context)) {
            performAction49();
        }
    }

    public void setLapseChangedListener(LapseChangedListener lapseChangedListener) {
        this.lapseChangedListener2 = lapseChangedListener;
    }

    /* renamed from: a */
    private boolean checkCondition17(Context context) {
        this.context4 = context;
        this.audioManager2 = (AudioManager) this.context4.getSystemService("audio");
        return true;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        if (this.view4 != null) {
            bindViews4(this.view4);
        }
    }

    /* renamed from: f */
    private void performAction49() {
        this.popupWindow2 = new PopupWindow(this.context4);
        this.popupWindow2.setFocusable(false);
        this.popupWindow2.setBackgroundDrawable(null);
        this.popupWindow2.setOutsideTouchable(true);
        this.stateValue23 = 16973824;
    }

    public void setAnchorView(View view) {
        this.view3 = view;
        if (!this.isEnabled36) {
            removeAllViews();
            this.view4 = inflateMediaController();
            this.popupWindow2.setContentView(this.view4);
            this.popupWindow2.setWidth(-1);
            this.popupWindow2.setHeight(-2);
        }
        bindViews4(this.view4);
    }

    /* renamed from: a */
    protected View inflateMediaController() {
        return ((LayoutInflater) this.context4.getSystemService("layout_inflater")).inflate(R.layout.media_controller, this);
    }

    /* renamed from: a */
    private void bindViews4(View view) {
        this.mediacontrollerPlayPause = (ImageButton) view.findViewById(R.id.mediacontroller_play_pause);
        if (this.mediacontrollerPlayPause != null) {
            this.mediacontrollerPlayPause.requestFocus();
            this.mediacontrollerPlayPause.setOnClickListener(this.onClickListener8);
        }
        this.mediacontrollerSeekbar = (ProgressBar) view.findViewById(R.id.mediacontroller_seekbar);
        if (this.mediacontrollerSeekbar != null) {
            if (this.mediacontrollerSeekbar instanceof SeekBar) {
                SeekBar seekBar = (SeekBar) this.mediacontrollerSeekbar;
                seekBar.setOnSeekBarChangeListener(this.onSeekBarChangeListener);
                seekBar.setThumbOffset(1);
            }
            this.mediacontrollerSeekbar.setMax(1000);
        }
        this.mediacontrollerTime = (TextView) view.findViewById(R.id.mediacontroller_time);
        this.volumeSeekbar = (ProgressBar) view.findViewById(R.id.volume_seekbar);
        this.volumeSeekbar.setMax(1000);
        this.volumeSeekbar.setProgress(getVolumeProgressValue());
        if (this.volumeSeekbar instanceof SeekBar) {
            ((SeekBar) this.volumeSeekbar).setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.sds.android.ttpod.widget.MediaController.1
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onProgressChanged(SeekBar seekBar2, int i, boolean z) {
                    MediaController.this.setVolume(i);
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStartTrackingTouch(SeekBar seekBar2) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStopTrackingTouch(SeekBar seekBar2) {
                }
            });
        }
        this.handler3.removeMessages(2);
        this.handler3.sendEmptyMessageDelayed(2, 500L);
    }

    /* renamed from: b */
    public void performAction52() {
        this.handler3.removeMessages(3);
        this.handler3.sendEmptyMessage(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVolume(int i) {
        this.audioManager2.setStreamVolume(3, ((this.audioManager2.getStreamMaxVolume(3) * i) + 500) / 1000, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getVolumeProgressValue() {
        return (this.audioManager2.getStreamVolume(3) * 1000) / this.audioManager2.getStreamMaxVolume(3);
    }

    public void setMediaPlayer(ActionCallback14 interfaceC2200b) {
        this.actionCallback14 = interfaceC2200b;
        performAction47();
    }

    public void setInstantSeeking(boolean z) {
        this.isEnabled35 = z;
    }

    /* renamed from: c */
    public void performAction51() {
        updateContent34(3000, true);
    }

    public void setInfoView(OutlineTextView outlineTextView) {
        this.outlineTextView = outlineTextView;
    }

    /* renamed from: g */
    private void performAction48() {
        try {
            if (this.mediacontrollerPlayPause != null && this.actionCallback14 != null && !this.actionCallback14.isEnabled29()) {
                this.mediacontrollerPlayPause.setEnabled(false);
            }
        } catch (IncompatibleClassChangeError e) {
            e.printStackTrace();
        }
    }

    public void setAnimationStyle(int i) {
        this.stateValue23 = i;
    }

    /* renamed from: a */
    public void updateContent34(int i, boolean z) {
        if (!this.isEnabled33 && this.view3 != null && this.view3.getWindowToken() != null) {
            if (this.mediacontrollerPlayPause != null) {
                this.mediacontrollerPlayPause.requestFocus();
            }
            performAction48();
            if (this.isEnabled36) {
                setVisibility(View.VISIBLE);
            } else {
                int[] iArr = new int[2];
                this.view3.getLocationOnScreen(iArr);
                Rect rect = new Rect(iArr[0], iArr[1], iArr[0] + this.view3.getWidth(), iArr[1] + this.view3.getHeight());
                this.popupWindow2.setAnimationStyle(this.stateValue23);
                this.popupWindow2.showAtLocation(this.view3, 0, rect.left, rect.bottom);
            }
            this.isEnabled33 = true;
            if (this.actionCallback16 != null) {
                this.actionCallback16.performAction44();
            }
        }
        performAction47();
        if (i != 0) {
            this.handler3.removeMessages(1);
            this.handler3.sendMessageDelayed(this.handler3.obtainMessage(1), i);
        }
        if (z) {
            performAction52();
        }
    }

    /* renamed from: d */
    public boolean isEnabled33() {
        return this.isEnabled33;
    }

    /* renamed from: e */
    public void performAction50() {
        if (this.view3 != null && this.isEnabled33) {
            try {
                if (this.isEnabled36) {
                    setVisibility(View.GONE);
                } else {
                    this.popupWindow2.dismiss();
                }
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
            }
            this.isEnabled33 = false;
            if (this.actionCallback15 != null) {
                this.actionCallback15.performAction45();
            }
        }
    }

    public void setOnShownListener(ActionCallback16 interfaceC2202d) {
        this.actionCallback16 = interfaceC2202d;
    }

    public void setOnHiddenListener(ActionCallback15 interfaceC2201c) {
        this.actionCallback15 = interfaceC2201c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public long computeValue15() {
        if (this.actionCallback14 == null || this.isEnabled34) {
            return 0L;
        }
        long currentPosition = this.actionCallback14.getCurrentPosition();
        long duration = this.actionCallback14.getDuration();
        if (this.mediacontrollerSeekbar != null) {
            if (duration > 0) {
                this.mediacontrollerSeekbar.setProgress((int) ((1000 * currentPosition) / duration));
            }
            this.mediacontrollerSeekbar.setSecondaryProgress(this.actionCallback14.getBufferPercentage() * 10);
        }
        this.timeMs7 = duration;
        this.mediacontrollerTime.setText(DateTimeUtils.formatMillisWithPattern(currentPosition, ":") + "/" + DateTimeUtils.formatMillisWithPattern(this.timeMs7, ":"));
        if (this.lapseChangedListener2 != null) {
            this.lapseChangedListener2.onLapseChanged(null);
            return currentPosition;
        }
        return currentPosition;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        updateContent34(3000, true);
        return true;
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        updateContent34(3000, true);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getRepeatCount() == 0 && (keyCode == 79 || keyCode == 85 || keyCode == 62)) {
            performAction46();
            updateContent34(3000, true);
            if (this.mediacontrollerPlayPause != null) {
                this.mediacontrollerPlayPause.requestFocus();
                return true;
            }
            return true;
        } else if (keyCode == 86) {
            if (this.actionCallback14.checkCondition22()) {
                this.actionCallback14.performAction65();
                performAction47();
                return true;
            }
            return true;
        } else if (keyCode == 4 || keyCode == 82) {
            performAction50();
            return true;
        } else {
            updateContent34(3000, true);
            return super.dispatchKeyEvent(keyEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void performAction47() {
        if (this.view4 != null && this.mediacontrollerPlayPause != null) {
            this.mediacontrollerPlayPause.setImageResource(this.actionCallback14.checkCondition22() ? R.drawable.img_media_controller_pause : R.drawable.img_media_controller_play);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void performAction46() {
        if (this.actionCallback14.checkCondition22()) {
            this.actionCallback14.performAction65();
        } else {
            this.actionCallback14.performAction66();
        }
        performAction47();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (this.mediacontrollerPlayPause != null) {
            this.mediacontrollerPlayPause.setEnabled(z);
        }
        if (this.mediacontrollerSeekbar != null) {
            this.mediacontrollerSeekbar.setEnabled(z);
        }
        performAction48();
        super.setEnabled(z);
    }
}
