package com.sds.android.ttpod.fragment.main.findsong.singer;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import com.sds.android.ttpod.framework.p106a.ImageCacheUtils;
import com.sds.android.ttpod.widget.RectangleImageView;
import com.sds.android.ttpod.widget.RoundedImageView;

/* renamed from: com.sds.android.ttpod.fragment.main.findsong.singer.b */
/* loaded from: classes.dex */
public class SingerHeader {

    /* renamed from: a */
    private View view;

    /* renamed from: b */
    private RectangleImageView imageBlur;

    /* renamed from: c */
    private RoundedImageView imageSingerAvatar;

    /* renamed from: d */
    private TextView textSingerName;

    /* renamed from: e */
    private ImageView albumPlayButton;

    /* renamed from: f */
    private String text;

    public SingerHeader(Context context, String str, String str2) {
        this.view = View.inflate(context, R.layout.singer_detail_header, null);
        this.albumPlayButton = (ImageView) this.view.findViewById(R.id.album_play_button);
        this.albumPlayButton.setVisibility(View.INVISIBLE);
        this.imageBlur = (RectangleImageView) this.view.findViewById(R.id.image_blur);
        this.imageBlur.setAspectRatio(2.13f);
        this.imageSingerAvatar = (RoundedImageView) this.view.findViewById(R.id.image_singer_avatar);
        this.textSingerName = (TextView) this.view.findViewById(R.id.text_singer_name);
        this.textSingerName.setText(str);
        this.text = str2;
    }

    /* renamed from: a */
    public void performAction() {
        if (this.text != null) {
            int m7225c = DisplayUtils.getWidth();
            ImageCacheUtils.displayImageWithScale(this.imageBlur, this.text, m7225c, (int) (m7225c / 2.13f), R.drawable.img_background_ttpod_music_large_logo, 60);
            int m7229a = DisplayUtils.dp2px(64);
            ImageCacheUtils.displayImage(this.imageSingerAvatar, this.text, m7229a, m7229a, (int) R.drawable.img_avatar_default);
        }
    }

    /* renamed from: b */
    public View getViewValue() {
        return this.view;
    }

    /* renamed from: c */
    public ImageView getAlbumPlayButton() {
        return this.albumPlayButton;
    }

    /* renamed from: a */
    public void updateContent(boolean z) {
        this.albumPlayButton.setVisibility(z ? View.VISIBLE : View.INVISIBLE);
    }

    /* renamed from: d */
    public void applyThemeStyle() {
        ThemeManager.applyTheme(this.textSingerName, ThemeElement.TILE_TEXT);
    }
}
