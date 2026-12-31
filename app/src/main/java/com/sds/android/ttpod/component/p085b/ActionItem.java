package com.sds.android.ttpod.component.p085b;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.sds.android.cloudapi.ttpod.data.ISongListItem;
import com.sds.android.ttpod.framework.base.BaseApplication;

/* renamed from: com.sds.android.ttpod.component.b.a */
/* loaded from: classes.dex */
public class ActionItem implements ISongListItem {

    /* renamed from: a */
    private int stateValue;

    /* renamed from: b */
    private int stateValue2;

    /* renamed from: c */
    private CharSequence text;

    /* renamed from: d */
    private CharSequence name;

    /* renamed from: e */
    private Drawable drawable;

    /* renamed from: f */
    private Object data;

    /* renamed from: g */
    private int stateValue3;

    /* renamed from: h */
    private int stateValue4;

    /* renamed from: i */
    private StateType2 stateType2;

    /* renamed from: j */
    private Resources resources;

    /* compiled from: ActionItem.java */
    /* renamed from: com.sds.android.ttpod.component.b.a$a */
    /* loaded from: classes.dex */
    public enum StateType2 {
        NO_ICON,
        LEFT_ICON,
        RIGHT_ICON,
        TITLE_ICON
    }

    /* compiled from: ActionItem.java */
    /* renamed from: com.sds.android.ttpod.component.b.a$b */
    /* loaded from: classes.dex */
    public interface ActionCallback {
        /* renamed from: a */
        void savePreferenceValue5(ActionItem actionItem, int i);
    }

    public ActionItem(int i, int i2, int i3) {
        this.stateType2 = StateType2.LEFT_ICON;
        this.resources = BaseApplication.getApplication().getResources();
        this.stateValue = i;
        if (i2 != 0) {
            this.stateValue2 = i2;
            this.drawable = this.resources.getDrawable(i2);
        }
        if (i3 != 0) {
            this.name = this.resources.getText(i3, "");
        }
    }

    public ActionItem(int i, int i2, int i3, int i4) {
        this(i, i2, i3);
        this.stateValue4 = i4;
    }

    public ActionItem(int i, Drawable drawable, int i2) {
        this.stateType2 = StateType2.LEFT_ICON;
        this.resources = BaseApplication.getApplication().getResources();
        this.stateValue = i;
        this.drawable = drawable;
        if (i2 != 0) {
            this.name = getResourcesValue().getText(i2);
        }
    }

    public ActionItem(int i, int i2, CharSequence charSequence) {
        this.stateType2 = StateType2.LEFT_ICON;
        this.resources = BaseApplication.getApplication().getResources();
        this.stateValue = i;
        this.name = charSequence;
        if (i2 != 0) {
            this.drawable = getResourcesValue().getDrawable(i2);
        }
    }

    public ActionItem(int i, int i2, CharSequence charSequence, CharSequence charSequence2) {
        this(i, i2, charSequence);
        this.text = charSequence2;
    }

    /* renamed from: d */
    public CharSequence getNameValue() {
        return this.name;
    }

    /* renamed from: e */
    public int getStateValue() {
        return this.stateValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public <T extends ActionItem> T getT3(Object obj) {
        this.data = obj;
        return (T) this;
    }

    /* renamed from: f */
    public Object getDataValue() {
        return this.data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public <T extends ActionItem> T getT(Drawable drawable) {
        this.drawable = drawable;
        return (T) this;
    }

    @Override // com.sds.android.cloudapi.ttpod.data.ISongListItem
    public CharSequence getTitleName() {
        return this.name;
    }

    @Override // com.sds.android.cloudapi.ttpod.data.ISongListItem
    public CharSequence getSubtitleName() {
        return this.text;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public <T extends ActionItem> T getT5(int i) {
        this.stateValue4 = i;
        return (T)  this;
    }

    @Override // com.sds.android.cloudapi.ttpod.data.ISongListItem
    public int getIconResourceId() {
        return this.stateValue2;
    }

    @Override // com.sds.android.cloudapi.ttpod.data.ISongListItem
    public Drawable getIcon() {
        return this.drawable;
    }

    @Override // com.sds.android.cloudapi.ttpod.data.ISongListItem
    public int getSubItemCount() {
        return this.stateValue3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public <T extends ActionItem> T getT2(int i) {
        if (i != 0) {
            this.text = getResourcesValue().getText(i);
        }
        return (T) this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public <T extends ActionItem> T getT4(CharSequence charSequence) {
        this.text = charSequence;
        return (T) this;
    }

    /* renamed from: g */
    public CharSequence getTextValue() {
        return this.text;
    }

    /* renamed from: h */
    public Resources getResourcesValue() {
        return this.resources;
    }

    /* renamed from: i */
    public int getStateValue4() {
        return this.stateValue4;
    }

    /* renamed from: j */
    public StateType2 getStateType2() {
        return this.stateType2;
    }

    /* renamed from: a */
    public void setStateType2(StateType2 enumC1134a) {
        this.stateType2 = enumC1134a;
    }

    public String toString() {
        return this.name.toString();
    }
}
