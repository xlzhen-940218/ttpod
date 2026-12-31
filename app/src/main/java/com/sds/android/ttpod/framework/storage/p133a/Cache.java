package com.sds.android.ttpod.framework.storage.p133a;

import com.sds.android.cloudapi.ttpod.data.Billboards;
import com.sds.android.cloudapi.ttpod.data.FeedbackItem;
import com.sds.android.cloudapi.ttpod.data.HotWords;
import com.sds.android.cloudapi.ttpod.data.Post;
import com.sds.android.cloudapi.ttpod.result.SplashDataResult;
import com.sds.android.sdk.core.p057a.ObjectCache;
import com.sds.android.sdk.lib.util.SecurityUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.framework.TTPodConfig;
import com.sds.android.ttpod.framework.base.ValidityResult;
import com.sds.android.ttpod.framework.modules.skin.SkinCache;
import com.sds.android.ttpod.framework.modules.skin.SkinItem;
import com.sds.android.ttpod.framework.modules.theme.BackgroundItem;
import com.sds.android.ttpod.framework.p106a.MediaItemUtils;
import com.sds.android.ttpod.media.mediastore.GroupItem;
import com.sds.android.ttpod.media.mediastore.GroupType;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.mediastore.MediaStorage;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* renamed from: com.sds.android.ttpod.framework.storage.a.a */
/* loaded from: classes.dex */
public final class Cache {

    /* renamed from: b */
    private static Cache instance = null;

    /* renamed from: a */
    private volatile ObjectCache objectCache;

    private Cache() {
    }

    /* renamed from: a */
    public static synchronized Cache getInstance() {
        Cache cache;
        synchronized (Cache.class) {
            if (instance == null) {
                instance = new Cache();
                instance.init();
            }
            cache = instance;
        }
        return cache;
    }

    /* renamed from: T */
    private void init() {
        this.objectCache = ObjectCache.getInstance(0.05f, TTPodConfig.getCacheObjectPath());
    }

    /* renamed from: b */
    public void evictAll() {
        this.objectCache.evictAll();
    }

    /* renamed from: c */
    public SplashDataResult getSplashConfig() {
        try {
            return (SplashDataResult) this.objectCache.get(ObjectCacheID.SPLASH_CONFIG.name(), null);
        } catch (Exception e) {
            return null;
        }
    }

    /* renamed from: a */
    public void setSplashConfig(SplashDataResult splashDataResult) {
        if (this.objectCache != null) {
            this.objectCache.put(ObjectCacheID.SPLASH_CONFIG.name(), splashDataResult);
        }
    }

    /* renamed from: d */
    public LinkedList<Long> getFavoriteAddedRequestCache() {
        LinkedList<Long> linkedList = new LinkedList<>();
        try {
            return (LinkedList) this.objectCache.get(ObjectCacheID.FAVORITE_ADDED_REQUEST_CACHE.name(), linkedList);
        } catch (Exception e) {
            return linkedList;
        }
    }

    /* renamed from: a */
    public void setFavoriteAddedRequestCache(LinkedList<Long> linkedList) {
        this.objectCache.put(ObjectCacheID.FAVORITE_ADDED_REQUEST_CACHE.name(), linkedList);
    }

    /* renamed from: e */
    public LinkedList<Long> getFavoriteRemovedRequestCache() {
        LinkedList<Long> linkedList = new LinkedList<>();
        try {
            return (LinkedList) this.objectCache.get(ObjectCacheID.FAVORITE_REMOVED_REQUEST_CACHE.name(), linkedList);
        } catch (Exception e) {
            return linkedList;
        }
    }

    /* renamed from: b */
    public void removeFavoriteRemovedRequestCache(LinkedList<Long> linkedList) {
        this.objectCache.put(ObjectCacheID.FAVORITE_REMOVED_REQUEST_CACHE.name(), linkedList);
    }

    /* renamed from: a */
    public void setCurrentArtistBitmapPath(String str, MediaItem mediaItem) {
        if (this.objectCache != null && !mediaItem.isNull()) {
            this.objectCache.put(ObjectCacheID.CURRENT_ARTIST_BITMAP_PATH.name(), str);
        }
    }

    /* renamed from: f */
    public void removeCurrentArtistBitmapPath() {
        this.objectCache.syncMapLruCache(ObjectCacheID.CURRENT_ARTIST_BITMAP_PATH.name());
    }

    /* renamed from: g */
    public String getCurrentArtistBitmapPath() {
        return getCurrentArtistBitmapPath(getInstance().getCurrentPlayMediaItem());
    }

    /* renamed from: a */
    public String getCurrentArtistBitmapPath(MediaItem mediaItem) {
        try {
            if (mediaItem.isNull()) {
                return null;
            }
            return (String) this.objectCache.get(ObjectCacheID.CURRENT_ARTIST_BITMAP_PATH.name(), null);
        } catch (Exception e) {
            return null;
        }
    }

    /* renamed from: b */
    public void setCurrentLyricPath(String str, MediaItem mediaItem) {
        if (this.objectCache != null && !mediaItem.isNull()) {
            this.objectCache.put(ObjectCacheID.CURRENT_LYRIC_PATH.name(), mediaItem.getID() + str);
        }
    }

    /* renamed from: h */
    public void removeCurrentLyricPath() {
        this.objectCache.syncMapLruCache(ObjectCacheID.CURRENT_LYRIC_PATH.name());
    }

    /* renamed from: i */
    public String getCurrentLyricPath() {
        return getCurrentLyricPath(getInstance().getCurrentPlayMediaItem());
    }

    /* renamed from: b */
    public String getCurrentLyricPath(MediaItem mediaItem) {
        if (!mediaItem.isNull()) {
            try {
                String str = (String) this.objectCache.get(ObjectCacheID.CURRENT_LYRIC_PATH.name(), "");
                if (str.startsWith(mediaItem.getID())) {
                    return str.substring(mediaItem.getID().length());
                }
            } catch (Exception e) {
                return "";
            }
        }
        return "";
    }

    /* renamed from: j */
    public List<HotWords> getHotwordsCache() {
        ArrayList arrayList = new ArrayList();
        try {
            return (List) this.objectCache.get(ObjectCacheID.HOTWORDS_CACHE.name(), arrayList);
        } catch (Exception e) {
            return arrayList;
        }
    }

    /* renamed from: a */
    public void setHotwordsCache(List<HotWords> list) {
        this.objectCache.put(ObjectCacheID.HOTWORDS_CACHE.name(), list);
    }

    /* renamed from: a */
    public void setMusicCircleEntryPostInfos(long j, List<Post> list) {
        if (list == null) {
            throw new IllegalArgumentException("posts should not be null");
        }
        this.objectCache.put(ObjectCacheID.MUSIC_CIRCLE_ENTRY_POST_INFOS.name() + j, list);
    }

    /* renamed from: a */
    public List<Post> getMusicCircleEntryPostInfos(long j) {
        ArrayList arrayList = new ArrayList();
        try {
            return (List) this.objectCache.get(ObjectCacheID.MUSIC_CIRCLE_ENTRY_POST_INFOS.name() + j, arrayList);
        } catch (Exception e) {
            return arrayList;
        }
    }

    /* renamed from: b */
    public void setCustomGroupItems(List<GroupItem> list) {
        ArrayList arrayList = new ArrayList();
        for (GroupItem groupItem : list) {
            arrayList.add(groupItem);
        }
        this.objectCache.put(ObjectCacheID.CUSTOM_GROUP_ITEMS.name(), arrayList);
    }

    /* renamed from: k */
    public List<GroupItem> getCustomGroupItems() {
        List<GroupItem> list;
        if (this.objectCache == null || !this.objectCache.contains(ObjectCacheID.CUSTOM_GROUP_ITEMS.name())) {
            return new ArrayList();
        }
        try {
            list = (List) this.objectCache.get(ObjectCacheID.CUSTOM_GROUP_ITEMS.name(), null);
        } catch (Exception e) {
            e.printStackTrace();
            list = null;
        }
        ArrayList arrayList = new ArrayList();
        for (GroupItem groupItem : list) {
            if (!StringUtils.equals(groupItem.getGroupID(), MediaStorage.GROUP_ID_RECENTLY_PLAY) && !StringUtils.equals(groupItem.getGroupID(), MediaStorage.GROUP_ID_RECENTLY_ADD)) {
                arrayList.add(groupItem);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public void setSkinCache(SkinCache skinCache) {
        this.objectCache.put(ObjectCacheID.SKIN_CACHE.name(), skinCache);
    }

    /* renamed from: l */
    public void removeSkinCache() {
        this.objectCache.syncMapLruCache(ObjectCacheID.SKIN_CACHE.name());
    }

    /* renamed from: m */
    public SkinCache getSkinCache() {
        try {
            return (SkinCache) this.objectCache.get(ObjectCacheID.SKIN_CACHE.name(), null);
        } catch (Exception e) {
            return null;
        }
    }

    /* renamed from: a */
    public void putValidityResult(String str, ValidityResult validityResult) {
        this.objectCache.put(SecurityUtils.MD5Hex.stringToMD5Hex(str), validityResult);
    }

    /* renamed from: a */
    public ValidityResult getValidityResult(String str) {
        try {
            return (ValidityResult) this.objectCache.get(SecurityUtils.MD5Hex.stringToMD5Hex(str), null);
        } catch (Exception e) {
            return null;
        }
    }

    /* renamed from: a */
    public List<String> getGroupTypeOrderPrefix(GroupType groupType) {
        try {
            return (List) this.objectCache.get(ObjectCacheID.GROUP_TYPE_ORDER_PREFIX + groupType.name(), null);
        } catch (Exception e) {
            return null;
        }
    }

    /* renamed from: a */
    public void setGroupTypeOrderPrefix(GroupType groupType, List<String> list) {
        this.objectCache.put(ObjectCacheID.GROUP_TYPE_ORDER_PREFIX + groupType.name(), list);
    }

    /* renamed from: b */
    public <T> List<T> getHistoryPrefixDataList(String key) {
        ArrayList arrayList = new ArrayList();
        try {
            return (List) this.objectCache.get(ObjectCacheID.HISTORY_PREFIX.name() + key, arrayList);
        } catch (Exception e) {
            return arrayList;
        }
    }

    /* renamed from: a */
    public <T> void getHistoryPrefix(String str, List<T> list) {
        this.objectCache.put(ObjectCacheID.HISTORY_PREFIX.name() + str, list);
    }

    /* renamed from: a */
    public void setBackground(BackgroundItem backgroundItem) {
        this.objectCache.put(ObjectCacheID.BACKGROUND.name(), backgroundItem);
    }

    /* renamed from: n */
    public BackgroundItem getBackground() {
        try {
            return (BackgroundItem) this.objectCache.get(ObjectCacheID.BACKGROUND.name(), null);
        } catch (Exception e) {
            return null;
        }
    }

    /* renamed from: o */
    public void removeArtistBitmapPath() {
        this.objectCache.syncMapLruCache(ObjectCacheID.ARTIST_BITMAP_PATH.name());
    }

    /* renamed from: p */
    public HashMap<String, Boolean> getPickedEffectRecords() {
        HashMap<String, Boolean> hashMap = new HashMap<>();
        try {
            return (HashMap) this.objectCache.get(ObjectCacheID.PICKED_EFFECT_RECORDS.name(), hashMap);
        } catch (Exception e) {
            return hashMap;
        }
    }

    /* renamed from: a */
    public void setPickedEffectRecords(HashMap<String, Boolean> hashMap) {
        this.objectCache.put(ObjectCacheID.PICKED_EFFECT_RECORDS.name(), hashMap);
    }

    /* renamed from: q */
    public Map<String, FeedbackItem> getFeedback() {
        try {
            return (Map) this.objectCache.get(ObjectCacheID.FEEDBACK.name(), null);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public void setFeedback(Map<String, FeedbackItem> map) {
        this.objectCache.put(ObjectCacheID.FEEDBACK.name(), map);
    }

    /* renamed from: c */
    public void setMvPluginInstalledName(String str) {
        this.objectCache.put(ObjectCacheID.MV_PLUGIN_INSTALLED_NAME.name(), str);
    }

    /* renamed from: r */
    public String getMvPluginInstalledName() {
        try {
            return (String) this.objectCache.get(ObjectCacheID.MV_PLUGIN_INSTALLED_NAME.name(), "");
        } catch (Exception e) {
            return "";
        }
    }

    /* renamed from: a */
    public void setRecommendSkinItems(ArrayList<SkinItem> arrayList) {
        this.objectCache.put(ObjectCacheID.RECOMMEND_SKIN_ITEMS.name(), arrayList);
    }

    /* renamed from: s */
    public ArrayList<SkinItem> getRecommendSkinItems() {
        try {
            return (ArrayList) this.objectCache.get(ObjectCacheID.RECOMMEND_SKIN_ITEMS.name(), new ArrayList());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public void setRankSkinItems(ArrayList<SkinItem> arrayList) {
        this.objectCache.put(ObjectCacheID.RANK_SKIN_ITEMS.name(), arrayList);
    }

    /* renamed from: t */
    public ArrayList<SkinItem> getRankSkinItems() {
        try {
            return (ArrayList) this.objectCache.get(ObjectCacheID.RANK_SKIN_ITEMS.name(), new ArrayList());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    public void setLocalSkinItems(ArrayList<SkinItem> arrayList) {
        this.objectCache.put(ObjectCacheID.LOCAL_SKIN_ITEMS.name(), arrayList);
    }

    /* renamed from: u */
    public ArrayList<SkinItem> getLocalSkinItems() {
        try {
            return (ArrayList) this.objectCache.get(ObjectCacheID.LOCAL_SKIN_ITEMS.name(), new ArrayList());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: v */
    public void removeLocalSkinItems() {
        this.objectCache.syncMapLruCache(ObjectCacheID.LOCAL_SKIN_ITEMS.name());
    }

    /* renamed from: a */
    public void setInternalSkinCount(Integer num) {
        this.objectCache.put(ObjectCacheID.INTERNAL_SKIN_COUNT.name(), num);
    }

    /* renamed from: w */
    public Integer getInternalSkinCount() {
        try {
            return (Integer) this.objectCache.get(ObjectCacheID.INTERNAL_SKIN_COUNT.name(), new Integer(0));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    public void setBillboardCache(List<Billboards> list) {
        this.objectCache.put(ObjectCacheID.BILLBOARD_CACHE.name(), list);
    }

    /* renamed from: x */
    public List<Billboards> getBillboardCache() {
        try {
            return (List) this.objectCache.get(ObjectCacheID.BILLBOARD_CACHE.name(), null);
        } catch (Exception e) {
            return null;
        }
    }

    /* renamed from: y */
    public int getUnicomFlowTrial() {
        try {
            return ((Integer) this.objectCache.get(ObjectCacheID.UNICOM_FLOW_TRIAL.name(), 0)).intValue();
        } catch (Exception e) {
            return 0;
        }
    }

    /* renamed from: z */
    public int getUnicomFlowOpen() {
        try {
            return ((Integer) this.objectCache.get(ObjectCacheID.UNICOM_FLOW_OPEN.name(), 0)).intValue();
        } catch (Exception e) {
            return 0;
        }
    }

    /* renamed from: a */
    public void setUnicomFlowTrial(int i) {
        this.objectCache.put(ObjectCacheID.UNICOM_FLOW_TRIAL.name(), Integer.valueOf(i));
    }

    /* renamed from: b */
    public void setUnicomFlowOpen(int i) {
        this.objectCache.put(ObjectCacheID.UNICOM_FLOW_OPEN.name(), Integer.valueOf(i));
    }

    /* renamed from: d */
    public void setPhone(String str) {
        this.objectCache.put(ObjectCacheID.PHONE.name(), str);
    }

    /* renamed from: A */
    public String getPhone() {
        try {
            return (String) this.objectCache.get(ObjectCacheID.PHONE.name(), "");
        } catch (Exception e) {
            return "";
        }
    }

    /* renamed from: e */
    public void setToken(String str) {
        this.objectCache.put(ObjectCacheID.TOKEN.name(), str);
    }

    /* renamed from: f */
    public void setMattersAttention(String str) {
        this.objectCache.put(ObjectCacheID.MATTERS_ATTENTION.name(), str);
    }

    /* renamed from: g */
    public String getMattersAttention(String str) {
        try {
            String str2 = (String) this.objectCache.get(ObjectCacheID.MATTERS_ATTENTION.name(), str);
            return "".equals(str2) ? str : str2;
        } catch (Exception e) {
            return str;
        }
    }

    /* renamed from: c */
    public void setUnicomFlowPrice(int i) {
        this.objectCache.put(ObjectCacheID.UNICOM_FLOW_PRICE.name(), Integer.valueOf(i));
    }

    /* renamed from: d */
    public void setTrialDay(int i) {
        this.objectCache.put(ObjectCacheID.TRIAL_DAY.name(), Integer.valueOf(i));
    }

    /* renamed from: h */
    public void setUnicomFlowOpenTime(String str) {
        this.objectCache.put(ObjectCacheID.UNICOM_FLOW_OPEN_TIME.name(), str);
    }

    /* renamed from: B */
    public String getUnicomFlowOpenTime() {
        try {
            return (String) this.objectCache.get(ObjectCacheID.UNICOM_FLOW_OPEN_TIME.name(), "");
        } catch (Exception e) {
            return "";
        }
    }

    /* renamed from: i */
    public void setUnicomFlowTrialTime(String str) {
        this.objectCache.put(ObjectCacheID.UNICOM_FLOW_TRIAL_TIME.name(), str);
    }

    /* renamed from: j */
    public void setUnicomFlowUnsubscribeTime(String str) {
        this.objectCache.put(ObjectCacheID.UNICOM_FLOW_UNSUBSCRIBE_TIME.name(), str);
    }

    /* renamed from: C */
    public String getUnicomFlowUnsubscribeTime() {
        try {
            return (String) this.objectCache.get(ObjectCacheID.UNICOM_FLOW_UNSUBSCRIBE_TIME.name(), "");
        } catch (Exception e) {
            return "";
        }
    }

    /* renamed from: a */
    public void setUnicomFlowBeginMonthDialog(boolean z) {
        this.objectCache.put(ObjectCacheID.UNICOM_FLOW_BEGIN_MONTH_DIALOG.name(), Boolean.valueOf(z));
    }

    /* renamed from: D */
    public boolean isUnicomFlowBeginMonthDialog() {
        try {
            return ((Boolean) this.objectCache.get(ObjectCacheID.UNICOM_FLOW_BEGIN_MONTH_DIALOG.name(), true)).booleanValue();
        } catch (Exception e) {
            return true;
        }
    }

    /* renamed from: a */
    public void setUnicomFlowBeginMonthDialogDate(Date date) {
        this.objectCache.put(ObjectCacheID.UNICOM_FLOW_BEGIN_MONTH_DIALOG_DATE.name(), date);
    }

    /* renamed from: b */
    public Date getUnicomFlowBeginMonthDialogDate(Date date) {
        try {
            return (Date) this.objectCache.get(ObjectCacheID.UNICOM_FLOW_BEGIN_MONTH_DIALOG_DATE.name(), date);
        } catch (Exception e) {
            return date;
        }
    }

    /* renamed from: b */
    public void setUnicomFlowIsPopupDialog(boolean z) {
        this.objectCache.put(ObjectCacheID.UNICOM_FLOW_IS_POPUP_DIALOG.name(), Boolean.valueOf(z));
    }

    /* renamed from: E */
    public boolean isUnicomFlowIsPopupDialog() {
        try {
            return ((Boolean) this.objectCache.get(ObjectCacheID.UNICOM_FLOW_IS_POPUP_DIALOG.name(), true)).booleanValue();
        } catch (Exception e) {
            return true;
        }
    }

    /* renamed from: c */
    public void setUnicomFlow30mDialog(boolean z) {
        this.objectCache.put(ObjectCacheID.UNICOM_FLOW_30M_DIALOG.name(), Boolean.valueOf(z));
    }

    /* renamed from: F */
    public boolean isUnicomFlow30mDialog() {
        try {
            return ((Boolean) this.objectCache.get(ObjectCacheID.UNICOM_FLOW_30M_DIALOG.name(), true)).booleanValue();
        } catch (Exception e) {
            return true;
        }
    }

    /* renamed from: c */
    public void setUnicomFlowIsPopupDialogDate(Date date) {
        this.objectCache.put(ObjectCacheID.UNICOM_FLOW_IS_POPUP_DIALOG_DATE.name(), date);
    }

    /* renamed from: G */
    public Date getUnicomFlowIsPopupDialogDate() {
        try {
            return (Date) this.objectCache.get(ObjectCacheID.UNICOM_FLOW_IS_POPUP_DIALOG_DATE.name(), new Date());
        } catch (Exception e) {
            return new Date();
        }
    }

    /* renamed from: d */
    public void setUnicomFlowEnable(boolean z) {
        this.objectCache.put(ObjectCacheID.UNICOM_FLOW_ENABLE.name(), Boolean.valueOf(z));
    }

    /* renamed from: H */
    public boolean isUnicomFlowEnable() {
        try {
            return ((Boolean) this.objectCache.get(ObjectCacheID.UNICOM_FLOW_ENABLE.name(), true)).booleanValue();
        } catch (Exception e) {
            return false;
        }
    }

    /* renamed from: e */
    public void setUnicomFlowUsable(boolean z) {
        this.objectCache.put(ObjectCacheID.UNICOM_FLOW_USABLE.name(), Boolean.valueOf(z));
    }

    /* renamed from: I */
    public boolean isUnicomFlowUsable() {
        try {
            return ((Boolean) this.objectCache.get(ObjectCacheID.UNICOM_FLOW_USABLE.name(), true)).booleanValue();
        } catch (Exception e) {
            return false;
        }
    }

    /* renamed from: f */
    public void setUnicomFlowTrialEnable(boolean z) {
        this.objectCache.put(ObjectCacheID.UNICOM_FLOW_TRIAL_ENABLE.name(), Boolean.valueOf(z));
    }

    /* renamed from: J */
    public boolean isUnicomFlowTrialEnable() {
        try {
            return ((Boolean) this.objectCache.get(ObjectCacheID.UNICOM_FLOW_TRIAL_ENABLE.name(), false)).booleanValue();
        } catch (Exception e) {
            return false;
        }
    }

    /* renamed from: b */
    public void setUnicomGprsTotalFlow(long j) {
        this.objectCache.put(ObjectCacheID.UNICOM_GPRS_TOTAL_FLOW.name(), Long.valueOf(j));
    }

    /* renamed from: K */
    public long getUnicomGprsTotalFlow() {
        try {
            return ((Long) this.objectCache.get(ObjectCacheID.UNICOM_GPRS_TOTAL_FLOW.name(), 0L)).longValue();
        } catch (Exception e) {
            return 0L;
        }
    }

    /* renamed from: c */
    public void setUnicomProxyTotalFlow(long j) {
        this.objectCache.put(ObjectCacheID.UNICOM_PROXY_TOTAL_FLOW.name(), Long.valueOf(j));
    }

    /* renamed from: L */
    public long getUnicomProxyTotalFlow() {
        try {
            return ((Long) this.objectCache.get(ObjectCacheID.UNICOM_PROXY_TOTAL_FLOW.name(), 0L)).longValue();
        } catch (Exception e) {
            return 0L;
        }
    }

    /* renamed from: g */
    public void setShowMyFragmentUnicom(boolean z) {
        this.objectCache.put(ObjectCacheID.IS_SHOW_MY_FRAGMENT_UNICOM.name(), Boolean.valueOf(z));
    }

    /* renamed from: M */
    public boolean isShowMyFragmentUnicom() {
        try {
            return ((Boolean) this.objectCache.get(ObjectCacheID.IS_SHOW_MY_FRAGMENT_UNICOM.name(), true)).booleanValue();
        } catch (Exception e) {
            return true;
        }
    }

    /* renamed from: d */
    public void setLocalFavMediaIdList(List<String> list) {
        this.objectCache.put(ObjectCacheID.LOCAL_FAV_MEDIA_ID_LIST.name(), (Object) list, false);
    }

    /* renamed from: N */
    public MediaItem getCurrentPlayMediaItem() {
        try {
            MediaItem mediaItem = (MediaItem) this.objectCache.get(ObjectCacheID.CURRENT_PLAYING_MEDIAITEM.name(), MediaItem.MEDIA_ITEM_NULL, false);
            if (mediaItem.isOnline()) {
                mediaItem.setFav(MediaItemUtils.isFavorite(mediaItem));
                return mediaItem;
            }
            return mediaItem;
        } catch (Exception e) {
            e.printStackTrace();
            return MediaItem.MEDIA_ITEM_NULL;
        }
    }

    /* renamed from: c */
    public void setCurrentPlayingMediaitem(MediaItem mediaItem) {
        this.objectCache.put(ObjectCacheID.CURRENT_PLAYING_MEDIAITEM.name(), (Object) mediaItem, false);
    }

    /* renamed from: O */
    public List<String> getOnlineFavMediaIdList() {
        try {
            return (List) this.objectCache.get(ObjectCacheID.ONLINE_FAV_MEDIA_ID_LIST.name(), new ArrayList(), false);
        } catch (Exception e) {
            return new ArrayList();
        }
    }

    /* renamed from: k */
    public void setUnicomImsi(String str) {
        this.objectCache.put(ObjectCacheID.UNICOM_IMSI.name(), str);
    }

    /* renamed from: P */
    public String getUnicomImsi() {
        try {
            return (String) this.objectCache.get(ObjectCacheID.UNICOM_IMSI.name(), "");
        } catch (Exception e) {
            return "";
        }
    }

    /* renamed from: l */
    public void setUnicomServerTime(String str) {
        this.objectCache.put(ObjectCacheID.UNICOM_SERVER_TIME.name(), str);
    }

    /* renamed from: Q */
    public String getUnicomServerTime() {
        try {
            return (String) this.objectCache.get(ObjectCacheID.UNICOM_SERVER_TIME.name(), "");
        } catch (Exception e) {
            return "";
        }
    }

    /* renamed from: e */
    public void setOnlineFavMediaIdList(List<String> list) {
        this.objectCache.put(ObjectCacheID.ONLINE_FAV_MEDIA_ID_LIST.name(), (Object) list, false);
    }

    /* renamed from: R */
    public void removeOnlineFavMediaIdList() {
        this.objectCache.syncMapLruCache(ObjectCacheID.ONLINE_FAV_MEDIA_ID_LIST.name());
    }

    /* renamed from: S */
    public List<String> getLocalFavMediaIdList() {
        try {
            return (List) this.objectCache.get(ObjectCacheID.LOCAL_FAV_MEDIA_ID_LIST.name(), new ArrayList(), false);
        } catch (Exception e) {
            return new ArrayList();
        }
    }
}
