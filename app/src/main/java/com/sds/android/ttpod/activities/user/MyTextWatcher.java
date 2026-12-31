package com.sds.android.ttpod.activities.user;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.widget.AutoCompleteView;

/* renamed from: com.sds.android.ttpod.activities.user.b */
/* loaded from: classes.dex */
public class MyTextWatcher implements TextWatcher {

    /* renamed from: a */
    private AutoCompleteView autoCompleteView;

    /* renamed from: b */
    private EditText editText;

    /* renamed from: c */
    private String[] stringArray;

    public MyTextWatcher(Context context, EditText editText, AutoCompleteView autoCompleteView) {
        this.stringArray = context.getResources().getStringArray(R.array.mailDomain);
        this.editText = editText;
        this.autoCompleteView = autoCompleteView;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    /* renamed from: a */
    private void performAction() {
        if (this.autoCompleteView != null) {
            this.autoCompleteView.performAction();
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        String[] strArr = this.stringArray;
        String obj = editable.toString();
        if (obj.contains("@")) {
            String substring = obj.substring(0, obj.indexOf("@"));
            String substring2 = obj.substring(obj.indexOf("@"));
            this.autoCompleteView.performAction3();
            int length = this.stringArray.length;
            for (int i = 0; i < length; i++) {
                String str = "@" + strArr[i];
                if (str.equals(substring2)) {
                    performAction();
                    return;
                }
                if (str.startsWith(substring2)) {
                    this.autoCompleteView.setupClickListeners(substring + str);
                }
            }
            this.autoCompleteView.performAction2();
            this.autoCompleteView.handleView(this.editText);
            return;
        }
        performAction();
    }
}
