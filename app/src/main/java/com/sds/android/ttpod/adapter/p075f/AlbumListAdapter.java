package com.sds.android.ttpod.adapter.p075f;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.sds.android.cloudapi.ttpod.data.AlbumItem;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import com.sds.android.ttpod.framework.p106a.ImageCacheUtils;
import com.sds.android.ttpod.framework.p106a.ListUtils;
import com.sds.android.ttpod.utils.ThemeUtils;
import java.util.List;

/* renamed from: com.sds.android.ttpod.adapter.f.a */
/* loaded from: classes.dex */
public class AlbumListAdapter extends BaseAdapter {

    /* renamed from: a */
    private List<AlbumItem> albumItemList;

    /* renamed from: b */
    private Context context;

    public AlbumListAdapter(Context context) {
        this.context = context;
    }

    /* renamed from: a */
    public List<AlbumItem> getAlbumItemList() {
        return this.albumItemList;
    }

    /* renamed from: a */
    public void setAlbumItemList(List<AlbumItem> list) {
        this.albumItemList = list;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (this.albumItemList == null) {
            return 0;
        }
        return this.albumItemList.size();
    }

    @Override // android.widget.Adapter
    /* renamed from: a */
    public AlbumItem getItem(int i) {
        int count = getCount();
        if (!ListUtils.isNotEmpty(this.albumItemList) || i >= count) {
            return null;
        }
        return this.albumItemList.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = View.inflate(this.context, R.layout.album_list_item, null);
            view.setTag(new CustomThemeObserver2(view));
        }
        CustomThemeObserver2 c0999a = (CustomThemeObserver2) view.getTag();
        AlbumItem albumItem = this.albumItemList.get(i);
        ImageCacheUtils.displayImage(c0999a.imageAlbumCover, albumItem.getPic200(), DisplayUtils.dp2px(50), DisplayUtils.dp2px(50), (int) R.drawable.img_album_list_item_cover_default);
        c0999a.titleView3.setText((i + 1) + "." + albumItem.getName());
        c0999a.subtitleView2.setText(albumItem.getSingerName() + " " + albumItem.getPublishTime());
        c0999a.notifyThemeChanged(ThemeUtils.getSkinProtocolPath());
        return view;
    }

    /* compiled from: AlbumListAdapter.java */
    /* renamed from: com.sds.android.ttpod.adapter.f.a$a */
    /* loaded from: classes.dex */
    private static class CustomThemeObserver2 extends ThemeManager.ThemeObserver {

        /* renamed from: a */
        private View view2;

        /* renamed from: b */
        private ImageView imageAlbumCover;

        /* renamed from: c */
        private TextView titleView3;

        /* renamed from: d */
        private TextView subtitleView2;

        public CustomThemeObserver2(View view) {
            this.view2 = view;
            this.imageAlbumCover = (ImageView) view.findViewById(R.id.image_album_cover);
            this.titleView3 = (TextView) view.findViewById(R.id.title_view);
            this.subtitleView2 = (TextView) view.findViewById(R.id.subtitle_view);
        }

        @Override // com.sds.android.ttpod.framework.modules.theme.ThemeManager.ThemeObserver
        /* renamed from: a */
        protected void onThemeLoaded() {
            ThemeManager.applyTheme(this.titleView3, ThemeElement.SONG_LIST_ITEM_TEXT);
            ThemeManager.applyTheme(this.subtitleView2, ThemeElement.SONG_LIST_ITEM_SUB_TEXT);
            ThemeManager.applyTheme(this.view2, ThemeElement.SONG_LIST_ITEM_BACKGROUND);
        }
    }
}
