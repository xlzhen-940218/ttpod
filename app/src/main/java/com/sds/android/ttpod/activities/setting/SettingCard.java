package com.sds.android.ttpod.activities.setting;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.TextView;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.common.widget.IconTextView;
import com.sds.android.ttpod.component.p085b.ActionItem;
import com.sds.android.ttpod.component.p085b.Card;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.sds.android.ttpod.activities.setting.b */
/* loaded from: classes.dex */
public class SettingCard extends Card {

    /* renamed from: a */
    private SettingItem[] settingItemArray;

    /* renamed from: b */
    private List<ViewHolder> c0887aList;

    /* renamed from: c */
    private ActionItem.ActionCallback actionCallback;

    public SettingCard(Context context, SettingItem[] settingItemArr, int i, ActionItem.ActionCallback interfaceC1135b) {
        super(context, i);
        this.c0887aList = new ArrayList();
        setSettingItemArray(settingItemArr);
        performAction();
        this.actionCallback = interfaceC1135b;
    }

    /* renamed from: a */
    public void setSettingItemArray(SettingItem[] settingItemArr) {
        this.settingItemArray = settingItemArr;
    }

    /* renamed from: a */
    public SettingItem[] getSettingItemArray() {
        return this.settingItemArray;
    }

    /* renamed from: g */
    private View getViewValue4() {
        View inflate = View.inflate(getContextValue(), R.layout.activity_setting_divider, null);
        inflate.setPadding(DisplayUtils.dp2px(8), 0, 0, 0);
        return inflate;
    }

    /* renamed from: h */
    private View getViewValue3() {
        return View.inflate(getContextValue(), R.layout.activity_setting_head_or_footer_divider, null);
    }

    /* renamed from: i */
    private View getViewValue2() {
        return View.inflate(getContextValue(), R.layout.activity_setting_card_item, null);
    }

    @Override // com.sds.android.ttpod.component.p085b.Card
    /* renamed from: b */
    protected void performAction() {
        SettingItem[] settingItemArr;
        if (this.settingItemArray != null && this.settingItemArray.length > 0) {
            int i = 0;
            for (SettingItem settingItem : this.settingItemArray) {
                if (i == 0) {
                    handleView(getViewValue3());
                } else {
                    handleView(getViewValue4());
                }
                View getViewValue2 = getViewValue2();
                ViewHolder c0887a = new ViewHolder(getViewValue2);
                c0887a.view2.setTag(settingItem);
                c0887a.setupClickListeners(settingItem, i);
                this.c0887aList.add(c0887a);
                handleView(getViewValue2);
                i++;
            }
            getCardContent().addView(getViewValue4());
        }
    }

    /* renamed from: a */
    public void handleSettingItem6(SettingItem settingItem, int i) {
        ViewHolder c0887a = this.c0887aList.get(i);
        if (c0887a != null) {
            c0887a.handleSettingItem5(settingItem);
        }
    }

    /* renamed from: b */
    private ViewHolder getViewHolder(int i) {
        for (ViewHolder c0887a : this.c0887aList) {
            if (((SettingItem) c0887a.view2.getTag()).getStateValue() == i) {
                return c0887a;
            }
        }
        return null;
    }

    /* renamed from: a */
    public View getViewValue5(int i) {
        ViewHolder getViewHolder = getViewHolder(i);
        if (getViewHolder != null) {
            return getViewHolder.newFlag;
        }
        return null;
    }

    /* renamed from: c */
    public void performAction2() {
        SettingItem[] settingItemArr;
        if (this.settingItemArray != null && this.settingItemArray.length > 0) {
            int i = 0;
            for (SettingItem settingItem : this.settingItemArray) {
                ViewHolder c0887a = this.c0887aList.get(i);
                if (c0887a != null) {
                    c0887a.handleSettingItem5(settingItem);
                }
                i++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SettingCard.java */
    /* renamed from: com.sds.android.ttpod.activities.setting.b$a */
    /* loaded from: classes.dex */
    public class ViewHolder {

        /* renamed from: b */
        private View view2;

        /* renamed from: c */
        private IconTextView itvLabelIcon;

        /* renamed from: d */
        private View newFlag;

        /* renamed from: e */
        private IconTextView itvActionView;

        /* renamed from: f */
        private TextView tvContent;

        /* renamed from: g */
        private TextView labelTitle;

        /* renamed from: h */
        private TextView labelSubtitle;

        public ViewHolder(View view) {
            this.view2 = view;
            this.itvLabelIcon = (IconTextView) this.view2.findViewById(R.id.itv_label_icon);
            this.itvActionView = (IconTextView) this.view2.findViewById(R.id.itv_action_view);
            this.tvContent = (TextView) this.view2.findViewById(R.id.tv_content);
            this.labelTitle = (TextView) this.view2.findViewById(R.id.label_title);
            this.labelSubtitle = (TextView) this.view2.findViewById(R.id.label_subtitle);
            this.newFlag = this.view2.findViewById(R.id.new_flag);
        }

        /* renamed from: a */
        public void setupClickListeners(final SettingItem settingItem, final int i) {
            handleSettingItem5(settingItem);
            this.view2.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.activities.setting.b.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (settingItem instanceof Checkable) {
                        ((Checkable) settingItem).setChecked(!((Checkable) settingItem).isChecked());
                        ViewHolder.this.handleSettingItem(settingItem);
                    }
                    if (SettingCard.this.actionCallback != null) {
                        SettingCard.this.actionCallback.savePreferenceValue5(settingItem, i);
                    }
                }
            });
        }

        /* renamed from: a */
        public void handleSettingItem5(SettingItem settingItem) {
            handleSettingItem2(settingItem);
            handleSettingItem3(settingItem);
            handleSettingItem(settingItem);
            handleSettingItem4(settingItem);
            this.view2.setEnabled(settingItem.isEnabled3());
        }

        /* renamed from: b */
        private void handleSettingItem4(SettingItem settingItem) {
            CharSequence g = settingItem.getTextValue();
            this.labelSubtitle.setText(g);
            this.labelSubtitle.setVisibility(TextUtils.isEmpty(g) ? View.GONE : View.VISIBLE);
        }

        /* renamed from: c */
        private void handleSettingItem3(SettingItem settingItem) {
            this.labelTitle.setText(settingItem.getNameValue());
        }

        /* renamed from: d */
        private void handleSettingItem2(SettingItem settingItem) {
            int i = settingItem.getStateValue4();
            if (i != 0) {
                this.itvLabelIcon.setText(i);
                return;
            }
            Drawable icon = settingItem.getIcon();
            this.itvLabelIcon.setVisibility(icon == null ? View.GONE : View.VISIBLE);
            this.itvLabelIcon.setImageDrawable(icon);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public void handleSettingItem(SettingItem settingItem) {
            if (settingItem instanceof Checkable) {
                this.tvContent.setVisibility(View.INVISIBLE);
                this.itvActionView.setVisibility(View.VISIBLE);
                ViewGroup.LayoutParams layoutParams = this.itvActionView.getLayoutParams();
                layoutParams.height = DisplayUtils.dp2px(30);
                layoutParams.width = DisplayUtils.dp2px(48);
                this.itvActionView.setLayoutParams(layoutParams);
                this.itvActionView.setImageResource(((Checkable) settingItem).isChecked() ? R.drawable.icon_setting_checked : R.drawable.icon_setting_uncheck);
                this.itvActionView.setContentDescription("" + settingItem.getStateValue());
                return;
            }
            int getStateValue5 = settingItem.getStateValue5();
            if (getStateValue5 != 0) {
                this.tvContent.setVisibility(View.INVISIBLE);
                this.itvActionView.setVisibility(View.VISIBLE);
                this.itvActionView.setText(getStateValue5);
            } else if (settingItem.getDrawable2() != null) {
                this.tvContent.setVisibility(View.INVISIBLE);
                this.itvActionView.setVisibility(View.VISIBLE);
                this.itvActionView.setImageDrawable(settingItem.getDrawable2());
            } else {
                this.tvContent.setVisibility(View.VISIBLE);
                this.itvActionView.setVisibility(View.GONE);
                Object f = settingItem.getDataValue();
                if (f instanceof CharSequence) {
                    this.tvContent.setText((CharSequence) f);
                }
            }
        }
    }
}
