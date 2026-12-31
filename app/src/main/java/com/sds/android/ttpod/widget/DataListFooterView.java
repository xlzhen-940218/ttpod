package com.sds.android.ttpod.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.component.lockscreen.p101a.p102a.ObjectAnimator;

/* loaded from: classes.dex */
public class DataListFooterView extends TextView {

    /* renamed from: a */
    private Drawable drawable;

    /* renamed from: b */
    private ObjectAnimator objectAnimator;

    public DataListFooterView(Context context) {
        this(context, null);
    }

    public DataListFooterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        handleContext(context);
    }

    public DataListFooterView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        handleContext(context);
    }

    /* renamed from: a */
    private void handleContext(Context context) {
        setPadding(0, (int) getResources().getDimension(R.dimen.footer_padding), 0, (int) getResources().getDimension(R.dimen.footer_padding));
        setTextSize(12.0f);
        this.drawable = context.getResources().getDrawable(R.drawable.xml_refresh);
        this.drawable.setBounds(0, 0, this.drawable.getIntrinsicWidth(), this.drawable.getIntrinsicHeight());
        setGravity(17);
        setVisibility(View.GONE);
        this.objectAnimator = ObjectAnimator.getObjectAnimator((Object) this.drawable, "level", 0, 10000);
        this.objectAnimator.getValueAnimator(1000L);
        this.objectAnimator.setStateValue3(-1);
        this.objectAnimator.handleInterpolator(new LinearInterpolator());
    }

    /* renamed from: a */
    public void performAction4() {
        setVisibility(View.VISIBLE);
        setText(R.string.loading);
        setCompoundDrawablesWithIntrinsicBounds((Drawable) null, this.drawable, (Drawable) null, (Drawable) null);
        this.objectAnimator.performAction5();
    }

    /* renamed from: a */
    public void updateContent(String str) {
        setVisibility(View.VISIBLE);
        performAction();
        setText(str);
        setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    /* renamed from: b */
    public void performAction3() {
        setVisibility(View.VISIBLE);
        performAction();
        setText(R.string.load_comment_fail);
    }

    /* renamed from: c */
    public void performAction2() {
        setVisibility(View.INVISIBLE);
        performAction();
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        performAction();
    }

    /* renamed from: d */
    private void performAction() {
        this.objectAnimator.performAction4();
    }
}
