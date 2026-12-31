package com.sds.android.ttpod.activities.setting;

import android.graphics.drawable.Drawable;
import com.sds.android.ttpod.component.p085b.ActionItem;

/* renamed from: com.sds.android.ttpod.activities.setting.c */
/* loaded from: classes.dex */
public class SettingItem extends ActionItem {

    /* renamed from: a */
    private boolean isEnabled3;

    /* renamed from: b */
    private Drawable drawable2;

    /* renamed from: c */
    private int stateValue5;

    public SettingItem(int i, int i2, int i3, int i4, int i5) {
        super(i, i2, i3);
        this.isEnabled3 = true;
        getT2(i4);
        if (i5 != 0) {
            this.drawable2 = getResourcesValue().getDrawable(i5);
        }
    }

    public SettingItem(int i, int i2, int i3, int i4, int i5, boolean z) {
        super(i, 0, i3, i2);
        this.isEnabled3 = true;
        getT2(i4);
        this.stateValue5 = i5;
    }

    public SettingItem(int i, int i2, int i3, CharSequence charSequence, int i4) {
        super(i, i2, i3);
        this.isEnabled3 = true;
        if (i4 != 0) {
            this.drawable2 = getResourcesValue().getDrawable(i4);
        }
        getT4(charSequence);
    }

    public SettingItem(int i, int i2, int i3, CharSequence charSequence, int i4, boolean z) {
        super(i, 0, i3, i2);
        this.isEnabled3 = true;
        getT4(charSequence);
        this.stateValue5 = i4;
    }

    /* renamed from: a */
    public Drawable getDrawable2() {
        return this.drawable2;
    }

    /* renamed from: a */
    public void setDrawable2(Drawable drawable) {
        this.drawable2 = drawable;
    }

    /* renamed from: b */
    public int getStateValue5() {
        return this.stateValue5;
    }

    /* renamed from: c */
    public boolean isEnabled3() {
        return this.isEnabled3;
    }
}
