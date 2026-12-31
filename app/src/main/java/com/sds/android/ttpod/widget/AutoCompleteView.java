package com.sds.android.ttpod.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import java.util.List;

/* renamed from: com.sds.android.ttpod.widget.a */
/* loaded from: classes.dex */
public class AutoCompleteView extends PopupWindow {

    /* renamed from: a */
    private static final int CONST_VALUE = DisplayUtils.dp2px(240);

    /* renamed from: b */
    private ViewGroup containerview;

    /* renamed from: c */
    private Context context;

    /* renamed from: d */
    private ActionCallback3 actionCallback3;

    /* renamed from: e */
    private final ViewGroup scrollContainer;

    /* renamed from: f */
    private int stateValue;

    /* renamed from: g */
    private int stateValue2;

    /* renamed from: h */
    private int stateValue3;

    /* renamed from: i */
    private Drawable drawable;

    /* renamed from: j */
    private int height;

    /* renamed from: k */
    private Handler handler;

    /* renamed from: l */
    private View.OnClickListener onClickListener;

    /* compiled from: AutoCompleteView.java */
    /* renamed from: com.sds.android.ttpod.widget.a$a */
    /* loaded from: classes.dex */
    public interface ActionCallback3 {
        /* renamed from: a */
        void updateContent40(String str);
    }

    /* renamed from: a */
    public void updateContent(int i, int i2) {
        this.stateValue = i;
        this.stateValue2 = i2;
    }

    /* renamed from: a */
    public void handleDrawable(Drawable drawable) {
        if (drawable != null) {
            this.height = drawable.getIntrinsicHeight();
        } else {
            this.height = 0;
        }
        this.drawable = drawable;
    }

    /* renamed from: a */
    public void setHeight(int i) {
        this.height = i;
    }

    /* renamed from: b */
    public void setStateValue3(int i) {
        this.stateValue3 = i;
    }

    public AutoCompleteView(Context context) {
        super(context);
        this.stateValue = 4;
        this.stateValue2 = this.stateValue << 1;
        this.stateValue3 = 10;
        this.handler = new Handler() { // from class: com.sds.android.ttpod.widget.a.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 1) {
                    AutoCompleteView.this.performAction();
                }
            }
        };
        this.onClickListener = new View.OnClickListener() { // from class: com.sds.android.ttpod.widget.a.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String obj = ((TextView) view).getText().toString();
                if (AutoCompleteView.this.actionCallback3 != null) {
                    AutoCompleteView.this.actionCallback3.updateContent40(obj);
                }
            }
        };
        this.context = context;
        View inflate = LayoutInflater.from(context).inflate(R.layout.dialog_auto_complete, (ViewGroup) null);
        setContentView(inflate);
        this.containerview = (ViewGroup) inflate.findViewById(R.id.containerView);
        this.scrollContainer = (ViewGroup) inflate.findViewById(R.id.scroll_container);
        setBackgroundDrawable(new ColorDrawable(0));
        setAnimationStyle(R.style.auto_complete_popup);
        setTouchable(true);
        setOutsideTouchable(true);
    }

    /* renamed from: a */
    public void setupClickListeners(String str) {
        boolean z = this.height > 0 && this.drawable != null;
        if (z) {
            View view = new View(this.context);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, this.height);
            view.setBackground(this.drawable);
            this.containerview.addView(view, layoutParams);
        }
        TextView textView = new TextView(this.context);
        textView.setText(str);
        textView.setBackgroundResource(R.drawable.xml_listselector_item_default);
        textView.setTextColor(Color.parseColor("#666666"));
        textView.setTextSize(15.0f);
        textView.setPadding(10, this.stateValue3, 0, this.stateValue3);
        textView.setGravity(16);
        textView.setClickable(true);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        textView.setOnClickListener(this.onClickListener);
        if (this.containerview.getChildCount() > (z ? 6 : 0) + 6 && this.scrollContainer.getTag() == null) {
            ViewGroup.LayoutParams layoutParams3 = this.scrollContainer.getLayoutParams();
            layoutParams3.height = CONST_VALUE;
            if (z) {
                layoutParams3.height += this.height * 6;
            }
            this.scrollContainer.setTag(Integer.valueOf(layoutParams3.height));
            this.scrollContainer.setLayoutParams(layoutParams3);
        }
        if (this.containerview.getTag() != null) {
            ViewGroup.LayoutParams layoutParams4 = this.scrollContainer.getLayoutParams();
            layoutParams4.height = -2;
            this.scrollContainer.setLayoutParams(layoutParams4);
            this.scrollContainer.setTag(null);
        }
        this.containerview.addView(textView, layoutParams2);
    }

    /* renamed from: a */
    public void performAction3() {
        if (this.containerview.getChildCount() > 0) {
            this.containerview.removeAllViews();
        }
    }

    /* renamed from: a */
    public void handleStringList(List<String> list, boolean z) {
        if (!z) {
            performAction3();
        }
        int size = list != null ? list.size() : 0;
        for (int i = 0; i < size; i++) {
            setupClickListeners(list.get(i));
        }
    }

    /* renamed from: a */
    public void setActionCallback3(ActionCallback3 interfaceC2253a) {
        this.actionCallback3 = interfaceC2253a;
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        setWidth(view.getWidth() - this.stateValue);
        setHeight(-2);
        try {
            super.showAsDropDown(view, this.stateValue, -this.stateValue2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        this.handler.sendEmptyMessageDelayed(1, 200L);
    }

    /* renamed from: b */
    public void performAction2() {
        this.handler.removeMessages(1);
    }

    /* renamed from: c */
    public void performAction() {
        if (isShowing()) {
            try {
                super.dismiss();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public void handleView(View view) {
        if (this.containerview.getChildCount() == 0) {
            performAction();
        } else if (!isShowing()) {
            showAsDropDown(view);
        }
    }
}
