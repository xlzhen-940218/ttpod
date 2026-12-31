package com.sds.android.ttpod.widget.dragupdatelist;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.TTPodApplication;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.utils.TimeUtils;

import java.util.concurrent.TimeUnit;

/* renamed from: com.sds.android.ttpod.widget.dragupdatelist.a */
/* loaded from: classes.dex */
public class DragUpdateHelper implements ModifySizeNotifyLayout.ActionCallback {

    /* renamed from: a */
    private float ratio19;

    /* renamed from: b */
    private boolean isEnabled39;

    /* renamed from: c */
    private ModifySizeNotifyLayout modifySizeNotifyLayout;

    /* renamed from: f */
    private ActionCallback24 actionCallback242;

    /* renamed from: d */
    private ViewHolder5 viewHolder5 = null;

    /* renamed from: e */
    private int stateValue31 = -1;

    /* renamed from: g */
    private ActionCallback23 actionCallback232 = null;

    /* compiled from: DragUpdateHelper.java */
    /* renamed from: com.sds.android.ttpod.widget.dragupdatelist.a$b */
    /* loaded from: classes.dex */
    public interface ActionCallback23 {
        /* renamed from: a */
        void handleView14(View view);

        /* renamed from: a */
        boolean checkCondition21();

        /* renamed from: b */
        void performAction60();

        /* renamed from: c */
        void performAction59();
    }

    /* compiled from: DragUpdateHelper.java */
    /* renamed from: com.sds.android.ttpod.widget.dragupdatelist.a$c */
    /* loaded from: classes.dex */
    public interface ActionCallback24 {
        void onStartRefreshEvent();
    }

    /* renamed from: a */
    public void handleContext6(Context context, ActionCallback23 interfaceC2272b) {
        if (interfaceC2272b == null) {
            throw new IllegalArgumentException("OnDragUpdateListener can not be null");
        }
        this.modifySizeNotifyLayout = (ModifySizeNotifyLayout) View.inflate(context, R.layout.drag_update_list_header, null);
        this.modifySizeNotifyLayout.setOnShowStateChangedListener(this);
        this.actionCallback232 = interfaceC2272b;
    }

    /* renamed from: a */
    public void setActionCallback242(ActionCallback24 interfaceC2273c) {
        this.actionCallback242 = interfaceC2273c;
    }

    /* renamed from: a */
    public void updateContent30(int i) {
        if (this.viewHolder5 != null) {
            this.viewHolder5.updateContent29(i);
        }
    }

    /* renamed from: a */
    public void handleColorStateList3(ColorStateList colorStateList) {
        if (this.viewHolder5 != null) {
            this.viewHolder5.handleColorStateList2(colorStateList);
        }
    }

    /* renamed from: a */
    public void performAction38() {
        this.modifySizeNotifyLayout.performAction2();
    }

    /* renamed from: b */
    public void performAction37() {
        if (this.viewHolder5 == null) {
            this.viewHolder5 = new ViewHolder5(this.modifySizeNotifyLayout.findViewById(R.id.drag_update_layout));
            this.actionCallback232.handleView14(this.modifySizeNotifyLayout);
        }
    }

    /* renamed from: a */
    public void handleMotionEvent8(MotionEvent motionEvent) {
        boolean z = true;
        switch (motionEvent.getAction()) {
            case 0:
                this.isEnabled39 = false;
                return;
            case 1:
            case 3:
            case 4:
                int showState = this.modifySizeNotifyLayout.getShowState();
                if (showState != 2 && showState != 1) {
                    z = false;
                }
                if (this.isEnabled39 && z) {
                    this.isEnabled39 = false;
                    this.actionCallback232.performAction59();
                    this.modifySizeNotifyLayout.performAction2();
                    return;
                }
                return;
            case 2:
                float y = motionEvent.getY();
                if (this.isEnabled39) {
                    if (!this.actionCallback232.checkCondition21()) {
                        this.isEnabled39 = false;
                    }
                } else if (this.actionCallback232.checkCondition21()) {
                    this.ratio19 = y;
                    this.isEnabled39 = true;
                }
                if (this.isEnabled39) {
                    float f = y - this.ratio19;
                    this.modifySizeNotifyLayout.checkCondition(computeValue14(f));
                    if (f > 1.0f) {
                        this.actionCallback232.performAction60();
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* renamed from: a */
    private int computeValue14(float f) {
        ModifySizeNotifyLayout modifySizeNotifyLayout = this.modifySizeNotifyLayout;
        int paddingBottom = modifySizeNotifyLayout.getPaddingBottom() + modifySizeNotifyLayout.getChildAt(0).getMeasuredHeight() + modifySizeNotifyLayout.getPaddingTop();
        if (f > paddingBottom) {
            f = ((f - paddingBottom) * 0.2f) + paddingBottom;
        }
        return (int) f;
    }

    /* renamed from: c */
    public int computeValue10() {
        return this.modifySizeNotifyLayout.getHeight();
    }

    @Override // com.sds.android.ttpod.widget.dragupdatelist.ModifySizeNotifyLayout.InterfaceC2270a
    /* renamed from: b */
    public void updateContent39(int i) {
        switch (i) {
            case 0:
                this.viewHolder5.performAction35();
                break;
            case 1:
                if (this.stateValue31 == 0) {
                    this.viewHolder5.performAction35();
                    break;
                } else {
                    this.viewHolder5.performAction34();
                    break;
                }
            case 2:
                this.viewHolder5.performAction33();
                break;
            case 3:
                this.viewHolder5.performAction32();
                break;
            case 5:
                if (this.actionCallback242 != null) {
                    this.actionCallback242.onStartRefreshEvent();
                    break;
                }
                break;
        }
        this.stateValue31 = i;
    }

    /* renamed from: d */
    public TextView getTextView2() {
        if (this.viewHolder5 == null) {
            return null;
        }
        return this.viewHolder5.onlineRefreshTitle;
    }

    /* renamed from: e */
    public TextView getTextView() {
        if (this.viewHolder5 != null) {
            TextView textView = this.viewHolder5.onlineRefreshContent;
            if (textView.getVisibility() != View.VISIBLE) {
                textView.setVisibility(View.VISIBLE);
                return textView;
            }
            return textView;
        }
        return null;
    }

    /* renamed from: f */
    public void performAction36() {
        this.viewHolder5.setTimeMs10(System.currentTimeMillis());
    }

    /* compiled from: DragUpdateHelper.java */
    /* renamed from: com.sds.android.ttpod.widget.dragupdatelist.a$a */
    /* loaded from: classes.dex */
    public static class ViewHolder5 {

        /* renamed from: a */
        private long timeMs10;

        /* renamed from: b */
        private ImageView onlineRefreshIcon;

        /* renamed from: c */
        private TextView onlineRefreshTitle;

        /* renamed from: d */
        private TextView onlineRefreshContent;

        /* renamed from: e */
        private Animation animation5;

        /* renamed from: f */
        private Animation animation6 = new RotateAnimation(-180.0f, 0.0f, 1, 0.5f, 1, 0.5f);

        /* renamed from: g */
        private Animation animation7;

        /* renamed from: h */
        private String title2;

        /* renamed from: i */
        private String title3;

        public ViewHolder5(View view) {
            this.onlineRefreshIcon = (ImageView) view.findViewById(R.id.online_refresh_icon);
            this.onlineRefreshTitle = (TextView) view.findViewById(R.id.online_refresh_title);
            this.onlineRefreshContent = (TextView) view.findViewById(R.id.online_refresh_content);
            this.animation5 = AnimationUtils.loadAnimation(view.getContext(), R.anim.rotate);
            this.animation6.setDuration(500L);
            this.animation6.setFillEnabled(true);
            this.animation6.setFillAfter(true);
            this.animation7 = new RotateAnimation(180.0f, 0.0f, 1, 0.5f, 1, 0.5f);
            this.animation7.setDuration(500L);
            this.animation7.setFillEnabled(true);
            this.animation7.setFillAfter(true);
            this.timeMs10 = 0L;
            BaseApplication c = TTPodApplication.getApplication();
            this.title2 = c.getString(R.string.release_refresh);
            this.title3 = c.getString(R.string.refreshing_prompt);
        }

        /* renamed from: a */
        public void updateContent29(int i) {
            this.onlineRefreshTitle.setTextColor(i);
            this.onlineRefreshTitle.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        }

        /* renamed from: a */
        public void handleColorStateList2(ColorStateList colorStateList) {
            if (colorStateList != null) {
                this.onlineRefreshTitle.setTextColor(colorStateList);
                this.onlineRefreshTitle.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            }
        }

        /* renamed from: a */
        public void performAction35() {
            this.onlineRefreshIcon.clearAnimation();
            this.onlineRefreshIcon.setImageResource(R.drawable.img_drag_refresh);
            performAction31();
        }

        /* renamed from: e */
        private void performAction31() {
            if (this.timeMs10 == 0) {
                this.onlineRefreshTitle.setText(this.title2);
            } else {
                this.onlineRefreshTitle.setText(TimeUtils.formatRelativeTime(TTPodApplication.getApplication(), TimeUnit.MILLISECONDS.toSeconds(this.timeMs10)).toString() + "刷新");
            }
        }

        /* renamed from: a */
        public void setTimeMs10(long j) {
            this.timeMs10 = j;
        }

        /* renamed from: b */
        public void performAction34() {
            this.onlineRefreshIcon.clearAnimation();
            this.onlineRefreshIcon.setImageResource(R.drawable.img_drag_refresh);
            this.onlineRefreshIcon.startAnimation(this.animation6);
            performAction31();
        }

        /* renamed from: c */
        public void performAction33() {
            this.onlineRefreshIcon.clearAnimation();
            this.onlineRefreshIcon.setImageResource(R.drawable.img_drag_refresh);
            this.onlineRefreshIcon.startAnimation(this.animation7);
            performAction31();
        }

        /* renamed from: d */
        public void performAction32() {
            this.onlineRefreshIcon.clearAnimation();
            this.onlineRefreshIcon.setImageResource(R.drawable.img_drag_refresh);
            this.onlineRefreshIcon.startAnimation(this.animation5);
            this.onlineRefreshTitle.setText(this.title3);
            this.timeMs10 = System.currentTimeMillis();
        }
    }
}
