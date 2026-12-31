package com.sds.android.ttpod.fragment.main.findsong.singer;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.sds.android.cloudapi.ttpod.data.AlbumItem;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;

/* renamed from: com.sds.android.ttpod.fragment.main.findsong.singer.a */
/* loaded from: classes.dex */
public class SingerAlbumIntroduceView {

    /* renamed from: a */
    private View view;

    /* renamed from: b */
    private AlbumItem albumItem;

    /* renamed from: c */
    private Context context;

    public SingerAlbumIntroduceView(Context context, AlbumItem albumItem) {
        this.context = context;
        this.albumItem = albumItem;
        this.view = View.inflate(context, R.layout.singer_album_introduce, null);
        bindViews();
    }

    /* renamed from: c */
    private void bindViews() {
        ((TextView) this.view.findViewById(R.id.album_lang)).setText(this.context.getString(R.string.album_lang, this.albumItem.getLang()));
        ((TextView) this.view.findViewById(R.id.album_publish_time)).setText(this.context.getString(R.string.album_publish_time, this.albumItem.getPublishTime()));
        ((TextView) this.view.findViewById(R.id.album_introduce)).setText(this.albumItem.getDesc());
        bindViews2();
    }

    /* renamed from: a */
    public View getViewValue() {
        return this.view;
    }

    /* renamed from: b */
    public void bindViews2() {
        ThemeManager.applyTheme(this.view, "BackgroundMaskColor");
        ThemeManager.applyTheme(this.view.findViewById(R.id.album_lang), ThemeElement.CARD_SUB_TEXT);
        ThemeManager.applyTheme(this.view.findViewById(R.id.album_publish_time), ThemeElement.CARD_SUB_TEXT);
        ThemeManager.applyTheme(this.view.findViewById(R.id.album_introduce), ThemeElement.CARD_TEXT);
    }
}
