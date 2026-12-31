package com.sds.android.ttpod.widget;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.ImageButton;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.widget.MediaController;

/* renamed from: com.sds.android.ttpod.widget.e */
/* loaded from: classes.dex */
public class MediaTitleBanner {

    /* renamed from: a */
    private PopupWindow popupWindow;

    /* renamed from: b */
    private Context context;

    /* renamed from: c */
    private int stateValue;

    /* renamed from: d */
    private View view;

    /* renamed from: e */
    private View view2;

    /* renamed from: f */
    private ImageButton titleBack;

    /* renamed from: g */
    private TextView titleContent;

    /* renamed from: h */
    private MediaController.ActionCallback15 actionCallback15;

    /* renamed from: i */
    private MediaController.ActionCallback16 actionCallback16;

    /* renamed from: j */
    private Handler handler = new Handler() { // from class: com.sds.android.ttpod.widget.e.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    MediaTitleBanner.this.performAction3();
                    return;
                default:
                    return;
            }
        }
    };

    public MediaTitleBanner(Context context) {
        this.context = context;
        this.view2 = View.inflate(this.context, R.layout.media_title_banner, null);
        this.titleBack = (ImageButton) this.view2.findViewById(R.id.title_back);
        this.titleContent = (TextView) this.view2.findViewById(R.id.title_content);
        performAction();
    }

    /* renamed from: a */
    public void setupClickListeners(View.OnClickListener onClickListener) {
        this.titleBack.setOnClickListener(onClickListener);
    }

    /* renamed from: c */
    private void performAction() {
        this.popupWindow = new PopupWindow(this.context);
        this.popupWindow.setFocusable(false);
        this.popupWindow.setBackgroundDrawable(null);
        this.popupWindow.setOutsideTouchable(true);
        this.stateValue = 16973824;
    }

    /* renamed from: a */
    public void handleView(View view) {
        this.view = view;
        this.popupWindow.setContentView(this.view2);
        this.popupWindow.setWidth(-1);
        this.popupWindow.setHeight(-2);
    }

    /* renamed from: a */
    public void updateContent(CharSequence charSequence) {
        this.titleContent.setText(charSequence);
    }

    /* renamed from: a */
    public void performAction3() {
        if (this.popupWindow.isShowing()) {
            try {
                this.popupWindow.dismiss();
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
            }
            if (this.actionCallback15 != null) {
                this.actionCallback15.performAction45();
            }
        }
    }

    /* renamed from: b */
    public void performAction2() {
        updateContent2(3000L);
    }

    /* renamed from: a */
    public void updateContent2(long j) {
        if (!this.popupWindow.isShowing()) {
            int[] iArr = new int[2];
            this.view.getLocationOnScreen(iArr);
            Rect rect = new Rect(iArr[0], iArr[1], iArr[0] + this.view.getWidth(), iArr[1] + this.view.getHeight());
            this.popupWindow.setAnimationStyle(this.stateValue);
            this.popupWindow.showAtLocation(this.view, 0, rect.left, rect.top);
            if (this.actionCallback16 != null) {
                this.actionCallback16.performAction44();
            }
            if (j != 0) {
                this.handler.removeMessages(1);
                this.handler.sendMessageDelayed(this.handler.obtainMessage(1), j);
            }
        }
    }
}
