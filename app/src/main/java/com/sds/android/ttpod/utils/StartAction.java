package com.sds.android.ttpod.utils;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;


import com.sds.android.cloudapi.ttpod.data.FeedbackMessage;
import com.sds.android.cloudapi.ttpod.data.TTPodUser;
import com.sds.android.cloudapi.ttpod.data.User;


import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.activities.musiccircle.SubPostDetailFragment;
import com.sds.android.ttpod.activities.search.OnlineSearchEntryActivity;
import com.sds.android.ttpod.activities.version.VersionUpgradeProgressActivity;
import com.sds.android.ttpod.activities.web.WebActivity;
import com.sds.android.ttpod.common.p082a.BaseDialog;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.component.p087d.p088a.MessageDialog;
import com.sds.android.ttpod.fragment.WebFragment;
import com.sds.android.ttpod.fragment.WebSlidingClosableFragment;
import com.sds.android.ttpod.fragment.main.MainFragment;
import com.sds.android.ttpod.fragment.main.SearchResultFragment;
import com.sds.android.ttpod.fragment.main.findsong.SubRankDetailFragment;
import com.sds.android.ttpod.fragment.main.findsong.SubSongCategoryDetailFragment;
import com.sds.android.ttpod.fragment.musiccircle.WrapUserPostListFragment;
import com.sds.android.ttpod.framework.TTPodConfig;
import com.sds.android.ttpod.framework.base.BaseActivity;
import com.sds.android.ttpod.framework.base.BaseFragment;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.ModuleID;
import com.sds.android.ttpod.framework.p106a.DownloadUtils;
import com.sds.android.ttpod.framework.p106a.MediaItemUtils;
import com.sds.android.ttpod.framework.p106a.OnlineMediaUtils;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.support.download.DownloadTaskInfo;
import com.sds.android.ttpod.framework.support.p134a.PlayMode;
import com.sds.android.ttpod.media.mediastore.AudioQuality;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.mediastore.MediaStorage;
import com.sds.android.ttpod.share.ShareInfo;

import java.io.File;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.sds.android.ttpod.a.v */
/* loaded from: classes.dex */
public class StartAction {

    /* renamed from: a */
    private static final String TAG = StartAction.class.getName();

    /* renamed from: d */
    private static boolean isPlayActionTriggered;

    /* renamed from: b */
    private BaseFragment fragment;

    /* renamed from: c */
    private BaseActivity activity;

    public StartAction(BaseActivity baseActivity, BaseFragment baseFragment) {
        this.activity = baseActivity;
        this.fragment = baseFragment;
    }

    public StartAction(BaseActivity baseActivity) {
        this.activity = baseActivity;
    }

    /* renamed from: a */
    public static boolean isPlayActionTriggered() {
        return isPlayActionTriggered;
    }

    /* renamed from: a */
    public static void setPlayActionTriggered(boolean z) {
        isPlayActionTriggered = z;
    }

    /* renamed from: a */
    public static boolean isNotTTPodUri(Uri uri) {
        return uri == null || !"ttpod".equals(uri.getScheme());
    }

    /* renamed from: b */
    public boolean handleUri(Uri uri) {
        if (uri == null) {
            return false;
        }
        if ("ttpod".equals(uri.getScheme()) && "open".equals(uri.getHost())) {
            return handleOpenUri(uri);
        }
        if ("ttpod".equals(uri.getScheme())) {
            return handleBundle(parseUriToBundle(uri));
        }
        if (FeedbackMessage.TYPE_FILE.equals(uri.getScheme())) {
            Bundle bundle = new Bundle();
            bundle.putString("uri", uri.getPath());
            return handlePlayLocalFile(bundle);
        }
        return handleOpenUri(uri);
    }

    /* renamed from: a */
    public boolean handleBundle(Bundle bundle) {
        boolean handlePushBundle;
        if (bundle == null) {
            return false;
        }
        String string = bundle.getString("action");
        int getLongParam = (int) getLongParam(bundle, "sid", 0L);
        reportThirdPartyAction(getLongParam, string, true);
        if ("play".equals(string)) {
            setPlayActionTriggered(true);
            handlePushBundle = handlePlayAction(bundle);
        } else if ("play_next".equals(string)) {
            handlePushBundle = handlePlayNext(bundle);
        } else if ("play_previous".equals(string)) {
            handlePushBundle = handlePlayPrevious(bundle);
        } else if ("play_pause".equals(string)) {
            handlePushBundle = handlePlayPause(bundle);
        } else if ("play_stop".equals(string)) {
            handlePushBundle = handlePlayStop(bundle);
        } else if ("play_resume".equals(string)) {
            handlePushBundle = handlePlayResume(bundle);
        } else if ("download".equals(string)) {
            handlePushBundle = handleDownloadAction(bundle);
        } else if ("play_list".equals(string)) {
            handlePushBundle = handlePlayListAction(bundle);
        } else if ("user_post_list".equals(string)) {
            handlePushBundle = handleUserPostListAction(bundle);
        } else if ("post_detail".equals(string)) {
            handlePushBundle = handlePostDetailAction(bundle);
        } else if ("open_web".equals(string)) {
            handlePushBundle = handleOpenWebAction(bundle);
        } else if ("search".equals(string)) {
            handlePushBundle = handleSearchAction(bundle);
        } else if ("share".equals(string)) {
            handlePushBundle = handleShareAction(bundle);
        } else if ("dialog".equals(string)) {
            handlePushBundle = handleDialogAction(bundle);
        } else {
            handlePushBundle = handlePushBundle(bundle);
        }
        if (handlePushBundle) {
            reportThirdPartyAction(getLongParam, string, false);
        }
        return handlePushBundle;
    }

    /* renamed from: c */
    private boolean handleOpenUri(Uri uri) {
        String queryParameter = uri.getQueryParameter("id");
        String queryParameter2 = uri.getQueryParameter("target");
        if (!StringUtils.isEmpty(queryParameter) && !StringUtils.isEmpty(queryParameter2)) {
            long parseLongSafe = parseLongSafe(queryParameter);
            Bundle bundle = new Bundle();
            if ("post".equals(queryParameter2)) {
                bundle.putLong("post_id", parseLongSafe);
                return handlePostDetailAction(bundle);
            } else if ("user".equals(queryParameter2)) {
                bundle.putLong("user_id", parseLongSafe);
                return handleUserPostListAction(bundle);
            }
        }
        return false;
    }

    /* renamed from: b */
    private boolean handlePushBundle(Bundle bundle) {
        long getLongParam = getLongParam(bundle, "postId", 0L);
        if (0 != getLongParam) {
            bundle.putLong("post_id", getLongParam);
            bundle.putInt("category_type", 1);
            //StatisticUtils.m4909a("push", "show", "gexin", 1L);
            //new SUserEvent("PAGE_CLICK", SAction.ACTION_PUSH_OPEN.getValue(), SPage.PAGE_PUSH.getValue(), SPage.PAGE_ONLINE_POST_DETAIL.getValue()).append("cid", Preferences.getPushClientId()).append(BaseFragment.KEY_SONG_LIST_ID, Long.valueOf(getLongParam)).post();
            return handlePostDetailAction(bundle);
        }
        long m8227a2 = getLongParam(bundle, "rankId", 0L);
        if (m8227a2 > 0) {
            this.activity.launchFragment(new SubRankDetailFragment((int) m8227a2));
            //new SUserEvent("PAGE_CLICK", SAction.ACTION_PUSH_OPEN.getValue(), SPage.PAGE_PUSH.getValue(), SPage.PAGE_ONLINE_RANK_DETAIL.getValue()).append("cid", Preferences.getPushClientId()).append(BaseFragment.KEY_SONG_LIST_ID, Long.valueOf(m8227a2)).post();
            return true;
        }
        long m8227a3 = getLongParam(bundle, "categoryId", 0L);
        if (m8227a3 > 0) {
            this.activity.launchFragment(new SubSongCategoryDetailFragment(String.valueOf(m8227a3)));
            //new SUserEvent("PAGE_CLICK", SAction.ACTION_PUSH_OPEN.getValue(), SPage.PAGE_PUSH.getValue(), SPage.PAGE_ONLINE_SONG_CATEGORY.getValue()).append("cid", Preferences.getPushClientId()).append("channel_id", Long.valueOf(m8227a3)).post();
            return true;
        }
        String string = bundle.getString("link");
        if (!StringUtils.isEmpty(string)) {
            bundle.putInt("category_type", 1);
            bundle.putString(WebFragment.EXTRA_TITLE, this.activity.getString(R.string.detail_page));
            bundle.putString(WebFragment.EXTRA_URL, string);
            bundle.putBoolean(WebFragment.EXTRA_IS_SHOW_PLAY_CONTROL_BAR, true);
            //StatisticUtils.m4909a("push", "show", "gexin", 2L);
            WebSlidingClosableFragment webSlidingClosableFragment = new WebSlidingClosableFragment();
            webSlidingClosableFragment.setArguments(bundle);
            this.activity.launchFragment(webSlidingClosableFragment);
            //new SUserEvent("PAGE_CLICK", SAction.ACTION_PUSH_OPEN.getValue(), SPage.PAGE_PUSH.getValue(), SPage.PAGE_ONLINE_POST_DETAIL_WEB.getValue()).append("cid", Preferences.getPushClientId()).append("url", string).post();
            return true;
        }
        String string2 = bundle.getString("search");
        if (!StringUtils.isEmpty(string2)) {
            bundle.putString("search", string2);
            return handleSearchAction(bundle);
        }
        String string3 = bundle.getString("uri");
        int m8227a4 = (int) getLongParam(bundle, "app", 0L);
        if (!StringUtils.isEmpty(string3) && m8227a4 > 0) {
            bundle.putString("uri", string3);
            return handlePlayAction(bundle);
        } else if (bundle.getBoolean("push_redirect_id")) {
            toggleFindSongTab();
            //new SUserEvent("PAGE_CLICK", SAction.ACTION_PUSH_OPEN.getValue(), SPage.PAGE_PUSH.getValue(), SPage.PAGE_ONLINE_FIND_SONG.getValue()).append("cid", Preferences.getPushClientId()).post();
            return true;
        } else {
            return false;
        }
    }

    /* renamed from: c */
    private boolean handlePlayAction(Bundle bundle) {
        String string = bundle.getString("uri");
        String string2 = bundle.getString("song_id");
        if (isHttpUrl(string)) {
            return handlePlayStreamUrl(bundle);
        }
        if (isExistingFile(string)) {
            return handlePlayLocalFile(bundle);
        }
        if (!StringUtils.isEmpty(string2)) {
            return handlePlayBySongIds(bundle);
        }
        return false;
    }

    /* renamed from: d */
    private boolean handlePlayNext(Bundle bundle) {
        applyPlayMode((int) getLongParam(bundle, "play_mode", -1L));
        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.NEXT, new Object[0]));
        return true;
    }

    /* renamed from: e */
    private boolean handlePlayPrevious(Bundle bundle) {
        applyPlayMode((int) getLongParam(bundle, "play_mode", -1L));
        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.PREVIOUS, new Object[0]));
        return true;
    }

    /* renamed from: f */
    private boolean handlePlayStop(Bundle bundle) {
        applyPlayMode((int) getLongParam(bundle, "play_mode", -1L));
        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.STOP, new Object[0]));
        return true;
    }

    /* renamed from: g */
    private boolean handlePlayPause(Bundle bundle) {
        applyPlayMode((int) getLongParam(bundle, "play_mode", -1L));
        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.PAUSE, new Object[0]));
        return true;
    }

    /* renamed from: h */
    private boolean handlePlayResume(Bundle bundle) {
        applyPlayMode((int) getLongParam(bundle, "play_mode", -1L));
        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.RESUME, new Object[0]));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void handleDialogResult(long j, boolean z, Bundle bundle) {
        if (!z && 1 == j && this.activity != null) {
            String getStringParam = getStringParam(bundle, "uri", "");
            if (!StringUtils.isEmpty(getStringParam)) {
                CommandCenter.getInstance().execute(new Command(CommandID.START_COMMON_UPGRADE, getStringParam));
                this.activity.startActivity(new Intent(this.activity, VersionUpgradeProgressActivity.class));
            }
        }
    }

    /* renamed from: i */
    private boolean handleDialogAction(final Bundle bundle) {
        if (this.activity != null) {
            String getStringParam = getStringParam(bundle, "title", "提示");
            String m8226a2 = getStringParam(bundle, "message", "内容");
            String m8226a3 = getStringParam(bundle, "button_ok", "");
            String m8226a4 = getStringParam(bundle, "button_cancel", "");
            final long getLongParam = getLongParam(bundle, "type", 0L);
            MessageDialog messageDialog = new MessageDialog(this.activity, m8226a2, (int) R.string.ok, new BaseDialog.OnClickListener<MessageDialog>() { // from class: com.sds.android.ttpod.a.v.1
                @Override // com.sds.android.ttpod.common.p082a.BaseDialog.InterfaceC1064a
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void onClick(MessageDialog messageDialog2) {
                    StartAction.this.handleDialogResult(getLongParam, false, bundle);
                }
            }, (int) R.string.cancel, new BaseDialog.OnClickListener<MessageDialog>() { // from class: com.sds.android.ttpod.a.v.2
                @Override // com.sds.android.ttpod.common.p082a.BaseDialog.InterfaceC1064a
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void onClick(MessageDialog messageDialog2) {
                    StartAction.this.handleDialogResult(getLongParam, true, bundle);
                }
            });
            if (!StringUtils.isEmpty(m8226a3)) {
                messageDialog.setOKButtonText(m8226a3);
            }
            if (!StringUtils.isEmpty(m8226a4)) {
                messageDialog.setCancelButtonText(m8226a4);
            }
            messageDialog.setTitle(getStringParam);
            messageDialog.show();
            return false;
        }
        return false;
    }

    /* renamed from: j */
    private boolean handleShareAction(Bundle bundle) {
        String getStringParam = getStringParam(bundle, "url", "");
        if (StringUtils.isEmpty(getStringParam)) {
            return false;
        }
        String m8226a2 = getStringParam(bundle, "title", "");
        String m8226a3 = getStringParam(bundle, User.KEY_AVATAR, "");
        String m8226a4 = getStringParam(bundle, "desc", "");
        String m8226a5 = getStringParam(bundle, "type", "");
        ShareInfo shareInfo = new ShareInfo();
        shareInfo.setIsEnabled3(true);
        shareInfo.setText4(m8226a2);
        shareInfo.setTextValue(m8226a3);
        shareInfo.setText9(getStringParam);
        shareInfo.setText10(m8226a5);
        shareInfo.setText3(m8226a4 + " " + getStringParam);
        PopupsUtils.handleActivity3((Activity) this.activity, shareInfo);
        return true;
    }

    /* renamed from: k */
    private boolean handlePlayBySongIds(Bundle bundle) {
        String string = bundle.getString("song_id");
        final int getLongParam = (int) getLongParam(bundle, "play_mode", -1L);
        final int m8227a2 = (int) getLongParam(bundle, "position", 0L);
        if (StringUtils.isEmpty(string)) {
            return false;
        }
        List<Long> m8338b = StringUtils.stringToLongArray(string, ",");
        if (m8338b.size() > 0) {
            OnlineMediaUtils.loadMediaItemsByIds(m8338b, new OnlineMediaUtils.OnLoadMediaItemsListener<List<MediaItem>>() { // from class: com.sds.android.ttpod.a.v.3
                @Override // com.sds.android.ttpod.framework.p106a.OnlineMediaUtils.OnLoadMediaItemsListener
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void onLoaded(List<MediaItem> list) {
                    if (list != null && list.size() > 0) {
                        StartAction.this.playOnlineList(list, getLongParam, m8227a2);
                    }
                }
            });
        }
        return true;
    }

    /* renamed from: l */
    private boolean handlePlayLocalFile(Bundle bundle) {
        String string = bundle.getString("uri");
        int getLongParam = (int) getLongParam(bundle, "play_mode", -1L);
        if (StringUtils.isEmpty(string) || !FileUtils.exists(string)) {
            return false;
        }
        CommandCenter.getInstance().execute(new Command(CommandID.PLAY, string));
        applyPlayMode(getLongParam);
        return true;
    }

    /* renamed from: m */
    private boolean handlePlayStreamUrl(Bundle bundle) {
        ArrayList arrayList = new ArrayList();
        String string = bundle.getString("uri");
        String string2 = bundle.getString("title");
        String string3 = bundle.getString("artist");
        int getLongParam = (int) getLongParam(bundle, "position", 0L);
        int m8227a2 = (int) getLongParam(bundle, "duration", 0L);
        int m8227a3 = (int) getLongParam(bundle, "play_mode", -1L);
        if (StringUtils.isEmpty(string)) {
            return false;
        }
        arrayList.add(MediaItemUtils.createStreamMediaItem(string, string2, string3, m8227a2));
        return playOnlineList(arrayList, m8227a3, getLongParam);
    }

    /* renamed from: a */
    private void reportThirdPartyAction(int i, String str, boolean z) {
        if (i <= 0) {
            return;
        }
        //new //SSystemEvent("SYS_THIRDPARTY", str).append("sid", Integer.valueOf(i)).append("action", z ? "0" : "1").post();
    }

    /* renamed from: n */
    private boolean handleDownloadAction(Bundle bundle) {
        String string = bundle.getString("song_id");
        if (!StringUtils.isEmpty(string)) {
            return downloadBySongIds(string);
        }
        DownloadTaskInfo buildDownloadTaskInfo = buildDownloadTaskInfo(bundle);
        if (buildDownloadTaskInfo != null) {
            CommandCenter.getInstance().postInvokeResult(new Command(CommandID.ADD_DOWNLOAD_TASK, buildDownloadTaskInfo));
            return true;
        }
        return false;
    }

    /* renamed from: b */
    private boolean downloadBySongIds(String str) {
        if (StringUtils.isEmpty(str)) {
            return false;
        }
        List<Long> m8338b = StringUtils.stringToLongArray(str, ",");
        if (m8338b.size() > 0) {
            OnlineMediaUtils.loadMediaItemsByIds(m8338b, new OnlineMediaUtils.OnLoadMediaItemsListener<List<MediaItem>>() { // from class: com.sds.android.ttpod.a.v.4
                @Override // com.sds.android.ttpod.framework.p106a.OnlineMediaUtils.OnLoadMediaItemsListener
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void onLoaded(List<MediaItem> list) {
                    if (list != null && list.size() > 0) {
                        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.ASYN_ADD_DOWNLOAD_TASK_LIST, DownloadUtils.createDownloadTaskInfoList(list, AudioQuality.HIGH), Boolean.FALSE), 10);
                    }
                }
            });
            return true;
        }
        return false;
    }

    /* renamed from: o */
    private DownloadTaskInfo buildDownloadTaskInfo(Bundle bundle) {
        String string = bundle.getString("uri");
        if (StringUtils.isEmpty(string)) {
            return null;
        }
        int getLongParam = (int) getLongParam(bundle, "type", detectDownloadType(string));
        int intValue = (getLongParam > DownloadTaskInfo.TYPE_APP.intValue() || getLongParam < DownloadTaskInfo.TYPE_AUDIO.intValue()) ? DownloadTaskInfo.TYPE_AUDIO.intValue() : getLongParam;
        String string2 = bundle.getString("path");
        if (StringUtils.isEmpty(string2) || !FileUtils.exists(string2)) {
            string2 = getDownloadDirByType(intValue);
        }
        String string3 = bundle.getString("name");
        StringBuilder append = new StringBuilder(string2).append(File.separator);
        if (!StringUtils.isEmpty(string3)) {
            String m8399m = FileUtils.getSuffix(string);
            String m8399m2 = FileUtils.getSuffix(string3);
            append.append(string3);
            if (StringUtils.isEmpty(m8399m2) && !StringUtils.isEmpty(m8399m)) {
                append.append(".").append(m8399m);
            }
        } else {
            string3 = FileUtils.getFilenameWithoutExtension(string);
            append.append(FileUtils.getFilename(string));
        }
        return DownloadUtils.createDownloadTaskInfo(string, append.toString(), 0L, string3, Integer.valueOf(intValue), true, "thirdparty_download");
    }

    /* renamed from: c */
    private int detectDownloadType(String str) {
        String m8399m = FileUtils.getSuffix(str);
        if (!StringUtils.isEmpty(m8399m)) {
            if (m8399m.equalsIgnoreCase("apk")) {
                return DownloadTaskInfo.TYPE_APP.intValue();
            }
            if (m8399m.equalsIgnoreCase("mp4")) {
                return DownloadTaskInfo.TYPE_VIDEO.intValue();
            }
        }
        return DownloadTaskInfo.TYPE_AUDIO.intValue();
    }

    /* renamed from: a */
    private String getDownloadDirByType(int i) {
        if (DownloadTaskInfo.TYPE_AUDIO.intValue() == i) {
            return TTPodConfig.getSongPath();
        }
        if (DownloadTaskInfo.TYPE_APP.intValue() == i) {
            return TTPodConfig.getAppPath();
        }
        if (DownloadTaskInfo.TYPE_VIDEO.intValue() == i) {
            return TTPodConfig.getMvPath();
        }
        if (DownloadTaskInfo.TYPE_SKIN.intValue() == i) {
            return TTPodConfig.getSkinPath();
        }
        return TTPodConfig.getTTPodPath();
    }

    /* renamed from: b */
    private void applyPlayMode(int i) {
        if (i >= 0 && i < PlayMode.values().length) {
            Preferences.setPlayMode(PlayMode.values()[i]);
            CommandCenter.getInstance().postInvokeResult(new Command(CommandID.UPDATE_PLAY_MODE, new Object[0]), ModuleID.SUPPORT);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean playOnlineList(List<MediaItem> list, int i, int i2) {
        if (list == null || list.size() <= 0) {
            return false;
        }
        if (i2 >= list.size()) {
            i2 = 0;
        }
        CommandCenter.getInstance().execute(new Command(CommandID.SYNC_NET_TEMPORARY_GROUP, list));
        CommandCenter.getInstance().execute(new Command(CommandID.PLAY_GROUP, MediaStorage.GROUP_ID_ONLINE_TEMPORARY, list.get(i2)));
        applyPlayMode(i);
        return true;
    }

    /* renamed from: p */
    private boolean handlePlayListAction(Bundle bundle) {
        String string = bundle.getString("media_json");
        int getLongParam = (int) getLongParam(bundle, "play_mode", -1L);
        int m8227a2 = (int) getLongParam(bundle, "position", 0L);
        if (StringUtils.isEmpty(string)) {
            return false;
        }
        return playOnlineList(parseMediaItems(parseJsonArray(base64Decode(string))), getLongParam, m8227a2);
    }

    /* renamed from: q */
    private boolean handleUserPostListAction(Bundle bundle) {
        long getLongParam = getLongParam(bundle, "user_id", 0L);
        if (getLongParam > 0) {
            TTPodUser tTPodUser = new TTPodUser();
            tTPodUser.setUserId(getLongParam);
            this.activity.launchFragment(WrapUserPostListFragment.createUserPostListFragmentByUser(tTPodUser, "start-action"));
            return true;
        }
        return false;
    }

    /* renamed from: r */
    private boolean handlePostDetailAction(Bundle bundle) {
        long getLongParam = getLongParam(bundle, "post_id", 0L);
        long m8227a2 = getLongParam(bundle, "display_type", 0L);
        if (getLongParam > 0) {
            this.activity.launchFragment(SubPostDetailFragment.createById(getLongParam, "start-action"));
            if (1 == m8227a2) {
                toggleFindSongTab();
            }
            return true;
        }
        return false;
    }

    /* renamed from: s */
    private boolean handleOpenWebAction(Bundle bundle) {
        String string = bundle.getString("uri");
        String string2 = bundle.getString("title");
        long getLongParam = getLongParam(bundle, "display_type", 0L);
        if (StringUtils.isEmpty(string)) {
            return false;
        }
        Intent intent = new Intent(this.activity, WebActivity.class);
        intent.setData(Uri.parse(string));
        intent.putExtra(WebFragment.EXTRA_TITLE, string2);
        intent.putExtra(WebFragment.EXTRA_HINT_BANNER_SHOW, false);
        this.activity.startActivity(intent);
        if (1 == getLongParam) {
            toggleFindSongTab();
        }
        return true;
    }

    /* renamed from: t */
    private boolean handleSearchAction(Bundle bundle) {
        String string = bundle.getString("search");
        if (StringUtils.isEmpty(string)) {
            return false;
        }
        launchSearchResult(string, (int) getLongParam(bundle, "id", 0L));
        return true;
    }

    /* renamed from: b */
    private void toggleFindSongTab() {
        if (this.fragment instanceof MainFragment) {
            ((MainFragment) this.fragment).toggleFindSongFragment();
        }
    }

    /* renamed from: a */
    private void launchSearchResult(String str, int i) {
        SearchResultFragment searchResultFragment = new SearchResultFragment();
        Bundle bundle = new Bundle();
        bundle.putString(SearchResultFragment.KEY_SEARCH_WORD, str);
        bundle.putBoolean(OnlineSearchEntryActivity.KEY_FROM_THIRD, true);
        bundle.putInt("app", i);
        searchResultFragment.setArguments(bundle);
        this.activity.launchFragment(searchResultFragment);
    }

    /* renamed from: d */
    private String urlDecode(String str) {
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    /* renamed from: e */
    private String base64Decode(String str) {
        try {
            return new String(Base64.decode(str.getBytes(), 0));
        } catch (Throwable th) {
            th.printStackTrace();
            return str;
        }
    }

    /* renamed from: a */
    private long getLongParam(Bundle bundle, String str, long j) {
        Object obj = bundle.get(str);
        if (obj != null && !StringUtils.isEmpty(obj.toString())) {
            return parseLongSafe(obj.toString());
        }
        return j;
    }

    /* renamed from: a */
    private String getStringParam(Bundle bundle, String str, String str2) {
        String string = bundle.getString(str);
        return StringUtils.isEmpty(string) ? str2 : string;
    }

    /* renamed from: d */
    private Bundle parseUriToBundle(Uri uri) {
        Bundle bundle = new Bundle();
        bundle.putString("scheme", uri.getScheme());
        bundle.putString("action", uri.getHost());
        for (String str : parseQueryParameterNames(uri.getEncodedQuery())) {
            String queryParameter = uri.getQueryParameter(str);
            if (!StringUtils.isEmpty(queryParameter)) {
                bundle.putString(str, queryParameter);
            }
        }
        return bundle;
    }

    /* renamed from: a */
    public Set<String> parseQueryParameterNames(String str) {
        if (str == null) {
            return Collections.emptySet();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i = 0;
        do {
            int indexOf = str.indexOf(38, i);
            if (indexOf == -1) {
                indexOf = str.length();
            }
            int indexOf2 = str.indexOf(61, i);
            if (indexOf2 > indexOf || indexOf2 == -1) {
                indexOf2 = indexOf;
            }
            linkedHashSet.add(urlDecode(str.substring(i, indexOf2)));
            i = indexOf + 1;
        } while (i < str.length());
        return Collections.unmodifiableSet(linkedHashSet);
    }

    /* renamed from: f */
    private long parseLongSafe(String str) {
        try {
            return Long.parseLong(str);
        } catch (Exception e) {
            return 0L;
        }
    }

    /* renamed from: g */
    private JSONArray parseJsonArray(String str) {
        if (!StringUtils.isEmpty(str)) {
            try {
                return new JSONArray(str);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return new JSONArray();
    }

    /* renamed from: a */
    private List<MediaItem> parseMediaItems(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String string = jSONObject.getString("uri");
                if (!StringUtils.isEmpty(string)) {
                    arrayList.add(MediaItemUtils.createStreamMediaItem(string, jSONObject.optString("title", ""), jSONObject.optString("artist", ""), (int) parseLongSafe(jSONObject.optString("duration", "0"))));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    private boolean isHttpUrl(String str) {
        return !StringUtils.isEmpty(str) && (str.startsWith("http://") || str.startsWith("https://"));
    }

    /* renamed from: i */
    private boolean isExistingFile(String str) {
        return !StringUtils.isEmpty(str) && FileUtils.exists(str);
    }
}
