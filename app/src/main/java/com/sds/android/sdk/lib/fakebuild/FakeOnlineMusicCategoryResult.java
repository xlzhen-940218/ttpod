package com.sds.android.sdk.lib.fakebuild;

import com.sds.android.cloudapi.ttpod.result.OnlineMusicCategoryResult;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class FakeOnlineMusicCategoryResult extends BaseFakeResult<OnlineMusicCategoryResult> {

    private static final String[][] CATEGORIES = {
            {"1", "华语流行", "周杰伦", "24"},
            {"2", "粤语经典", "陈奕迅", "18"},
            {"3", "欧美金曲", "Taylor Swift", "20"},
            {"4", "日韩潮流", "久石让", "15"},
            {"5", "民谣", "赵雷", "16"},
            {"6", "摇滚", "五月天", "14"},
            {"7", "轻音乐", "班得瑞", "12"},
            {"8", "治愈", "毛不易", "18"},
            {"9", "运动", "邓紫棋", "16"},
            {"10", "睡前", "梁静茹", "12"},
            {"11", "咖啡馆", "小野丽莎", "10"},
            {"12", "校园", "许嵩", "15"}
    };

    @Override
    public OnlineMusicCategoryResult build() {
        OnlineMusicCategoryResult result = new OnlineMusicCategoryResult();
        result.setCode(1);
        result.setmTTL(60 * 1000);
        ArrayList<OnlineMusicCategoryResult.CategoryData> list = new ArrayList<>();
        for (String[] row : CATEGORIES) {
            OnlineMusicCategoryResult.CategoryData cat = new OnlineMusicCategoryResult.CategoryData();
            cat.setmId(Long.parseLong(row[0]));
            cat.setmName(row[1]);
            cat.setmCount(Integer.parseInt(row[3]));
            list.add(cat);
        }
        result.setmCategoryList(list);
        result.setmPages(1);
        result.setmRows(3);
        return result;
    }

    public static String getKeywordForCategoryId(long id) {
        for (String[] row : CATEGORIES) {
            if (Long.parseLong(row[0]) == id) {
                return row[2];
            }
        }
        return "华语流行";
    }

    public static String buildSubCategoryJson(long categoryId) {
        String catName = "华语流行";
        String keyword = "周杰伦";
        for (String[] row : CATEGORIES) {
            if (Long.parseLong(row[0]) == categoryId) {
                catName = row[1];
                keyword = row[2];
                break;
            }
        }
        List<OnlineMusicBridge.TrackInfo> tracks = OnlineMusicBridge.searchTracks(keyword, 6);
        try {
            JSONObject root = new JSONObject();
            root.put("code", 1);
            root.put("pages", 1);
            root.put("rows", Math.max(1, tracks.size()));
            JSONArray arr = new JSONArray();
            if (tracks.isEmpty()) {
                JSONObject item = new JSONObject();
                item.put("_id", 3000 + categoryId);
                item.put("name", catName + "精选");
                item.put("count", 20);
                item.put("pic_url", "");
                item.put("large_pic_url", "");
                item.put("desc", catName + "热门歌曲合集");
                arr.put(item);
            } else {
                for (int i = 0; i < tracks.size(); i++) {
                    OnlineMusicBridge.TrackInfo t = tracks.get(i);
                    JSONObject item = new JSONObject();
                    item.put("_id", 3000 + categoryId * 10 + i);
                    item.put("name", t.albumName != null && !t.albumName.isEmpty() ? t.albumName : (catName + " · " + t.artistName));
                    item.put("count", 15 + i);
                    item.put("pic_url", t.artworkUrl != null ? t.artworkUrl : "");
                    item.put("large_pic_url", t.artworkUrl != null ? t.artworkUrl : "");
                    item.put("desc", t.artistName + " - " + t.songName);
                    arr.put(item);
                }
            }
            root.put("data", arr);
            return root.toString();
        } catch (JSONException e) {
            return "{\"code\":1,\"pages\":1,\"rows\":0,\"data\":[]}";
        }
    }
}
