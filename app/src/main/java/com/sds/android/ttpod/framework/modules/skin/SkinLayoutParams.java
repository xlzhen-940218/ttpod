package com.sds.android.ttpod.framework.modules.skin;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

import com.sds.android.ttpod.R;
import com.sds.android.ttpod.framework.modules.search.p127a.KXmlParser;
import com.sds.android.ttpod.framework.modules.skin.p130c.ValueParser;

/* renamed from: com.sds.android.ttpod.framework.modules.skin.n */
/* loaded from: classes.dex */
public class SkinLayoutParams extends ViewGroup.MarginLayoutParams {

    /* renamed from: a */
    private int stateValue;

    /* renamed from: b */
    private int zOrder;

    /* renamed from: c */
    private int stateValue2;

    /* renamed from: d */
    private int stateValue3;

    /* renamed from: e */
    private int stateValue4;

    /* renamed from: f */
    private int stateValue5;

    /* renamed from: g */
    private int left;

    /* renamed from: h */
    private int top;

    /* renamed from: i */
    private int paddingLeft;

    /* renamed from: j */
    private int paddingRight;

    /* renamed from: k */
    private int paddingTop;

    /* renamed from: l */
    private int paddingBottom;

    /* renamed from: m */
    private int stateValue6;

    /* renamed from: a */
    public static SkinLayoutParams getSkinLayoutParams(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof SkinLayoutParams) {
            return (SkinLayoutParams) layoutParams;
        }
        return null;
    }

    /* renamed from: a */
    public static void layoutChildren(ViewGroup viewGroup, int i, int i2) {
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            SkinLayoutParams getSkinLayoutParams = getSkinLayoutParams(childAt);
            if (getSkinLayoutParams != null) {
                getSkinLayoutParams.applyLayout(childAt, i, i2);
                if (childAt instanceof ViewGroup) {
                    layoutChildren((ViewGroup) childAt, getSkinLayoutParams.getRight() - getSkinLayoutParams.getLeft(), getSkinLayoutParams.getBottom() - getSkinLayoutParams.getTop());
                }
            }
        }
    }

    /* renamed from: b */
    public static boolean hasSkinLayoutParams(View view) {
        SkinLayoutParams getSkinLayoutParams;
        if (view.getVisibility() == View.GONE || (getSkinLayoutParams = getSkinLayoutParams(view)) == null) {
            return false;
        }
        view.layout(getSkinLayoutParams.getLeft(), getSkinLayoutParams.getTop(), getSkinLayoutParams.getRight(), getSkinLayoutParams.getBottom());
        return true;
    }

    public SkinLayoutParams(KXmlParser kXmlParser, int i) {
        super(0, 0);
        this.stateValue = 0;
        this.stateValue6 = -1;
        Rect position = ValueParser.xmlToRect(kXmlParser.getAttributeValue(null, "Position"), (Rect) null);
        if (position != null) {
            this.left = position.left;
            this.top = position.top;
            this.width = position.right;
            this.height = position.bottom;
        }
        String positionAnchor = kXmlParser.getAttributeValue(null, "PositionAnchor");
        if (positionAnchor != null) {
            String trim = positionAnchor.trim();
            if (trim.equals("Center")) {
                this.stateValue = 1;
            } else {
                if (trim.contains("Right")) {
                    this.stateValue |= 8;
                } else if (trim.contains("CenterHorizontal") || (trim.contains("Center") && !trim.contains("Left"))) {
                    this.stateValue |= 2;
                }
                if (trim.contains("Bottom")) {
                    this.stateValue |= 16;
                } else if (trim.contains("CenterVertical") || (trim.contains("Center") && !trim.contains("Top"))) {
                    this.stateValue |= 4;
                }
            }
        }
        Rect rect = ValueParser.xmlToRect(kXmlParser.getAttributeValue(null, "Padding"), (Rect) null);
        if (i > 0) {
            if (rect != null) {
                this.paddingLeft = rect.left;
                this.paddingTop = rect.top;
                this.paddingRight = rect.right;
                this.paddingBottom = rect.bottom;
            }
            rect = ValueParser.xmlToRect(kXmlParser.getAttributeValue(null, "Margin"), (Rect) null);
        }
        if (rect != null) {
            this.leftMargin = rect.left;
            this.topMargin = rect.top;
            this.rightMargin = rect.right;
            this.bottomMargin = rect.bottom;
        }
        this.zOrder = ValueParser.parseInt(kXmlParser.getAttributeValue(null, "ZOrder"), 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void applyLayout(View view, int i, int i2) {
        int i3;
        int i4;
        setLeft(ValueParser.getSize(this.left, i));
        setTop(ValueParser.getSize(this.top, i2));
        setRight(getLeft() + ValueParser.getSize(this.width, i));
        setBottom(getTop() + ValueParser.getSize(this.height, i2));
        int getLayoutAlign = getLayoutAlign();
        int getRight = getRight() - getLeft();
        int getBottom = getBottom() - getTop();
        if ((getLayoutAlign & 1) == 1) {
            i3 = -(getRight >> 1);
            i4 = -(getBottom >> 1);
        } else {
            if ((getLayoutAlign & 8) == 8) {
                i3 = -getRight;
            } else {
                i3 = (getLayoutAlign & 2) == 2 ? -(getRight >> 1) : 0;
            }
            if ((getLayoutAlign & 16) == 16) {
                i4 = -getBottom;
            } else {
                i4 = (getLayoutAlign & 4) == 4 ? -(getBottom >> 1) : 0;
            }
        }
        view.setTag(R.id.tag_layout_offset, new int[]{i3, i4});
        offsetPosition(i3, i4);
        setLeft(getLeft() + ValueParser.getSize(this.leftMargin, i));
        setTop(getTop() + ValueParser.getSize(this.topMargin, i2));
        setRight(getRight() - ValueParser.getSize(this.rightMargin, i));
        setBottom(getBottom() - ValueParser.getSize(this.bottomMargin, i2));
        view.setPadding(ValueParser.getSize(this.paddingLeft, getRight), ValueParser.getSize(this.paddingTop, getBottom), ValueParser.getSize(this.paddingRight, getRight), ValueParser.getSize(this.paddingBottom, getBottom));
        if (this.stateValue6 >= 0) {
            offsetPosition(this.stateValue6 * i, 0);
        }
    }

    /* renamed from: a */
    public int getLayoutAlign() {
        return this.stateValue;
    }

    /* renamed from: a */
    public void setLeft(int i) {
        this.stateValue2 = i;
    }

    /* renamed from: b */
    public void setTop(int i) {
        this.stateValue3 = i;
    }

    /* renamed from: c */
    public void setRight(int i) {
        this.stateValue4 = i;
    }

    /* renamed from: d */
    public void setBottom(int i) {
        this.stateValue5 = i;
    }

    /* renamed from: b */
    public int getLeft() {
        return this.stateValue2;
    }

    /* renamed from: c */
    public int getTop() {
        return this.stateValue3;
    }

    /* renamed from: d */
    public int getRight() {
        return this.stateValue4;
    }

    /* renamed from: e */
    public int getBottom() {
        return this.stateValue5;
    }

    /* renamed from: f */
    public int getZOrder() {
        return this.zOrder;
    }

    /* renamed from: g */
    public int getScaleMode() {
        return this.stateValue6;
    }

    /* renamed from: e */
    public void setScaleMode(int i) {
        this.stateValue6 = i;
    }

    /* renamed from: a */
    public void offsetPosition(int i, int i2) {
        this.stateValue2 += i;
        this.stateValue4 += i;
        this.stateValue3 += i2;
        this.stateValue5 += i2;
    }
}
