package com.sds.android.ttpod.utils;

import android.util.SparseArray;
import com.sds.android.cloudapi.ttpod.data.RecommendData;
import com.sds.android.cloudapi.ttpod.result.CirclePosterListResult;
import com.sds.android.cloudapi.ttpod.result.FindSongHandpickResult;
import com.sds.android.cloudapi.ttpod.result.FindSongHotListResultNew;
import com.sds.android.cloudapi.ttpod.result.OperationZoneResult;
import com.sds.android.cloudapi.ttpod.result.StyleDataListResult;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import java.util.ArrayList;

/* renamed from: com.sds.android.ttpod.a.j */
/* loaded from: classes.dex */
public class FindSongConfig {

    /* compiled from: FindSongConfig.java */
    /* renamed from: com.sds.android.ttpod.a.j$a */
    /* loaded from: classes.dex */
    public static class GridConfig {

        /* renamed from: a */
        public static final SparseArray<String> WEEK_DAY_NAMES = new SparseArray<>();

        /* renamed from: a */
        public static int getMaxTitleChars(int i) {
            return (int) (getColumnWidth(i) / getTitleTextSize(i));
        }

        /* renamed from: b */
        public static int getColumnWidth(int i) {
            return ((DisplayUtils.getWidth() - ((i - 1) * DisplayUtils.dp2px(8))) - (DisplayUtils.dp2px(8) * 2)) / i;
        }

        /* renamed from: a */
        public static int calculateGridHeight(int i, int i2, String str, ArrayList<RecommendData> arrayList) {
            int m7229a;
            if (arrayList == null) {
                return 0;
            }
            int getColumnWidth = getColumnWidth(i2);
            int i3 = i2 == 1 ? getColumnWidth / 2 : getColumnWidth;
            int ceil = (int) Math.ceil(i / i2);
            if (!str.equals("song_list")) {
                m7229a = (i3 * ceil) + (DisplayUtils.dp2px(0) * (ceil - 1)) + DisplayUtils.dp2px(8);
            } else {
                int i4 = 0;
                int i5 = 0;
                while (i4 < arrayList.size()) {
                    int i6 = i4;
                    while (true) {
                        if (i6 < i4 + i2 && i6 < arrayList.size()) {
                            RecommendData recommendData = arrayList.get(i6);
                            if (recommendData == null || recommendData.getName() == null || arrayList.get(i6).getName().length() <= getMaxTitleChars(i2)) {
                                i6++;
                            } else {
                                i5++;
                                break;
                            }
                        }
                    }
                    i4 += i2;
                }
                m7229a = (DisplayUtils.dp2px(48) * i5) + ((ceil - i5) * DisplayUtils.dp2px(30)) + (i3 * ceil) + (DisplayUtils.dp2px(0) * (ceil - 1));
            }
            return m7229a;
        }

        /* renamed from: c */
        public static int getColumnCount(int i) {
            if (i == 3) {
                return 1;
            }
            if (i == 4) {
                return 2;
            }
            if (i != 5) {
                return i == 6 ? 4 : 0;
            }
            return 3;
        }

        /* renamed from: d */
        public static float getTitleTextSize(int i) {
            return DisplayUtils.dp2px(15) - (i * 1.5f);
        }

        static {
            WEEK_DAY_NAMES.put(2, "星期一");
            WEEK_DAY_NAMES.put(3, "星期二");
            WEEK_DAY_NAMES.put(4, "星期三");
            WEEK_DAY_NAMES.put(5, "星期四");
            WEEK_DAY_NAMES.put(6, "星期五");
            WEEK_DAY_NAMES.put(7, "星期六");
            WEEK_DAY_NAMES.put(1, "星期日");
        }
    }

    /* compiled from: FindSongConfig.java */
    /* renamed from: com.sds.android.ttpod.a.j$b */
    /* loaded from: classes.dex */
    public static class ListConfig {
        /* renamed from: a */
        public static int calculateListHeight(int i) {
            return ((DisplayUtils.dp2px(75) + 1 + 8) * i) + 1;
        }
    }

    /* compiled from: FindSongConfig.java */
    /* renamed from: com.sds.android.ttpod.a.j$c */
    /* loaded from: classes.dex */
    public static class TagDrawableConfig {
        /* renamed from: a */
        public static int getTagDrawableResId(int i) {
            if (i == 0) {
                return R.drawable.img_tag_exclusive_plan;
            }
            if (i == 2) {
                return R.drawable.img_tag_exclusive_publish;
            }
            if (i == 4) {
                return R.drawable.img_tag_hot_activity;
            }
            if (i == 1) {
                return R.drawable.img_tag_new_song_publish;
            }
            if (i == 3) {
                return R.drawable.img_tag_satellite_program;
            }
            if (i == 5) {
                return R.drawable.img_tag_song_list_recommand;
            }
            return R.drawable.img_tag_voice_program;
        }
    }

    /* compiled from: FindSongConfig.java */
    /* renamed from: com.sds.android.ttpod.a.j$d */
    /* loaded from: classes.dex */
    public static class ResultTypeConfig {
        /* renamed from: a */
        public static String getResultType(StyleDataListResult styleDataListResult) {
            if (styleDataListResult instanceof CirclePosterListResult) {
                return "circle_poster";
            }
            if (styleDataListResult instanceof FindSongHandpickResult) {
                return "hand_pick";
            }
            if (styleDataListResult instanceof OperationZoneResult) {
                return "operation_zone";
            }
            if (styleDataListResult instanceof FindSongHotListResultNew) {
                return "song_list";
            }
            throw new IllegalArgumentException("not support result " + styleDataListResult);
        }
    }
}
