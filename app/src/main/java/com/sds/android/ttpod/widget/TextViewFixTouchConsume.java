package com.sds.android.ttpod.widget;

import android.content.Context;
import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.method.Touch;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;

/* loaded from: classes.dex */
public class TextViewFixTouchConsume extends TextView {

    /* renamed from: a */
    private boolean isEnabled;

    /* renamed from: b */
    private boolean isEnabled2;

    public TextViewFixTouchConsume(Context context) {
        super(context);
        this.isEnabled = true;
    }

    public TextViewFixTouchConsume(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isEnabled = true;
    }

    public TextViewFixTouchConsume(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isEnabled = true;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.isEnabled2 = false;
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        if (this.isEnabled) {
            return this.isEnabled2;
        }
        return onTouchEvent;
    }

    @Override // android.view.View
    public boolean hasFocusable() {
        return false;
    }

    /* renamed from: com.sds.android.ttpod.widget.TextViewFixTouchConsume$a */
    /* loaded from: classes.dex */
    public static class CustomLinkMovementMethod extends LinkMovementMethod {

        /* renamed from: a */
        private static CustomLinkMovementMethod customLinkMovementMethod;

        /* renamed from: a */
        public static CustomLinkMovementMethod getCustomLinkMovementMethod() {
            if (customLinkMovementMethod == null) {
                customLinkMovementMethod = new CustomLinkMovementMethod();
            }
            return customLinkMovementMethod;
        }

        @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
        public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 1 || action == 0) {
                int x = ((int) motionEvent.getX()) - textView.getTotalPaddingLeft();
                int y = ((int) motionEvent.getY()) - textView.getTotalPaddingTop();
                int scrollX = x + textView.getScrollX();
                int scrollY = y + textView.getScrollY();
                Layout layout = textView.getLayout();
                int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(scrollY), scrollX);
                Object[] objArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                if (objArr.length != 0) {
                    if (action == 1) {
                        ((ClickableSpan)objArr[0]).onClick(textView);
                    } else {
                        Selection.setSelection(spannable, spannable.getSpanStart(objArr[0]), spannable.getSpanEnd(objArr[0]));
                    }
                    if (textView instanceof TextViewFixTouchConsume) {
                        ((TextViewFixTouchConsume) textView).isEnabled2 = true;
                    }
                    return true;
                }
                Selection.removeSelection(spannable);
                Touch.onTouchEvent(textView, spannable, motionEvent);
                return false;
            }
            return Touch.onTouchEvent(textView, spannable, motionEvent);
        }
    }
}
