package com.sds.android.ttpod.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;

/* loaded from: classes.dex */
public class NetworkLoadView extends FrameLayout implements ThemeManager.OnThemeLoadedListener {

    /* renamed from: a */
    private View networkLoadingFrame;

    /* renamed from: b */
    private View networkErrorFrame;

    /* renamed from: c */
    private ImageView onlineRefreshAnimation;

    /* renamed from: d */
    private TextView onlineRefreshText;

    /* renamed from: e */
    private TextView textviewLoadFailed;

    /* renamed from: f */
    private Animation animation2;

    /* renamed from: g */
    private ActionCallback17 actionCallback17;

    /* renamed from: h */
    private StateType stateType;

    /* renamed from: i */
    private int stateValue24;

    /* renamed from: j */
    private boolean isShowing;

    /* renamed from: k */
    private boolean isShowing2;

    /* renamed from: l */
    private View.OnClickListener onClickListener9;

    /* renamed from: com.sds.android.ttpod.widget.NetworkLoadView$a */
    /* loaded from: classes.dex */
    public enum StateType {
        LOADING,
        IDLE,
        FAILED
    }

    /* renamed from: com.sds.android.ttpod.widget.NetworkLoadView$b */
    /* loaded from: classes.dex */
    public interface ActionCallback17 {
        /* renamed from: a */
        void performAction64();
    }

    public NetworkLoadView(Context context) {
        super(context);
        this.actionCallback17 = null;
        this.stateType = StateType.IDLE;
        this.stateValue24 = 4;
        this.isShowing = false;
        this.isShowing2 = false;
        this.onClickListener9 = new View.OnClickListener() { // from class: com.sds.android.ttpod.widget.NetworkLoadView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NetworkLoadView.this.setLoadState(StateType.LOADING);
            }
        };
        initLoadingViewLayout(context);
    }

    public NetworkLoadView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.actionCallback17 = null;
        this.stateType = StateType.IDLE;
        this.stateValue24 = 4;
        this.isShowing = false;
        this.isShowing2 = false;
        this.onClickListener9 = new View.OnClickListener() { // from class: com.sds.android.ttpod.widget.NetworkLoadView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NetworkLoadView.this.setLoadState(StateType.LOADING);
            }
        };
        initLoadingViewLayout(context);
    }

    public NetworkLoadView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.actionCallback17 = null;
        this.stateType = StateType.IDLE;
        this.stateValue24 = 4;
        this.isShowing = false;
        this.isShowing2 = false;
        this.onClickListener9 = new View.OnClickListener() { // from class: com.sds.android.ttpod.widget.NetworkLoadView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NetworkLoadView.this.setLoadState(StateType.LOADING);
            }
        };
        initLoadingViewLayout(context);
    }

    /* renamed from: a */
    protected void initLoadingViewLayout(Context context) {
        LayoutInflater.from(context).inflate(R.layout.loading_view_layout, (ViewGroup) this, true);
        this.networkLoadingFrame = findViewById(R.id.network_loading_frame);
        this.networkErrorFrame = findViewById(R.id.network_error_frame);
        this.onlineRefreshAnimation = (ImageView) findViewById(R.id.online_refresh_animation);
        this.onlineRefreshText = (TextView) this.networkLoadingFrame.findViewById(R.id.online_refresh_text);
        this.textviewLoadFailed = (TextView) this.networkErrorFrame.findViewById(R.id.textview_load_failed);
        this.animation2 = AnimationUtils.loadAnimation(context, R.anim.rotate);
        this.networkErrorFrame.setOnClickListener(this.onClickListener9);
    }

    public void setOnStartLoadingListener(ActionCallback17 interfaceC2206b) {
        this.actionCallback17 = interfaceC2206b;
    }

    public void setLoadState(StateType enumC2205a) {
        this.stateType = enumC2205a;
        LogUtils.debug("NetworkLoadView", "NetworkLoadView.setLoadState-----> " + this.stateType + " mOnStartLoadingListener: " + this.actionCallback17);
        switch (this.stateType) {
            case IDLE:
                performAction40();
                return;
            case LOADING:
                performAction43();
                if (this.actionCallback17 != null) {
                    this.actionCallback17.performAction64();
                    return;
                }
                return;
            case FAILED:
                performAction41();
                return;
            default:
                return;
        }
    }

    @Override // com.sds.android.ttpod.framework.modules.theme.ThemeManager.OnThemeLoadedListener
    public void onThemeLoaded() {
        ColorStateList getColorStateList = ThemeManager.getColorStateList(ThemeElement.COMMON_CONTENT_TEXT);
        if (getColorStateList != null && this.textviewLoadFailed != null && this.onlineRefreshText != null) {
            this.textviewLoadFailed.setTextColor(getColorStateList);
            this.onlineRefreshText.setTextColor(getColorStateList);
        }
        Drawable getDrawable = ThemeManager.getDrawable("BackgroundMaskColor");
        ThemeManager.setBackgroundDrawable(this, getDrawable);
        ThemeManager.setBackgroundDrawable(this.networkLoadingFrame, getDrawable);
        ThemeManager.setBackgroundDrawable(this.networkErrorFrame, getDrawable);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        LogUtils.debug("NetworkLoadView", "NetworkLoadView.onWindowVisibilityChanged----->visibility " + i);
        if (getVisibility() == View.VISIBLE && this.stateType == StateType.LOADING) {
            performAction43();
        } else {
            setLoadState(this.stateType);
        }
    }

    /* renamed from: a */
    public void performAction43() {
        LogUtils.debug("NetworkLoadView", "NetworkLoadView.showLoadingAnimView-----> ");
        setVisibility(View.VISIBLE);
        this.networkLoadingFrame.setVisibility(View.VISIBLE);
        this.networkErrorFrame.setVisibility(View.INVISIBLE);
        performAction42();
    }

    /* renamed from: b */
    private void performAction42() {
        if ((!this.isShowing || this.isShowing2) && this.networkLoadingFrame.getVisibility() == View.VISIBLE && this.stateType == StateType.LOADING) {
            this.onlineRefreshAnimation.clearAnimation();
            this.onlineRefreshAnimation.startAnimation(this.animation2);
        }
    }

    /* renamed from: c */
    private void performAction41() {
        LogUtils.debug("NetworkLoadView", "NetworkLoadView.showLoadingFailedView-----> ");
        setVisibility(View.VISIBLE);
        this.networkLoadingFrame.setVisibility(View.INVISIBLE);
        this.networkErrorFrame.setVisibility(View.VISIBLE);
        this.onlineRefreshAnimation.clearAnimation();
    }

    public void setStartAnimationUntilVisibleToUser(boolean z) {
        this.isShowing = z;
    }

    public void setIsVisibleToUser(boolean z) {
        this.isShowing2 = z;
        if (z) {
            performAction42();
        }
    }

    public void setHideStyle(int i) {
        this.stateValue24 = i;
    }

    /* renamed from: d */
    private void performAction40() {
        LogUtils.debug("NetworkLoadView", "NetworkLoadView.hideAllView-----> ");
        setVisibility(this.stateValue24);
        this.onlineRefreshAnimation.clearAnimation();
    }
}
