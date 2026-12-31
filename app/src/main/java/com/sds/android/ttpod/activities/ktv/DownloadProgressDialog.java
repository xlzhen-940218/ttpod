package com.sds.android.ttpod.activities.ktv;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.p082a.BaseDialog;

/* renamed from: com.sds.android.ttpod.activities.ktv.a */
/* loaded from: classes.dex */
public class DownloadProgressDialog extends BaseDialog {

    /* renamed from: a */
    private TextView textDownloadingProgress;

    /* renamed from: b */
    private ProgressBar downloadingProgressBar;

    public DownloadProgressDialog(Context context, OnClickListener onClickListener, OnClickListener onClickListener2) {
        super(context, R.style.Theme_NoTitle_Dialog);
        setOKCancelButton(R.string.version_upgrade_hide_dialog, onClickListener2, R.string.cancel, onClickListener);
    }

    @Override // com.sds.android.ttpod.common.p082a.BaseDialog
    /* renamed from: a */
    protected View inflate(Context context) {
        View inflate = LayoutInflater.from(context).inflate(R.layout.ktv_dialog_download_progress, (ViewGroup) null);
        this.textDownloadingProgress = (TextView) inflate.findViewById(R.id.text_downloading_progress);
        this.downloadingProgressBar = (ProgressBar) inflate.findViewById(R.id.downloading_progress_bar);
        setTitle("正在下载");
        return inflate;
    }

    @Override // com.sds.android.ttpod.common.p082a.BaseDialog
    /* renamed from: a */
    protected <T> T getDialog() {
        return null;
    }

    /* renamed from: a */
    public void updateContent3(int i, int i2) {
        this.textDownloadingProgress.setText("已下载" + (i / 1024) + "kb,总共" + (i2 > 0 ? (i2 / 1024) + "kb" : ""));
        this.downloadingProgressBar.setProgress(i2 > 0 ? (i * 100) / i2 : 0);
    }

    @Override // com.sds.android.ttpod.common.p082a.BaseDialog, android.app.Dialog
    public void show() {
        super.show();
    }

    @Override // com.sds.android.ttpod.common.p082a.BaseDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
    }
}
