package com.sds.android.ttpod.component.appwidget;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.framework.base.Action;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.storage.environment.PreferencesID;
import com.sds.android.ttpod.framework.support.p134a.PlayMode;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.player.PlayStatus;
import com.sds.android.ttpod.media.text.TTTextUtils;
import java.io.File;

/* loaded from: classes.dex */
public class AppWidget91Layout4x1 extends AppWidget91Base {

    /* renamed from: a */
    private String text;

    /* renamed from: b */
    private ImageView imageAlbumCover;

    /* renamed from: c */
    private TextView textTitle;

    /* renamed from: d */
    private ImageButton buttonPlayPrev;

    /* renamed from: e */
    private ImageButton buttonPlayPause;

    /* renamed from: f */
    private ImageButton buttonPlayNext;

    /* renamed from: g */
    private ImageButton buttonMinilyric;

    /* renamed from: h */
    private ProgressBar seekbarProgress;

    /* renamed from: i */
    private boolean isEnabled;

    public AppWidget91Layout4x1(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.sds.android.ttpod.component.appwidget.AppWidget91Base
    protected ImageView getAlbumImageView() {
        return this.imageAlbumCover;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.imageAlbumCover = (ImageView) findViewById(R.id.image_album_cover);
        this.textTitle = (TextView) findViewById(R.id.text_title);
        this.buttonPlayPrev = (ImageButton) findViewById(R.id.button_play_prev);
        this.buttonPlayPause = (ImageButton) findViewById(R.id.button_play_pause);
        this.buttonPlayNext = (ImageButton) findViewById(R.id.button_play_next);
        this.buttonMinilyric = (ImageButton) findViewById(R.id.button_minilyric);
        this.seekbarProgress = (ProgressBar) findViewById(R.id.seekbar_progress);
        this.buttonPlayPrev.setOnLongClickListener(this);
        this.buttonPlayPause.setOnLongClickListener(this);
        this.buttonPlayNext.setOnLongClickListener(this);
        this.buttonMinilyric.setOnLongClickListener(this);
        this.textTitle.setOnLongClickListener(this);
        this.imageAlbumCover.setOnLongClickListener(this);
        this.seekbarProgress.setOnLongClickListener(this);
        this.imageAlbumCover.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.component.appwidget.AppWidget91Layout4x1.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AppWidget91Layout4x1.this.startActivity(Action.START_ENTRY);
            }
        });
        this.buttonMinilyric.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.component.appwidget.AppWidget91Layout4x1.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AppWidget91Layout4x1.this.startService("switch_desktop_lyric_hide_show_command");
            }
        });
        this.buttonPlayPrev.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.component.appwidget.AppWidget91Layout4x1.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AppWidget91Layout4x1.this.startService("previous_command");
            }
        });
        this.buttonPlayNext.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.component.appwidget.AppWidget91Layout4x1.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AppWidget91Layout4x1.this.startService("next_command");
            }
        });
        this.buttonPlayPause.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.component.appwidget.AppWidget91Layout4x1.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AppWidget91Layout4x1.this.startService("play_pause_command");
                AppWidget91Layout4x1.this.mClickedPlay = true;
            }
        });
        LogUtils.debug("AppWidget91Layout4x1", "onFinishInflate");
    }

    @Override // com.sds.android.ttpod.component.appwidget.AppWidget91Base
    protected void onMetaChanged(String str, String str2, String str3) {
        if (TTTextUtils.isValidateMediaString(str)) {
            str3 = ((Object) TTTextUtils.validateString(BaseApplication.getApplication(), str)) + " - " + ((Object) TTTextUtils.validateString(BaseApplication.getApplication(), str3));
        }
        this.textTitle.setText(str3);
        MediaItem getCurrentMediaItem = this.mSupport.getCurrentMediaItem();
        if (getCurrentMediaItem != null && !getCurrentMediaItem.isNull()) {
            this.mSongDuration = getCurrentMediaItem.getDuration().intValue();
        }
        updateContent5(0, this.mSongDuration, this.mSupport.getBufferPercent());
    }

    /* renamed from: a */
    private void updateContent5(int i, int i2, float f) {
        int i3 = (int) (i2 * f);
        if (i3 < 0) {
            i3 = 0;
        }
        this.seekbarProgress.setProgress(i);
        this.seekbarProgress.setMax(i2);
        this.seekbarProgress.setSecondaryProgress(i3);
    }

    @Override // com.sds.android.ttpod.component.appwidget.AppWidget91Base
    protected void setPlayStateBackground(PlayStatus playStatus) {
        String str;
        String str2;
        StateListDrawable newSelector;
        if (!StringUtils.isEmpty(this.text)) {
            if (PlayStatus.STATUS_PLAYING == playStatus) {
                str = this.text + "pandawidget_ttpod_pausenormal_4x1.png";
                str2 = this.text + "pandawidget_ttpod_pausepressed_4x1.png";
            } else {
                str = this.text + "pandawidget_ttpod_playnormal_4x1.png";
                str2 = this.text + "pandawidget_ttpod_playpressed_4x1.png";
            }
            if (FileUtils.isFile(str) && FileUtils.isFile(str2) && (newSelector = newSelector(getContext(), str, str2)) != null) {
                this.buttonPlayPause.setImageDrawable(newSelector);
                return;
            }
        }
        this.buttonPlayPause.setImageResource(PlayStatus.STATUS_PLAYING == playStatus ? R.drawable.img_appwidget_pause : R.drawable.img_appwidget_play);
    }

    @Override // com.sds.android.ttpod.component.appwidget.AppWidget91Base
    protected void setPlayModeBackground(PlayMode playMode) {
    }

    @Override // com.sds.android.ttpod.component.appwidget.AppWidget91Base
    protected void setMiniLyricButton(boolean z) {
        StateListDrawable newSelector;
        if (!StringUtils.isEmpty(this.text)) {
            String str = z ? this.text + "pandawidget_ttpod_minilyricon_4x1.png" : this.text + "pandawidget_ttpod_minilyricoff_4x1.png";
            if (FileUtils.isFile(str) && (newSelector = newSelector(getContext(), str, str)) != null) {
                this.buttonMinilyric.setImageDrawable(newSelector);
                return;
            }
        }
        this.buttonMinilyric.setImageResource(z ? R.drawable.img_appwidget_minilyric_on : R.drawable.img_appwidget_minilyric_off);
    }

    @Override // com.sds.android.ttpod.component.appwidget.AppWidget91Base
    protected void applyTheme(Intent intent) {
        String stringExtra = intent.getStringExtra("widgetSkinPath");
        if (!StringUtils.isEmpty(stringExtra)) {
            String str = stringExtra + "/widget/ttpod/";
            if (!str.equals(this.text)) {
                this.text = str;
                if ("0".equals(stringExtra.substring(stringExtra.indexOf("Themes") + 7)) && !this.isEnabled) {
                    this.isEnabled = true;
                    savePreferenceValue();
                } else if (new File(this.text).exists()) {
                    this.isEnabled = false;
                    savePreferenceValue2();
                } else if (!this.isEnabled) {
                    this.isEnabled = true;
                    savePreferenceValue();
                }
            }
        }
    }

    @Override // com.sds.android.ttpod.component.appwidget.AppWidget91Base
    protected void updatePlayTime() {
        updateContent5(this.mSupport.getPlayPosition().intValue(), this.mSongDuration, this.mSupport.getBufferPercent());
    }

    @Override // com.sds.android.ttpod.component.appwidget.AppWidget91Base
    protected void registerPreferenceListener() {
        Preferences.registerPreferenceChangeListener(getContext(), PreferencesID.IS_SHOW_DESKTOP_LYRIC_ENABLED, this.mOnPreferencesChangeListener);
        Preferences.registerPreferenceChangeListener(getContext(), PreferencesID.CURRENT_ARTIST_BITMAP_PATH, this.mOnPreferencesChangeListener);
    }

    @Override // com.sds.android.ttpod.component.appwidget.AppWidget91Base
    protected void unRegisterPreferenceListener() {
        Preferences.unregisterPreferenceChangeListener(getContext(), PreferencesID.IS_SHOW_DESKTOP_LYRIC_ENABLED, this.mOnPreferencesChangeListener);
        Preferences.unregisterPreferenceChangeListener(getContext(), PreferencesID.CURRENT_ARTIST_BITMAP_PATH, this.mOnPreferencesChangeListener);
    }

    /* renamed from: a */
    private void savePreferenceValue2() {
        try {
            String str = this.text + "pandawidget_ttpod_prevnormal_4x1.png";
            String str2 = this.text + "pandawidget_ttpod_prevpressed_4x1.png";
            if (FileUtils.isFile(str) && FileUtils.isFile(str2)) {
                this.buttonPlayPrev.setImageDrawable(newSelector(getContext(), str, str2));
            } else {
                this.buttonPlayPrev.setImageResource(R.drawable.img_appwidget_play_prev);
            }
            String str3 = this.text + "pandawidget_ttpod_nextnormal_4x1.png";
            String str4 = this.text + "pandawidget_ttpod_nextpressed_4x1.png";
            if (FileUtils.isFile(str3) && FileUtils.isFile(str4)) {
                this.buttonPlayNext.setImageDrawable(newSelector(getContext(), str3, str4));
            } else {
                this.buttonPlayNext.setImageResource(R.drawable.img_appwidget_play_next);
            }
            setMiniLyricButton(Preferences.isShowDesktopLyricEnabled());
            setPlayStateBackground(this.mSupport.getPlayStatus());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    private void savePreferenceValue() {
        setMiniLyricButton(Preferences.isShowDesktopLyricEnabled());
        setPlayStateBackground(this.mSupport.getPlayStatus());
        this.buttonPlayPrev.setImageResource(R.drawable.img_appwidget_play_prev);
        this.buttonPlayNext.setImageResource(R.drawable.img_appwidget_play_next);
    }
}
