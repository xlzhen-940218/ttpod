package com.sds.android.ttpod.activities.audioeffect;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.activities.base.SlidingClosableActivity;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class EffectLevelActivity extends SlidingClosableActivity {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.activities.base.SlidingClosableActivity, com.sds.android.ttpod.activities.base.ActionBarActivity, com.sds.android.ttpod.framework.base.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("等级说明");
        setContentView(R.layout.activity_effect_level);
        ActionBarUtils.handleActionBarController2(getActionBarController());
        initLevelDescription();
        initBehavorDescription();
    }

    private void initBehavorDescription() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ItemHolder3("分享音效", "+20", "分享音效每天增加的积分上限为500"));
        arrayList.add(new ItemHolder3("分享的音效被赞", "+5", ""));
        arrayList.add(new ItemHolder3("分享的音效被保存", "+5", ""));
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.layout_behavor_description);
        LayoutInflater from = LayoutInflater.from(this);
        addTitleView(from, linearLayout, new ItemHolder3("积分获取方式", "奖励分值", "备注"));
        addDivider(from, linearLayout);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            linearLayout.addView(getItemView(from, R.layout.effect_behavor_item_content, (ItemHolder3) arrayList.get(i)));
            if (i < size - 1) {
                addDivider(from, linearLayout);
            }
        }
    }

    private void initLevelDescription() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ItemHolder4("普通音效达人", R.drawable.img_effect_level_normal, "0~999"));
        arrayList.add(new ItemHolder4("初级音效达人", R.drawable.img_effect_level_junior, "1000~1999"));
        arrayList.add(new ItemHolder4("高级音效达人", R.drawable.img_effect_level_senior, "2000~4999"));
        arrayList.add(new ItemHolder4("资深音效达人", R.drawable.img_effect_level_professional, "5000~9999"));
        arrayList.add(new ItemHolder4("音效发烧友", R.drawable.img_effect_level_fancier, "10000+"));
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.layout_level_description);
        LayoutInflater from = LayoutInflater.from(this);
        addTitleView(from, linearLayout, new ItemHolder3("称号", "图标", "积分"));
        addDivider(from, linearLayout);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            linearLayout.addView(getEffectLevelItemView(from, (ItemHolder4) arrayList.get(i)));
            if (i < size - 1) {
                addDivider(from, linearLayout);
            }
        }
    }

    private void addTitleView(LayoutInflater layoutInflater, ViewGroup viewGroup, ItemHolder3 c0691a) {
        viewGroup.addView(getItemView(layoutInflater, R.layout.effect_level_item_title, c0691a));
    }

    private void addDivider(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        viewGroup.addView(getHorizontalDivider(layoutInflater), new LinearLayout.LayoutParams(-1, 2));
    }

    private View getEffectLevelItemView(LayoutInflater layoutInflater, ItemHolder4 c0692b) {
        View inflate = layoutInflater.inflate(R.layout.effect_level_item_content, (ViewGroup) null);
        ((TextView) inflate.findViewById(R.id.effect_level_item_title)).setText(c0692b.text6);
        ((ImageView) inflate.findViewById(R.id.effect_level_item_icon)).setImageResource(c0692b.stateValue36);
        ((TextView) inflate.findViewById(R.id.effect_level_item_score)).setText(c0692b.text7);
        return inflate;
    }

    private View getItemView(LayoutInflater layoutInflater, int i, ItemHolder3 c0691a) {
        View inflate = layoutInflater.inflate(i, (ViewGroup) null);
        ViewHolder3 c0693c = new ViewHolder3(inflate);
        c0693c.effectLevelItemTitle.setText(c0691a.text8);
        c0693c.effectLevelItemIcon.setText(c0691a.text9);
        c0693c.effectLevelItemScore.setText(c0691a.text10);
        return inflate;
    }

    private View getHorizontalDivider(LayoutInflater layoutInflater) {
        return layoutInflater.inflate(R.layout.effect_level_item_horizontal_divider, (ViewGroup) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.sds.android.ttpod.activities.audioeffect.EffectLevelActivity$c */
    /* loaded from: classes.dex */
    public static class ViewHolder3 {

        /* renamed from: a */
        private TextView effectLevelItemTitle;

        /* renamed from: b */
        private TextView effectLevelItemIcon;

        /* renamed from: c */
        private TextView effectLevelItemScore;

        public ViewHolder3(View view) {
            this.effectLevelItemTitle = (TextView) view.findViewById(R.id.effect_level_item_title);
            this.effectLevelItemIcon = (TextView) view.findViewById(R.id.effect_level_item_icon);
            this.effectLevelItemScore = (TextView) view.findViewById(R.id.effect_level_item_score);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.sds.android.ttpod.activities.audioeffect.EffectLevelActivity$b */
    /* loaded from: classes.dex */
    public static final class ItemHolder4 {

        /* renamed from: a */
        private String text6;

        /* renamed from: b */
        private int stateValue36;

        /* renamed from: c */
        private String text7;

        private ItemHolder4(String str, int i, String str2) {
            this.text6 = str;
            this.stateValue36 = i;
            this.text7 = str2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.sds.android.ttpod.activities.audioeffect.EffectLevelActivity$a */
    /* loaded from: classes.dex */
    public static final class ItemHolder3 {

        /* renamed from: a */
        private String text8;

        /* renamed from: b */
        private String text9;

        /* renamed from: c */
        private String text10;

        private ItemHolder3(String str, String str2, String str3) {
            this.text8 = str;
            this.text9 = str2;
            this.text10 = str3;
        }
    }
}
