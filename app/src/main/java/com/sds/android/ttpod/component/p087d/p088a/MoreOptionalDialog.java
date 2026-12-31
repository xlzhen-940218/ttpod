package com.sds.android.ttpod.component.p087d.p088a;

import android.content.Context;
import android.view.View;
import android.widget.CheckedTextView;
import android.widget.ScrollView;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.p082a.BaseDialog;

/* renamed from: com.sds.android.ttpod.component.d.a.i */
/* loaded from: classes.dex */
public abstract class MoreOptionalDialog extends BaseDialog {

    /* renamed from: a */
    private ScrollView scrollContent;

    /* renamed from: b */
    private CheckedTextView optionOriginalFile;

    /* renamed from: c */
    private CheckedTextView optionArtistPic;

    /* renamed from: d */
    private CheckedTextView optionAudioProfile;

    /* renamed from: e */
    private CheckedTextView optionLyric;

    /* renamed from: f */
    private View.OnClickListener onClickListener;

    /* renamed from: b */
    protected abstract View getViewValue2(Context context);

    public MoreOptionalDialog(Context context, int i, OnClickListener<MoreOptionalDialog> onClickListener, int i2, OnClickListener<MoreOptionalDialog> onClickListener2) {
        super(context);
        setOKCancelButton(i, onClickListener, i2, onClickListener2);
        this.onClickListener = new View.OnClickListener() { // from class: com.sds.android.ttpod.component.d.a.i.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ((CheckedTextView) view).toggle();
                boolean isChecked = ((CheckedTextView) view).isChecked();
                if (MoreOptionalDialog.this.optionOriginalFile == view && isChecked) {
                    MoreOptionalDialog.this.optionAudioProfile.setChecked(true);
                    MoreOptionalDialog.this.optionLyric.setChecked(true);
                }
            }
        };
        this.optionOriginalFile.setOnClickListener(this.onClickListener);
        this.optionArtistPic.setOnClickListener(this.onClickListener);
        this.optionAudioProfile.setOnClickListener(this.onClickListener);
        this.optionLyric.setOnClickListener(this.onClickListener);
        this.optionAudioProfile.setChecked(true);
        this.optionLyric.setChecked(true);
    }

    public MoreOptionalDialog(Context context, OnClickListener<MoreOptionalDialog> onClickListener, OnClickListener<MoreOptionalDialog> onClickListener2) {
        this(context, R.string.ok, onClickListener, R.string.cancel, onClickListener2);
    }

    /* renamed from: b */
    public boolean checkCondition5() {
        return this.optionOriginalFile.isChecked();
    }

    @Override // com.sds.android.ttpod.common.p082a.BaseDialog
    /* renamed from: a */
    protected final View inflate(Context context) {
        View inflate = View.inflate(context, R.layout.dialog_body_more_option, null);
        this.optionOriginalFile = (CheckedTextView) inflate.findViewById(R.id.option_original_file);
        this.optionArtistPic = (CheckedTextView) inflate.findViewById(R.id.option_artist_pic);
        this.optionAudioProfile = (CheckedTextView) inflate.findViewById(R.id.option_audio_profile);
        this.optionLyric = (CheckedTextView) inflate.findViewById(R.id.option_lyric);
        this.scrollContent = (ScrollView) inflate.findViewById(R.id.scroll_content);
        View getViewValue2 = getViewValue2(context);
        if (getViewValue2 != null) {
            this.scrollContent.addView(getViewValue2);
        }
        return inflate;
    }

    /* renamed from: c */
    public boolean checkCondition4() {
        return this.optionArtistPic.isChecked();
    }

    /* renamed from: e */
    public boolean checkCondition3() {
        return this.optionAudioProfile.isChecked();
    }

    /* renamed from: f */
    public boolean checkCondition2() {
        return this.optionLyric.isChecked();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.common.p082a.BaseDialog
    /* renamed from: g */
    public MoreOptionalDialog getDialog() {
        return this;
    }
}
