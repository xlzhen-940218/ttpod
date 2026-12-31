package com.sds.android.ttpod.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import com.sds.android.ttpod.utils.ThemeUtils;

/* loaded from: classes.dex */
public class AvatarFrameView extends RelativeLayout {

    /* renamed from: a */
    private ImageView imageAvatar;

    /* renamed from: b */
    private ImageView imageAvatarFrame;

    /* renamed from: c */
    private ImageView imageAvatarMask;

    public AvatarFrameView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LayoutInflater.from(context).inflate(R.layout.layout_avatar_frame, this);
        this.imageAvatar = (ImageView) findViewById(R.id.image_avatar);
        this.imageAvatarFrame = (ImageView) findViewById(R.id.image_avatar_frame);
        this.imageAvatarMask = (ImageView) findViewById(R.id.image_avatar_mask);
    }

    public ImageView getAvatarView() {
        return this.imageAvatar;
    }

    public int getMaxChildHeight() {
        return Math.max(Math.max(ThemeUtils.getThemeHeight(ThemeManager.getAbstractTheme(ThemeElement.SETTING_AVATAR_FRAME), 0), ThemeUtils.getThemeHeight(ThemeManager.getAbstractTheme(ThemeElement.SETTING_AVATAR_MASK), 0)), (int) getResources().getDimension(R.dimen.avatar_frame_height));
    }
}
