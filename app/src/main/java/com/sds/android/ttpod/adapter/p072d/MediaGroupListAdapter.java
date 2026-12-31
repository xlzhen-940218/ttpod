package com.sds.android.ttpod.adapter.p072d;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.adapter.BaseListAdapter;
import com.sds.android.ttpod.common.widget.IconTextView;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import com.sds.android.ttpod.media.mediastore.GroupItem;
import com.sds.android.ttpod.media.mediastore.MediaStorage;

/* renamed from: com.sds.android.ttpod.adapter.d.b */
/* loaded from: classes.dex */
public class MediaGroupListAdapter extends BaseListAdapter<GroupItem> {
    @Override // com.sds.android.ttpod.adapter.BaseListAdapter
    /* renamed from: a */
    protected View getConvertView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View inflate = layoutInflater.inflate(R.layout.media_group_item, (ViewGroup) null);
        inflate.setTag(new CustomThemeObserver(inflate));
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.adapter.BaseListAdapter
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void buildDataUI(View view, GroupItem groupItem, int i) {
        handleC0969a((CustomThemeObserver) view.getTag(), groupItem);
        view.setEnabled(getData() == null || !StringUtils.equals(groupItem.getGroupID(), getData().getGroupID()));
    }

    /* renamed from: a */
    protected void handleC0969a(CustomThemeObserver c0969a, GroupItem groupItem) {
        boolean startsWith = groupItem.getGroupID().startsWith(MediaStorage.GROUP_ID_FOLDER_PREFIX);
        c0969a.getMenuView2().setVisibility(View.GONE);
        c0969a.getTitleView2().setText(startsWith ? FileUtils.getFilenameWithoutExtension(groupItem.getName()) : groupItem.getName());
        c0969a.getSubtitleView().setText(getContext().getString(R.string.count_of_media, groupItem.getCount()) + (startsWith ? "  " + groupItem.getName() : ""));
        c0969a.getViewPlaystateGroup().setVisibility(groupItem.equals(getData()) ? View.VISIBLE : View.GONE);
    }

    /* compiled from: MediaGroupListAdapter.java */
    /* renamed from: com.sds.android.ttpod.adapter.d.b$a */
    /* loaded from: classes.dex */
    public static class CustomThemeObserver extends ThemeManager.ThemeObserver {

        /* renamed from: a */
        private TextView titleView2;

        /* renamed from: b */
        private TextView subtitleView;

        /* renamed from: c */
        private IconTextView menuView2;

        /* renamed from: d */
        private View viewPlaystateGroup;

        /* renamed from: e */
        private View view;

        public CustomThemeObserver(View view) {
            this.view = view;
            this.titleView2 = (TextView) view.findViewById(R.id.title_view);
            this.subtitleView = (TextView) view.findViewById(R.id.subtitle_view);
            this.menuView2 = (IconTextView) view.findViewById(R.id.menu_view);
            this.viewPlaystateGroup = view.findViewById(R.id.view_playstate_group);
        }

        @Override // com.sds.android.ttpod.framework.modules.theme.ThemeManager.ThemeObserver
        /* renamed from: a */
        public void onThemeLoaded() {
            ThemeManager.applyTheme(this.titleView2, ThemeElement.SONG_LIST_ITEM_TEXT);
            ThemeManager.applyTheme(this.subtitleView, ThemeElement.SONG_LIST_ITEM_SUB_TEXT);
            ThemeManager.applyTheme(this.view, ThemeElement.SONG_LIST_ITEM_BACKGROUND);
        }

        /* renamed from: b */
        public View getViewPlaystateGroup() {
            return this.viewPlaystateGroup;
        }

        /* renamed from: c */
        public TextView getTitleView2() {
            return this.titleView2;
        }

        /* renamed from: d */
        public TextView getSubtitleView() {
            return this.subtitleView;
        }

        /* renamed from: e */
        public IconTextView getMenuView2() {
            return this.menuView2;
        }
    }
}
