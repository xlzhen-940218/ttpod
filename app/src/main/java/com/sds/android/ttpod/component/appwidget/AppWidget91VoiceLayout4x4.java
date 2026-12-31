package com.sds.android.ttpod.component.appwidget;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.sds.android.cloudapi.ttpod.data.OnlineMediaItem;
import com.sds.android.cloudapi.ttpod.data.VoiceOfChina;
import com.sds.android.cloudapi.ttpod.api.VoiceOfChinaAPI;
import com.sds.android.cloudapi.ttpod.result.OnlineMediaItemsResult;
import com.sds.android.cloudapi.ttpod.result.VoiceOfChinaListResult;
import com.sds.android.sdk.lib.request.RequestCallback;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.activities.web.WebActivity;
import com.sds.android.ttpod.fragment.WebFragment;
import com.sds.android.ttpod.framework.base.Action;
import com.sds.android.ttpod.framework.base.BaseModule;
import com.sds.android.ttpod.framework.p106a.MediaItemUtils;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.storage.environment.PreferencesID;
import com.sds.android.ttpod.framework.support.SupportService;
import com.sds.android.ttpod.framework.support.p134a.PlayMode;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.mediastore.MediaStorage;
import com.sds.android.ttpod.media.player.PlayStatus;
import com.sds.android.ttpod.media.text.TTTextUtils;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes.dex */
public class AppWidget91VoiceLayout4x4 extends AppWidget91Base implements View.OnClickListener {

    /* renamed from: a */
    private static int[] intArray = {R.drawable.img_appwidget91_voice_playmode_repeat_all, R.drawable.img_appwidget91_voice_playmode_repeat_current, R.drawable.img_appwidget91_voice_playmode_normal, R.drawable.img_appwidget91_voice_playmode_shuffle};

    /* renamed from: b */
    private ImageView imageAlbumCover2;

    /* renamed from: c */
    private TextView textArtist;

    /* renamed from: d */
    private TextView textTitle2;

    /* renamed from: e */
    private TextView textAlbum;

    /* renamed from: f */
    private TextView textTimeCurrent;

    /* renamed from: g */
    private TextView textTimeDuration;

    /* renamed from: h */
    private ProgressBar seekbarProgress2;

    /* renamed from: i */
    private TextView textVoiceTitle;

    /* renamed from: j */
    private TextView textviewLoadFailed;

    /* renamed from: k */
    private TextView[] textViewArray;

    /* renamed from: l */
    private LinearLayout bgButtons;

    /* renamed from: m */
    private ImageButton buttonPlaymode;

    /* renamed from: n */
    private ImageButton buttonPlayPrev2;

    /* renamed from: o */
    private ImageButton buttonPlayPause2;

    /* renamed from: p */
    private ImageButton buttonPlayNext2;

    /* renamed from: q */
    private ImageButton buttonMinilyric2;

    /* renamed from: r */
    private Button buttonMore;

    /* renamed from: s */
    private ImageButton buttonRefresh;

    /* renamed from: t */
    private ImageView imageBgDefault;

    /* renamed from: u */
    private View layoutListItem;

    /* renamed from: v */
    private RelativeLayout widgetBg;

    /* renamed from: w */
    private List<MediaItem> mediaItemList;

    /* renamed from: x */
    private Timer timer;

    public AppWidget91VoiceLayout4x4(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.textViewArray = new TextView[3];
        this.mediaItemList = new ArrayList();
    }

    @Override // com.sds.android.ttpod.component.appwidget.AppWidget91Base
    protected ImageView getAlbumImageView() {
        return this.imageAlbumCover2;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        BaseModule.setContext(getContext());
        this.imageBgDefault = (ImageView) findViewById(R.id.image_bg_default);
        this.imageAlbumCover2 = (ImageView) findViewById(R.id.image_album_cover);
        this.textArtist = (TextView) findViewById(R.id.text_artist);
        this.textAlbum = (TextView) findViewById(R.id.text_album);
        this.textTitle2 = (TextView) findViewById(R.id.text_title);
        this.textTimeCurrent = (TextView) findViewById(R.id.text_time_current);
        this.textTimeDuration = (TextView) findViewById(R.id.text_time_duration);
        this.seekbarProgress2 = (ProgressBar) findViewById(R.id.seekbar_progress);
        this.bgButtons = (LinearLayout) findViewById(R.id.bg_buttons);
        this.widgetBg = (RelativeLayout) findViewById(R.id.widget_bg);
        this.buttonPlaymode = (ImageButton) findViewById(R.id.button_playmode);
        this.buttonPlayPrev2 = (ImageButton) findViewById(R.id.button_play_prev);
        this.buttonPlayPause2 = (ImageButton) findViewById(R.id.button_play_pause);
        this.buttonPlayNext2 = (ImageButton) findViewById(R.id.button_play_next);
        this.buttonMinilyric2 = (ImageButton) findViewById(R.id.button_minilyric);
        this.textVoiceTitle = (TextView) findViewById(R.id.text_voice_title);
        this.textViewArray[0] = (TextView) findViewById(R.id.text_song1);
        this.textViewArray[1] = (TextView) findViewById(R.id.text_song2);
        this.textViewArray[2] = (TextView) findViewById(R.id.text_song3);
        this.buttonMore = (Button) findViewById(R.id.button_more);
        this.buttonRefresh = (ImageButton) findViewById(R.id.button_refresh);
        this.textviewLoadFailed = (TextView) findViewById(R.id.textview_load_failed);
        this.layoutListItem = findViewById(R.id.layout_list_item);
        this.imageBgDefault.setOnLongClickListener(this);
        this.textArtist.setOnLongClickListener(this);
        this.textTitle2.setOnLongClickListener(this);
        this.textTimeCurrent.setOnLongClickListener(this);
        this.textTimeDuration.setOnLongClickListener(this);
        this.textVoiceTitle.setOnLongClickListener(this);
        this.textViewArray[0].setOnLongClickListener(this);
        this.textViewArray[1].setOnLongClickListener(this);
        this.textViewArray[2].setOnLongClickListener(this);
        this.bgButtons.setOnLongClickListener(this);
        this.widgetBg.setOnLongClickListener(this);
        this.buttonPlaymode.setOnLongClickListener(this);
        this.buttonPlayPrev2.setOnLongClickListener(this);
        this.buttonPlayPause2.setOnLongClickListener(this);
        this.buttonPlayNext2.setOnLongClickListener(this);
        this.buttonMinilyric2.setOnLongClickListener(this);
        this.imageAlbumCover2.setOnLongClickListener(this);
        this.buttonPlayPause2.setOnClickListener(this);
        this.buttonPlayPrev2.setOnClickListener(this);
        this.buttonPlayNext2.setOnClickListener(this);
        this.buttonPlaymode.setOnClickListener(this);
        this.imageAlbumCover2.setOnClickListener(this);
        this.buttonMinilyric2.setOnClickListener(this);
        this.buttonMore.setOnClickListener(this);
        this.buttonRefresh.setOnClickListener(this);
        this.textViewArray[0].setOnClickListener(this);
        this.textViewArray[1].setOnClickListener(this);
        this.textViewArray[2].setOnClickListener(this);
        if (checkCondition()) {
            performAction();
        } else {
            setVoiceOfChinaListVisible(!this.mediaItemList.isEmpty());
        }
    }

    @Override // com.sds.android.ttpod.component.appwidget.AppWidget91Base
    public void onDestory(int i) {
        super.onDestory(i);
        this.timer.cancel();
    }

    @Override // com.sds.android.ttpod.component.appwidget.AppWidget91Base
    public void onLoad(int i) {
        super.onLoad(i);
        this.timer = new Timer();
        try {
            this.timer.schedule(new TimerTask() { // from class: com.sds.android.ttpod.component.appwidget.AppWidget91VoiceLayout4x4.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    if (AppWidget91VoiceLayout4x4.this.checkCondition()) {
                        AppWidget91VoiceLayout4x4.this.performAction();
                    }
                }
            }, new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2014-07-25 23:00:00"), 604800000L);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean checkCondition() {
        ConnectivityManager connectivityManager = (ConnectivityManager) getContext().getSystemService("connectivity");
        return (connectivityManager == null || connectivityManager.getActiveNetworkInfo() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void performAction() {
        VoiceOfChinaAPI.getVoiceOfChinaList(1213, 1, 1).executeAsync(new RequestCallback<VoiceOfChinaListResult>() { // from class: com.sds.android.ttpod.component.appwidget.AppWidget91VoiceLayout4x4.2
            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: a */
            public void onRequestSuccess(VoiceOfChinaListResult voiceOfChinaListResult) {
                VoiceOfChina voiceOfChina;
                ArrayList<VoiceOfChina> dataList = voiceOfChinaListResult.getDataList();
                if (dataList != null && dataList.size() > 0 && (voiceOfChina = dataList.get(0)) != null) {
                    AppWidget91VoiceLayout4x4.this.textVoiceTitle.setText(voiceOfChina.getTitle());
                    AppWidget91VoiceLayout4x4.this.updateContent(voiceOfChina.getId());
                    AppWidget91VoiceLayout4x4.this.setVoiceOfChinaListVisible(true);
                }
            }

            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: b */
            public void onRequestFailure(VoiceOfChinaListResult voiceOfChinaListResult) {
                AppWidget91VoiceLayout4x4.this.setVoiceOfChinaListVisible(!AppWidget91VoiceLayout4x4.this.mediaItemList.isEmpty());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVoiceOfChinaListVisible(boolean z) {
        if (z) {
            this.layoutListItem.setVisibility(View.VISIBLE);
            this.textviewLoadFailed.setVisibility(View.INVISIBLE);
            return;
        }
        this.layoutListItem.setVisibility(View.INVISIBLE);
        this.textviewLoadFailed.setVisibility(View.VISIBLE);
    }

    /* renamed from: a */
    private void updateContent4(int i) {
        MediaItem mediaItem;
        if (i >= 0 && i < this.mediaItemList.size() && (mediaItem = this.mediaItemList.get(i)) != null) {
            try {
                Context context = getContext();
                MediaStorage.clearGroup(context, MediaStorage.GROUP_ID_ONLINE_TEMPORARY);
                MediaStorage.insertMediaItems(context, MediaStorage.GROUP_ID_ONLINE_TEMPORARY, this.mediaItemList);
                context.startService(new Intent(context, SupportService.class).putExtra("command", "sync_command").putExtra("group", MediaStorage.GROUP_ID_ONLINE_TEMPORARY).putExtra("media_source", mediaItem.getID()));
                Bundle bundle = new Bundle();
                bundle.putParcelable("mediaItem", mediaItem);
                context.startService(new Intent(context, SupportService.class).putExtra("command", "play_command").putExtra("group", MediaStorage.GROUP_ID_ONLINE_TEMPORARY).putExtra("media_source", mediaItem.getID()).putExtras(bundle));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void updateContent(int i) {
        VoiceOfChinaAPI.getVoiceOfChinaSongs(i, 1, 100).executeAsync(new RequestCallback<OnlineMediaItemsResult>() { // from class: com.sds.android.ttpod.component.appwidget.AppWidget91VoiceLayout4x4.3
            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: a */
            public void onRequestSuccess(OnlineMediaItemsResult onlineMediaItemsResult) {
                ArrayList<OnlineMediaItem> dataList = onlineMediaItemsResult.getDataList();
                if (dataList != null) {
                    AppWidget91VoiceLayout4x4.this.mediaItemList.clear();
                    Iterator<OnlineMediaItem> it = dataList.iterator();
                    while (it.hasNext()) {
                        AppWidget91VoiceLayout4x4.this.mediaItemList.add(MediaItemUtils.fromOnlineMediaItem(it.next()));
                    }
                    AppWidget91VoiceLayout4x4.this.updateContent2(0, dataList);
                    AppWidget91VoiceLayout4x4.this.updateContent2(1, dataList);
                    AppWidget91VoiceLayout4x4.this.updateContent2(2, dataList);
                }
            }

            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: b */
            public void onRequestFailure(OnlineMediaItemsResult onlineMediaItemsResult) {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void updateContent2(int i, ArrayList<OnlineMediaItem> arrayList) {
        if (i < 0 || i >= arrayList.size() || arrayList.get(i) == null) {
            this.textViewArray[i].setText("");
            return;
        }
        OnlineMediaItem onlineMediaItem = arrayList.get(i);
        this.textViewArray[i].setText((i + 1) + "." + onlineMediaItem.getTitle() + "--" + onlineMediaItem.getArtist());
    }

    @Override // com.sds.android.ttpod.component.appwidget.AppWidget91Base
    protected void onMetaChanged(String str, String str2, String str3) {
        this.textTitle2.setText(str3);
        this.textArtist.setText(TTTextUtils.validateString(getContext(), str));
        this.textAlbum.setText(TTTextUtils.validateString(getContext(), str2));
        MediaItem getCurrentMediaItem = this.mSupport.getCurrentMediaItem();
        if (getCurrentMediaItem != null && !getCurrentMediaItem.isNull()) {
            this.mSongDuration = getCurrentMediaItem.getDuration().intValue();
        }
        updateContent3(0, this.mSongDuration, this.mSupport.getBufferPercent());
        this.textTimeCurrent.setText(getFormatTime(0));
        this.textTimeDuration.setText(getFormatTime(this.mSongDuration));
    }

    /* renamed from: a */
    private void updateContent3(int i, int i2, float f) {
        int i3 = (int) (i2 * f);
        if (i3 < 0) {
            i3 = 0;
        }
        this.seekbarProgress2.setProgress(i);
        this.seekbarProgress2.setMax(i2);
        this.seekbarProgress2.setSecondaryProgress(i3);
    }

    @Override // com.sds.android.ttpod.component.appwidget.AppWidget91Base
    protected void setPlayModeBackground(PlayMode playMode) {
        if (playMode != null) {
            try {
                this.buttonPlaymode.setImageResource(intArray[playMode.ordinal()]);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.sds.android.ttpod.component.appwidget.AppWidget91Base
    protected void setMiniLyricButton(boolean z) {
        this.buttonMinilyric2.setImageResource(z ? R.drawable.img_appwidget91_voice_minilyric_on : R.drawable.img_appwidget91_voice_minilyric_off);
    }

    @Override // com.sds.android.ttpod.component.appwidget.AppWidget91Base
    protected void applyTheme(Intent intent) {
    }

    @Override // com.sds.android.ttpod.component.appwidget.AppWidget91Base
    protected void setPlayStateBackground(PlayStatus playStatus) {
        this.buttonPlayPause2.setImageResource(PlayStatus.STATUS_PLAYING == playStatus ? R.drawable.xml_appwidget91_voice_pause : R.drawable.xml_appwidget91_voice_play);
    }

    @Override // com.sds.android.ttpod.component.appwidget.AppWidget91Base
    protected void registerPreferenceListener() {
        Preferences.registerPreferenceChangeListener(getContext(), PreferencesID.IS_SHOW_DESKTOP_LYRIC_ENABLED, this.mOnPreferencesChangeListener);
        Preferences.registerPreferenceChangeListener(getContext(), PreferencesID.PLAY_MODE, this.mOnPreferencesChangeListener);
        Preferences.registerPreferenceChangeListener(getContext(), PreferencesID.CURRENT_ARTIST_BITMAP_PATH, this.mOnPreferencesChangeListener);
    }

    @Override // com.sds.android.ttpod.component.appwidget.AppWidget91Base
    protected void unRegisterPreferenceListener() {
        Preferences.unregisterPreferenceChangeListener(getContext(), PreferencesID.IS_SHOW_DESKTOP_LYRIC_ENABLED, this.mOnPreferencesChangeListener);
        Preferences.unregisterPreferenceChangeListener(getContext(), PreferencesID.PLAY_MODE, this.mOnPreferencesChangeListener);
        Preferences.unregisterPreferenceChangeListener(getContext(), PreferencesID.CURRENT_ARTIST_BITMAP_PATH, this.mOnPreferencesChangeListener);
    }

    @Override // com.sds.android.ttpod.component.appwidget.AppWidget91Base
    protected void updatePlayTime() {
        this.textTimeCurrent.setText(getFormatTime(this.mSupport.getPlayPosition().intValue()));
        this.textTimeDuration.setText(getFormatTime(this.mSongDuration));
        updateContent3(this.mSupport.getPlayPosition().intValue(), this.mSongDuration, this.mSupport.getBufferPercent());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.image_album_cover) {
            startActivity(Action.START_ENTRY);
        } else if (id == R.id.button_play_prev) {
            startService("previous_command");
        } else if (id == R.id.button_play_pause) {
            this.mClickedPlay = true;
            startService("play_pause_command");
        } else if (id == R.id.button_play_next) {
            startService("next_command");
        } else if (id == R.id.button_minilyric) {
            startService("switch_desktop_lyric_hide_show_command");
        } else if (id == R.id.button_playmode) {
            startService("switch_play_mode_command");
        } else if (id == R.id.button_refresh) {
            performAction();
        } else if (id == R.id.button_more) {
            Intent intent = new Intent(getContext(), WebActivity.class);
            intent.setData(Uri.parse("http://m.voice.dongting.com/?from=ttpod&v=%s"));
            intent.putExtra(WebFragment.EXTRA_TITLE, getContext().getString(R.string.voice_of_china));
            intent.putExtra(WebFragment.EXTRA_HINT_BANNER_SHOW, false);
            intent.addFlags(268435456);
            getContext().startActivity(intent);
        } else if (id == R.id.text_song1) {
            updateContent4(0);
        } else if (id == R.id.text_song2) {
            updateContent4(1);
        } else if (id == R.id.text_song3) {
            updateContent4(2);
        }
    }
}
