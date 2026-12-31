package com.sds.android.ttpod.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import com.sds.android.ttpod.utils.ThemeUtils;
import java.util.ArrayList;

/* renamed from: com.sds.android.ttpod.adapter.b */
/* loaded from: classes.dex */
public abstract class FindSongGridSectionListAdapter<D> extends SectionListAdapter {

    /* renamed from: b */
    private ArrayList<ItemHolder<D>> c0963aDList = new ArrayList<>();

    /* renamed from: c */
    private View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.sds.android.ttpod.adapter.b.1
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Object tag = view.getTag(R.id.view_bind_data);
            if (tag != null) {
                FindSongGridSectionListAdapter.this.handleRadioCategoryChannel((D) tag);
            }
        }
    };

    /* renamed from: a */
    protected abstract String buildText5(D d);

    /* renamed from: b */
    protected abstract String buildText4(D d);

    /* renamed from: c */
    protected abstract void handleRadioCategoryChannel(D d);

    /* renamed from: a */
    public void refreshListData(ArrayList<ItemHolder<D>> arrayList) {
        this.c0963aDList = arrayList;
        notifyDataSetChanged();
    }

    @Override // com.sds.android.ttpod.adapter.SectionListAdapter
    /* renamed from: a */
    protected int computeValue24() {
        return this.c0963aDList.size();
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        performAction();
        super.notifyDataSetChanged();
    }

    @Override // com.sds.android.ttpod.adapter.SectionListAdapter
    /* renamed from: a */
    protected int computeValue23(int i) {
        ItemHolder<D> c0963a;
        ArrayList<D> getDList;
        if (i >= computeValue24() || (c0963a = this.c0963aDList.get(i)) == null || (getDList = c0963a.getDList()) == null) {
            return 0;
        }
        return (int) Math.ceil(getDList.size() / 2.0d);
    }

    @Override // com.sds.android.ttpod.adapter.SectionListAdapter
    /* renamed from: a */
    protected D getFirstPublishAlbumData(int i, int i2) {
        ItemHolder<D> c0963a;
        ArrayList<D> getDList;
        if (i >= computeValue24() || (c0963a = this.c0963aDList.get(i)) == null || (getDList = c0963a.getDList()) == null || i2 >= getDList.size()) {
            return null;
        }
        return getDList.get(i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.adapter.SectionListAdapter
    /* renamed from: b */
    public ItemHolder resolveResult2(int i) {
        return this.c0963aDList.get(i);
    }

    @Override // com.sds.android.ttpod.adapter.SectionListAdapter
    /* renamed from: a */
    protected View getSectionConvertView(ViewGroup viewGroup) {
        return this.layoutInflater.inflate(R.layout.findsong_grid_section_view, viewGroup, false);
    }

    @Override // com.sds.android.ttpod.adapter.SectionListAdapter
    /* renamed from: b */
    protected View getSubConvertView(ViewGroup viewGroup) {
        View inflate = this.layoutInflater.inflate(R.layout.findsong_grid_section_subitem_view, viewGroup, false);
        GridListAdapter.GridViewHolder c0966a = new GridListAdapter.GridViewHolder(inflate.findViewById(R.id.song_item1));
        ThemeUtils.bindViewWithFallback(c0966a.getMask(), ThemeElement.TILE_BACKGROUND, ThemeElement.HOME_BACKGROUND);
        GridListAdapter.GridViewHolder c0966a2 = new GridListAdapter.GridViewHolder(inflate.findViewById(R.id.song_item2));
        inflate.setTag(new GridListAdapter.GridViewHolder[]{c0966a, c0966a2});
        ThemeUtils.bindViewWithFallback(c0966a2.getMask(), ThemeElement.TILE_BACKGROUND, ThemeElement.HOME_BACKGROUND);
        return inflate;
    }

    /* renamed from: a */
    private void handleGridViewHolder(GridListAdapter.GridViewHolder c0966a) {
        ThemeUtils.bindViewWithFallback(c0966a.getName(), ThemeElement.TILE_TEXT, ThemeElement.HOME_TEXT);
        ThemeUtils.bindViewWithFallback(c0966a.getNumber(), ThemeElement.TILE_SUB_TEXT, ThemeElement.HOME_SUB_TEXT);
    }

    @Override // com.sds.android.ttpod.adapter.SectionListAdapter
    /* renamed from: a */
    protected void bindViews7(int i, View view) {
        ItemHolder resolveResult2 = resolveResult2(i);
        TextView textView = (TextView) view.findViewById(R.id.find_song_section_title);
        textView.setText(resolveResult2.getTextValue());
        ThemeManager.applyTheme(textView, ThemeElement.SUB_BAR_TEXT);
        ThemeManager.applyTheme(textView, ThemeElement.TILE_MASK);
    }

    @Override // com.sds.android.ttpod.adapter.SectionListAdapter
    /* renamed from: a */
    protected void applyThemeStyle8(int i, int i2, View view) {
        D getFirstPublishAlbumData = getFirstPublishAlbumData(i, i2 * 2);
        D mo5526a2 = getFirstPublishAlbumData(i, (i2 * 2) + 1);
        Object tag = view.getTag();
        if (tag != null) {
            GridListAdapter.GridViewHolder[] c0966aArr = (GridListAdapter.GridViewHolder[]) tag;
            setupClickListeners3(c0966aArr[0], (D) getFirstPublishAlbumData);
            setupClickListeners3(c0966aArr[1], (D) mo5526a2);
            handleGridViewHolder(c0966aArr[0]);
            handleGridViewHolder(c0966aArr[1]);
        }
    }

    /* renamed from: a */
    protected void setupClickListeners3(GridListAdapter.GridViewHolder c0966a, D d) {
        if (d != null) {
            c0966a.getConvertView().setVisibility(View.VISIBLE);
            c0966a.getName().setText(buildText5((D) d));
            c0966a.getNumber().setText(buildText4((D) d));
            applyThemeStyle9(c0966a, (D) d);
            c0966a.getConvertView().setTag(R.id.view_bind_data, d);
            c0966a.getConvertView().setOnClickListener(this.onClickListener);
            return;
        }
        c0966a.getConvertView().setVisibility(View.INVISIBLE);
    }

    /* renamed from: b */
    protected void applyThemeStyle9(GridListAdapter.GridViewHolder c0966a, D d) {
    }

    /* compiled from: FindSongGridSectionListAdapter.java */
    /* renamed from: com.sds.android.ttpod.adapter.b$a */
    /* loaded from: classes.dex */
    public static class ItemHolder<D> {

        /* renamed from: a */
        private String text;

        /* renamed from: b */
        private int stateValue;

        /* renamed from: c */
        private long timeMs;

        /* renamed from: d */
        private ArrayList<D> dList;

        public ItemHolder(String str, int i, long j, ArrayList<D> arrayList) {
            this.text = str;
            this.dList = arrayList;
            this.timeMs = j;
            this.stateValue = i;
        }

        /* renamed from: a */
        public int getStateValue() {
            return this.stateValue;
        }

        /* renamed from: b */
        public long getTimeMs() {
            return this.timeMs;
        }

        /* renamed from: c */
        public String getTextValue() {
            return this.text;
        }

        /* renamed from: d */
        public ArrayList<D> getDList() {
            return this.dList;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ItemHolder) {
                ItemHolder c0963a = (ItemHolder) obj;
                if (this.text != null) {
                    if (this.text.equals(c0963a.text)) {
                        return true;
                    }
                } else if (c0963a.text == null) {
                    return true;
                }
                return false;
            }
            return false;
        }

        public int hashCode() {
            if (this.text != null) {
                return this.text.hashCode();
            }
            return 0;
        }
    }
}
