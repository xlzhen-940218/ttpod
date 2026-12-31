package com.sds.android.ttpod.adapter.p072d;

import android.app.Activity;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.widget.BaseAdapter;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.mediastore.PinyinUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/* renamed from: com.sds.android.ttpod.adapter.d.a */
/* loaded from: classes.dex */
public abstract class BaseSearchAdapter extends BaseAdapter {

    /* renamed from: c */
    protected static String text;

    /* renamed from: d */
    protected static String text2;

    /* renamed from: e */
    protected static ForegroundColorSpan foregroundColorSpan;

    /* renamed from: b */
    protected Activity activity;

    /* renamed from: f */
    protected List<ActionCallback> interfaceC0967aList = new ArrayList();

    /* renamed from: g */
    protected List<ActionCallback> interfaceC0967aList2 = new ArrayList();

    /* renamed from: h */
    protected List<ActionCallback> interfaceC0967aList3 = new ArrayList();

    /* compiled from: BaseSearchAdapter.java */
    /* renamed from: com.sds.android.ttpod.adapter.d.a$a */
    /* loaded from: classes.dex */
    public interface ActionCallback {
        /* renamed from: c */
        int[] getIntArray2();
    }

    public BaseSearchAdapter(Activity activity) {
        this.activity = activity;
        foregroundColorSpan = new ForegroundColorSpan(this.activity.getResources().getColor(R.color.text_search_highlight_color));
    }

    /* renamed from: a */
    public void refreshListData2(ActionCallback interfaceC0967a) {
        this.interfaceC0967aList.remove(interfaceC0967a);
        this.interfaceC0967aList3.remove(interfaceC0967a);
        notifyDataSetChanged();
    }

    /* renamed from: a */
    public void refreshListData12(MediaItem mediaItem) {
    }

    /* renamed from: e */
    public void refreshListData() {
        text = "";
        text2 = "";
        this.interfaceC0967aList3 = this.interfaceC0967aList;
        notifyDataSetChanged();
    }

    /* renamed from: a */
    public int computeValue2(String str) {
        if (this.interfaceC0967aList == null) {
            return 0;
        }
        text = text2;
        text2 = str;
        if (TextUtils.isEmpty(str)) {
            this.interfaceC0967aList3.clear();
        } else if (text2.length() > (text != null ? text.length() : 0) && this.interfaceC0967aList3 == this.interfaceC0967aList2) {
            for (int size = this.interfaceC0967aList3.size() - 1; size >= 0; size--) {
                if (this.interfaceC0967aList3.get(size).getIntArray2() == null) {
                    this.interfaceC0967aList3.remove(size);
                }
            }
        } else {
            this.interfaceC0967aList3 = this.interfaceC0967aList2;
            this.interfaceC0967aList3.clear();
            for (ActionCallback interfaceC0967a : this.interfaceC0967aList) {
                if (interfaceC0967a.getIntArray2() != null) {
                    this.interfaceC0967aList3.add(interfaceC0967a);
                }
            }
        }
        notifyDataSetChanged();
        return this.interfaceC0967aList3.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BaseSearchAdapter.java */
    /* renamed from: com.sds.android.ttpod.adapter.d.a$b */
    /* loaded from: classes.dex */
    public class ItemHolder {

        /* renamed from: b */
        private int stateValue;

        /* renamed from: c */
        private int stateValue2;

        /* renamed from: d */
        private int stateValue3;

        public ItemHolder(int i, int i2, int i3) {
            this.stateValue = i;
            this.stateValue2 = i2;
            this.stateValue3 = i3;
        }
    }

    /* renamed from: a */
    private boolean checkCondition(char[] cArr, char[] cArr2, int i) {
        int i2 = 1;
        for (int i3 = i + 1; i2 < cArr.length && i3 < cArr2.length; i3++) {
            if (cArr[i2] == cArr2[i3]) {
                i2++;
            } else {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private int computeValue(char[] cArr, char[][] cArr2, int i, int[] iArr) {
        boolean z;
        int length = cArr.length;
        Stack stack = new Stack();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i >= cArr2.length) {
                z = false;
                break;
            }
            char[] cArr3 = cArr2[i];
            if (cArr3 == null) {
                i2 += iArr[i];
            } else if (cArr3[0] != cArr[i3]) {
                if (stack.empty()) {
                    z = false;
                    break;
                }
                ItemHolder c0968b = (ItemHolder) stack.pop();
                i = c0968b.stateValue;
                i3 = c0968b.stateValue2 + 1;
                i2 = c0968b.stateValue3;
            } else if (checkCondition(cArr3, cArr, i3)) {
                if (cArr3.length + i3 >= length) {
                    if (iArr[i] > 1) {
                        i2 += length - i3;
                        z = true;
                    } else {
                        i2++;
                        z = true;
                    }
                } else {
                    i2 += iArr[i];
                    stack.push(new ItemHolder(i, i3, i2));
                    i3 += cArr3.length;
                }
            } else {
                i3++;
                i2 += iArr[i];
            }
            i++;
        }
        if (z) {
            return i2;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean checkCondition3(PinyinUtils.Pinyin pinyin, int[] iArr) {
        int computeValue;
        if (TextUtils.isEmpty(text2) || pinyin == null) {
            return false;
        }
        char[] charArray = text2.toCharArray();
        char[][] t9Key = pinyin.getT9Key();
        int[] placeHolder = pinyin.getPlaceHolder();
        int i = 0;
        for (int i2 = 0; i2 < t9Key.length; i2++) {
            if (t9Key[i2] != null && (computeValue = computeValue(charArray, t9Key, i2, placeHolder)) > 0) {
                iArr[1] = i;
                iArr[2] = computeValue;
                return true;
            }
            i += placeHolder[i2];
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean checkCondition2(String str, int[] iArr) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(text2)) {
            return false;
        }
        int indexOf = str.indexOf(text2);
        if (indexOf >= 0) {
            iArr[1] = indexOf;
            iArr[2] = text2.length();
        }
        return indexOf >= 0;
    }
}
