package com.sds.android.ttpod.component.p087d.p088a;

import android.content.Context;
import android.view.View;
import android.widget.CheckedTextView;
import android.widget.ScrollView;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.p082a.BaseDialog;

/* renamed from: com.sds.android.ttpod.component.d.a.l */
/* loaded from: classes.dex */
public abstract class OptionalDialog extends BaseDialog {

    /* renamed from: a */
    private ScrollView scrollContent2;

    /* renamed from: b */
    private CheckedTextView option;

    /* renamed from: c */
    private View.OnClickListener onClickListener2;

    /* renamed from: b */
    protected abstract View getViewValue3(Context context);

    public OptionalDialog(Context context, int i, int i2, OnClickListener<OptionalDialog> onClickListener, int i3, OnClickListener<OptionalDialog> onClickListener2) {
        super(context);
        setOKCancelButton(i2, onClickListener, i3, onClickListener2);
        this.option.setText(i);
        this.option.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.component.d.a.l.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                OptionalDialog.this.option.setChecked(!OptionalDialog.this.option.isChecked());
                if (OptionalDialog.this.onClickListener2 != null) {
                    OptionalDialog.this.onClickListener2.onClick(view);
                }
            }
        });
    }

    public OptionalDialog(Context context, int i, OnClickListener<OptionalDialog> onClickListener, OnClickListener<OptionalDialog> onClickListener2) {
        this(context, i, R.string.ok, onClickListener, R.string.cancel, onClickListener2);
    }

    @Override // com.sds.android.ttpod.common.p082a.BaseDialog
    /* renamed from: a */
    protected final View inflate(Context context) {
        View inflate = View.inflate(context, R.layout.dialog_body_option, null);
        this.option = (CheckedTextView) inflate.findViewById(R.id.option);
        this.scrollContent2 = (ScrollView) inflate.findViewById(R.id.scroll_content);
        View getViewValue3 = getViewValue3(context);
        if (getViewValue3 != null) {
            this.scrollContent2.addView(getViewValue3);
        }
        return inflate;
    }

    /* renamed from: b */
    public boolean checkCondition() {
        return this.option.isChecked();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.common.p082a.BaseDialog
    /* renamed from: c */
    public OptionalDialog getDialog() {
        return this;
    }
}
