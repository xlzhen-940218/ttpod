package com.sds.android.ttpod.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.widget.IconTextView;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import com.sds.android.ttpod.utils.ThemeUtils;

/* loaded from: classes.dex */
public class StateView extends FrameLayout implements ThemeManager.OnThemeLoadedListener {

    /* renamed from: a */
    private View view6;

    /* renamed from: b */
    private ViewGroup viewGroup2;

    /* renamed from: c */
    private View view7;

    /* renamed from: d */
    private View view8;

    /* renamed from: e */
    private View onlineRefreshAnimation2;

    /* renamed from: f */
    private TextView onlineRefreshText2;

    /* renamed from: g */
    private Animation animation4;

    /* renamed from: h */
    private ActionCallback22 actionCallback222;

    /* renamed from: i */
    private View.OnClickListener onClickListener11;

    /* renamed from: com.sds.android.ttpod.widget.StateView$a */
    /* loaded from: classes.dex */
    public interface ActionCallback22 {
        /* renamed from: a */
        void performAction61();
    }

    /* renamed from: com.sds.android.ttpod.widget.StateView$b */
    /* loaded from: classes.dex */
    public enum ResultStatus {
        LOADING,
        SUCCESS,
        FAILED,
        NO_DATA
    }

    public StateView(Context context) {
        this(context, null);
    }

    public StateView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public StateView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.onClickListener11 = new View.OnClickListener() { // from class: com.sds.android.ttpod.widget.StateView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (StateView.this.actionCallback222 != null) {
                    StateView.this.actionCallback222.performAction61();
                }
            }
        };
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.StateView);
        int failed_view_id = obtainStyledAttributes.getResourceId(R.styleable.StateView_failed_view, -1);
        int success_view_id = obtainStyledAttributes.getResourceId(R.styleable.StateView_success_view, -1);
        int loading_view_id = obtainStyledAttributes.getResourceId(R.styleable.StateView_loading_view, R.layout.loadingview_loading);
        int nodata_view_id = obtainStyledAttributes.getResourceId(R.styleable.StateView_nodata_view, -1);
        LayoutInflater from = LayoutInflater.from(context);
        if (failed_view_id != -1) {
            this.view7 = from.inflate(failed_view_id, (ViewGroup) null);
            addView(this.view7, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
            this.view7.setOnClickListener(this.onClickListener11);
        }
        if (success_view_id != -1) {
            this.viewGroup2 = (ViewGroup) from.inflate(success_view_id, (ViewGroup) null);
            addView(this.viewGroup2, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        }
        if (loading_view_id != -1) {
            this.view6 = from.inflate(loading_view_id, (ViewGroup) null);
            addView(this.view6, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        }
        if (nodata_view_id != -1) {
            this.view8 = from.inflate(nodata_view_id, (ViewGroup) null);
            addView(this.view8, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        }
        this.onlineRefreshAnimation2 = this.view6.findViewById(R.id.online_refresh_animation);
        this.onlineRefreshText2 = (TextView) this.view6.findViewById(R.id.online_refresh_text);
        this.animation4 = AnimationUtils.loadAnimation(context, R.anim.rotate);
        setState(ResultStatus.SUCCESS);
    }

    public void setFailedView(View view) {
        if (this.view7 != null) {
            removeView(view);
        }
        this.view7 = view;
        if (this.view7 != null) {
            this.view7.setOnClickListener(this.onClickListener11);
        }
        addView(view);
    }

    public void setSuccessView(View view) {
        if (this.viewGroup2 != null) {
            removeView(view);
        }
        this.viewGroup2 = (ViewGroup) view;
        addView(view);
    }

    public void setLoadingView(View view) {
        if (this.view6 != null) {
            removeView(this.view6);
        }
        this.view6 = view;
        addView(view);
    }

    public void setNodataView(View view) {
        if (this.view8 != null) {
            removeView(this.view8);
        }
        this.view8 = view;
        addView(view);
    }

    public void setState(ResultStatus enumC2248b) {
        if (this.view6 != null) {
            this.view6.setVisibility(enumC2248b == ResultStatus.LOADING ? View.VISIBLE : View.GONE);
        }
        if (this.viewGroup2 != null) {
            this.viewGroup2.setVisibility(enumC2248b == ResultStatus.SUCCESS ? View.VISIBLE : View.GONE);
        }
        if (this.view7 != null) {
            this.view7.setVisibility(enumC2248b == ResultStatus.FAILED ? View.VISIBLE : View.GONE);
        }
        if (this.view8 != null) {
            this.view8.setVisibility(enumC2248b != ResultStatus.NO_DATA ? View.GONE : View.VISIBLE);
        }
        if (enumC2248b == ResultStatus.LOADING) {
            this.onlineRefreshAnimation2.startAnimation(this.animation4);
        } else {
            this.onlineRefreshAnimation2.clearAnimation();
        }
    }

    @Override // com.sds.android.ttpod.framework.modules.theme.ThemeManager.OnThemeLoadedListener
    public void onThemeLoaded() {
        ThemeManager.applyTheme(this, "BackgroundMaskColor");
        bindViews3();
        ThemeManager.applyTheme(this.view6, "BackgroundMaskColor");
        applyThemeStyle5();
        ColorStateList getColorStateList = ThemeManager.getColorStateList(ThemeElement.COMMON_CONTENT_TEXT);
        if (getColorStateList != null) {
            this.onlineRefreshText2.setTextColor(getColorStateList);
            if (this.view7 != null && (this.view7 instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) this.view7;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if ((childAt instanceof TextView) && childAt.getId() != R.id.no_data_action_view) {
                        ((TextView) childAt).setTextColor(getColorStateList);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private void applyThemeStyle5() {
        IconTextView iconTextView;
        ThemeManager.applyTheme(this.view8, "BackgroundMaskColor");
        if (this.view8 != null && (iconTextView = (IconTextView) this.view8.findViewById(R.id.icon_no_data)) != null) {
            ThemeUtils.applyIconTextColor(iconTextView, ThemeElement.TILE_SUB_TEXT);
        }
    }

    /* renamed from: b */
    private void bindViews3() {
        ThemeManager.applyTheme(this.view7, "BackgroundMaskColor");
        if (this.view7 != null) {
            IconTextView iconTextView = (IconTextView) this.view7.findViewById(R.id.no_media_icon);
            if (iconTextView != null) {
                ThemeUtils.applyIconTextColor(iconTextView, ThemeElement.SONG_LIST_ITEM_TEXT);
            }
            TextView textView = (TextView) this.view7.findViewById(R.id.textview_load_failed);
            if (textView != null) {
                ThemeManager.applyTheme(textView, ThemeElement.SONG_LIST_ITEM_TEXT);
            }
        }
    }

    public void setOnRetryRequestListener(ActionCallback22 interfaceC2247a) {
        this.actionCallback222 = interfaceC2247a;
    }
}
