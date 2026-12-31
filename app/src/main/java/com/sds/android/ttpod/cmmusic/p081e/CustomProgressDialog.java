package com.sds.android.ttpod.cmmusic.p081e;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.view.Gravity;
import android.widget.ImageView;
import android.widget.TextView;

import com.sds.android.ttpod.R;


/* renamed from: com.sds.android.ttpod.cmmusic.e.d */
/* loaded from: classes.dex */
public class CustomProgressDialog extends Dialog {

    /* renamed from: b */
    private static CustomProgressDialog customProgressDialog = null;

    /* renamed from: a */
    private Context context;

    public CustomProgressDialog(Context context, int i) {
        super(context, i);
        this.context = null;
    }

    /* renamed from: a */
    public static CustomProgressDialog getCustomProgressDialog2(Context context) {
        customProgressDialog = new CustomProgressDialog(context, R.style.CustomProgressDialog);
        customProgressDialog.setContentView(R.layout.cmmusic_custom_progressdialog);
        customProgressDialog.getWindow().getAttributes().gravity = Gravity.CENTER;
        return customProgressDialog;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        if (customProgressDialog != null) {
            ((AnimationDrawable) ((ImageView) customProgressDialog.findViewById(R.id.loadingImageView)).getBackground()).start();
        }
    }

    /* renamed from: a */
    public CustomProgressDialog getCustomProgressDialog(String str) {
        TextView textView = (TextView) customProgressDialog.findViewById(R.id.id_tv_loadingmsg);
        if (textView != null) {
            textView.setText(str);
        }
        return customProgressDialog;
    }
}
