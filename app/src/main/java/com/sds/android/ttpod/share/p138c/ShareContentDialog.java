package com.sds.android.ttpod.share.p138c;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.p082a.BaseDialog;
import com.sds.android.ttpod.share.ShareInfo;
import com.sds.android.ttpod.share.ShareType;
import com.sds.android.ttpod.share.p136a.ApiCallback;
import com.sds.android.ttpod.share.p136a.BaseApi;
import com.sds.android.ttpod.share.p139d.ShareContentUtil;

/* renamed from: com.sds.android.ttpod.share.c.b */
/* loaded from: classes.dex */
public class ShareContentDialog extends BaseDialog {

    /* renamed from: a */
    private BaseApi baseApi;

    /* renamed from: b */
    private ShareInfo shareInfo;

    /* renamed from: c */
    private ApiCallback apiCallback;

    /* renamed from: d */
    private TextView textviewShareTitle;

    /* renamed from: e */
    private EditText edittextShareContent;

    /* renamed from: f */
    private ShareType shareType;

    /* renamed from: g */
    private OnClickListener onClickListener3;

    /* renamed from: h */
    private OnClickListener onClickListener4;

    /* renamed from: i */
    private TextWatcher textWatcher;

    public ShareContentDialog(Context context, BaseApi baseApi, ApiCallback apiCallback) {
        super(context);
        this.shareType = ShareType.NONE;
        this.onClickListener3 = new OnClickListener() { // from class: com.sds.android.ttpod.share.c.b.1
            @Override // com.sds.android.ttpod.common.p082a.BaseDialog.InterfaceC1064a
            /* renamed from: a */
            public void onClick(Object obj) {
                ShareContentDialog.this.performAction16();
            }
        };
        this.onClickListener4 = new OnClickListener() { // from class: com.sds.android.ttpod.share.c.b.2
            @Override // com.sds.android.ttpod.common.p082a.BaseDialog.InterfaceC1064a
            /* renamed from: a */
            public void onClick(Object obj) {
                ShareContentDialog.this.dismiss();
            }
        };
        this.textWatcher = new TextWatcher() { // from class: com.sds.android.ttpod.share.c.b.3

            /* renamed from: b */
            private int stateValue18;

            /* renamed from: c */
            private int stateValue19;

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                this.stateValue18 = ShareContentDialog.this.edittextShareContent.getSelectionStart();
                this.stateValue19 = ShareContentDialog.this.edittextShareContent.getSelectionEnd();
                ShareContentDialog.this.edittextShareContent.removeTextChangedListener(ShareContentDialog.this.textWatcher);
                int computeValue2 = 140 - ShareContentDialog.this.computeValue2((CharSequence) ShareContentDialog.this.shareInfo.getText3());
                while (ShareContentDialog.this.computeValue2((CharSequence) editable.toString()) > computeValue2 && this.stateValue18 != 0 && this.stateValue19 != 0) {
                    editable.delete(this.stateValue18 - 1, this.stateValue19);
                    this.stateValue18--;
                    this.stateValue19--;
                }
                ShareContentDialog.this.edittextShareContent.setSelection(this.stateValue18);
                ShareContentDialog.this.edittextShareContent.addTextChangedListener(ShareContentDialog.this.textWatcher);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }
        };
        setOKCancelButton(R.string.share, this.onClickListener3, R.string.cancel, this.onClickListener4);
        this.baseApi = baseApi;
        this.apiCallback = apiCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void performAction16() {
        String obj = this.edittextShareContent.getText().toString();
        if (this.shareInfo.isEnabled3()) {
            this.shareInfo.setText3(obj + " " + this.shareInfo.getText3());
        } else {
            this.shareInfo.setText3(buildText4(obj));
        }
        this.baseApi.handleShareInfo(this.shareInfo, this.apiCallback);
        dismiss();
    }

    @Override // com.sds.android.ttpod.common.p082a.BaseDialog
    /* renamed from: a */
    protected View inflate(Context context) {
        View inflate = LayoutInflater.from(context).inflate(R.layout.share_content_dialog, (ViewGroup) null);
        this.textviewShareTitle = (TextView) inflate.findViewById(R.id.textview_share_title);
        this.edittextShareContent = (EditText) inflate.findViewById(R.id.edittext_share_content);
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.common.p082a.BaseDialog
    /* renamed from: b */
    public ShareContentDialog getDialog() {
        return this;
    }

    /* renamed from: c */
    private String buildText4(String str) {
        return ShareContentUtil.buildText3(str, getContext().getString(R.string.share_text_tail_info), this.shareInfo, this.shareType);
    }

    /* renamed from: a */
    public void handleShareType2(ShareType shareType, ShareInfo shareInfo) {
        this.shareType = shareType;
        this.shareInfo = shareInfo;
        this.edittextShareContent.removeTextChangedListener(this.textWatcher);
        this.edittextShareContent.setText("");
        this.edittextShareContent.addTextChangedListener(this.textWatcher);
        if (this.shareInfo.isEnabled3()) {
            this.textviewShareTitle.setText(this.shareInfo.getText3());
            return;
        }
        this.textviewShareTitle.setText(ShareContentUtil.buildText5(this.shareInfo));
        this.shareInfo.setText3(buildText4(""));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int computeValue2(CharSequence charSequence) {
        double d;
        double d2 = 0.0d;
        for (int i = 0; i < charSequence.length(); i++) {
            char charAt = charSequence.charAt(i);
            if (charAt > 0 && charAt < 127) {
                d = 0.5d;
            } else {
                d = 1.0d;
            }
            d2 += d;
        }
        return (int) Math.round(d2);
    }
}
