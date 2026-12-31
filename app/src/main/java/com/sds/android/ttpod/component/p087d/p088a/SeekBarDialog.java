package com.sds.android.ttpod.component.p087d.p088a;

import android.content.Context;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.p082a.BaseDialog;

/* renamed from: com.sds.android.ttpod.component.d.a.p */
/* loaded from: classes.dex */
public class SeekBarDialog extends BaseDialog {

    /* renamed from: a */
    private TextView dialogDisplay;

    /* renamed from: b */
    private SeekBar dialogSeekbar;

    /* renamed from: c */
    private String text5;

    /* renamed from: d */
    private int stateValue12;

    /* renamed from: e */
    private int stateValue13;

    /* renamed from: f */
    private int stateValue14;

    /* renamed from: g */
    private int stateValue15;

    /* renamed from: h */
    private int stateValue16;

    /* renamed from: i */
    private int stateValue17;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeekBarDialog(Context context, int i, int i2, int i3, int i4, String str, OnClickListener<SeekBarDialog> onClickListener) {
        super(context);
        int i5;
        int i6 = 1000;
        this.stateValue16 = 1;
        this.stateValue17 = 1;
        if (i3 <= i) {
            throw new IllegalArgumentException("maxProgress must be > minProgress");
        }
        if (i2 < i) {
            throw new IllegalArgumentException("curProgress must be >= minProgress");
        }
        if (i2 > i3) {
            throw new IllegalArgumentException("curProgress must be <= maxProgress");
        }
        if (i4 <= 0) {
            throw new IllegalArgumentException("step must be > 0");
        }
        setOKCancelButton(R.string.ok, onClickListener, R.string.cancel, (OnClickListener) null);
        this.text5 = str;
        this.stateValue12 = i2;
        this.stateValue13 = i3 - i;
        if (this.stateValue13 <= 1000) {
            this.stateValue15 = 1000 / this.stateValue13;
            this.stateValue14 = this.stateValue15 * i;
            i5 = this.stateValue15 * this.stateValue12;
        } else {
            this.stateValue15 = i4;
            this.stateValue14 = i;
            i6 = i3 - i;
            i5 = this.stateValue12 - i;
        }
        this.dialogSeekbar.setMax(i6);
        this.dialogSeekbar.setProgress(i5);
        performAction();
        this.dialogSeekbar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.sds.android.ttpod.component.d.a.p.1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i7, boolean z) {
                if (SeekBarDialog.this.stateValue13 <= 1000) {
                    int i8 = (SeekBarDialog.this.stateValue14 + i7) / SeekBarDialog.this.stateValue15;
                    if (SeekBarDialog.this.stateValue12 != i8) {
                        SeekBarDialog.this.stateValue12 = i8;
                        SeekBarDialog.this.performAction();
                        return;
                    }
                    return;
                }
                int i9 = ((i7 / SeekBarDialog.this.stateValue15) * SeekBarDialog.this.stateValue15) + SeekBarDialog.this.stateValue14;
                if (SeekBarDialog.this.stateValue12 != i9) {
                    SeekBarDialog.this.stateValue12 = i9;
                    SeekBarDialog.this.performAction();
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });
    }

    /* renamed from: a */
    public void updateContent2(int i, int i2) {
        this.stateValue16 = i;
        this.stateValue17 = i2;
        performAction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void performAction() {
        String str;
        if (this.stateValue16 == 1) {
            str = this.stateValue12 + this.text5;
        } else {
            str = ((1.0f * this.stateValue12) / this.stateValue16) + this.text5;
        }
        this.dialogDisplay.setText(str);
    }

    /* renamed from: b */
    public int getStateValue12() {
        return this.stateValue12;
    }

    @Override // com.sds.android.ttpod.common.p082a.BaseDialog
    /* renamed from: a */
    protected View inflate(Context context) {
        View inflate = View.inflate(context, R.layout.dialog_body_seekbar, null);
        this.dialogDisplay = (TextView) inflate.findViewById(R.id.dialog_display);
        this.dialogSeekbar = (SeekBar) inflate.findViewById(R.id.dialog_seekbar);
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.common.p082a.BaseDialog
    /* renamed from: c */
    public SeekBarDialog getDialog() {
        return this;
    }
}
