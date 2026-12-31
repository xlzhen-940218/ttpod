package com.sds.android.ttpod.framework.support.minilyric;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.LayoutAnimationController;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.SDKVersionUtils;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.framework.base.Action;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.base.ReceiverUtils;
import com.sds.android.ttpod.framework.modules.skin.lyric.Lyric;
import com.sds.android.ttpod.framework.modules.skin.view.LyricView;
import com.sds.android.ttpod.framework.p106a.NotificationUtils;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.support.SupportService;

/* renamed from: com.sds.android.ttpod.framework.support.minilyric.a */
/* loaded from: classes.dex */
public class MiniLyric implements View.OnTouchListener {

    /* renamed from: a */
    private long f7199a;

    /* renamed from: b */
    private long f7200b;

    /* renamed from: d */
    private WindowPosition f7202d;

    /* renamed from: e */
    private WindowPosition f7203e;

    /* renamed from: f */
    private boolean f7204f;

    /* renamed from: h */
    private View settingImageView;

    /* renamed from: i */
    private View previousButton;

    /* renamed from: j */
    private View nextButton;

    /* renamed from: k */
    private View ttpodImageView;

    /* renamed from: l */
    private ImageView playPauseButton;

    /* renamed from: m */
    private View fontZoomOutImageView;

    /* renamed from: n */
    private View fontZoomInImageView;

    /* renamed from: o */
    private View lockImageView;

    /* renamed from: p */
    private View closeImageView;

    /* renamed from: z */
    private Context context;

    /* renamed from: c */
    private WindowPosition f7201c = new WindowPosition(0, Preferences.getMiniLyricYPosition());

    /* renamed from: g */
    private boolean f7205g = false;

    /* renamed from: q */
    private SettingButtonGroup f7215q = null;

    /* renamed from: r */
    private TextView okTextView = null;

    /* renamed from: s */
    private View miniLyricSettingView = null;

    /* renamed from: t */
    private LyricView lyricView = null;

    /* renamed from: u */
    private LinearLayout miniLyricView = null;

    /* renamed from: v */
    private FrameLayout frameInner = null;

    /* renamed from: w */
    private FloatWindow floatWindow = null;

    /* renamed from: x */
    private Handler f7222x = new Handler(Looper.getMainLooper());

    /* renamed from: y */
    private boolean f7223y = true;

    /* renamed from: A */
    private Runnable f7197A = new Runnable() { // from class: com.sds.android.ttpod.framework.support.minilyric.a.1
        @Override // java.lang.Runnable
        public void run() {
            MiniLyric.this.updateLockState(false, true);
        }
    };

    /* renamed from: B */
    private Runnable f7198B = new Runnable() { // from class: com.sds.android.ttpod.framework.support.minilyric.a.2
        @Override // java.lang.Runnable
        public void run() {
            MiniLyric.this.setControlBarVisible(false);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MiniLyric.java */
    /* renamed from: com.sds.android.ttpod.framework.support.minilyric.a$a */
    /* loaded from: classes.dex */
    public class SettingButtonGroup {

        /* renamed from: b */
        private Drawable f7230b;

        /* renamed from: c */
        private Drawable f7231c;

        /* renamed from: d */
        private SparseArray<ImageView> f7232d;

        /* renamed from: e */
        private SparseArray<ImageView> f7233e;

        private SettingButtonGroup() {
            this.f7230b = MiniLyric.this.context.getResources().getDrawable(R.drawable.img_button_minilyric_choice_color);
            this.f7231c = MiniLyric.this.context.getResources().getDrawable(R.color.transparent);
            this.f7232d = new SparseArray<>();
            this.f7233e = new SparseArray<>();
        }

        /* renamed from: a */
        void m2275a(Integer num, ImageView imageView, ImageView imageView2) {
            imageView.setImageDrawable(this.f7231c);
            this.f7232d.put(num.intValue(), imageView);
            this.f7233e.put(num.intValue(), imageView2);
        }

        /* renamed from: a */
        int getButtonActionId(ImageView imageView) {
            return this.f7233e.keyAt(this.f7233e.indexOfValue(imageView));
        }

        /* renamed from: a */
        void m2278a() {
            m2276a(Integer.valueOf(Preferences.getMiniLyricColorStyle()));
        }

        /* renamed from: a */
        void m2276a(Integer num) {
            this.f7232d.get(Preferences.getMiniLyricColorStyle()).setImageDrawable(this.f7231c);
            Preferences.setMiniLyricColorStyle(num.intValue());
            this.f7232d.get(num.intValue()).setImageDrawable(this.f7230b);
        }
    }

    public MiniLyric(Context context) {
        this.context = null;
        if (context == null) {
            throw new NullPointerException();
        }
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void initViews() {
        inflateMiniLyricView();
        bindMiniLyricListeners();
        inflateSettingView();
        bindSettingListeners();
        showSettingPanelFadeIn();
        initSettingButtonGroup();
        resetLyricState();
    }

    /* renamed from: g */
    private void inflateMiniLyricView() {
        this.miniLyricView = (LinearLayout) ((LayoutInflater) this.context.getSystemService(Context.LAYOUT_INFLATER_SERVICE))
                .inflate(R.layout.minilyricview_main, (ViewGroup) null, false);
        this.frameInner = (FrameLayout) this.miniLyricView.findViewById(R.id.frame_inner);
        this.settingImageView = this.miniLyricView.findViewById(R.id.iv_setting);
        this.previousButton = this.miniLyricView.findViewById(R.id.button_previous_minilyric);
        this.nextButton = this.miniLyricView.findViewById(R.id.button_next_minilyric);
        this.playPauseButton = (ImageView) this.miniLyricView.findViewById(R.id.button_playpause_minilyric);
        this.ttpodImageView = this.miniLyricView.findViewById(R.id.iv_ttpod);
        this.lyricView = new LyricView(this.context);
        this.frameInner.addView(this.lyricView, 0);
        if (this.floatWindow == null) {
            this.floatWindow = new FloatWindow(this.miniLyricView, -1, -2, false);
        }
    }

    /* renamed from: h */
    private void bindMiniLyricListeners() {
        this.miniLyricView.setOnTouchListener(this);
        this.settingImageView.setOnTouchListener(this);
        this.settingImageView.setVisibility(View.INVISIBLE);
        this.previousButton.setOnTouchListener(this);
        this.previousButton.setVisibility(View.INVISIBLE);
        this.nextButton.setOnTouchListener(this);
        this.nextButton.setVisibility(View.INVISIBLE);
        this.playPauseButton.setOnTouchListener(this);
        this.playPauseButton.setVisibility(View.INVISIBLE);
        this.ttpodImageView.setOnTouchListener(this);
        this.ttpodImageView.setVisibility(View.INVISIBLE);
        applyColorScheme(Preferences.getMiniLyricColorStyle());
        Typeface create = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL);
        this.lyricView.setTypefaceHighlight(create);
        this.lyricView.setTypefaceNormal(create);
        this.lyricView.setKalaOK(true);
        this.lyricView.postTextSize(Preferences.getMiniLyricFontSize());
        adjustFontSize(4);
        this.lyricView.setEnabled(true);
        this.lyricView.setClickable(true);
        this.lyricView.setOnTouchListener(this);
        this.f7202d = new WindowPosition(0, 0);
        this.f7203e = new WindowPosition(0, 0);
        this.f7201c.m2273a(0, Preferences.getMiniLyricYPosition());
    }

    /* renamed from: i */
    private void inflateSettingView() {
        this.miniLyricSettingView = ((LayoutInflater) BaseApplication.getApplication().getSystemService(Context.LAYOUT_INFLATER_SERVICE))
                .inflate(R.layout.minilyricsettingview_main, (ViewGroup) null, false);
        this.fontZoomOutImageView = this.miniLyricSettingView.findViewById(R.id.iv_font_zoomout);
        this.fontZoomInImageView = this.miniLyricSettingView.findViewById(R.id.iv_font_zoomin);
        this.lockImageView = this.miniLyricSettingView.findViewById(R.id.iv_lock);
        this.closeImageView = this.miniLyricSettingView.findViewById(R.id.iv_close);
        this.okTextView = (TextView) this.miniLyricSettingView.findViewById(R.id.tv_ok);
    }

    /* renamed from: j */
    private void bindSettingListeners() {
        this.miniLyricSettingView.setOnTouchListener(this);
        this.miniLyricSettingView.setVisibility(View.GONE);
        this.fontZoomOutImageView.setOnTouchListener(this);
        this.fontZoomInImageView.setOnTouchListener(this);
        this.lockImageView.setOnTouchListener(this);
        this.closeImageView.setOnTouchListener(this);
        this.okTextView.setOnTouchListener(this);
    }

    /* renamed from: k */
    private void initSettingButtonGroup() {
        this.f7215q = new SettingButtonGroup();
        registerSettingButton(20, R.id.iv_color_blue_flag, R.id.iv_color_blue);
        registerSettingButton(21, R.id.iv_color_yellow_flag, R.id.iv_color_yellow);
        registerSettingButton(22, R.id.iv_color_pink_flag, R.id.iv_color_pink);
        registerSettingButton(23, R.id.iv_color_gray_flag, R.id.iv_color_gray);
        registerSettingButton(24, R.id.iv_color_green_flag, R.id.iv_color_green);
        this.f7215q.m2278a();
    }

    /* renamed from: a */
    private void registerSettingButton(int i, int i2, int i3) {
        ImageView imageView = (ImageView) this.miniLyricSettingView.findViewById(i3);
        imageView.setOnTouchListener(this);
        this.f7215q.m2275a(Integer.valueOf(i), (ImageView) this.miniLyricSettingView.findViewById(i2), imageView);
    }

    /* renamed from: b */
    private void applyColorScheme(int i) {
        int i2;
        int i3;
        int i4 = -328966;
        int i5 = -11097872;
        switch (i) {
            case 20:
                i2 = -4147698;
                i3 = -15905871;
                i5 = -4709;
                i4 = -16723723;
                break;
            case 21:
                i2 = -2854117;
                i3 = -4521727;
                i5 = -154;
                i4 = -83455;
                break;
            case 22:
                i2 = -5402049;
                i3 = -5231963;
                i5 = -199217;
                i4 = -15620;
                break;
            case 23:
                i2 = -14125851;
                i3 = -5395027;
                i5 = -9903106;
                i4 = -921103;
                break;
            case 24:
                i2 = -6383092;
                i3 = -14971380;
                i5 = -398;
                i4 = -9437385;
                break;
            default:
                i2 = -11097872;
                i3 = -328966;
                break;
        }
        this.lyricView.setColorHighlight(i3);
        this.lyricView.setColorNormal(i2);
        this.lyricView.setColorGradientUGuest(i5);
        this.lyricView.setColorGradientUHost(i4);
    }

    /* renamed from: a */
    public void updatePlayTime(long j) {
        if (this.lyricView != null) {
            this.lyricView.setPlayingTime(j);
        }
    }

    /* renamed from: b */
    public boolean isUnlocked() {
        return !Preferences.isMiniLyricLockedEnabled();
    }

    /* renamed from: a */
    public void setLyric(Lyric lyric) {
        boolean z;
        this.lyricView.setLyric(lyric);
        if (isUnlocked()) {
            z = false;
        } else {
            z = lyric == null;
        }
        this.f7223y = z;
        if (this.f7223y && this.miniLyricSettingView.getVisibility() == View.VISIBLE) {
            hideSettingPanel(false);
        }
        if (isUnlocked() && lyric == null) {
            this.lyricView.setState(8);
        }
        this.miniLyricView.setVisibility(this.f7223y ? View.INVISIBLE : View.VISIBLE);
    }

    /* renamed from: c */
    public boolean hasLyric() {
        return this.lyricView.hasLyricContent();
    }

    /* renamed from: d */
    public void resetLyricState() {
        this.lyricView.setState(1);
    }

    /* renamed from: c */
    private void updateFontSize(int i) {
        DisplayMetrics displayMetrics = this.context.getResources().getDisplayMetrics();
        int m7229a = DisplayUtils.dp2px((int) ((Math.max(displayMetrics.scaledDensity / displayMetrics.density, 1.0f) * 84.0f) - ((28 - i) * 3)));
        this.lyricView.getLayoutParams().height = m7229a;
        this.settingImageView.getLayoutParams().height = m7229a;
        this.previousButton.getLayoutParams().height = m7229a;
        this.nextButton.getLayoutParams().height = m7229a;
        this.ttpodImageView.getLayoutParams().height = m7229a;
        this.playPauseButton.getLayoutParams().height = m7229a;
        this.frameInner.getLayoutParams().height = m7229a;
        this.frameInner.requestLayout();
    }

    /* renamed from: a */
    public void adjustFontSize(int i) {
        int getMiniLyricFontSize = Preferences.getMiniLyricFontSize();
        LogUtils.debug("minilyric", "setDisplayMode fontSize=" + getMiniLyricFontSize);
        switch (i) {
            case 3:
                this.lyricView.setLayoutParams(new FrameLayout.LayoutParams(-2, DisplayUtils.dp2px(40 - (28 - getMiniLyricFontSize))));
                this.lyricView.setDisplayMode(LyricView.LyricDisplayEnum.Single);
                return;
            case 4:
                this.lyricView.setLayoutParams(new FrameLayout.LayoutParams(-2, 0));
                this.lyricView.setDisplayMode(LyricView.LyricDisplayEnum.MTV);
                updateFontSize(getMiniLyricFontSize);
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void updateWindowPosition(int i, int i2, int i3, int i4) {
        this.floatWindow.updateLayout(i, i2, i3, i4);
    }

    /* renamed from: e */
    public void show() {
        LogUtils.debug("minilyric", "show");
        if (this.lyricView != null) {
            this.lyricView.screenOn();
        }
        this.miniLyricView.setVisibility(View.VISIBLE);
        this.floatWindow.setShowLocation(83, this.f7201c.m2274a(), this.f7201c.m2270b());
        this.floatWindow.show();
        lockStateNotification(Preferences.isMiniLyricLockedEnabled(), false);
    }

    /* renamed from: a */
    public void hide(boolean z) {
        LogUtils.debug("minilyric", "hide");
        this.floatWindow.dismiss();
        this.miniLyricView.setVisibility(View.INVISIBLE);
        hideSettingPanel(true);
        NotificationUtils.cancel(12101710);
    }

    /* renamed from: f */
    public void destroy() {
        LogUtils.debug("minilyric", "destroy");
        this.f7201c = null;
        this.f7202d = null;
        this.f7203e = null;
        this.lyricView = null;
        if (this.floatWindow.isShowing()) {
            this.floatWindow.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void updateLockState(boolean z, boolean z2) {
        if (!z || this.settingImageView.getVisibility() != View.VISIBLE) {
            if (z2 && !z) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation.setDuration(300L);
                this.settingImageView.startAnimation(alphaAnimation);
            }
            this.settingImageView.setVisibility(z ? View.VISIBLE : View.INVISIBLE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void setControlBarVisible(boolean z) {
        if (!z) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(300L);
            this.previousButton.startAnimation(alphaAnimation);
            this.nextButton.startAnimation(alphaAnimation);
            this.ttpodImageView.startAnimation(alphaAnimation);
            this.playPauseButton.startAnimation(alphaAnimation);
        }
        this.previousButton.setVisibility(z ? View.VISIBLE : View.INVISIBLE);
        this.nextButton.setVisibility(z ? View.VISIBLE : View.INVISIBLE);
        this.ttpodImageView.setVisibility(z ? View.VISIBLE : View.INVISIBLE);
        this.playPauseButton.setVisibility(z ? View.VISIBLE : View.INVISIBLE);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.f7202d != null && this.f7203e != null && this.f7201c != null && this.miniLyricView != null) {
            int rawY = (int) motionEvent.getRawY();
            switch (motionEvent.getAction()) {
                case 0:
                    this.f7202d.m2273a((int) motionEvent.getRawX(), rawY);
                    this.f7203e.m2272a(this.f7201c);
                    this.f7205g = true;
                    this.f7199a = System.currentTimeMillis();
                    break;
                case 1:
                    if (this.miniLyricSettingView != null) {
                        this.f7200b = System.currentTimeMillis();
                        if (this.f7205g && this.f7200b - this.f7199a < 250) {
                            handleLyricClick(view);
                        }
                        int i = this.f7201c.f7236c;
                        if (this.miniLyricSettingView.getVisibility() != View.VISIBLE) {
                            this.f7222x.postDelayed(this.f7197A, 1500L);
                        } else if (this.f7204f) {
                            i += this.miniLyricSettingView.getHeight();
                        }
                        Preferences.setMiniLyricYPosition(i);
                        break;
                    }
                    break;
                case 2:
                    this.f7222x.removeCallbacks(this.f7197A);
                    updateLockState(true, true);
                    int i2 = this.f7202d.f7236c - rawY;
                    this.f7201c.f7236c = this.f7203e.f7236c + i2;
                    int m7224d = DisplayUtils.getHeight() - this.miniLyricView.getHeight();
                    if (this.f7201c.f7236c < 0) {
                        this.f7201c.f7236c = 0;
                    } else if (this.f7201c.f7236c > m7224d) {
                        this.f7201c.f7236c = m7224d;
                    }
                    if (Math.abs(i2) > 10) {
                        this.f7205g = false;
                    }
                    updateWindowPosition(this.f7201c.m2274a(), this.f7201c.m2270b(), -1, -2);
                    break;
            }
        }
        return false;
    }

    /* renamed from: a */
    private void handleLyricClick(View view) {
        if (view.equals(this.lyricView)) {
            this.f7222x.removeCallbacks(this.f7197A);
            this.f7222x.removeCallbacks(this.f7198B);
            updateLockState(true, true);
            setControlBarVisible(true);
            this.f7222x.postDelayed(this.f7197A, 1500L);
            this.f7222x.postDelayed(this.f7198B, 1500L);
        } else if (view.equals(this.settingImageView)) {
            this.f7222x.removeCallbacks(this.f7197A);
            toggleSettingPanel();
        } else if (view.equals(this.closeImageView)) {
            showClosedToast();
        } else if (view.equals(this.lockImageView)) {
            lockMiniLyric();
        } else if (view.equals(this.ttpodImageView)) {
            ReceiverUtils.sendBroadcast(this.context, new Intent(Action.STOP_LOCK_SCREEN));
            this.context.startActivity(new Intent(Action.START_ENTRY).setPackage(this.context.getPackageName()).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
        } else if (view.equals(this.fontZoomOutImageView)) {
            increaseFontSize();
        } else if (view.equals(this.fontZoomInImageView)) {
            decreaseFontSize();
        } else if (view.equals(this.okTextView)) {
            hideSettingPanel(false);
        } else if (view.equals(this.previousButton) || view.equals(this.nextButton) || view.equals(this.playPauseButton)) {
            handleControlClick(view);
        } else if (view instanceof ImageView) {
            handleSettingButtonClick(view);
        }
    }

    /* renamed from: b */
    private void handleControlClick(View view) {
        this.f7222x.removeCallbacks(this.f7198B);
        this.f7222x.postDelayed(this.f7198B, 1500L);
        if (view.equals(this.previousButton)) {
            BaseApplication.getApplication().startService(new Intent(BaseApplication.getApplication(), SupportService.class).putExtra("command", "previous_command"));
        } else if (view.equals(this.nextButton)) {
            BaseApplication.getApplication().startService(new Intent(BaseApplication.getApplication(), SupportService.class).putExtra("command", "next_command"));
        } else {
            BaseApplication.getApplication().startService(new Intent(BaseApplication.getApplication(), SupportService.class).putExtra("command", "pause_command"));
            hide(true);
        }
    }

    /* renamed from: l */
    private void lockMiniLyric() {
        MiniLyricManager.getInstance().setLocked(true);
    }

    /* renamed from: c */
    private void handleSettingButtonClick(View view) {
        int getButtonActionId = this.f7215q.getButtonActionId((ImageView) view);
        this.f7215q.m2276a(Integer.valueOf(getButtonActionId));
        if (this.lyricView != null) {
            applyColorScheme(getButtonActionId);
        }
    }

    /* renamed from: m */
    private void toggleSettingPanel() {
        if (this.miniLyricSettingView.getVisibility() == View.VISIBLE) {
            hideSettingPanel(false);
        } else {
            showSettingPanel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void showSettingPanelFadeIn() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(300L);
        this.miniLyricView.setLayoutAnimation(new LayoutAnimationController(alphaAnimation));
    }

    /* renamed from: o */
    private void showClosedToast() {
        Toast.makeText(BaseApplication.getApplication(), R.string.mini_lyric_closed, Toast.LENGTH_SHORT).show();
        MiniLyricManager.getInstance().setScreenOn(true);
        Preferences.setShowDesktopLyricEnabled(false);
    }

    /* renamed from: p */
    private void showSettingPanel() {
        if (this.miniLyricSettingView.getVisibility() != View.VISIBLE) {
            this.miniLyricSettingView.setVisibility(View.VISIBLE);
            int m7224d = DisplayUtils.getHeight() - this.lyricView.getHeight();
            this.miniLyricView.setVisibility(View.INVISIBLE);
            this.f7204f = this.f7201c.f7236c > (m7224d >> 1);
            this.miniLyricView.removeView(this.miniLyricSettingView);
            this.miniLyricView.addView(this.miniLyricSettingView, this.f7204f ? 1 : 0);
            this.f7222x.postDelayed(new Runnable() { // from class: com.sds.android.ttpod.framework.support.minilyric.a.3
                @Override // java.lang.Runnable
                public void run() {
                    MiniLyric.this.miniLyricView.setVisibility(View.VISIBLE);
                    if (MiniLyric.this.f7204f) {
                        WindowPosition.m2268b(MiniLyric.this.f7201c, MiniLyric.this.miniLyricSettingView.getHeight());
                        MiniLyric.this.updateWindowPosition(MiniLyric.this.f7201c.f7235b, MiniLyric.this.f7201c.f7236c, -1, -2);
                    }
                }
            }, 100L);
        }
    }

    /* renamed from: c */
    private void hideSettingPanel(boolean z) {
        LogUtils.debug("minilyric", "hideSettingPanel immediate = " + z);
        if (View.GONE != this.miniLyricSettingView.getVisibility()) {
            if (z) {
                updateLockState(false, false);
                if (this.miniLyricSettingView.getVisibility() == View.VISIBLE && this.f7204f) {
                    WindowPosition.m2266c(this.f7201c, this.miniLyricSettingView.getHeight());
                }
                this.miniLyricSettingView.setVisibility(View.GONE);
            } else {
                this.f7222x.removeCallbacks(this.f7197A);
                this.f7222x.postDelayed(this.f7197A, 1500L);
            }
            if (this.floatWindow.isShowing()) {
                this.miniLyricView.setVisibility(View.INVISIBLE);
            }
            if (!z) {
                this.f7222x.postDelayed(new Runnable() { // from class: com.sds.android.ttpod.framework.support.minilyric.a.4
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!MiniLyric.this.f7223y) {
                            MiniLyric.this.miniLyricView.setVisibility(View.VISIBLE);
                        }
                        if (MiniLyric.this.f7204f) {
                            WindowPosition.m2266c(MiniLyric.this.f7201c, MiniLyric.this.miniLyricSettingView.getVisibility() == View.VISIBLE ? MiniLyric.this.miniLyricSettingView.getHeight() : 0);
                            MiniLyric.this.updateWindowPosition(MiniLyric.this.f7201c.m2274a(), MiniLyric.this.f7201c.m2270b(), -1, -2);
                        }
                        MiniLyric.this.miniLyricSettingView.setVisibility(View.GONE);
                        MiniLyric.this.showSettingPanelFadeIn();
                    }
                }, 100L);
            }
        }
    }

    /* renamed from: q */
    private void increaseFontSize() {
        int getMiniLyricFontSize = Preferences.getMiniLyricFontSize();
        if (getMiniLyricFontSize > 14) {
            int i = getMiniLyricFontSize - 1;
            LogUtils.debug("minilyric", "fontZoomOut fontSize=" + i);
            Preferences.setMiniLyricFontSize(i);
            updateFontSize(i);
            this.lyricView.postTextSize(i);
        }
    }

    /* renamed from: r */
    private void decreaseFontSize() {
        int getMiniLyricFontSize = Preferences.getMiniLyricFontSize();
        if (getMiniLyricFontSize < 28) {
            int i = getMiniLyricFontSize + 1;
            LogUtils.debug("minilyric", "fontZoomIn fontSize=" + i);
            Preferences.setMiniLyricFontSize(i);
            updateFontSize(i);
            if (this.lyricView != null) {
                this.lyricView.postTextSize(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MiniLyric.java */
    /* renamed from: com.sds.android.ttpod.framework.support.minilyric.a$b */
    /* loaded from: classes.dex */
    public static class WindowPosition {

        /* renamed from: b */
        private int f7235b;

        /* renamed from: c */
        private int f7236c;

        /* renamed from: b */
        static /* synthetic */ int m2268b(WindowPosition c2080b, int i) {
            int i2 = c2080b.f7236c - i;
            c2080b.f7236c = i2;
            return i2;
        }

        /* renamed from: c */
        static /* synthetic */ int m2266c(WindowPosition c2080b, int i) {
            int i2 = c2080b.f7236c + i;
            c2080b.f7236c = i2;
            return i2;
        }

        WindowPosition(int i, int i2) {
            this.f7235b = i;
            this.f7236c = i2;
        }

        /* renamed from: a */
        void m2273a(int i, int i2) {
            this.f7235b = i;
            this.f7236c = i2;
        }

        /* renamed from: a */
        void m2272a(WindowPosition c2080b) {
            this.f7235b = c2080b.f7235b;
            this.f7236c = c2080b.f7236c;
        }

        /* renamed from: a */
        int m2274a() {
            return this.f7235b;
        }

        /* renamed from: b */
        int m2270b() {
            return this.f7236c;
        }
    }

    /* renamed from: a */
    public void lockStateNotification(boolean z, boolean z2) {
        LogUtils.debug("minilyric", "lockStateNotification " + z);
        showLockToast(z);
        if (this.floatWindow.isShowing()) {
            hideSettingPanel(false);
            updateWindowPosition(this.f7201c.m2274a(), this.f7201c.m2270b(), -1, -2);
        } else {
            hideSettingPanel(true);
        }
        if (!z2 || !hasLyric()) {
            return;
        }
        Toast.makeText(BaseApplication.getApplication(), z ? R.string.mini_lyric_locked_long : R.string.mini_lyric_unlocked, Toast.LENGTH_SHORT).show();
    }

    /* renamed from: d */
    private void showLockToast(boolean z) {
        String string;
        String string2;
        int i;
        Intent intent = new Intent(Action.MINI_LYRIC_LOCK_STATUS_CHANGED);
        if (z) {
            string = BaseApplication.getApplication().getString(R.string.mini_lyric_click_unlock);
            string2 = BaseApplication.getApplication().getString(R.string.mini_lyric_locked);
            i = R.drawable.img_button_minilyric_lock;
            intent.putExtra("is_locked", false);
        } else {
            string = BaseApplication.getApplication().getString(R.string.mini_lyric_click_lock);
            string2 = BaseApplication.getApplication().getString(R.string.mini_lyric_unlocked);
            int i2 = SDKVersionUtils.sdkThan11() ? R.drawable.img_button_minilyric_unlock_ics : R.drawable.img_button_minilyric_unlocked;
            intent.putExtra("is_locked", true);
            i = i2;
        }
        if (z) {
            intent.setPackage(BaseApplication.getApplication().getPackageName());
            Notification createNotification = NotificationUtils.createNotification(BaseApplication.getApplication(), i, string, string2, null, PendingIntent.getBroadcast(BaseApplication.getApplication(), 0, intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE));
            createNotification.flags = 2;
            NotificationUtils.notify(12101710, createNotification);
        } else {
            NotificationUtils.cancel(12101710);
        }
        Preferences.setMiniLyricLockedEnabled(z);
        updateTouchability(z);
    }

    /* renamed from: e */
    private void updateTouchability(boolean z) {
        if (z) {
            this.floatWindow.setTouchable(false);
        } else {
            this.floatWindow.setTouchable(true);
        }
    }
}
