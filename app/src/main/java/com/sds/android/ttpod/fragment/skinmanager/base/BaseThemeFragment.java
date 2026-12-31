package com.sds.android.ttpod.fragment.skinmanager.base;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.sds.android.cloudapi.ttpod.data.OnlineSkinItem;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.component.soundsearch.EditModeToggle;
import com.sds.android.ttpod.fragment.skinmanager.ThemeViewHolder;
import com.sds.android.ttpod.framework.TTPodConfig;
import com.sds.android.ttpod.framework.base.BaseFragment;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.skin.SkinItem;
import com.sds.android.ttpod.framework.modules.skin.SkinThumbnailCreator;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import com.sds.android.ttpod.framework.p106a.DownloadUtils;
import com.sds.android.ttpod.framework.p106a.ImageCacheUtils;
import com.sds.android.ttpod.framework.p106a.SkinUtils;
import com.sds.android.ttpod.framework.p106a.ViewUtils;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.support.download.DownloadTaskInfo;
import com.sds.android.ttpod.utils.OfflineModeUtils;
import com.sds.android.ttpod.utils.ThemeUtils;
import com.sds.android.ttpod.widget.StateView;
import java.io.File;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

/* loaded from: classes.dex */
public abstract class BaseThemeFragment extends BaseFragment implements EditModeToggle, SkinOperateListener {
    private static final int DOWNLOAD_MSG = 1;
    private static final int REFRESH_INTERVAL = 500;
    private static final int REFRESH_MSG = 0;
    private static final String UPDATE_TEMP_SUFFIX = "updatetmp";
    private static DownloadTaskInfo sDownloadingTask;
    protected static String sLastDownloadThemeName;
    protected boolean mCacheMode;
    protected ArrayList<SkinItem> mCachedSkinItems;
    protected CommandID mLoadDataCommandID;
    private View mOfflineModeView;
    protected StateView mStateView;
    protected String mSubClassTag;
    protected ListItemAdapter34 mThemeAdapter;
    protected ArrayList<SkinItem> mThemeData;
    protected ListView mThemeListView;
    protected static HashMap<String, SkinItem> sLocalSkinInfoMap = new HashMap<>();
    protected static HashMap<String, SkinItem> sOnlineSkinInfoMap = new HashMap<>();
    protected static HashMap<String, DownloadTaskInfo> sDownloadingSkinMap = new HashMap<>();
    private static Queue<DownloadTaskInfo> sDownloadingSkinQueue = new LinkedList();
    private static Handler sSkinDownloadHandler = new Handler() { // from class: com.sds.android.ttpod.fragment.skinmanager.base.BaseThemeFragment.2
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            DownloadTaskInfo downloadTaskInfo;
            switch (message.what) {
                case 1:
                    if ((BaseThemeFragment.sDownloadingTask == null || BaseThemeFragment.sDownloadingTask.getState() == null || BaseThemeFragment.sDownloadingTask.getState().intValue() == 4) && (downloadTaskInfo = (DownloadTaskInfo) BaseThemeFragment.sDownloadingSkinQueue.poll()) != null) {
                        DownloadTaskInfo unused = BaseThemeFragment.sDownloadingTask = downloadTaskInfo;
                        CommandCenter.getInstance().execute(new Command(CommandID.DELETE_DOWNLOAD_TASK, downloadTaskInfo, Boolean.FALSE));
                        CommandCenter.getInstance().execute(new Command(CommandID.ADD_DOWNLOAD_TASK, downloadTaskInfo));
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    };
    protected EditModeToggle mParentEditToggle = null;
    protected boolean mInEditMode = false;
    protected boolean mEnableRefreshProgressbar = true;
    protected int mInternalThemeCount = -1;
    private boolean mIsForLocal = false;
    private int mDownloadingCount = 0;
    private boolean mLoadingTheme = false;
    private Handler mRefreshHandler = new Handler() { // from class: com.sds.android.ttpod.fragment.skinmanager.base.BaseThemeFragment.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 0:
                    BaseThemeFragment.this.mThemeAdapter.notifyDataSetChanged();
                    if (BaseThemeFragment.sDownloadingTask != null) {
                        BaseThemeFragment.this.mRefreshHandler.sendEmptyMessageDelayed(0, 500L);
                        BaseThemeFragment.sSkinDownloadHandler.sendEmptyMessage(1);
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    };
    private View.OnClickListener mOnItemClickListener = new View.OnClickListener() { // from class: com.sds.android.ttpod.fragment.skinmanager.base.BaseThemeFragment.3
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SkinItem skinItem = (SkinItem) view.getTag();
            if (skinItem != null && BaseThemeFragment.this.mThemeAdapter.skinItem != skinItem) {
                BaseThemeFragment.this.onThemeItemSelected(skinItem);
            }
        }
    };
    private View.OnLongClickListener mOnItemLongClickListener = new View.OnLongClickListener() { // from class: com.sds.android.ttpod.fragment.skinmanager.base.BaseThemeFragment.4
        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (!BaseThemeFragment.this.mInEditMode && BaseThemeFragment.this.mParentEditToggle != null && BaseThemeFragment.this.hasEditableContent()) {
                BaseThemeFragment.this.mParentEditToggle.toggleEditMode();
            }
            return true;
        }
    };
    private StateView.ActionCallback22 mOnRetryRequestListener = new StateView.ActionCallback22() { // from class: com.sds.android.ttpod.fragment.skinmanager.base.BaseThemeFragment.6
        @Override // com.sds.android.ttpod.widget.StateView.InterfaceC2247a
        /* renamed from: a */
        public void performAction61() {
            BaseThemeFragment.this.loadData();
        }
    };
    private View.OnClickListener mUpdateClickListener = new View.OnClickListener() { // from class: com.sds.android.ttpod.fragment.skinmanager.base.BaseThemeFragment.7
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SkinItem skinItem = (SkinItem) view.getTag();
            String m3565g = skinItem.getTitle();
            String m3569c = skinItem.getBrand();
            if (m3565g != null && m3569c != null) {
                String skinInfoMapKey = BaseThemeFragment.this.getSkinInfoMapKey(m3565g);
                if (!BaseThemeFragment.sDownloadingSkinMap.containsKey(m3565g)) {
                    //ThemeStatistic.m4888f(m3565g);
                    BaseThemeFragment.this.tryDownloadSkin(BaseThemeFragment.sOnlineSkinInfoMap.get(skinInfoMapKey), true);
                }
            }
        }
    };

    protected abstract CommandID getLoadDataCommandID();

    protected abstract String getStatisticOrigin();

    protected abstract ArrayList<SkinItem> loadDataFromCache();

    protected abstract void onThemeItemSelected(SkinItem skinItem);

    static /* synthetic */ int access$408(BaseThemeFragment baseThemeFragment) {
        int i = baseThemeFragment.mDownloadingCount;
        baseThemeFragment.mDownloadingCount = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String getSkinInfoMapKey(SkinItem skinItem) {
        if (skinItem == null) {
            return null;
        }
        return skinItem.getTitle();
    }

    protected String getSkinInfoMapKey(String str) {
        return str;
    }

    protected static String getRawSkinPath() {
        return SkinUtils.extractSkinPath(ThemeUtils.getSkinProtocolPath());
    }

    protected static void saveSkinToSystem(String str, int i) {
        CommandCenter.getInstance().execute(new Command(CommandID.SET_SKIN, str, Integer.valueOf(i)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void performSkinDownloaded(SkinItem skinItem) {
        ThemeListObserver.getInstance().handleSkinItem4(skinItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void performSkinDownloadError(SkinItem skinItem) {
        ThemeListObserver.getInstance().handleSkinItem3(skinItem);
    }

    private void performSkinDownloading(SkinItem skinItem) {
        ThemeListObserver.getInstance().handleSkinItem2(skinItem);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void performSkinDeleted(SkinItem skinItem) {
        ThemeListObserver.getInstance().handleSkinItem(skinItem);
    }

    private void performCurrentSkinChanged(String str) {
        ThemeListObserver.getInstance().updateContent2(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void performSkinInfoLoaded() {
        ThemeListObserver.getInstance().performAction();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void performSkinItemStateChange(String str, int i) {
        ThemeListObserver.getInstance().updateContent(str, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setAdapterDataSource(ArrayList<SkinItem> arrayList) {
        this.mThemeAdapter.refreshListData16(arrayList);
        if (!this.mIsForLocal) {
            setOnlineSkinInfoMap(arrayList);
        }
        this.mStateView.setState(StateView.ResultStatus.SUCCESS);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setOnlineSkinInfoMap(ArrayList<SkinItem> arrayList) {
        Iterator<SkinItem> it = arrayList.iterator();
        while (it.hasNext()) {
            SkinItem next = it.next();
            sOnlineSkinInfoMap.put(next.getTitle(), new SkinItem(next.getOnlineSkinItem()));
        }
    }

    @Override // com.sds.android.ttpod.framework.base.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initThemeAdapter();
        ThemeListObserver.getInstance().handleSkinOperateListener2(this);
        this.mLoadDataCommandID = getLoadDataCommandID();
    }

    @Override // com.sds.android.ttpod.framework.base.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ThemeListObserver.getInstance().handleSkinOperateListener(this);
        this.mRefreshHandler.removeCallbacksAndMessages(null);
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_base_theme_layout, viewGroup, false);
    }

    @Override // com.sds.android.ttpod.framework.base.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mStateView = (StateView) view.findViewById(R.id.theme_loadingview);
        this.mStateView.setOnRetryRequestListener(this.mOnRetryRequestListener);
        this.mThemeListView = (ListView) view.findViewById(R.id.theme_listview);
        initListViewHeader();
        initListViewFooter();
        this.mThemeListView.setAdapter((ListAdapter) this.mThemeAdapter);
        this.mThemeListView.setOnScrollListener(getOnScrollListener());
        if (isShowOfflineModeView()) {
            this.mOfflineModeView = OfflineModeUtils.showOfflineOverlay((View) this.mStateView);
            return;
        }
        if (this.mOfflineModeView != null) {
            this.mOfflineModeView.setVisibility(View.GONE);
        }
        showLoadingView();
    }

    @Override // com.sds.android.ttpod.framework.base.BaseFragment
    public void onLoadFinished() {
        super.onLoadFinished();
        loadData();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.framework.base.BaseFragment
    public void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        super.onLoadCommandMap(map);
        Class<?> cls = getClass();
        map.put(CommandID.UPDATE_DOWNLOAD_TASK_STATE, ReflectUtils.loadMethod(cls, "updateThemeDownloadingState", DownloadTaskInfo.class));
        map.put(CommandID.UPDATE_BACKGROUND, ReflectUtils.loadMethod(cls, "updateBackground", Drawable.class));
    }

    public void updateThemeDownloadingState(DownloadTaskInfo downloadTaskInfo) {
        if (DownloadTaskInfo.TYPE_SKIN.equals(downloadTaskInfo.getType())) {
            getAdapter().showActionPopup12(downloadTaskInfo);
        }
    }

    public void updateBackground(Drawable drawable) {
        this.mLoadingTheme = false;
    }

    @Override // android.support.v4.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof EditModeToggle) {
            this.mParentEditToggle = (EditModeToggle) activity;
        }
    }

    @Override // com.sds.android.ttpod.framework.base.BaseFragment, android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z && this.mThemeAdapter != null && this.mThemeAdapter.getCount() > 0 && this.mThemeAdapter.checkCondition27()) {
            this.mThemeAdapter.notifyDataSetChanged();
        }
        if (this.mIsForLocal && !z && isInEditMode()) {
            toggleEditMode();
        }
    }

    protected void showLoadingView() {
        if (this.mThemeAdapter.getCount() == 0) {
            this.mStateView.setState(StateView.ResultStatus.LOADING);
        }
    }

    protected void loadData() {
        this.mCachedSkinItems = loadDataFromCache();
        if (this.mCachedSkinItems == null || this.mCachedSkinItems.size() == 0) {
            this.mStateView.setState(StateView.ResultStatus.LOADING);
        } else {
            this.mCacheMode = true;
            setAdapterDataSource(this.mCachedSkinItems);
            refreshEditButton();
        }
        CommandCenter.getInstance().execute(new Command(this.mLoadDataCommandID, new Object[0]));
    }

    @Override // com.sds.android.ttpod.framework.base.BaseFragment, com.sds.android.ttpod.framework.modules.theme.ThemeManager.OnThemeLoadedListener
    public void onThemeLoaded() {
        super.onThemeLoaded();
        if (this.mStateView != null) {
            this.mStateView.onThemeLoaded();
        }
        this.mThemeAdapter.notifyDataSetChanged();
    }

    @Override // com.sds.android.ttpod.component.soundsearch.EditModeToggle
    public boolean isInEditMode() {
        return this.mInEditMode;
    }

    public void toggleEditMode() {
        if (this.mThemeAdapter != null) {
            this.mThemeAdapter.checkCondition27();
            this.mThemeAdapter.notifyDataSetChanged();
        }
    }

    public boolean hasEditableContent() {
        return false;
    }

    protected void refreshEditButton() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void checkSkinItem(SkinItem skinItem) {
        if (!this.mLoadingTheme && skinItem != null && this.mThemeAdapter.checkCondition24(skinItem)) {
            //ThemeStatistic.m4901a();
            this.mLoadingTheme = true;
            refreshEditButton();
            saveSkinToSystem(skinItem.getPath(), skinItem.getType());
            Preferences.setBackgroundPath("follow_skin");
            performCurrentSkinChanged(skinItem.getPath());
        }
    }

    protected void initThemeAdapter() {
    }

    protected AbsListView.OnScrollListener getOnScrollListener() {
        return new AbsListView.OnScrollListener() { // from class: com.sds.android.ttpod.fragment.skinmanager.base.BaseThemeFragment.5
            @Override // android.widget.AbsListView.OnScrollListener
            public void onScrollStateChanged(AbsListView absListView, int i) {
                switch (i) {
                    case 0:
                        BaseThemeFragment.this.mEnableRefreshProgressbar = true;
                        return;
                    case 1:
                        BaseThemeFragment.this.mEnableRefreshProgressbar = false;
                        return;
                    default:
                        return;
                }
            }

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScroll(AbsListView absListView, int i, int i2, int i3) {
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ListItemAdapter34 getAdapter() {
        return this.mThemeAdapter;
    }

    @Override // com.sds.android.ttpod.fragment.skinmanager.base.SkinOperateListener
    public void onCurrentSkinChanged(String str) {
        if (!str.equals(this.mThemeAdapter.getText17())) {
            this.mThemeAdapter.checkCondition27();
            this.mThemeAdapter.notifyDataSetChanged();
        }
    }

    @Override // com.sds.android.ttpod.fragment.skinmanager.base.SkinOperateListener
    public void onSkinDeleted(SkinItem skinItem) {
        this.mThemeAdapter.notifyDataSetChanged();
    }

    @Override // com.sds.android.ttpod.fragment.skinmanager.base.SkinOperateListener
    public void onSkinDownloaded(SkinItem skinItem) {
        this.mThemeAdapter.notifyDataSetChanged();
        sDownloadingTask = null;
        sSkinDownloadHandler.sendEmptyMessage(1);
    }

    @Override // com.sds.android.ttpod.fragment.skinmanager.base.SkinOperateListener
    public void onSkinDownloading(SkinItem skinItem) {
        this.mRefreshHandler.removeMessages(0);
        this.mRefreshHandler.sendEmptyMessage(0);
    }

    @Override // com.sds.android.ttpod.fragment.skinmanager.base.SkinOperateListener
    public void onSkinDownloadError(SkinItem skinItem) {
        this.mThemeAdapter.notifyDataSetChanged();
        sDownloadingTask = null;
        sSkinDownloadHandler.sendEmptyMessage(1);
    }

    @Override // com.sds.android.ttpod.fragment.skinmanager.base.SkinOperateListener
    public void onSkinInfoLoaded() {
        this.mThemeAdapter.notifyDataSetChanged();
    }

    @Override // com.sds.android.ttpod.fragment.skinmanager.base.SkinOperateListener
    public void onSkinItemStateChange(String str, int i) {
        updateSkinInfoForThemeName(str, i);
    }

    private boolean isShowOfflineModeView() {
        return isSupportOfflineMode() && OfflineModeUtils.isOfflineMode();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void tryDownloadSkin(SkinItem skinItem, boolean z) {
        if (!EnvironmentUtils.DeviceConfig.isConnected()) {
            PopupsUtils.updateContent((int) R.string.shake_error_hint);
        } else if (FileUtils.isFile(skinItem.getPath()) && !z) {
            PopupsUtils.updateContent((int) R.string.skin_file_already_existed);
        } else {
            String m3565g = skinItem.getTitle();
            if (sDownloadingSkinMap.containsKey(m3565g)) {
                PopupsUtils.updateContent((int) R.string.downloading_already);
                return;
            }
            SkinItem skinItem2 = sOnlineSkinInfoMap.get(m3565g);
            OnlineSkinItem m3566f = skinItem2 != null ? skinItem2.getOnlineSkinItem() : null;
            if (m3566f != null) {
                String skinUrl = m3566f.getSkinUrl();
                String str = TTPodConfig.getSkinPath() + File.separator + m3565g + ".tsk";
                if (z) {
                    str = str + UPDATE_TEMP_SUFFIX;
                }
                if (FileUtils.isFile(str)) {
                    FileUtils.exists(str);
                }
                DownloadTaskInfo createDownloadTaskInfo = DownloadUtils.createDownloadTaskInfo(skinUrl, str, 0L, m3565g, DownloadTaskInfo.TYPE_SKIN, false, getStatisticOrigin());
                sDownloadingSkinQueue.offer(createDownloadTaskInfo);
                performSkinItemStateChange(m3565g, 3);
                getAdapter().handleSkinItem4(skinItem, createDownloadTaskInfo);
                sSkinDownloadHandler.sendEmptyMessage(1);
                performSkinDownloading(skinItem2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setLocalSkinInfoMap(ArrayList<SkinItem> arrayList) {
        sLocalSkinInfoMap.clear();
        if (arrayList != null) {
            Iterator<SkinItem> it = arrayList.iterator();
            while (it.hasNext()) {
                SkinItem next = it.next();
                sLocalSkinInfoMap.put(next.getSkinKey(), next);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public SkinItem getSkinItemForThemeName(String str) {
        ArrayList<SkinItem> themeDataList = getThemeDataList();
        if (themeDataList == null || str == null) {
            return null;
        }
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= themeDataList.size()) {
                return null;
            }
            SkinItem skinItem = themeDataList.get(i2);
            if (!skinItem.getTitle().equals(str)) {
                i = i2 + 1;
            } else {
                return skinItem;
            }
        }
    }

    protected void updateSkinInfoForThemeName(String str, int i) {
    }

    @Override // com.sds.android.ttpod.framework.base.BaseFragment
    public boolean isSupportOfflineMode() {
        return !this.mIsForLocal;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean checkIfReloadData(ArrayList<SkinItem> arrayList) {
        return !ThemeUtils.isSkinListEqual(arrayList, this.mThemeAdapter != null ? this.mThemeAdapter.getSkinItemList() : null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ArrayList<SkinItem> getThemeDataList() {
        if (this.mThemeAdapter != null) {
            return this.mThemeAdapter.getSkinItemList();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setForLocal() {
        this.mIsForLocal = true;
    }

    protected void initListViewHeader() {
    }

    protected void initListViewFooter() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean checkUpdateForSkin(SkinItem skinItem) {
        SkinItem skinItem2 = sOnlineSkinInfoMap.get(skinItem.getTitle());
        SkinItem skinItem3 = sLocalSkinInfoMap.get(skinItem.getSkinKey());
        if (skinItem2 == null || skinItem3 == null) {
            return false;
        }
        return skinVersionCompare(skinItem2.getVersion(), skinItem3.getVersion());
    }

    private boolean skinVersionCompare(String str, String str2) {
        if (str2 == null && str == null) {
            return false;
        }
        if (str2 == null || str != null) {
            if (str2 != null || str == null) {
                return str.compareTo(str2) > 0;
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isLocalUnSelectedSkinItem(SkinItem skinItem) {
        return (skinItem == null || skinItem.getType() != 0 || this.mThemeAdapter.checkCondition26(skinItem)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void notifyDataSetChanged() {
        if (this.mThemeAdapter != null) {
            this.mThemeAdapter.notifyDataSetChanged();
        }
    }

    /* renamed from: com.sds.android.ttpod.fragment.skinmanager.base.BaseThemeFragment$a */
    /* loaded from: classes.dex */
    public class ListItemAdapter34 extends BaseAdapter {

        /* renamed from: a */
        private LayoutInflater layoutInflater6;

        /* renamed from: b */
        protected final int stateValue48;

        /* renamed from: c */
        protected final int stateValue49;

        /* renamed from: d */
        protected SkinItem skinItem;

        /* renamed from: e */
        protected String text17 = null;

        public ListItemAdapter34() {
            checkCondition27();
            this.layoutInflater6 = LayoutInflater.from(BaseThemeFragment.this.getActivity());
            this.stateValue48 = SkinThumbnailCreator.CONST_VALUE;
            this.stateValue49 = SkinThumbnailCreator.CONST_VALUE2;
        }

        /* renamed from: a */
        public boolean checkCondition27() {
            String str = this.text17;
            this.text17 = BaseThemeFragment.getRawSkinPath();
            return !this.text17.equals(str);
        }

        /* renamed from: b */
        public String getText17() {
            return this.text17;
        }

        /* renamed from: a */
        public boolean checkCondition26(SkinItem skinItem) {
            return this.text17.equals(skinItem.getPath());
        }

        /* renamed from: a */
        public void refreshListData16(ArrayList<SkinItem> arrayList) {
            if (arrayList != null) {
                handleSkinItemList(arrayList);
                BaseThemeFragment.this.mThemeData = arrayList;
                notifyDataSetChanged();
            }
        }

        /* renamed from: b */
        public void refreshListData15(ArrayList<SkinItem> arrayList) {
            if (arrayList != null) {
                handleSkinItemList(arrayList);
                BaseThemeFragment.this.mThemeData.addAll(arrayList);
                if (BaseThemeFragment.this.mDownloadingCount > 0) {
                    BaseThemeFragment.this.onSkinDownloading(null);
                }
                notifyDataSetChanged();
            }
        }

        /* renamed from: c */
        public ArrayList<SkinItem> getSkinItemList() {
            return BaseThemeFragment.this.mThemeData;
        }

        /* renamed from: c */
        private void handleSkinItemList(ArrayList<SkinItem> arrayList) {
            Iterator<SkinItem> it = arrayList.iterator();
            while (it.hasNext()) {
                SkinItem next = it.next();
                String m3564h = next.getFileName();
                handleSkinItem2(next);
                if (BaseThemeFragment.sDownloadingSkinMap.containsKey(m3564h)) {
                    next.setType(3);
                    BaseThemeFragment.access$408(BaseThemeFragment.this);
                }
            }
        }

        /* renamed from: d */
        private void handleSkinItem2(SkinItem skinItem) {
            String m3564h = skinItem.getFileName();
            if (BaseThemeFragment.sDownloadingSkinMap.containsKey(m3564h)) {
                String savePath = BaseThemeFragment.sDownloadingSkinMap.get(m3564h).getSavePath();
                if (FileUtils.exists(savePath) && !savePath.endsWith(BaseThemeFragment.UPDATE_TEMP_SUFFIX)) {
                    skinItem.setType(0);
                    BaseThemeFragment.sDownloadingSkinMap.remove(m3564h);
                }
            }
        }

        /* renamed from: b */
        public boolean checkCondition24(SkinItem skinItem) {
            String m3571b = skinItem.getPath();
            if ((3 == skinItem.getType()) || m3571b == null || m3571b.equals(this.text17)) {
                return false;
            }
            this.skinItem = skinItem;
            this.text17 = skinItem.getPath();
            notifyDataSetChanged();
            //ThemeStatistic.m4887g();
            return true;
        }

        /* renamed from: d */
        public SkinItem getSkinItem() {
            return this.skinItem;
        }

        /* renamed from: c */
        public void refreshListData14(SkinItem skinItem) {
            BaseThemeFragment.this.mThemeData.remove(skinItem);
            ImageCacheUtils.removeCache(skinItem.getPath(), this.stateValue48, this.stateValue49);
            notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        /* renamed from: a */
        public SkinItem getItem(int i) {
            if (BaseThemeFragment.this.mThemeData == null || i >= BaseThemeFragment.this.mThemeData.size()) {
                return null;
            }
            return BaseThemeFragment.this.mThemeData.get(i);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return (int) Math.ceil((BaseThemeFragment.this.mThemeData != null ? BaseThemeFragment.this.mThemeData.size() : 0) / 3.0d);
        }

        /* renamed from: e */
        public int computeValue26() {
            if (BaseThemeFragment.this.mThemeData != null) {
                return BaseThemeFragment.this.mThemeData.size();
            }
            return 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = inflateThemeListItem(viewGroup);
            }
            return getViewValue8(view, i);
        }

        /* renamed from: a */
        private View getViewValue8(View view, int i) {
            ThemeViewHolder[] themeViewHolderArr = (ThemeViewHolder[]) view.getTag();
            applyThemeStyle10(computeValue27(i, 0), themeViewHolderArr[0]);
            applyThemeStyle10(computeValue27(i, 1), themeViewHolderArr[1]);
            applyThemeStyle10(computeValue27(i, 2), themeViewHolderArr[2]);
            return view;
        }

        /* renamed from: a */
        private int computeValue27(int i, int i2) {
            return (i * 3) + i2;
        }

        /* renamed from: a */
        protected View inflateThemeListItem(ViewGroup viewGroup) {
            View inflate = this.layoutInflater6.inflate(R.layout.theme_list_item, viewGroup, false);
            inflate.setTag(new ThemeViewHolder[]{new ThemeViewHolder(inflate.findViewById(R.id.theme_item1)), new ThemeViewHolder(inflate.findViewById(R.id.theme_item2)), new ThemeViewHolder(inflate.findViewById(R.id.theme_item3))});
            return inflate;
        }

        /* renamed from: a */
        protected void applyThemeStyle10(int i, ThemeViewHolder themeViewHolder) {
            SkinItem item = getItem(i);
            ThemeManager.applyTheme(themeViewHolder.getSkinName(), ThemeElement.COMMON_CONTENT_TEXT);
            View getViewValue = themeViewHolder.getViewValue();
            if (item != null) {
                getViewValue.setVisibility(View.VISIBLE);
                getViewValue.setTag(item);
                getViewValue.setOnClickListener(BaseThemeFragment.this.mOnItemClickListener);
                getViewValue.setOnLongClickListener(BaseThemeFragment.this.mOnItemLongClickListener);
                handleSkinItem6(item, themeViewHolder.getImageviewThumb());
                handleSkinItem7(item, themeViewHolder.getImageviewCheck());
                executeGetTaskDownloadedLength2(item, themeViewHolder);
                handleSkinItem5(item, themeViewHolder.getSkinName());
                handleSkinItem3(item, themeViewHolder.getImageNewSkin());
                return;
            }
            getViewValue.setVisibility(View.INVISIBLE);
        }

        /* renamed from: c */
        private void handleSkinItem3(SkinItem skinItem, ImageView imageView) {
            if (4 != skinItem.getType()) {
                imageView.setVisibility(View.GONE);
            } else {
                ViewUtils.updateNewBadgeVisibility(skinItem.getDateCreated(), imageView);
            }
        }

        /* renamed from: a */
        protected void handleSkinItem6(SkinItem skinItem, ImageView imageView) {
        }

        /* renamed from: b */
        protected void handleSkinItem7(SkinItem skinItem, ImageView imageView) {
            if (imageView != null) {
                int i = 4;
                if (this.text17.equals(skinItem.getPath())) {
                    this.skinItem = skinItem;
                    i = 0;
                }
                imageView.setVisibility(i);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void executeGetTaskDownloadedLength2(SkinItem skinItem, ThemeViewHolder themeViewHolder) {
            int i;
            int i2 = 4;
            int i3 = 0;
            ProgressBar getProgressbarSkinDownload = themeViewHolder.getProgressbarSkinDownload();
            TextView getDownloadHint = themeViewHolder.getDownloadHint();
            View getDownloadArea = themeViewHolder.getDownloadArea();
            View getUpdateClickArea = themeViewHolder.getUpdateClickArea();
            getUpdateClickArea.setTag(skinItem);
            getUpdateClickArea.setVisibility(View.GONE);
            getUpdateClickArea.setOnClickListener(null);
            View getViewDownloadStartIcon = themeViewHolder.getViewDownloadStartIcon();
            if (3 == skinItem.getType()) {
                if (skinItem.getFileName().equals(BaseThemeFragment.sDownloadingTask != null ? BaseThemeFragment.sDownloadingTask.getFileName() : null)) {
                    BaseThemeFragment.sDownloadingTask.setDownloadLength(((Integer) CommandCenter.getInstance().syncExecute(new Command(CommandID.GET_TASK_DOWNLOADED_LENGTH, BaseThemeFragment.sDownloadingTask), Integer.class)).intValue());
                    if (BaseThemeFragment.this.mEnableRefreshProgressbar) {
                        getProgressbarSkinDownload.setProgress(BaseThemeFragment.sDownloadingTask.getDownloadProgress().intValue());
                    }
                } else {
                    getProgressbarSkinDownload.setProgress(0);
                }
                getViewDownloadStartIcon.setVisibility(View.GONE);
                i = 0;
            } else if (4 == skinItem.getType()) {
                getProgressbarSkinDownload.setProgress(0);
                getDownloadHint.setText(skinItem.getOnlineSkinItem().getFileSizeStr());
                getViewDownloadStartIcon.setBackgroundResource(R.drawable.img_background_skin_start_download);
                getViewDownloadStartIcon.setVisibility(View.VISIBLE);
                i = 4;
                i2 = 0;
            } else {
                SkinItem skinItem2 = BaseThemeFragment.sOnlineSkinInfoMap.get(skinItem.getTitle());
                SkinItem skinItem3 = BaseThemeFragment.sLocalSkinInfoMap.get(skinItem.getSkinKey());
                if (!BaseThemeFragment.this.mInEditMode && skinItem2 != null && skinItem3 != null) {
                    if (BaseThemeFragment.this.checkUpdateForSkin(skinItem)) {
                        getProgressbarSkinDownload.setProgress(0);
                        getDownloadHint.setText(BaseThemeFragment.this.getResources().getString(R.string.update));
                        getViewDownloadStartIcon.setBackgroundResource(R.drawable.img_background_skin_update);
                        getViewDownloadStartIcon.setVisibility(View.VISIBLE);
                        getUpdateClickArea.setVisibility(View.VISIBLE);
                        getUpdateClickArea.setOnClickListener(BaseThemeFragment.this.mUpdateClickListener);
                        i = 4;
                        i2 = 0;
                    } else {
                        getViewDownloadStartIcon.setVisibility(View.GONE);
                        i = 4;
                        i3 = 8;
                    }
                } else {
                    getViewDownloadStartIcon.setVisibility(View.GONE);
                    i = 4;
                    i2 = 0;
                    i3 = 8;
                }
            }
            getDownloadHint.setVisibility(i2);
            getProgressbarSkinDownload.setVisibility(i);
            getDownloadArea.setVisibility(i3);
        }

        /* renamed from: a */
        private void handleSkinItem5(SkinItem skinItem, TextView textView) {
            if (3 == skinItem.getType() && skinItem.getOnlineSkinItem() != null) {
                textView.setText(skinItem.getOnlineSkinItem().getName());
            } else {
                textView.setText(skinItem.getTitle());
            }
            textView.setVisibility(View.VISIBLE);
        }

        /* renamed from: a */
        public void showActionPopup12(DownloadTaskInfo downloadTaskInfo) {
            int intValue = downloadTaskInfo.getState().intValue();
            String fileName = downloadTaskInfo.getFileName();
            SkinItem skinItem = new SkinItem(BaseThemeFragment.sOnlineSkinInfoMap.get(fileName));
            if (intValue == 4) {
                BaseThemeFragment.this.updateSkinInfoForThemeName(fileName, 0);
                updateContent46(fileName);
                if (checkCondition25(fileName)) {
                    handleDownloadTaskInfo(downloadTaskInfo);
                    PopupsUtils.showPopup2(fileName + " " + BaseThemeFragment.this.getResources().getString(R.string.download_finished));
                }
                if (fileName.equals(BaseThemeFragment.sLastDownloadThemeName)) {
                    BaseThemeFragment.this.checkSkinItem(skinItem);
                    BaseThemeFragment.sLastDownloadThemeName = null;
                }
                BaseThemeFragment.this.performSkinDownloaded(skinItem);
            } else if (intValue == 3 || intValue == 5) {
                if (FileUtils.exists(downloadTaskInfo.getSavePath())) {
                    BaseThemeFragment.this.performSkinItemStateChange(fileName, 0);
                } else {
                    BaseThemeFragment.this.performSkinItemStateChange(fileName, 4);
                }
                BaseThemeFragment.sLastDownloadThemeName = null;
                checkCondition25(fileName);
                BaseThemeFragment.this.performSkinDownloadError(skinItem);
            }
        }

        /* renamed from: b */
        private void handleDownloadTaskInfo(DownloadTaskInfo downloadTaskInfo) {
            String savePath = downloadTaskInfo.getSavePath();
            if (savePath.endsWith(BaseThemeFragment.UPDATE_TEMP_SUFFIX)) {
                String substring = savePath.substring(0, savePath.length() - BaseThemeFragment.UPDATE_TEMP_SUFFIX.length());
                FileUtils.exists(substring);
                FileUtils.renameFile(savePath, substring);
                ImageCacheUtils.removeCache(substring, SkinThumbnailCreator.CONST_VALUE, SkinThumbnailCreator.CONST_VALUE2);
            }
        }

        /* renamed from: b */
        private void updateContent46(String str) {
            SkinItem skinItem = new SkinItem(BaseThemeFragment.sOnlineSkinInfoMap.get(str));
            BaseThemeFragment.sLocalSkinInfoMap.put(skinItem.getSkinKey(), skinItem);
        }

        /* renamed from: a */
        public void handleSkinItem4(SkinItem skinItem, DownloadTaskInfo downloadTaskInfo) {
            BaseThemeFragment.sDownloadingSkinMap.put(skinItem.getFileName(), downloadTaskInfo);
        }

        /* renamed from: a */
        public boolean checkCondition25(String str) {
            return BaseThemeFragment.sDownloadingSkinMap.remove(str) != null;
        }
    }
}
