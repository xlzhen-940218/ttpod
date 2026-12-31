package com.sds.android.ttpod.fragment.main;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.media.AudioManager;


import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.activities.AudioEffectFragmentActivity;
import com.sds.android.ttpod.activities.ThemeManagementActivity;
import com.sds.android.ttpod.activities.base.ThemeActivity;
import com.sds.android.ttpod.activities.user.LoginActivity;
import com.sds.android.ttpod.common.p082a.BaseDialog;
import com.sds.android.ttpod.component.p085b.ActionItem;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.component.p087d.p088a.EditTextDialog;
import com.sds.android.ttpod.component.p087d.p088a.MoreOptionalDialog;
import com.sds.android.ttpod.component.p087d.p088a.OptionalDialog;
import com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController;
import com.sds.android.ttpod.framework.base.BaseActivity;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.skin.p130c.SkinEventHandler;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.storage.p133a.Cache;
import com.sds.android.ttpod.framework.support.SupportFactory;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.player.PlayStatus;
import com.sds.android.ttpod.utils.BlueToothUtils;
import com.sds.android.ttpod.utils.FavoriteUtils;
import java.io.File;

/* renamed from: com.sds.android.ttpod.fragment.main.a */
/* loaded from: classes.dex */
public class DefaultSkinEventHandler implements SkinEventHandler {

    /* renamed from: a */
    private Integer integer;

    /* renamed from: b */
    private ViewController viewController;

    /* renamed from: c */
    private Activity activity;

    /* renamed from: d */
    private AudioManager audioManager;

    public DefaultSkinEventHandler(Activity activity, ViewController viewController) {
        this.activity = activity;
        this.viewController = viewController;
    }

    @Override // com.sds.android.ttpod.framework.modules.skin.p130c.SkinEventHandler
    /* renamed from: a */
    public boolean requestSetPosition(int actionId, Object obj) {
        LogUtils.debug("DefaultSkinEventHandler", "actionId:" + actionId);
        final MediaItem currentPlayMediaItem = Cache.getInstance().getCurrentPlayMediaItem();
        switch (actionId) {
            case 0:
                if (this.activity instanceof ThemeActivity) {
                    ((ThemeActivity) this.activity).toggleMenu();
                    break;
                }
                break;
            case 1:
            case 2:
            case 3:
            case 7:
            case 8:
            case 9:
            case 12:
            case 13:
            case 16:
            case 17:
            case 29:
            default:
                return false;
            case 4:
                CommandCenter.getInstance().execute(new Command(CommandID.SET_POSITION, this.integer));
                this.integer = null;
                break;
            case 5:
                if (((Boolean) CommandCenter.getInstance().syncExecute(new Command(CommandID.IS_SLEEP_MODE_ENABLED, new Object[0]), Boolean.class)).booleanValue()) {
                    CommandCenter.getInstance().execute(new Command(CommandID.STOP_SLEEP_MODE, new Object[0]));
                    PopupsUtils.showPopup2(this.activity.getString(R.string.cancel_sleep_mode));
                    break;
                } else {
                    PopupsUtils.executeStartSleepMode(this.activity, (BaseDialog.OnClickListener<EditTextDialog>) null);
                    break;
                }
            case 6:
                CommandCenter.getInstance().execute(new Command(CommandID.SWITCH_PLAY_MODE, new Object[0]));
                savePreferenceValue();
                break;
            case 10:
                if (obj instanceof Number) {
                    updateContent(((Number) obj).intValue());
                    break;
                }
                break;
            case 11:
                if (!currentPlayMediaItem.isNull()) {
                    if (!currentPlayMediaItem.isThirdParty()) {
                        if (currentPlayMediaItem.isOnline() && Preferences.getUserInfo() == null) {
                            this.activity.startActivity(new Intent(this.activity, LoginActivity.class));
                            break;
                        } else {
                            boolean z = !currentPlayMediaItem.getFav();
                            if (z) {
                                FavoriteUtils.addFavorite(currentPlayMediaItem, true);
                            } else {
                                FavoriteUtils.removeFavorite(currentPlayMediaItem, false);
                            }
                            //new SUserEvent("PAGE_CLICK", SAction.ACTION_CLICK_PORTRAIT_ADD_FAVORITE.getValue(), SPage.PAGE_PORTRAIT_PLAYER.getValue(), SPage.PAGE_NONE.getValue()).append("status", Integer.valueOf(z ? 1 : 0)).post();
                            break;
                        }
                    } else {
                        PopupsUtils.showPopup2("第三方无法歌曲不能收藏！");
                        break;
                    }
                }
                break;
            case 14:
            case 15:
                if (EnvironmentUtils.AppConfig.getTestMode() && (obj == null || !(obj instanceof Number))) {
                    throw new IllegalArgumentException("actionData must be Integer");
                }
                if (actionId == 15) {
                    this.integer = Integer.valueOf((this.integer == null ? SupportFactory.getInstance(BaseApplication.getApplication()).getPlayPosition() : this.integer).intValue() + ((Number) obj).intValue());
                    this.integer = Integer.valueOf(Math.min(Math.max(0, this.integer.intValue()), Cache.getInstance().getCurrentPlayMediaItem().getDuration().intValue()));
                } else {
                    this.integer = Integer.valueOf(((Number) obj).intValue());
                }
                this.viewController.updateContent14(this.integer.intValue(), SupportFactory.getInstance(BaseApplication.getApplication()).getBufferPercent());
                break;
            case 18:
                if (SupportFactory.getInstance(BaseApplication.getApplication()).getPlayStatus() == PlayStatus.STATUS_PAUSED) {
                    CommandCenter.getInstance().execute(new Command(CommandID.RESUME, new Object[0]));
                } else if (SupportFactory.getInstance(BaseApplication.getApplication()).getPlayStatus() == PlayStatus.STATUS_STOPPED) {
                    CommandCenter.getInstance().execute(new Command(CommandID.START, new Object[0]));
                }
                //SUserUtils.m4953a("PAGE_CLICK", SAction.ACTION_CLICK_PORTRAIT_PLAY, SPage.PAGE_PORTRAIT_PLAYER, SPage.PAGE_NONE);
                break;
            case 19:
                ((BaseActivity) this.activity).acquireFastClickSupport();
                CommandCenter.getInstance().execute(new Command(CommandID.PAUSE, new Object[0]));
                //SUserUtils.m4953a("PAGE_CLICK", SAction.ACTION_CLICK_PORTRAIT_PAUSE, SPage.PAGE_PORTRAIT_PLAYER, SPage.PAGE_NONE);
                break;
            case 20:
                ((BaseActivity) this.activity).acquireFastClickSupport();
                CommandCenter.getInstance().execute(new Command(CommandID.NEXT, new Object[0]));
                //SUserUtils.m4953a("PAGE_CLICK", SAction.ACTION_CLICK_PORTRAIT_NEXT, SPage.PAGE_PORTRAIT_PLAYER, SPage.PAGE_NONE);
                break;
            case 21:
                ((BaseActivity) this.activity).acquireFastClickSupport();
                CommandCenter.getInstance().execute(new Command(CommandID.PREVIOUS, new Object[0]));
                //SUserUtils.m4953a("PAGE_CLICK", SAction.ACTION_CLICK_PORTRAIT_PREV, SPage.PAGE_PORTRAIT_PLAYER, SPage.PAGE_NONE);
                break;
            case 22:
                this.activity.startActivity(new Intent(this.activity, AudioEffectFragmentActivity.class));
                break;
            case 23:
                savePreferenceValue2();
                break;
            case 24:
                if (Cache.getInstance().getCurrentPlayMediaItem().isOnline()) {
                    PopupsUtils.showPopup2("网络歌曲不能添加到自定义列表");
                    break;
                } else {
                    PopupsUtils.handleContext(this.activity, Cache.getInstance().getCustomGroupItems(), Cache.getInstance().getCurrentPlayMediaItem(), (ActionItem.ActionCallback) null, (BaseDialog.OnClickListener<EditTextDialog>) null);
                    break;
                }
            case 25:
                showActionPopup();
                //LocalStatistic.m5159X();
                break;
            case 26:
                performAction();
                break;
            case 27:
                if (!currentPlayMediaItem.isNull()) {
                    PopupsUtils.getOptionalDialog2(this.activity, (int) R.string.remove_option, this.activity.getString(R.string.media_delete_title), this.activity.getString(R.string.media_delete_single, new Object[]{currentPlayMediaItem.getTitle()}), new BaseDialog.OnClickListener<OptionalDialog>() { // from class: com.sds.android.ttpod.fragment.main.a.1
                        @Override // com.sds.android.ttpod.common.p082a.BaseDialog.InterfaceC1064a
                        /* renamed from: a  reason: avoid collision after fix types in other method */
                        public void onClick(OptionalDialog optionalDialog) {
                            CommandCenter.getInstance().execute(new Command(CommandID.DELETE_MEDIA_ITEM, currentPlayMediaItem.getGroupID(), currentPlayMediaItem, Boolean.valueOf(optionalDialog.checkCondition())));
                        }
                    });
                    break;
                }
                break;
            case 28:
                if (!currentPlayMediaItem.isNull()) {
                    PopupsUtils.getListDialog4((Context) this.activity, currentPlayMediaItem);
                    break;
                }
                break;
            case 30:
                this.activity.startActivity(new Intent(this.activity, ThemeManagementActivity.class));
                //ThemeStatistic.m4886g("play");
                //new SUserEvent("PAGE_CLICK", SAction.ACTION_CLICK_PORTRAIT_SKIN.getValue(), SPage.PAGE_PORTRAIT_PLAYER.getValue(), SPage.PAGE_THEME_BACKGROUND.getValue()).post();
                //ThemeStatistic.m4873s();
                break;
        }
        return true;
    }

    /* renamed from: f */
    private void savePreferenceValue() {
        int[] iArr = {R.string.repeat_play, R.string.repeat_one_play, R.string.sequence_play, R.string.shuffle_play};
        int ordinal = Preferences.getPlayMode().ordinal();
        PopupsUtils.updateContent(iArr[ordinal]);
        //new SUserEvent("PAGE_CLICK", SAction.ACTION_CLICK_PORTRAIT_PLAY_MODE.getValue(), SPage.PAGE_PORTRAIT_PLAYER.getValue(), SPage.PAGE_NONE.getValue()).append("status", Integer.valueOf(ordinal + 1)).post();
    }

    /* renamed from: a */
    public void updateContent(int i) {
        getAudioManager().setStreamVolume(3, i, 0);
    }

    /* renamed from: a */
    public void setViewController(ViewController viewController) {
        this.viewController = viewController;
    }

    /* renamed from: a */
    public void showActionPopup() {
        MediaItem m3225N = Cache.getInstance().getCurrentPlayMediaItem();
        if (!m3225N.isNull()) {
            PopupsUtils.shareMediaItem(this.activity, m3225N);
        }
    }

    /* renamed from: b */
    public void savePreferenceValue2() {
        final MediaItem m3225N = Cache.getInstance().getCurrentPlayMediaItem();
        if (!m3225N.isNull()) {
            if (FileUtils.exists(m3225N.getLocalDataSource())) {
                PopupsUtils.handleActivity5(this.activity, m3225N, (DialogInterface.OnDismissListener) null, new ActionItem.ActionCallback() { // from class: com.sds.android.ttpod.fragment.main.a.2
                    @Override // com.sds.android.ttpod.component.p085b.ActionItem.InterfaceC1135b
                    /* renamed from: a */
                    public void savePreferenceValue5(ActionItem actionItem, int i) {
                        PopupsUtils.executeDeleteFavoriteMediaItem(DefaultSkinEventHandler.this.activity, m3225N, Preferences.getLocalGroupId(), (BaseDialog.OnClickListener<MoreOptionalDialog>) null);
                    }
                }, new ActionItem.ActionCallback() { // from class: com.sds.android.ttpod.fragment.main.a.3
                    @Override // com.sds.android.ttpod.component.p085b.ActionItem.InterfaceC1135b
                    /* renamed from: a */
                    public void savePreferenceValue5(ActionItem actionItem, int i) {
                        //new SUserEvent("PAGE_CLICK", SAction.ACTION_CLICK_PORTRAIT_MENU_MORE_ADD_TO_LIST.getValue(), SPage.PAGE_PLAYER_MENU_MORE.getValue(), SPage.PAGE_NONE.getValue()).post();
                        PopupsUtils.handleContext(DefaultSkinEventHandler.this.activity, Cache.getInstance().getCustomGroupItems(), m3225N, (ActionItem.ActionCallback) null, (BaseDialog.OnClickListener<EditTextDialog>) null);
                    }
                });
            } else if (m3225N.isOnline()) {
                PopupsUtils.showActionPopup2(this.activity, m3225N);
            }
        }
    }

    /* renamed from: c */
    public void performAction2() {
        if (this.viewController != null && this.integer == null) {
            this.viewController.updateContent14(SupportFactory.getInstance(BaseApplication.getApplication()).getPlayPosition().intValue(), Cache.getInstance().getCurrentPlayMediaItem().isOnline() ? SupportFactory.getInstance(BaseApplication.getApplication()).getBufferPercent() : 0.0f);
        }
    }

    /* renamed from: d */
    public void performAction() {
        MediaItem m3225N = Cache.getInstance().getCurrentPlayMediaItem();
        if (!m3225N.isNull() && FileUtils.isFile(m3225N.getLocalDataSource())) {
            try {
                BlueToothUtils.sendFiles(this.activity, new File[]{new File(m3225N.getLocalDataSource())});
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: e */
    public AudioManager getAudioManager() {
        if (this.audioManager == null) {
            this.audioManager = (AudioManager) this.activity.getSystemService("audio");
        }
        return this.audioManager;
    }
}
