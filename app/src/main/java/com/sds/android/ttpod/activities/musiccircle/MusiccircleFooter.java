package com.sds.android.ttpod.activities.musiccircle;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;

/* renamed from: com.sds.android.ttpod.activities.musiccircle.b */
/* loaded from: classes.dex */
public class MusiccircleFooter implements ThemeManager.OnThemeLoadedListener {

    /* renamed from: a */
    private View view11;

    /* renamed from: b */
    private TextView textRearContent;

    /* renamed from: c */
    private ImageView iconProgressing;

    /* renamed from: d */
    private Animation animation8;

    public MusiccircleFooter(LayoutInflater layoutInflater, View.OnClickListener onClickListener) {
        this.view11 = layoutInflater.inflate(R.layout.musiccircle_list_footer, (ViewGroup) null, false);
        this.textRearContent = (TextView) this.view11.findViewById(R.id.text_rear_content);
        this.iconProgressing = (ImageView) this.view11.findViewById(R.id.icon_progressing);
        this.view11.setOnClickListener(onClickListener);
    }

    @Override // com.sds.android.ttpod.framework.modules.theme.ThemeManager.OnThemeLoadedListener
    public void onThemeLoaded() {
        ThemeManager.applyTheme(this.textRearContent, ThemeElement.COMMON_CONTENT_TEXT);
        ThemeManager.applyTheme(this.view11.findViewById(R.id.layout_root), "BackgroundMaskColor");
    }

    /* renamed from: a */
    public View getView11() {
        return this.view11;
    }

    /* renamed from: a */
    public void updateContent56(boolean z, int i, String str) {
        this.view11.setEnabled(z);
        this.textRearContent.setText(str);
        if (this.view11.getVisibility() == 8) {
            this.view11.setVisibility(View.VISIBLE);
        }
        this.iconProgressing.setVisibility(i);
        if (i == 0) {
            this.iconProgressing.setAnimation(getAnimationValue2(this.iconProgressing.getContext()));
        } else {
            this.iconProgressing.clearAnimation();
        }
    }

    /* renamed from: a */
    private Animation getAnimationValue2(Context context) {
        if (this.animation8 == null) {
            this.animation8 = AnimationUtils.loadAnimation(context, R.anim.unlimited_rotate);
        }
        return this.animation8;
    }
}
