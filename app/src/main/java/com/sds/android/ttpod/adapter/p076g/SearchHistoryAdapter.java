package com.sds.android.ttpod.adapter.p076g;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.widget.IconTextView;
import com.sds.android.ttpod.component.p089e.SearchHistory;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import com.sds.android.ttpod.utils.ThemeUtils;

/* renamed from: com.sds.android.ttpod.adapter.g.a */
/* loaded from: classes.dex */
public class SearchHistoryAdapter extends BaseAdapter {

    /* renamed from: a */
    private SearchHistory searchHistory;

    /* renamed from: b */
    private ActionCallback actionCallback;

    /* compiled from: SearchHistoryAdapter.java */
    /* renamed from: com.sds.android.ttpod.adapter.g.a$a */
    /* loaded from: classes.dex */
    public interface ActionCallback {
        /* renamed from: a */
        void updateContent44(String str);
    }

    public SearchHistoryAdapter(SearchHistory searchHistory) {
        this.searchHistory = searchHistory;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (this.searchHistory != null) {
            return this.searchHistory.getHistoryCount();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    /* renamed from: a */
    public String getItem(int i) {
        return this.searchHistory.getHistoryList().get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        SearchHistoryViewHolder searchHistoryViewHolder;
        if (view == null) {
            view = LayoutInflater.from(BaseApplication.getApplication()).inflate(R.layout.online_search_history_item, viewGroup, false);
            SearchHistoryViewHolder c1007b2 = new SearchHistoryViewHolder((IconTextView) view.findViewById(R.id.search_history_clear_ic)
                    , view.findViewById(R.id.layout_search_history_clear)
                    , (TextView) view.findViewById(R.id.search_history_title));
            view.setTag(c1007b2);
            searchHistoryViewHolder = c1007b2;
        } else {
            searchHistoryViewHolder = (SearchHistoryViewHolder) view.getTag();
        }
        searchHistoryViewHolder.clear.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.adapter.g.a.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (SearchHistoryAdapter.this.actionCallback != null) {
                    SearchHistoryAdapter.this.actionCallback.updateContent44((String) view2.getTag());
                }
            }
        });
        searchHistoryViewHolder.clear.setTag(this.searchHistory.getHistoryList().get(i));
        searchHistoryViewHolder.title.setText(this.searchHistory.getHistoryList().get(i));
        ThemeManager.applyTheme(searchHistoryViewHolder.title, ThemeElement.SONG_LIST_ITEM_TEXT);
        ThemeManager.applyTheme(view, ThemeElement.SONG_LIST_ITEM_BACKGROUND);
        ThemeUtils.applyIconTextColor(searchHistoryViewHolder.clearIc, ThemeElement.SONG_LIST_ITEM_TEXT);
        return view;
    }

    /* compiled from: SearchHistoryAdapter.java */
    /* renamed from: com.sds.android.ttpod.adapter.g.a$b */
    /* loaded from: classes.dex */
    private final class SearchHistoryViewHolder {

        /* renamed from: b */
        private TextView title;

        /* renamed from: c */
        private IconTextView clearIc;

        /* renamed from: d */
        private View clear;

        SearchHistoryViewHolder(IconTextView iconTextView, View view, TextView textView) {
            this.clearIc = iconTextView;
            this.title = textView;
            this.clear = view;
        }
    }

    /* renamed from: a */
    public void setActionCallback(ActionCallback interfaceC1006a) {
        this.actionCallback = interfaceC1006a;
    }
}
