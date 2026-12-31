package com.sds.android.ttpod.fragment.skinmanager.base;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.fragment.skinmanager.CategoryViewHolder;
import com.sds.android.ttpod.framework.base.BaseFragment;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.skin.category.CategoryItem;
import com.sds.android.ttpod.framework.p106a.ImageCacheUtils;
import com.sds.android.ttpod.widget.StateView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class BaseCategoryFragment extends BaseFragment implements AdapterView.OnItemClickListener {
    protected static final long TIME_DELTA = 43200000;
    private ListItemAdapter33 mCategoryAdapter;
    protected GridView mGridView;
    private boolean mIsUpdated = false;
    private StateView mStateView;

    protected abstract int getItemLayoutId();

    protected abstract Command getLoadDataCommand();

    protected abstract CommandID getRequestDataCommandID();

    protected abstract void startActivity(CategoryItem categoryItem);

    @Override // com.sds.android.ttpod.framework.base.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mCategoryAdapter = new ListItemAdapter33();
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_base_category_layout, viewGroup, false);
    }

    @Override // com.sds.android.ttpod.framework.base.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mStateView = (StateView) view.findViewById(R.id.theme_loadingview);
        this.mStateView.setState(StateView.ResultStatus.LOADING);
        this.mGridView = (GridView) view.findViewById(R.id.gridview_category);
        this.mGridView.setAdapter((ListAdapter) this.mCategoryAdapter);
        this.mGridView.setOnItemClickListener(this);
    }

    @Override // com.sds.android.ttpod.framework.base.BaseFragment
    public void onLoadFinished() {
        super.onLoadFinished();
        loadData();
    }

    @Override // com.sds.android.ttpod.framework.base.BaseFragment, com.sds.android.ttpod.framework.modules.theme.ThemeManager.OnThemeLoadedListener
    public void onThemeLoaded() {
        super.onThemeLoaded();
        if (this.mStateView != null) {
            this.mStateView.onThemeLoaded();
        }
        this.mCategoryAdapter.notifyDataSetChanged();
    }

    private void loadData() {
        CommandCenter.getInstance().execute(getLoadDataCommand());
    }

    public void onDataListDownloaded() {
        loadData();
    }

    public void onDataListParsed(ArrayList<CategoryItem> arrayList, Long l) {
        this.mCategoryAdapter.performAction67();
        setAdapterDataSource(arrayList);
        if (!this.mIsUpdated) {
            checkUpdateDataList(l);
            this.mIsUpdated = true;
        }
    }

    protected void setAdapterDataSource(ArrayList<CategoryItem> arrayList) {
        this.mCategoryAdapter.refreshListData17(arrayList);
        this.mStateView.setState(StateView.ResultStatus.SUCCESS);
    }

    protected ListItemAdapter33 getAdapter() {
        return this.mCategoryAdapter;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        if (!EnvironmentUtils.DeviceConfig.isConnected()) {
            PopupsUtils.updateContent((int) R.string.shake_error_hint);
            return;
        }
        CategoryItem item = this.mCategoryAdapter.getItem(i);
        if (item != null) {
            startActivity(item);
        }
    }

    private void checkUpdateDataList(Long l) {
        if (l.longValue() + TIME_DELTA < System.currentTimeMillis()) {
            CommandCenter.getInstance().execute(new Command(getRequestDataCommandID(), new Object[0]));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.sds.android.ttpod.fragment.skinmanager.base.BaseCategoryFragment$a */
    /* loaded from: classes.dex */
    public class ListItemAdapter33 extends BaseAdapter {

        /* renamed from: b */
        private LayoutInflater layoutInflater5;

        /* renamed from: c */
        private ArrayList<CategoryItem> categoryItemList;

        /* renamed from: d */
        private final float ratio23 = 0.6f;

        /* renamed from: e */
        private final float ratio24 = 0.5f;

        /* renamed from: f */
        private final int width4 = DisplayUtils.getWidth() / 2;

        /* renamed from: g */
        private final int stateValue47 = (int) ((this.width4 * 0.6f) + 0.5f);

        public ListItemAdapter33() {
            this.layoutInflater5 = LayoutInflater.from(BaseCategoryFragment.this.getActivity());
        }

        /* renamed from: a */
        public void refreshListData17(ArrayList<CategoryItem> arrayList) {
            if (arrayList != null) {
                this.categoryItemList = arrayList;
                notifyDataSetChanged();
            }
        }

        /* renamed from: a */
        public void performAction67() {
            if (this.categoryItemList != null) {
                this.categoryItemList.clear();
            }
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        /* renamed from: a */
        public CategoryItem getItem(int i) {
            if (this.categoryItemList == null || i >= this.categoryItemList.size()) {
                return null;
            }
            return this.categoryItemList.get(i);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            if (this.categoryItemList != null) {
                return this.categoryItemList.size();
            }
            return 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = getViewValue9(viewGroup);
            }
            return getViewValue10(view, i);
        }

        /* renamed from: a */
        private View getViewValue9(ViewGroup viewGroup) {
            View inflate = this.layoutInflater5.inflate(BaseCategoryFragment.this.getItemLayoutId(), viewGroup, false);
            inflate.setTag(new CategoryViewHolder(inflate));
            return inflate;
        }

        /* renamed from: a */
        private View getViewValue10(View view, int i) {
            CategoryViewHolder categoryViewHolder = (CategoryViewHolder) view.getTag();
            CategoryItem item = getItem(i);
            categoryViewHolder.getCategoryName().setText(item.getName());
            handleCategoryItem(item, categoryViewHolder.getImageviewThumb());
            return view;
        }

        /* renamed from: a */
        private void handleCategoryItem(CategoryItem categoryItem, ImageView imageView) {
            String m3860e = categoryItem.getPicUrl();
            Bitmap getCachedBitmap = ImageCacheUtils.getCachedBitmap(m3860e, this.width4, this.stateValue47);
            if (getCachedBitmap != null) {
                imageView.setImageBitmap(getCachedBitmap);
            } else {
                ImageCacheUtils.displayImage(imageView, m3860e, this.width4, this.stateValue47, (int) R.drawable.img_skin_default_thumbnail);
            }
        }
    }
}
