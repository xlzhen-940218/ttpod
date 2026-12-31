package com.sds.android.ttpod.component.p087d.p088a;

import android.content.Context;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.utils.ClipboardUtils;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.sds.android.ttpod.component.d.a.b */
/* loaded from: classes.dex */
public class EditTextDialog extends ScrollableDialog {

    /* renamed from: a */
    private ViewGroup viewGroup;

    /* renamed from: b */
    private int stateValue;

    /* renamed from: c */
    private List<EditText> editTextList;

    public EditTextDialog(Context context, ItemHolder[] c1144aArr, int i, OnClickListener<EditTextDialog> onClickListener, int i2, OnClickListener<EditTextDialog> onClickListener2) {
        super(context);
        this.editTextList = new ArrayList();
        if (c1144aArr != null) {
            this.stateValue = c1144aArr.length;
            if (this.stateValue > 0) {
                for (ItemHolder c1144a : c1144aArr) {
                    bindViews5(c1144a);
                }
            }
        }
        setOKCancelButton(i, onClickListener, i2, onClickListener2);
    }

    public EditTextDialog(Context context, ItemHolder[] c1144aArr, int i, OnClickListener<EditTextDialog> onClickListener, OnClickListener<EditTextDialog> onClickListener2) {
        this(context, c1144aArr, i, onClickListener, R.string.cancel, onClickListener2);
    }

    @Override // com.sds.android.ttpod.component.p087d.p088a.ScrollableDialog
    /* renamed from: b */
    protected View getViewValue(Context context) {
        this.viewGroup = (ViewGroup) View.inflate(context, R.layout.dialog_body_edittext, null);
        return this.viewGroup;
    }

    /* renamed from: a */
    private void bindViews5(ItemHolder c1144a) {
        if (c1144a != null) {
            View inflate = View.inflate(getContext(), R.layout.dialog_body_edittext_item, null);
            EditText editText = (EditText) inflate.findViewById(R.id.input_text);
            editText.setTag(c1144a);
            this.editTextList.add(editText);
            handleTextView((TextView) inflate.findViewById(R.id.input_label), editText, c1144a);
            if (c1144a.isEnabled) {
                editText.setVisibility(View.GONE);
                final TextView textView = (TextView) inflate.findViewById(R.id.tv_text);
                textView.setText(c1144a.getText2());
                textView.setVisibility(View.VISIBLE);
                TextView textView2 = (TextView) inflate.findViewById(R.id.tv_copy);
                textView2.setVisibility(View.VISIBLE);
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.sds.android.ttpod.component.d.a.b.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        ClipboardUtils.copyToClipboard(BaseApplication.getApplication(), textView.getText());
                        PopupsUtils.showPopup2("已复制到剪贴板");
                    }
                };
                textView.setOnClickListener(onClickListener);
                textView2.setOnClickListener(onClickListener);
            }
            this.viewGroup.addView(inflate);
        }
    }

    /* renamed from: a */
    private void handleTextView(TextView textView, EditText editText, ItemHolder c1144a) {
        editText.setImeOptions(this.stateValue == this.editTextList.size() ? 6 : 5);
        editText.setText(c1144a.getText2());
        editText.setSelection(c1144a.getText2().length());
        editText.setHint(c1144a.getText3());
        editText.setInputType(c1144a.getStateValue3());
        editText.setGravity(c1144a.getStateValue4());
        if (c1144a.getStateValue5() > 0) {
            editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(c1144a.getStateValue5())});
        }
        CharSequence getTextValue = c1144a.getTextValue();
        if (TextUtils.isEmpty(getTextValue)) {
            textView.setVisibility(View.GONE);
        } else {
            textView.setText(getTextValue);
        }
    }

    @Override // com.sds.android.ttpod.common.p082a.BaseDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        this.editTextList.clear();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        super.cancel();
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.common.p082a.BaseDialog
    /* renamed from: b */
    public EditTextDialog getDialog() {
        return this;
    }

    /* renamed from: c */
    public ItemHolder getItemHolder2(int i) {
        for (EditText editText : this.editTextList) {
            ItemHolder c1144a = (ItemHolder) editText.getTag();
            if (c1144a.getStateValue2() == i) {
                c1144a.setText2(editText.getText());
                return c1144a;
            }
        }
        return null;
    }

    /* compiled from: EditTextDialog.java */
    /* renamed from: com.sds.android.ttpod.component.d.a.b$a */
    /* loaded from: classes.dex */
    public static class ItemHolder {

        /* renamed from: a */
        private int stateValue2;

        /* renamed from: b */
        private CharSequence text;

        /* renamed from: c */
        private CharSequence text2;

        /* renamed from: d */
        private CharSequence text3;

        /* renamed from: e */
        private int stateValue3;

        /* renamed from: f */
        private int stateValue4;

        /* renamed from: g */
        private int stateValue5;

        /* renamed from: h */
        private boolean isEnabled;

        /* renamed from: a */
        public ItemHolder getItemHolder() {
            this.isEnabled = true;
            return this;
        }

        public ItemHolder(int i, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
            this(i, charSequence, charSequence2, charSequence3, 1, 19);
        }

        public ItemHolder(int i, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i2, int i3) {
            this(i, charSequence, charSequence2, charSequence3, i2, i3, -1);
        }

        public ItemHolder(int i, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i2, int i3, int i4) {
            this.stateValue3 = 1;
            this.stateValue4 = 19;
            this.stateValue2 = i;
            this.text = charSequence;
            this.text2 = charSequence2;
            this.text3 = charSequence3;
            this.stateValue3 = i2;
            this.stateValue4 = i3;
            this.stateValue5 = i4;
        }

        /* renamed from: b */
        public int getStateValue2() {
            return this.stateValue2;
        }

        /* renamed from: c */
        public CharSequence getTextValue() {
            return this.text;
        }

        /* renamed from: d */
        public CharSequence getText2() {
            return this.text2;
        }

        /* renamed from: a */
        public void setText2(CharSequence charSequence) {
            this.text2 = charSequence;
        }

        /* renamed from: e */
        public CharSequence getText3() {
            return this.text3;
        }

        /* renamed from: f */
        public int getStateValue3() {
            return this.stateValue3;
        }

        /* renamed from: g */
        public int getStateValue4() {
            return this.stateValue4;
        }

        /* renamed from: h */
        public int getStateValue5() {
            return this.stateValue5;
        }
    }
}
