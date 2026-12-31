package com.sds.android.sdk.lib.fakebuild;

import com.sds.android.cloudapi.ttpod.data.FindSongHotListData;
import com.sds.android.cloudapi.ttpod.data.FindSongModuleData;
import com.sds.android.cloudapi.ttpod.data.ForwardAction;
import com.sds.android.cloudapi.ttpod.data.RecommendData;
import com.sds.android.cloudapi.ttpod.result.FindSongHotListResultNew;
import com.sds.android.cloudapi.ttpod.result.FindSongModuleResult;
import com.sds.android.cloudapi.ttpod.result.OperationZoneResult;

import java.util.ArrayList;
import java.util.List;

/**
 * Populates the Home ONLINE tab (FindSongFragment) with live banners and curated playlists
 * backed by OnlineMusicBridge (iTunes Search API).
 */
public class FakeFindSongModuleResult extends BaseFakeResult<FindSongModuleResult> {

    private static final String[][] BANNERS = {
            {"1001", "周杰伦", "华语经典精选"},
            {"1002", "林俊杰", "行走的CD必听榜"},
            {"1003", "邓紫棋", "实力唱将热歌"},
            {"1004", "陈奕迅", "粤语金曲精选"},
            {"1005", "薛之谦", "人气情歌合集"}
    };

    private static final String[][] HOT_PLAYLISTS = {
            {"2001", "华语经典", "编辑精选", "周杰伦", "98500"},
            {"2002", "流行热歌", "热歌速递", "林俊杰", "87200"},
            {"2003", "粤语金曲", "港乐回忆", "陈奕迅", "76400"},
            {"2004", "治愈轻音乐", "每日推荐", "久石让", "65100"},
            {"2005", "欧美金曲", "全球流行", "Taylor Swift", "92300"},
            {"2006", "深夜民谣", "民谣电台", "赵雷", "54800"}
    };

    @Override
    public FindSongModuleResult build() {
        FindSongModuleResult result = new FindSongModuleResult();
        result.setCode(1);
        result.setMessage("Success");
        result.setData(getFindSongModuleData());
        result.setmTTL(60 * 1000);
        return result;
    }

    private FindSongModuleData getFindSongModuleData() {
        FindSongModuleData data = new FindSongModuleData();
        data.setmBanners(getOperationZone());
        data.setmSongLists(getFindSongHotList());
        return data;
    }

    private ArrayList<OperationZoneResult> getOperationZone() {
        ArrayList<OperationZoneResult> zones = new ArrayList<>();
        ArrayList<RecommendData> bannerItems = new ArrayList<>();
        for (int i = 0; i < BANNERS.length; i++) {
            long id = Long.parseLong(BANNERS[i][0]);
            String artist = BANNERS[i][1];
            String desc = BANNERS[i][2];
            String picUrl = fetchArtworkForKeyword(artist);

            RecommendData item = new RecommendData();
            item.setmId(id);
            item.setmName(artist + " · " + desc);
            item.setmDesc(desc);
            item.setmPicUrl(picUrl);
            item.setmTag(1);

            ForwardAction action = new ForwardAction();
            action.setmType(4); // FORWARD_CATEGORY_DETAIL -> SubSongCategoryDetailFragment
            action.setmValue(String.valueOf(id));
            item.setmForwardAction(action);
            bannerItems.add(item);
        }

        OperationZoneResult zone = new OperationZoneResult();
        zone.setCode(1);
        zone.setId(100L);
        zone.setOrder(0);
        zone.setStyle(1); // Style 1 -> FindSongBannerFragment
        zone.setName("焦点推荐");
        zone.setDataList(bannerItems);
        zones.add(zone);
        return zones;
    }

    private ArrayList<FindSongHotListResultNew> getFindSongHotList() {
        ArrayList<FindSongHotListResultNew> lists = new ArrayList<>();
        ArrayList<FindSongHotListData> gridItems = new ArrayList<>();
        for (String[] row : HOT_PLAYLISTS) {
            long id = Long.parseLong(row[0]);
            String title = row[1];
            String author = row[2];
            String keyword = row[3];
            long listenCount = Long.parseLong(row[4]);
            String picUrl = fetchArtworkForKeyword(keyword);

            FindSongHotListData item = new FindSongHotListData();
            item.setmId(id);
            item.setmName(title);
            item.setmDesc(title + " · " + author);
            item.setmPicUrl(picUrl);
            item.setmAuthor(author);
            item.setmListenCount(listenCount);
            item.setmRecommentType(1);
            item.setmRecommentAlgorithm(1);

            ForwardAction action = new ForwardAction();
            action.setmType(4); // FORWARD_CATEGORY_DETAIL -> SubSongCategoryDetailFragment
            action.setmValue(String.valueOf(id));
            item.setmForwardAction(action);
            gridItems.add(item);
        }

        FindSongHotListResultNew gridSection = new FindSongHotListResultNew();
        gridSection.setCode(1);
        gridSection.setId(200L);
        gridSection.setOrder(1);
        gridSection.setStyle(5); // Style 5 -> FindSongGridViewFragment (3 columns)
        gridSection.setName("精选歌单");
        gridSection.setDataList(gridItems);
        lists.add(gridSection);
        return lists;
    }

    private String fetchArtworkForKeyword(String keyword) {
        return OnlineMusicBridge.fetchCoverUrl(keyword);
    }

    public static String getKeywordForId(long id) {
        for (String[] row : BANNERS) {
            if (Long.parseLong(row[0]) == id) {
                return row[1];
            }
        }
        for (String[] row : HOT_PLAYLISTS) {
            if (Long.parseLong(row[0]) == id) {
                return row[3];
            }
        }
        return null;
    }

    public static String buildChannelListJson() {
        try {
            org.json.JSONObject root = new org.json.JSONObject();
            root.put("code", 1);
            root.put("message", "ok");
            org.json.JSONArray data = new org.json.JSONArray();
            for (String[] row : BANNERS) {
                long id = Long.parseLong(row[0]);
                String pic = OnlineMusicBridge.fetchCoverUrl(row[1]);
                org.json.JSONObject ch = new org.json.JSONObject();
                ch.put("songlist_id", (int) id);
                ch.put("songlist_name", row[1] + " · " + row[2]);
                ch.put("parentname", "焦点推荐");
                ch.put("details", row[2]);
                ch.put("quantity", 20);
                ch.put("large_pic_url", pic);
                ch.put("small_pic_url", pic);
                ch.put("pic_url_240_200", pic);
                data.put(ch);
            }
            for (String[] row : HOT_PLAYLISTS) {
                long id = Long.parseLong(row[0]);
                String pic = OnlineMusicBridge.fetchCoverUrl(row[3]);
                org.json.JSONObject ch = new org.json.JSONObject();
                ch.put("songlist_id", (int) id);
                ch.put("songlist_name", row[1]);
                ch.put("parentname", row[2]);
                ch.put("details", row[1] + " · " + row[2]);
                ch.put("quantity", 20);
                ch.put("large_pic_url", pic);
                ch.put("small_pic_url", pic);
                ch.put("pic_url_240_200", pic);
                data.put(ch);
            }
            root.put("data", data);
            return root.toString();
        } catch (org.json.JSONException e) {
            return "{\"code\":1,\"data\":[]}";
        }
    }
}
