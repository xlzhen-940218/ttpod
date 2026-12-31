package com.sds.android.ttpod.framework.modules.search;

import android.content.Intent;
import android.graphics.Bitmap;
import com.sds.android.cloudapi.ttpod.data.OnlineMediaItem;
import com.sds.android.cloudapi.ttpod.api.AssociateWordsAPI;
import com.sds.android.cloudapi.ttpod.api.BillboardAPI;
import com.sds.android.cloudapi.ttpod.api.HotWordsAPI;
import com.sds.android.cloudapi.ttpod.api.OnlineMediaSearchAPI;
import com.sds.android.cloudapi.ttpod.result.AlbumItemsResult;
import com.sds.android.cloudapi.ttpod.result.OnlineMediaItemsResult;
import com.sds.android.sdk.lib.p065e.TaskScheduler;
import com.sds.android.sdk.lib.request.BaseResult;
import com.sds.android.sdk.lib.request.Request;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.framework.base.Action;
import com.sds.android.ttpod.framework.base.BaseModule;
import com.sds.android.ttpod.framework.base.ObserverCommandID;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.ModuleID;
import com.sds.android.ttpod.framework.modules.ModuleRequestHelper;
import com.sds.android.ttpod.framework.modules.skin.lyric.Lyric;
import com.sds.android.ttpod.framework.modules.skin.lyric.LyricParser;
import com.sds.android.ttpod.framework.p106a.ImageCacheUtils;
import com.sds.android.ttpod.framework.p106a.MediaItemUtils;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.storage.p133a.Cache;
import com.sds.android.ttpod.framework.support.SupportFactory;
import com.sds.android.ttpod.framework.support.search.SearchStatus;
import com.sds.android.ttpod.framework.support.search.task.ReportTask;
import com.sds.android.ttpod.framework.support.search.task.ResultData;
import com.sds.android.ttpod.media.mediastore.MediaItem;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Map;

@ObserverCommandID(getCommandIDArray = {CommandID.PLAY_MEDIA_CHANGED})
/* renamed from: com.sds.android.ttpod.framework.modules.search.a */
/* loaded from: classes.dex */
public class SearchModule extends BaseModule {
    @Override // com.sds.android.ttpod.framework.base.BaseModule
    /* renamed from: id */
    protected ModuleID id() {
        return ModuleID.SEARCH;
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    protected void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        Class<?> cls = getClass();
        map.put(CommandID.REPORT_LYRIC_PICTURE, ReflectUtils.loadMethod(cls, "reportLyricPicture", ReportTask.ReportReason.class, ReportTask.ReportType.class, MediaItem.class));
        map.put(CommandID.START_SEARCH_SONG, ReflectUtils.loadMethod(cls, "aggregateSearch", String.class, Integer.class, Integer.class, String.class));
        map.put(CommandID.START_SEARCH_HOT_WORDS, ReflectUtils.loadMethod(cls, "searchHotWords", new Class[0]));
        map.put(CommandID.START_SEARCH_ASSOCIATE, ReflectUtils.loadMethod(cls, "searchAssociateWords", String.class));
        map.put(CommandID.START_SEARCH_BILLBOARD, ReflectUtils.loadMethod(cls, "searchBillboard", Integer.class));
        map.put(CommandID.START_REPORT_SONG, ReflectUtils.loadMethod(cls, "reportSong", String.class));
        map.put(CommandID.START_SEARCH_RECOGNIZE, ReflectUtils.loadMethod(cls, "startRecognize", new Class[0]));
        map.put(CommandID.STOP_SEARCH_RECOGNIZE, ReflectUtils.loadMethod(cls, "stopRecognize", new Class[0]));
        map.put(CommandID.CANCEL_SEARCH_RECOGNIZE, ReflectUtils.loadMethod(cls, "cancelRecognize", new Class[0]));
        map.put(CommandID.GET_SEARCH_RECOGNIZE_VOLUME, ReflectUtils.loadMethod(cls, "getRecognizeVolume", new Class[0]));
        map.put(CommandID.PLAY_MEDIA_CHANGED, ReflectUtils.loadMethod(cls, "playMediaChanged", new Class[0]));
        map.put(CommandID.START_SEARCH_ALBUM, ReflectUtils.loadMethod(cls, "searchAlbum", String.class, Integer.class, Integer.class, String.class));
        map.put(CommandID.START_SEARCH_PLAY_LIST, ReflectUtils.loadMethod(cls, "searchPlaylist", String.class, Integer.class, Integer.class, String.class));
        map.put(CommandID.RECEIVED_SEARCH_EVENT, ReflectUtils.loadMethod(cls, "onReceive", Intent.class));
        map.put(CommandID.GET_SEARCH_TYPES, ReflectUtils.loadMethod(cls, "getSearchTypes", new Class[0]));
        map.put(CommandID.START_SEARCH_LYRIC, ReflectUtils.loadMethod(cls, "searchLyric", MediaItem.class, String.class, String.class));
        map.put(CommandID.START_SEARCH_PICTURE, ReflectUtils.loadMethod(cls, "searchPicture", MediaItem.class, String.class, String.class));
        map.put(CommandID.START_DOWNLOAD_SEARCH_PICTURE, ReflectUtils.loadMethod(cls, "downloadPicture", String.class, String.class, MediaItem.class));
        map.put(CommandID.START_DOWNLOAD_SEARCH_LYRIC, ReflectUtils.loadMethod(cls, "downloadLyric", ResultData.Item.class, MediaItem.class));
    }

    public void reportLyricPicture(ReportTask.ReportReason enumC2097b, ReportTask.ReportType enumC2096a, MediaItem mediaItem) {
        TaskScheduler.start(new ReportTask(enumC2097b, enumC2096a, mediaItem));
    }

    public void aggregateSearch(final String str, final Integer num, final Integer num2, final String str2) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.search.a.1
            @Override // java.lang.Runnable
            public void run() {
                String getPushClientId = Preferences.getPushClientId();
                if (getPushClientId == null) {
                    getPushClientId = "";
                }
                LogUtils.debug("SearchModule", "search song searchWord=" + str + ",page=" + num + ",size=" + num2 + ",clientId=" + getPushClientId + ",sugg=" + str2);
                OnlineMediaItemsResult m8531f = OnlineMediaSearchAPI.searchSongsWithClientId(str, num.intValue(), num2.intValue(), getPushClientId).execute();
                int pages = m8531f.getPages();
                if (m8531f.isSuccess()) {
                    ArrayList<OnlineMediaItem> dataList = m8531f.getDataList();
                    ArrayList arrayList = new ArrayList(dataList.size());
                    for (OnlineMediaItem onlineMediaItem : dataList) {
                        arrayList.add(MediaItemUtils.fromOnlineMediaItem(onlineMediaItem));
                    }
                    CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_SEARCH_SONG_FINISHED, Integer.valueOf(m8531f.getCode()), Integer.valueOf(pages), arrayList, str), ModuleID.SEARCH);
                }
            }
        });
    }

    public void searchAlbum(final String str, final Integer num, final Integer num2, final String str2) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.search.a.3
            @Override // java.lang.Runnable
            public void run() {
                Request<AlbumItemsResult> searchAlbums;
                if (StringUtils.isEmpty(str2)) {
                    searchAlbums = OnlineMediaSearchAPI.searchAlbums(str, num.intValue(), num2.intValue());
                } else {
                    searchAlbums = OnlineMediaSearchAPI.searchAlbums(str, num.intValue(), num2.intValue(), str2);
                }
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_SEARCH_ALBUM_FINISHED, searchAlbums.execute()), ModuleID.SEARCH);
            }
        });
    }

    public void searchPlaylist(final String str, final Integer num, final Integer num2, final String str2) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.search.a.4
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_SEARCH_PLAY_LIST_RESULT, OnlineMediaSearchAPI.searchPlaylists(str, num.intValue(), num2.intValue(), str2 == null ? "" : str2).execute()), ModuleID.SEARCH);
            }
        });
    }

    public void searchHotWords() {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.search.a.5
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_SEARCH_HOT_WORDS_FINISHED, HotWordsAPI.getHotWords().execute().getDataList()), ModuleID.SEARCH);
            }
        });
    }

    public void searchAssociateWords(final String str) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.search.a.6
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_SEARCH_ASSOCIATE_FINISHED, AssociateWordsAPI.suggest(str).execute().getDataList()), ModuleID.SEARCH);
            }
        });
    }

    public void searchBillboard(final Integer num) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.search.a.7
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_SEARCH_BILLBOARD_FINISHED, BillboardAPI.getBillboards(num.intValue()).execute().getDataList()), ModuleID.SEARCH);
            }
        });
    }

    public void reportSong(final String str) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.search.a.8
            @Override // java.lang.Runnable
            public void run() {
                BaseResult m8531f = OnlineMediaSearchAPI.reportSearchError(str).execute();
                CommandCenter m4607a = CommandCenter.getInstance();
                CommandID commandID = CommandID.UPDATE_REPORT_SONG_FINISHED;
                Object[] objArr = new Object[1];
                objArr[0] = Boolean.valueOf(m8531f.getCode() == 1);
                m4607a.executeOnModule(new Command(commandID, objArr), ModuleID.SEARCH);
            }
        });
    }

    public void startRecognize() {
        SoundRecognizer.getInstance().startRecognize();
    }

    public void stopRecognize() {
        SoundRecognizer.getInstance().stopRecognize();
    }

    public void cancelRecognize() {
        SoundRecognizer.getInstance().cancelRecognize();
    }

    public Double getRecognizeVolume() {
        return Double.valueOf(SoundRecognizer.getInstance().getCurrentVolume());
    }

    public void onReceive(Intent intent) {
        Object[] objArr = new Object[1];
        objArr[0] = intent != null ? intent.getAction() : "intent=null";
        LogUtils.debug("SearchModule", "onReceive artistPic lookLyricPic action=%s", objArr);
        String action = intent.getAction();
        if (Action.LYRIC_PIC_OPERATE_RESULT.equals(action)) {
            handleSearchResultIntent(intent, intent.getStringExtra("media_id"));
        } else if (Action.SWITCH_ARTIST_BITMAP.equals(action)) {
            String stringExtra = intent.getStringExtra("media_id");
            String stringExtra2 = intent.getStringExtra("path");
            if (FileUtils.isFile(stringExtra2)) {
                loadArtistBitmapAsync(stringExtra, stringExtra2);
            }
        }
    }

    /* renamed from: a */
    private void loadArtistBitmapAsync(final String str, final String str2) {
        TaskScheduler.execute(new TaskScheduler.SchedulerAsyncTask<Void, Bitmap>(null) { // from class: com.sds.android.ttpod.framework.modules.search.a.9
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.sds.android.sdk.lib.p065e.TaskScheduler.AbstractAsyncTaskC0595a
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public Bitmap inBackground(Void r3) {
                return SearchModule.this.getCachedArtistBitmap(str2);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.sds.android.sdk.lib.p065e.TaskScheduler.AbstractAsyncTaskC0595a
            /* renamed from: a */
            public void postExecute(Bitmap bitmap) {
                if (bitmap != null) {
                    CommandCenter.getInstance().executeOnModule(new Command(CommandID.SWITCH_ARTIST_PICTURE, str, str2, bitmap), ModuleID.SEARCH);
                }
            }
        });
    }

    /* renamed from: a */
    private void handleSearchResultIntent(Intent intent, String str) {
        String stringExtra = intent.getStringExtra("type");
        SearchStatus searchStatus = (SearchStatus) intent.getSerializableExtra("state");
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("search_result_list");
        if (isSearchFinishedStatus(searchStatus)) {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("download_result_list");
            if (stringArrayListExtra != null && !stringArrayListExtra.isEmpty()) {
                if ("lyric_type".equals(stringExtra)) {
                    handleLyricSearchResult(searchStatus, str, stringArrayListExtra);
                    return;
                } else {
                    handlePictureSearchResult(searchStatus, str, stringArrayListExtra);
                    return;
                }
            }
            LogUtils.error("SearchModule", "handleLyricPictureIntent lookLyricPic and %s but no result, should not appear.", searchStatus.name());
            return;
        }
        CommandCenter.getInstance().executeOnModule(new Command("lyric_type".equals(stringExtra) ? CommandID.UPDATE_SEARCH_LYRIC_STATE : CommandID.UPDATE_SEARCH_PICTURE_STATE, searchStatus, parcelableArrayListExtra, str, null), ModuleID.SEARCH);
    }

    /* renamed from: a */
    private void handlePictureSearchResult(final SearchStatus searchStatus, final String str, ArrayList<String> arrayList) {
        MediaItem m3225N = Cache.getInstance().getCurrentPlayMediaItem();
        String str2 = (arrayList == null || arrayList.isEmpty()) ? null : arrayList.get(0);
        if (StringUtils.equals(m3225N.getID(), str)) {
            Cache m3218a = Cache.getInstance();
            if (!StringUtils.equals(m3218a.getCurrentArtistBitmapPath(), str2)) {
                m3218a.setCurrentArtistBitmapPath(str2, m3225N);
            } else {
                return;
            }
        }
        LogUtils.debug("SearchModule", "asyncLoadPicture artistPic lookLyricPic will begin path=%s", str2);
        final String str3 = str2;
        TaskScheduler.execute(new TaskScheduler.SchedulerAsyncTask<String, Bitmap>(str2) { // from class: com.sds.android.ttpod.framework.modules.search.a.10
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.sds.android.sdk.lib.p065e.TaskScheduler.AbstractAsyncTaskC0595a
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public Bitmap inBackground(String str4) {
                LogUtils.debug("SearchModule", "asyncLoadPicture artistPic lookLyricPic now begin path=%s", str4);
                return SearchModule.this.getCachedArtistBitmap(str4);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.sds.android.sdk.lib.p065e.TaskScheduler.AbstractAsyncTaskC0595a
            /* renamed from: a */
            public void postExecute(Bitmap bitmap) {
                Object[] objArr = new Object[2];
                objArr[0] = str3;
                objArr[1] = Boolean.valueOf(bitmap != null);
                LogUtils.debug("SearchModule", "asyncLoadPicture artistPic lookLyricPic end path=%s, result!=null:%b", objArr);
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_SEARCH_PICTURE_STATE, searchStatus, null, str, bitmap), ModuleID.SEARCH);
            }

            @Override // android.os.AsyncTask
            protected void onCancelled() {
                LogUtils.debug("SearchModule", "asyncLoadPicture lartistPic ookLyricPic onCancelled path=%s", str3);
            }
        });
    }

    /* renamed from: b */
    private void handleLyricSearchResult(final SearchStatus searchStatus, final String str, ArrayList<String> arrayList) {
        final String str2 = arrayList.get(0);
        MediaItem m3225N = Cache.getInstance().getCurrentPlayMediaItem();
        if (StringUtils.equals(m3225N.getID(), str)) {
            Cache.getInstance().setCurrentLyricPath(str2, m3225N);
        }
        LogUtils.debug("SearchModule", "asyncLoadLyric lookLyricPic will begin path=%s", str2);
        TaskScheduler.execute(new TaskScheduler.SchedulerAsyncTask<Void, Lyric>(null) { // from class: com.sds.android.ttpod.framework.modules.search.a.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.sds.android.sdk.lib.p065e.TaskScheduler.AbstractAsyncTaskC0595a
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public Lyric inBackground(Void r6) {
                LogUtils.debug("SearchModule", "asyncLoadLyric lookLyricPic now begin path=%s", str2);
                return LyricParser.parseFile(str2);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.sds.android.sdk.lib.p065e.TaskScheduler.AbstractAsyncTaskC0595a
            /* renamed from: a */
            public void postExecute(Lyric lyric) {
                Object[] objArr = new Object[2];
                objArr[0] = str2;
                objArr[1] = Boolean.valueOf(lyric != null);
                LogUtils.debug("SearchModule", "asyncLoadLyric lookLyricPic end path=%s, result!=null:%b", objArr);
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_SEARCH_LYRIC_STATE, searchStatus, null, str, lyric), ModuleID.SEARCH);
            }

            @Override // android.os.AsyncTask
            protected void onCancelled() {
                LogUtils.debug("SearchModule", "asyncLoadLyric lookLyricPic onCancelled path=%s", str2);
            }
        });
    }

    /* renamed from: a */
    private boolean isSearchFinishedStatus(SearchStatus searchStatus) {
        return searchStatus == SearchStatus.SEARCH_LOCAL_FINISHED || searchStatus == SearchStatus.SEARCH_DOWNLOAD_FINISHED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized Bitmap getCachedArtistBitmap(String str) {
        return ImageCacheUtils.getCachedBitmap(str, DisplayUtils.getWidth(), DisplayUtils.getHeight(), false);
    }

    public void playMediaChanged() {
        Cache.getInstance().removeCurrentArtistBitmapPath();
        Cache.getInstance().removeCurrentLyricPath();
    }

    public void getSearchTypes() {
        ModuleRequestHelper.execute(OnlineMediaSearchAPI.getSearchTabs(), CommandID.UPDATE_SEARCH_TYPES, id(), null);
    }

    public void downloadPicture(String str, String str2, MediaItem mediaItem) {
    }

    public void downloadLyric(ResultData.Item item, MediaItem mediaItem) {
        SupportFactory.getInstance(sContext).downloadLyric(item, mediaItem);
    }

    public void searchPicture(MediaItem mediaItem, String str, String str2) {
        SupportFactory.getInstance(sContext).searchPicture(mediaItem, str, str2);
    }

    public void searchLyric(MediaItem mediaItem, String singer, String songName) {
        SupportFactory.getInstance(sContext).searchLyric(mediaItem, singer, songName);
    }
}
