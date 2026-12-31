package com.sds.android.ttpod.component.p084a;

import com.sds.android.cloudapi.ttpod.data.VIPPolicy;
import com.sds.android.ttpod.R;

/* renamed from: com.sds.android.ttpod.component.a.b */
/* loaded from: classes.dex */
public class EffectLevelItemHelper {

    /* renamed from: a */
    private static final EffectLevelItem CONST_EFFECT_LEVEL_ITEM = new EffectLevelItem("普通音效达人", R.drawable.img_effect_level_normal, 0, 999);

    /* renamed from: b */
    private static final EffectLevelItem CONST_EFFECT_LEVEL_ITEM2 = new EffectLevelItem("初级音效达人", R.drawable.img_effect_level_junior, 1000, 1999);

    /* renamed from: c */
    private static final EffectLevelItem CONST_EFFECT_LEVEL_ITEM3 = new EffectLevelItem("高级音效达人", R.drawable.img_effect_level_senior, 2000, 4999);

    /* renamed from: d */
    private static final EffectLevelItem CONST_EFFECT_LEVEL_ITEM4 = new EffectLevelItem("资深音效达人", R.drawable.img_effect_level_professional, 5000, 9999);

    /* renamed from: e */
    private static final EffectLevelItem CONST_EFFECT_LEVEL_ITEM5 = new EffectLevelItem("音效发烧友", R.drawable.img_effect_level_fancier, 10000, VIPPolicy.Entry.MAX_LIMIT);

    /* renamed from: a */
    public static EffectLevelItem getEffectLevelItem(int i) {
        if (i < 1000) {
            return CONST_EFFECT_LEVEL_ITEM;
        }
        if (i < 2000) {
            return CONST_EFFECT_LEVEL_ITEM2;
        }
        if (i < 5000) {
            return CONST_EFFECT_LEVEL_ITEM3;
        }
        if (i < 10000) {
            return CONST_EFFECT_LEVEL_ITEM4;
        }
        return CONST_EFFECT_LEVEL_ITEM5;
    }
}
