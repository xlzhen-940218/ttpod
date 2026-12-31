package com.sds.android.ttpod.component;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.common.widget.IconTextView;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import com.sds.android.ttpod.utils.ThemeUtils;
import com.sds.android.ttpod.widget.ActionBarFrameLayout;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.sds.android.ttpod.component.a */
/* loaded from: classes.dex */
public final class ActionBarController implements ThemeManager.OnThemeLoadedListener {

    /* renamed from: a */
    private ActionBarFrameLayout actionBarFrameLayout;

    /* renamed from: b */
    private TextView textTitle;

    /* renamed from: c */
    private LinearLayout linearAction;

    /* renamed from: d */
    private RelativeLayout relativeCustom;

    /* renamed from: e */
    private Animation animation;

    /* renamed from: f */
    private List<ViewHolder> c1070aList = new ArrayList();

    /* renamed from: g */
    private ActionCallback2 actionCallback2;

    /* renamed from: h */
    private ActionCallback2 actionCallback22;

    /* renamed from: i */
    private IconTextView itvAvatar;

    /* renamed from: j */
    private View linearTitle;

    /* renamed from: k */
    private boolean isEnabled;

    /* renamed from: l */
    private View viewBottomDivider;

    /* renamed from: m */
    private View searchInputLayout;

    /* renamed from: n */
    private boolean isEnabled2;

    /* compiled from: ActionBarController.java */
    /* renamed from: com.sds.android.ttpod.component.a$b */
    /* loaded from: classes.dex */
    public interface ActionCallback {
        /* renamed from: a */
        void showActionPopup(ViewHolder c1070a);
    }

    /* compiled from: ActionBarController.java */
    /* renamed from: com.sds.android.ttpod.component.a$c */
    /* loaded from: classes.dex */
    public interface ActionCallback2 {
        /* renamed from: a */
        void handleActionBarController(ActionBarController actionBarController);
    }

    private ActionBarController(ActionBarFrameLayout actionBarFrameLayout) {
        this.actionBarFrameLayout = actionBarFrameLayout;
        this.linearTitle = actionBarFrameLayout.findViewById(R.id.linear_title);
        this.textTitle = (TextView) actionBarFrameLayout.findViewById(R.id.text_title);
        this.linearAction = (LinearLayout) actionBarFrameLayout.findViewById(R.id.linear_action);
        this.relativeCustom = (RelativeLayout) actionBarFrameLayout.findViewById(R.id.relative_custom);
        this.itvAvatar = (IconTextView) actionBarFrameLayout.findViewById(R.id.itv_avatar);
        updateContent17(false);
        this.searchInputLayout = actionBarFrameLayout.findViewById(R.id.search_input_layout);
        this.searchInputLayout.setVisibility(View.GONE);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.sds.android.ttpod.component.a.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (view != ActionBarController.this.linearTitle || ActionBarController.this.actionCallback2 == null) {
                    if (view == ActionBarController.this.actionBarFrameLayout && ActionBarController.this.actionCallback22 != null) {
                        ActionBarController.this.actionCallback22.handleActionBarController(ActionBarController.this);
                        return;
                    }
                    return;
                }
                ActionBarController.this.actionCallback2.handleActionBarController(ActionBarController.this);
            }
        };
        this.viewBottomDivider = actionBarFrameLayout.findViewById(R.id.view_bottom_divider);
        this.viewBottomDivider.setVisibility(View.GONE);
        this.actionBarFrameLayout.setOnClickListener(onClickListener);
        this.linearTitle.setOnClickListener(onClickListener);
        final View findViewById = actionBarFrameLayout.findViewById(R.id.relative_title);
        if (findViewById != null) {
            this.actionBarFrameLayout.postDelayed(new Runnable() { // from class: com.sds.android.ttpod.component.a.2
                @Override // java.lang.Runnable
                public void run() {
                    Rect rect = new Rect();
                    findViewById.getHitRect(rect);
                    ActionBarController.this.actionBarFrameLayout.setTouchArea(rect);
                }
            }, 300L);
        }
    }

    /* renamed from: a */
    public View getViewValue() {
        this.searchInputLayout.setVisibility(View.VISIBLE);
        return this.searchInputLayout;
    }

    /* renamed from: b */
    public IconTextView getItvAvatar() {
        return this.itvAvatar;
    }

    /* renamed from: a */
    public void updateContent19(boolean z) {
        this.linearAction.setVisibility(z ? View.INVISIBLE : View.VISIBLE);
    }

    /* renamed from: a */
    public void updateContent21(int i) {
        this.actionBarFrameLayout.setBackground(new ColorDrawable(i));
    }

    /* renamed from: a */
    public void updateContent20(CharSequence charSequence) {
        this.textTitle.setText(charSequence);
    }

    /* renamed from: b */
    public void updateContent18(int i) {
        this.textTitle.setText(i);
    }

    /* renamed from: b */
    public void updateContent17(boolean z) {
        this.isEnabled2 = z;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.itvAvatar.getLayoutParams();
        if (z) {
            int m7229a = DisplayUtils.dp2px(8);
            marginLayoutParams.leftMargin = m7229a;
            marginLayoutParams.rightMargin = (m7229a >> 2) * 3;
        } else {
            marginLayoutParams.leftMargin = 0;
            marginLayoutParams.rightMargin = 0;
        }
        this.itvAvatar.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: c */
    public void updateContent16(int i) {
        this.textTitle.setTextColor(i);
    }

    /* renamed from: c */
    public void updateContent15(boolean z) {
        this.actionBarFrameLayout.setVisibility(z ? View.VISIBLE : View.GONE);
        this.actionBarFrameLayout.requestLayout();
    }

    /* renamed from: c */
    public boolean checkCondition9() {
        return this.actionBarFrameLayout.getVisibility() == View.VISIBLE;
    }

    /* renamed from: a */
    public void setActionCallback2(ActionCallback2 interfaceC1073c) {
        this.actionCallback2 = interfaceC1073c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void hiddenImageProgress(View view) {
        if (view.getVisibility() == View.VISIBLE) {
            view.clearAnimation();
            view.setVisibility(View.GONE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void handleView2(View view) {
        if (view.getVisibility() != View.VISIBLE) {
            view.setAnimation(getAnimationValue());
            view.setVisibility(View.VISIBLE);
        }
    }

    /* renamed from: e */
    private Animation getAnimationValue() {
        if (this.animation == null) {
            this.animation = AnimationUtils.loadAnimation(getContextValue(), R.anim.unlimited_rotate);
        }
        return this.animation;
    }

    /* renamed from: f */
    private Context getContextValue() {
        return this.actionBarFrameLayout.getContext();
    }

    /* renamed from: a */
    public static ActionBarController getActionBarControllerValue(View view) {
        ActionBarFrameLayout actionBarFrameLayout;
        if (view instanceof ActionBarFrameLayout) {
            actionBarFrameLayout = (ActionBarFrameLayout) view;
        } else {
            actionBarFrameLayout = (ActionBarFrameLayout) view.findViewById(R.id.view_switcher_standard_dialog_header);
        }
        if (actionBarFrameLayout == null) {
            throw new IllegalArgumentException("there's no dialog header layout in this view");
        }
        return new ActionBarController(actionBarFrameLayout);
    }

    /* renamed from: d */
    public ViewHolder getViewHolder2(int i) {
        return getViewHolder4(getContextValue().getResources().getDrawable(i));
    }

    /* renamed from: a */
    public ViewHolder getViewHolder4(Drawable drawable) {
        return getViewHolder3(drawable, (String) null);
    }

    /* renamed from: a */
    public ViewHolder getViewHolder3(Drawable drawable, String str) {
        ViewHolder inflateActionBarAction = inflateActionBarAction(str);
        inflateActionBarAction.showTextOrImage(0);
        inflateActionBarAction.setDrawable(drawable);
        return inflateActionBarAction;
    }

    /* renamed from: e */
    public ViewHolder getViewHolder(int i) {
        ViewHolder inflateActionBarAction = inflateActionBarAction((String) null);
        inflateActionBarAction.showTextOrImage(1);
        inflateActionBarAction.setText(i);
        return inflateActionBarAction;
    }

    @Override // com.sds.android.ttpod.framework.modules.theme.ThemeManager.OnThemeLoadedListener
    public void onThemeLoaded() {
        int i = 0;
        if (this.actionBarFrameLayout != null) {
            ThemeManager.applySizedTheme(this.actionBarFrameLayout, -1, this.actionBarFrameLayout.getResources().getDimensionPixelSize(R.dimen.dialog_header_height), ThemeElement.TOP_BAR_BACKGROUND);
        }
        if (!this.isEnabled) {
            if (ThemeManager.getThemeObject(ThemeElement.TOP_BAR_SEPARATOR, true, false) != null) {
                this.viewBottomDivider.setVisibility(View.VISIBLE);
                ThemeManager.applyTheme(this.viewBottomDivider, ThemeElement.TOP_BAR_SEPARATOR);
            } else {
                this.viewBottomDivider.setVisibility(View.GONE);
            }
        }
        while (true) {
            int i2 = i;
            if (i2 >= this.linearAction.getChildCount()) {
                break;
            }
            TextView textView = (TextView) this.linearAction.getChildAt(i2).findViewById(R.id.text_variable);
            if (textView.getVisibility() == View.VISIBLE) {
                ThemeManager.applyTheme(textView, ThemeElement.TOP_BAR_TEXT);
            }
            i = i2 + 1;
        }
        ThemeManager.applyTheme(this.textTitle, ThemeElement.TOP_BAR_TEXT);
        if (!this.isEnabled2) {
            Drawable getDrawable = ThemeManager.getDrawable(ThemeElement.TOP_BAR_BACK_IMAGE);
            if (getDrawable != null) {
                this.itvAvatar.setImageDrawable(getDrawable);
                return;
            }
            this.itvAvatar.setText(R.string.icon_arrow_left);
            ThemeUtils.applyIconTextColor(this.itvAvatar, ThemeElement.TOP_BAR_TEXT);
        }
    }

    /* renamed from: d */
    public void performAction12() {
        this.viewBottomDivider.setVisibility(View.VISIBLE);
        this.isEnabled = true;
    }

    /* renamed from: a */
    private ViewHolder inflateActionBarAction(String str) {
        View inflate = LayoutInflater.from(getContextValue()).inflate(R.layout.action_bar_action, (ViewGroup) this.linearAction, false);
        ViewHolder c1070a = new ViewHolder(inflate);
        if (str != null) {
            inflate.findViewById(R.id.image_variable).setContentDescription(str);
        }
        this.linearAction.addView(inflate);
        this.c1070aList.add(c1070a);
        return c1070a;
    }

    /* compiled from: ActionBarController.java */
    /* renamed from: com.sds.android.ttpod.component.a$a */
    /* loaded from: classes.dex */
    public final class ViewHolder {

        /* renamed from: b */
        private View actionBarAction;

        /* renamed from: c */
        private RelativeLayout relativeVariable;

        /* renamed from: d */
        private IconTextView imageProgress;

        /* renamed from: e */
        private TextView textVariable;

        /* renamed from: f */
        private IconTextView imageVariable;

        /* renamed from: g */
        private ActionCallback actionCallback;

        /* renamed from: h */
        private Object data;

        /* renamed from: i */
        private boolean isEnabled3;

        private ViewHolder(View view) {
            this.isEnabled3 = true;
            this.actionBarAction = view;
            this.relativeVariable = (RelativeLayout) view.findViewById(R.id.relative_variable);
            this.imageProgress = (IconTextView) view.findViewById(R.id.image_progress);
            this.textVariable = (TextView) view.findViewById(R.id.text_variable);
            this.imageVariable = (IconTextView) view.findViewById(R.id.image_variable);
            this.imageProgress.setVisibility(View.INVISIBLE);
            this.relativeVariable.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.component.a.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (ViewHolder.this.actionCallback != null && !ViewHolder.this.checkCondition7()) {
                        ViewHolder.this.actionCallback.showActionPopup(ViewHolder.this);
                    }
                }
            });
        }

        /* renamed from: a */
        public void updateContent13(boolean z) {
            this.isEnabled3 = z;
            if (checkCondition8()) {
                this.relativeVariable.setEnabled(z);
            }
        }

        /* renamed from: b */
        public void updateContent12(boolean z) {
            this.relativeVariable.setVisibility(z ? 4 : 8);
            this.relativeVariable.setEnabled(false);
        }

        /* renamed from: a */
        public void performAction11() {
            updateContent12(false);
        }

        /* renamed from: b */
        public void performAction10() {
            updateContent11(true);
        }

        /* renamed from: c */
        public void updateContent11(boolean z) {
            this.relativeVariable.setVisibility(z ? View.VISIBLE : View.GONE);
            this.relativeVariable.setEnabled(this.isEnabled3 & z);
        }

        /* renamed from: c */
        public boolean checkCondition8() {
            return this.relativeVariable.getVisibility() == View.VISIBLE;
        }

        /* renamed from: a */
        public void setActionCallback(ActionCallback interfaceC1072b) {
            this.actionCallback = interfaceC1072b;
        }

        /* renamed from: d */
        public boolean checkCondition7() {
            return this.imageProgress.getVisibility() == View.VISIBLE;
        }

        /* renamed from: a */
        public void handleDrawable(Drawable drawable) {
            if (drawable != null) {
                this.imageProgress.setImageDrawable(drawable);
            }
        }

        /* renamed from: a */
        public void updateContent14(int i) {
            if (i != 0) {
                this.imageProgress.setText(i);
            }
        }

        /* renamed from: a */
        public void handleColorStateList(ColorStateList colorStateList) {
            if (colorStateList != null) {
                this.imageProgress.setTextColor(colorStateList);
            }
        }

        /* renamed from: e */
        public void performAction9() {
            ActionBarController.this.handleView2(this.imageProgress);
            this.relativeVariable.setEnabled(false);
            this.imageVariable.setVisibility(View.INVISIBLE);
            this.textVariable.setVisibility(View.INVISIBLE);
        }

        /* renamed from: a */
        public void setDataValue(Object obj) {
            this.data = obj;
        }

        /* renamed from: f */
        public Object getDataValue() {
            return this.data;
        }

        /* renamed from: g */
        public void performAction8() {
            ActionBarController.this.hiddenImageProgress(this.imageProgress);
            this.relativeVariable.setEnabled(true);
            this.imageVariable.setVisibility(View.VISIBLE);
            this.textVariable.setVisibility(View.VISIBLE);
        }

        /* renamed from: b */
        public void showTextOrImage(int i) {
            if (i == 0) {
                this.textVariable.setVisibility(View.INVISIBLE);
                this.imageVariable.setVisibility(View.VISIBLE);
                return;
            }
            this.imageVariable.setVisibility(View.INVISIBLE);
            this.textVariable.setVisibility(View.VISIBLE);
        }

        /* renamed from: c */
        public void setText(int i) {
            this.textVariable.setText(i);
        }

        /* renamed from: d */
        public void setImageResource(int i) {
            this.imageVariable.setImageResource(i);
        }

        /* renamed from: b */
        public void setDrawable(Drawable drawable) {
            this.imageVariable.setImageDrawable(drawable);
        }

        /* renamed from: e */
        public void setImageText(int i) {
            this.imageVariable.setText(i);
        }

        /* renamed from: b */
        public void setTextColor(ColorStateList colorStateList) {
            this.imageVariable.setTextColor(colorStateList);
        }
    }
}
