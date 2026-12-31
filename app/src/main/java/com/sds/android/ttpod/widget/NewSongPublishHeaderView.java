package com.sds.android.ttpod.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class NewSongPublishHeaderView extends SongPublishSectionView {
    public NewSongPublishHeaderView(Context context) {
        this(context, null);
    }

    public NewSongPublishHeaderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NewSongPublishHeaderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.sds.android.ttpod.widget.SimpleSongView, com.sds.android.ttpod.framework.modules.theme.ThemeManager.OnThemeLoadedListener
    public void onThemeLoaded() {
        ColorStateList getColorStateList = ThemeManager.getColorStateList(ThemeElement.COMMON_CONTENT_TEXT);
        if (getColorStateList != null) {
            this.colorStateList = getColorStateList;
        }
        setSectionItemTextColor(this.colorStateList);
    }

    @Override // com.sds.android.ttpod.widget.SimpleSongView
    /* renamed from: a */
    public void handleArrayList(ArrayList arrayList, int i) {
        super.handleArrayList(arrayList, i);
        this.findSongSectionTitle.setVisibility(View.GONE);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.widget.SimpleSongView
    /* renamed from: a */
    public void initFindSongInnerSectionLayout(Context context) {
        inflate(context, R.layout.new_song_publish_list_header, this);
        this.findSongSectionTitle = (TextView) findViewById(R.id.new_song_publish_list_header_title);
        this.findSongSectionGridView = (SimpleGridView) findViewById(R.id.new_song_publish_list_header_grid_view);
        this.findSongSectionTitle.setText(R.string.select);
    }
}
