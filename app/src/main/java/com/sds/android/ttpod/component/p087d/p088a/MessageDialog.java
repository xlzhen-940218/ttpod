package com.sds.android.ttpod.component.p087d.p088a;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.sds.android.ttpod.R;

/* renamed from: com.sds.android.ttpod.component.d.a.h */
/* loaded from: classes.dex */
public class MessageDialog extends ScrollableDialog {

    /* renamed from: a */
    private TextView textView2;

    public MessageDialog(Context context, int i, int i2, OnClickListener<MessageDialog> onClickListener) {
        super(context);
        this.textView2.setText(i);
        setMiddleButton(i2, onClickListener);
    }

    public MessageDialog(Context context, String str, int i, OnClickListener<MessageDialog> onClickListener) {
        super(context);
        this.textView2.setText(str);
        setMiddleButton(i, onClickListener);
        setMiddleButtonHighlight(true);
    }

    public MessageDialog(Context context, int i, int i2, OnClickListener<MessageDialog> onClickListener, int i3, OnClickListener<MessageDialog> onClickListener2) {
        super(context);
        this.textView2.setText(i);
        setOKCancelButton(i2, onClickListener, i3, onClickListener2);
    }

    public MessageDialog(Context context, CharSequence charSequence, int i, OnClickListener<MessageDialog> onClickListener, int i2, OnClickListener<MessageDialog> onClickListener2) {
        super(context);
        this.textView2.setText(charSequence);
        setOKCancelButton(i, onClickListener, i2, onClickListener2);
    }

    public MessageDialog(Context context, int i, OnClickListener<MessageDialog> onClickListener, OnClickListener<MessageDialog> onClickListener2) {
        this(context, context.getString(i), onClickListener, onClickListener2);
    }

    public MessageDialog(Context context, String str, OnClickListener<MessageDialog> onClickListener, OnClickListener<MessageDialog> onClickListener2) {
        super(context);
        this.textView2.setText(str);
        setOKCancelButton(R.string.ok, onClickListener, R.string.cancel, onClickListener2);
    }

    @Override // com.sds.android.ttpod.component.p087d.p088a.ScrollableDialog
    /* renamed from: b */
    protected View getViewValue(Context context) {
        this.textView2 = (TextView) View.inflate(context, R.layout.dialog_body_message, null);
        return this.textView2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.common.p082a.BaseDialog
    /* renamed from: b */
    public MessageDialog getDialog() {
        return this;
    }
}
