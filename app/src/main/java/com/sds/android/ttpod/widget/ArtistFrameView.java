package com.sds.android.ttpod.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.framework.modules.skin.view.AnimTransView;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeFramework;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import com.sds.android.ttpod.utils.ThemeUtils;

/* loaded from: classes.dex */
public class ArtistFrameView extends RelativeLayout {

    /* renamed from: a */
    private AnimTransView imageviewPlaycontrolbarArtist;

    /* renamed from: b */
    private ImageView imageviewPlayBarArtistMask;

    /* renamed from: c */
    private int stateValue;

    public ArtistFrameView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LayoutInflater.from(context).inflate(R.layout.layout_artist_frame, this);
        this.imageviewPlaycontrolbarArtist = (AnimTransView) findViewById(R.id.imageview_playcontrolbar_artist);
        this.imageviewPlayBarArtistMask = (ImageView) findViewById(R.id.imageview_play_bar_artist_mask);
    }

    public AnimTransView getAnimTransView() {
        return this.imageviewPlaycontrolbarArtist;
    }

    public ImageView getMaskView() {
        return this.imageviewPlayBarArtistMask;
    }

    /* renamed from: a */
    public void applyThemeStyle() {
        ThemeFramework.AbstractTheme getAbstractTheme = ThemeManager.getAbstractTheme(ThemeElement.PLAY_BAR_ARTIST);
        ThemeUtils.applyThemePadding(this.imageviewPlaycontrolbarArtist, getAbstractTheme);
        this.stateValue = getAbstractTheme != null ? getAbstractTheme.getCornerRadius() : 0;
        ThemeUtils.setBackground(this.imageviewPlayBarArtistMask, ThemeManager.getDrawable(ThemeElement.PLAY_BAR_ARTIS_MASK_IMAGE));
    }

    public int getCornerRadius() {
        return this.stateValue;
    }
}
