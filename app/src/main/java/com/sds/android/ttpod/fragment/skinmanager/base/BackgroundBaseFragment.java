package com.sds.android.ttpod.fragment.skinmanager.base;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.sds.android.cloudapi.ttpod.data.OnlineSkinItem;
import com.sds.android.sdk.core.download.Manager;
import com.sds.android.sdk.core.download.TaskInfo;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.fragment.base.SlidingClosableFragment;
import com.sds.android.ttpod.fragment.skinmanager.ThemeViewHolder;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.skin.SkinThumbnailCreator;
import com.sds.android.ttpod.framework.modules.theme.BackgroundItem;
import com.sds.android.ttpod.framework.p106a.DownloadUtils;
import com.sds.android.ttpod.framework.p106a.ImageCacheUtils;
import com.sds.android.ttpod.framework.p106a.ViewUtils;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.support.download.DownloadTaskInfo;
import com.sds.android.ttpod.utils.ListViewUtils;
import com.sds.android.ttpod.utils.OfflineModeUtils;
import com.sds.android.ttpod.widget.StateView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class BackgroundBaseFragment extends SlidingClosableFragment {
    private static final String BACKGROUND_DOWNLOAD_ISSUE = "background_download_issue";
    private static final int MAX_DOWNLOAD_COUNT = 4;
    private static final int REFRESH_INTERVAL = 500;
    private static final int REFRESH_MSG = 0;
    private static Manager mDownloadManager;
    protected ListView mBackgroundListView;
    private View mOfflineModeView;
    protected StateView mStateView;
    private static BackgroundItem sLastRequestItem = null;
    protected static ArrayList sBkgDownloadListenerList = new ArrayList();
    protected static ArrayList<BkgEditListener> sBkgEditListenerList = new ArrayList<>();
    protected ListItemAdapter32 mBackgroundAdapter = null;
    protected boolean mInEditMode = false;
    protected boolean mIsLoading = false;
    private Handler mRefreshHandler = new Handler() { // from class: com.sds.android.ttpod.fragment.skinmanager.base.BackgroundBaseFragment.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 0:
                    BackgroundBaseFragment.this.mRefreshHandler.removeMessages(0);
                    BackgroundBaseFragment.this.mBackgroundAdapter.notifyDataSetChanged();
                    if (BackgroundBaseFragment.this.isNeedRefresh()) {
                        BackgroundBaseFragment.this.mRefreshHandler.sendEmptyMessageDelayed(0, 500L);
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    };
    private View.OnClickListener mOnBackgroundClickListener = new View.OnClickListener() { // from class: com.sds.android.ttpod.fragment.skinmanager.base.BackgroundBaseFragment.3
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BackgroundItem backgroundItem = (BackgroundItem) view.getTag();
            if (backgroundItem != null && !backgroundItem.toString().equals(BackgroundBaseFragment.this.mBackgroundAdapter.text16)) {
                BackgroundBaseFragment.this.checkNormalStateItem(backgroundItem);
            }
        }
    };

    protected abstract void initListViewFooter();

    protected abstract void initListViewHeader();

    @Override // com.sds.android.ttpod.framework.base.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mBackgroundAdapter = initAdapter();
        mDownloadManager = Manager.getInstance();
        if (!mDownloadManager.threadPoolExist(BACKGROUND_DOWNLOAD_ISSUE)) {
            mDownloadManager.addThreadPool(BACKGROUND_DOWNLOAD_ISSUE, 4);
        }
    }

    protected ListItemAdapter32 initAdapter() {
        return new ListItemAdapter32(getActivity().getLayoutInflater(), Preferences.getBackgroundPath());
    }

    @Override // com.sds.android.ttpod.framework.base.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        mDownloadManager.removeThreadPoolByName(BACKGROUND_DOWNLOAD_ISSUE);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.fragment.base.ActionBarFragment
    public View onCreateContentView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_background_screen_layout, viewGroup, false);
    }

    @Override // com.sds.android.ttpod.fragment.base.ActionBarFragment
    protected boolean needSearchAction() {
        return false;
    }

    @Override // com.sds.android.ttpod.fragment.base.SlidingClosableFragment, com.sds.android.ttpod.framework.base.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        getActionBarController().updateContent18(R.string.change_background);
        this.mStateView = (StateView) view.findViewById(R.id.background_loadingview);
        this.mBackgroundListView = (ListView) view.findViewById(R.id.background_list);
        this.mBackgroundListView.setOnScrollListener(new ListViewUtils.ScrollStateListener());
        initListViewHeader();
        initListViewFooter();
        this.mBackgroundListView.setAdapter((ListAdapter) this.mBackgroundAdapter);
        if (isShowOfflineModeView()) {
            this.mOfflineModeView = OfflineModeUtils.showOfflineOverlay(this.mStateView, new OfflineModeUtils.OnOfflineContinueListener() { // from class: com.sds.android.ttpod.fragment.skinmanager.base.BackgroundBaseFragment.2
                @Override // com.sds.android.ttpod.p067a.OfflineModeUtils.OnOfflineContinueListener
                /* renamed from: a */
                public void onContinue() {
                    Preferences.setOnlyUseWifi(false);
                    BackgroundBaseFragment.this.mOfflineModeView.setVisibility(View.GONE);
                }
            });
        } else if (this.mOfflineModeView != null) {
            this.mOfflineModeView.setVisibility(View.GONE);
        }
        showLoadingView();
    }

    private void showLoadingView() {
        if (this.mBackgroundAdapter.getCount() == 0) {
            this.mStateView.setState(StateView.ResultStatus.LOADING);
        }
    }

    @Override // com.sds.android.ttpod.fragment.base.SlidingClosableFragment, com.sds.android.ttpod.fragment.base.ActionBarFragment, com.sds.android.ttpod.framework.base.BaseFragment, com.sds.android.ttpod.framework.modules.theme.ThemeManager.OnThemeLoadedListener
    public void onThemeLoaded() {
        super.onThemeLoaded();
        this.mStateView.onThemeLoaded();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.fragment.base.SlidingClosableFragment, com.sds.android.ttpod.fragment.base.ActionBarFragment, com.sds.android.ttpod.framework.base.BaseFragment
    public void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        super.onLoadCommandMap(map);
        Class<?> cls = getClass();
        map.put(CommandID.BACKGROUND_THUMBNAIL_CREATED, ReflectUtils.loadMethod(cls, "backgroundThumbnailCreated", BackgroundItem.class));
        map.put(CommandID.UPDATE_DOWNLOAD_TASK_STATE, ReflectUtils.loadMethod(cls, "updateBkgDownloadingState", DownloadTaskInfo.class));
    }

    public void updateBkgDownloadingState(DownloadTaskInfo downloadTaskInfo) {
        if (DownloadTaskInfo.TYPE_BACKGROUND.equals(downloadTaskInfo.getType())) {
            this.mBackgroundAdapter.showActionPopup13(downloadTaskInfo);
        }
    }

    public void backgroundThumbnailCreated(BackgroundItem backgroundItem) {
        if (this.mBackgroundAdapter != null && backgroundItem.getBlurBitmap() != null) {
            this.mBackgroundAdapter.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSelectedBackground(BackgroundItem backgroundItem) {
        String m3331b = backgroundItem.getImageName();
        if (backgroundItem.getResourceTypeEnum() == BackgroundItem.ResourceTypeEnum.FOLLOW_SKIN || m3331b != null) {
            this.mBackgroundAdapter.refreshListData19(backgroundItem);
            saveBackgroundSettingToSystem(backgroundItem);
            //ThemeStatistic.m4883i();
            refreshEditButton();
        }
    }

    private void saveBackgroundSettingToSystem(BackgroundItem backgroundItem) {
        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.SET_BACKGROUND, backgroundItem.toString()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void performBkgDeleted(BackgroundItem backgroundItem) {
        Iterator<BkgEditListener> it = sBkgEditListenerList.iterator();
        while (it.hasNext()) {
            BkgEditListener next = it.next();
            if (next != null) {
                next.onBkgDeleted(backgroundItem);
            }
        }
    }

    protected List<DownloadTaskInfo> getBackgroundTaskList() {
        return (List) CommandCenter.getInstance().syncExecute(new Command(CommandID.GET_TASK_LIST_WITH_TYPE, DownloadTaskInfo.TYPE_BACKGROUND), List.class);
    }

    private String getStatisticOrigin() {
        return "recommend";
    }

    private void tryDownloadBackground(BackgroundItem backgroundItem) {
        OnlineSkinItem m3330c = backgroundItem.getOnlineSkinItem();
        if (m3330c != null) {
            if (!EnvironmentUtils.DeviceConfig.isConnected()) {
                PopupsUtils.updateContent((int) R.string.shake_error_hint);
            } else if (FileUtils.isFile(backgroundItem.getImagePath())) {
                PopupsUtils.updateContent((int) R.string.skin_file_already_existed);
            } else {
                DownloadTaskInfo createDownloadTaskInfo = DownloadUtils.createDownloadTaskInfo(m3330c.getSkinUrl(), backgroundItem.getImagePath(), 0L, backgroundItem.getImageName(), DownloadTaskInfo.TYPE_BACKGROUND, false, getStatisticOrigin());
                List<DownloadTaskInfo> backgroundTaskList = getBackgroundTaskList();
                if (backgroundTaskList != null && backgroundTaskList.contains(createDownloadTaskInfo)) {
                    PopupsUtils.updateContent((int) R.string.downloading_already);
                    return;
                }
                createDownloadTaskInfo.setTag(backgroundItem);
                CommandCenter.getInstance().execute(new Command(CommandID.DELETE_DOWNLOAD_TASK, createDownloadTaskInfo, Boolean.FALSE));
                CommandCenter.getInstance().execute(new Command(CommandID.ADD_DOWNLOAD_TASK, createDownloadTaskInfo));
                backgroundItem.setTaskInfo(createDownloadTaskInfo);
                sLastRequestItem = backgroundItem;
                this.mRefreshHandler.sendEmptyMessage(0);
            }
        }
    }

    @Override // com.sds.android.ttpod.fragment.base.SlidingClosableFragment, com.sds.android.ttpod.fragment.base.ActionBarFragment, com.sds.android.ttpod.framework.base.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.mRefreshHandler.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doStatistic(OnlineSkinItem onlineSkinItem) {
        String pictureUrl = onlineSkinItem.getPictureUrl();
        if (pictureUrl != null && pictureUrl.startsWith("http://api.skin.ttpod.com/skin")) {
            //ThemeStatistic.m4884h(onlineSkinItem.getName());
        } else {
            //ThemeStatistic.m4879m();
        }
    }

    protected void refreshEditButton() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isLocalBackground(BackgroundItem.ResourceTypeEnum resourceTypeEnum) {
        return BackgroundItem.ResourceTypeEnum.ADD_BY_USER == resourceTypeEnum;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void checkNormalStateItem(BackgroundItem backgroundItem) {
        if (BackgroundItem.ResourceTypeEnum.ONLINE_BACKGROUND == backgroundItem.getResourceTypeEnum()) {
            if (backgroundItem.getTaskInfo() == null) {
                tryDownloadBackground(backgroundItem);
            }
            sLastRequestItem = backgroundItem;
            return;
        }
        setSelectedBackground(backgroundItem);
        sLastRequestItem = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void notifyDataSetChanged() {
        if (this.mBackgroundAdapter != null) {
            this.mBackgroundAdapter.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isLocalUnSelectedBackgroundItem(BackgroundItem backgroundItem) {
        return (backgroundItem == null || backgroundItem.getResourceTypeEnum() != BackgroundItem.ResourceTypeEnum.ADD_BY_USER || this.mBackgroundAdapter.checkCondition28(backgroundItem)) ? false : true;
    }

    private boolean isShowOfflineModeView() {
        return isSupportOfflineMode() && OfflineModeUtils.isOfflineMode();
    }

    @Override // com.sds.android.ttpod.framework.base.BaseFragment
    public boolean isSupportOfflineMode() {
        return true;
    }

    public void updateBackgroundList(ArrayList<BackgroundItem> arrayList) {
    }

    public boolean isNeedRefresh() {
        List<DownloadTaskInfo> backgroundTaskList = getBackgroundTaskList();
        return backgroundTaskList != null && backgroundTaskList.size() > 0;
    }

    /* renamed from: com.sds.android.ttpod.fragment.skinmanager.base.BackgroundBaseFragment$a */
    /* loaded from: classes.dex */
    public class ListItemAdapter32 extends BaseAdapter {

        /* renamed from: a */
        private String text16;

        /* renamed from: b */
        protected ArrayList<BackgroundItem> backgroundItemList = new ArrayList<>();

        /* renamed from: c */
        protected LayoutInflater layoutInflater4;

        /* renamed from: e */
        private BackgroundItem backgroundItem;

        public ListItemAdapter32(LayoutInflater layoutInflater, String str) {
            this.layoutInflater4 = null;
            this.layoutInflater4 = layoutInflater;
            this.text16 = str;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return (int) Math.ceil((this.backgroundItemList == null ? 0 : this.backgroundItemList.size()) / 3.0d);
        }

        @Override // android.widget.Adapter
        /* renamed from: a */
        public BackgroundItem getItem(int i) {
            if (this.backgroundItemList == null || i >= this.backgroundItemList.size()) {
                return null;
            }
            return this.backgroundItemList.get(i);
        }

        /* renamed from: a */
        protected BackgroundItem getBackgroundItem(int i, int i2) {
            int i3 = (i * 3) + i2;
            if (i3 < this.backgroundItemList.size()) {
                return this.backgroundItemList.get(i3);
            }
            return null;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            return getViewValue12(getViewValue11(view, viewGroup), i);
        }

        /* renamed from: a */
        protected View getViewValue11(View view, ViewGroup viewGroup) {
            if (view == null) {
                return inflateBackgroundListItem(viewGroup);
            }
            return view;
        }

        /* renamed from: a */
        private View inflateBackgroundListItem(ViewGroup viewGroup) {
            View inflate = this.layoutInflater4.inflate(R.layout.background_list_item, viewGroup, false);
            ThemeViewHolder themeViewHolder = new ThemeViewHolder(inflate.findViewById(R.id.background_item1));
            ThemeViewHolder themeViewHolder2 = new ThemeViewHolder(inflate.findViewById(R.id.background_item2));
            ThemeViewHolder themeViewHolder3 = new ThemeViewHolder(inflate.findViewById(R.id.background_item3));
            themeViewHolder.getDownloadHint().setVisibility(View.VISIBLE);
            themeViewHolder2.getDownloadHint().setVisibility(View.VISIBLE);
            themeViewHolder3.getDownloadHint().setVisibility(View.VISIBLE);
            themeViewHolder.getDownloadHint().setText(R.string.setting_download);
            themeViewHolder2.getDownloadHint().setText(R.string.setting_download);
            themeViewHolder3.getDownloadHint().setText(R.string.setting_download);
            inflate.setTag(new ThemeViewHolder[]{themeViewHolder, themeViewHolder2, themeViewHolder3});
            return inflate;
        }

        /* renamed from: a */
        protected View getViewValue12(View view, int i) {
            ThemeViewHolder[] themeViewHolderArr = (ThemeViewHolder[]) view.getTag();
            refreshListData35(getBackgroundItem(i, 0), themeViewHolderArr[0], true);
            refreshListData35(getBackgroundItem(i, 1), themeViewHolderArr[1], true);
            refreshListData35(getBackgroundItem(i, 2), themeViewHolderArr[2], true);
            return view;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void refreshListData35(BackgroundItem backgroundItem, ThemeViewHolder themeViewHolder, boolean z) {
            if (themeViewHolder != null) {
                View getViewValue = themeViewHolder.getViewValue();
                if (!z || backgroundItem == null) {
                    getViewValue.setVisibility(View.INVISIBLE);
                    return;
                }
                getViewValue.setVisibility(View.VISIBLE);
                getViewValue.setTag(backgroundItem);
                getViewValue.setOnClickListener(BackgroundBaseFragment.this.mOnBackgroundClickListener);
                executeDecodeBackgroundThumbnail(backgroundItem, themeViewHolder.getImageviewThumb());
                handleBackgroundItem4(backgroundItem, themeViewHolder.getImageviewCheck());
                handleBackgroundItem3(backgroundItem, themeViewHolder);
                handleBackgroundItem2(backgroundItem, themeViewHolder.getImageNewSkin());
            }
        }

        /* renamed from: b */
        private void handleBackgroundItem2(BackgroundItem backgroundItem, ImageView imageView) {
            if (BackgroundItem.ResourceTypeEnum.ONLINE_BACKGROUND != backgroundItem.getResourceTypeEnum()) {
                imageView.setVisibility(View.GONE);
            } else {
                ViewUtils.updateNewBadgeVisibility(backgroundItem.getDateCreated(), imageView);
            }
        }

        /* renamed from: c */
        private void executeDecodeBackgroundThumbnail(BackgroundItem backgroundItem, ImageView imageView) {
            if (backgroundItem.getBlurBitmap() != null && !backgroundItem.getBlurBitmap().isRecycled()) {
                imageView.setTag("localBackground");
                imageView.setImageBitmap(backgroundItem.getBlurBitmap());
            } else if (BackgroundItem.ResourceTypeEnum.ONLINE_BACKGROUND == backgroundItem.getResourceTypeEnum() || backgroundItem.getOnlineSkinItem() != null) {
                ImageCacheUtils.displayImage(imageView, backgroundItem.getOnlineSkinItem().getPictureUrl(), SkinThumbnailCreator.CONST_VALUE, SkinThumbnailCreator.CONST_VALUE2, (int) R.drawable.img_skin_default_thumbnail);
            } else {
                imageView.setImageResource(R.drawable.img_skin_default_thumbnail);
                CommandCenter.getInstance().execute(new Command(CommandID.DECODE_BACKGROUND_THUMBNAIL, backgroundItem));
            }
        }

        /* renamed from: a */
        protected void handleBackgroundItem4(BackgroundItem backgroundItem, ImageView imageView) {
            if (imageView != null) {
                int i = 4;
                if (this.text16.equals(backgroundItem.toString())) {
                    i = 0;
                    setBackgroundItem(backgroundItem);
                }
                imageView.setVisibility(i);
            }
        }

        /* renamed from: a */
        private void handleBackgroundItem3(BackgroundItem backgroundItem, ThemeViewHolder themeViewHolder) {
            View getDownloadArea = themeViewHolder.getDownloadArea();
            ProgressBar getProgressbarSkinDownload = themeViewHolder.getProgressbarSkinDownload();
            TextView getDownloadHint = themeViewHolder.getDownloadHint();
            View getViewDownloadStartIcon = themeViewHolder.getViewDownloadStartIcon();
            if (BackgroundItem.ResourceTypeEnum.ONLINE_BACKGROUND == backgroundItem.getResourceTypeEnum()) {
                getDownloadArea.setVisibility(View.VISIBLE);
                TaskInfo m3329d = backgroundItem.getTaskInfo();
                if (m3329d != null) {
                    getProgressbarSkinDownload.setVisibility(View.VISIBLE);
                    getDownloadHint.setVisibility(View.INVISIBLE);
                    getViewDownloadStartIcon.setVisibility(View.INVISIBLE);
                    getProgressbarSkinDownload.setProgress(m3329d.getDownloadProgress().intValue());
                    return;
                }
                getDownloadHint.setVisibility(View.VISIBLE);
                getViewDownloadStartIcon.setVisibility(View.VISIBLE);
                getProgressbarSkinDownload.setVisibility(View.INVISIBLE);
                return;
            }
            getDownloadArea.setVisibility(View.INVISIBLE);
        }

        /* renamed from: a */
        public void refreshListData20(ArrayList<BackgroundItem> arrayList) {
            this.backgroundItemList.addAll(arrayList);
            notifyDataSetChanged();
        }

        /* renamed from: a */
        public boolean checkCondition28(BackgroundItem backgroundItem) {
            return this.text16.equals(backgroundItem.toString());
        }

        /* renamed from: b */
        public void refreshListData19(BackgroundItem backgroundItem) {
            this.text16 = backgroundItem.toString();
            setBackgroundItem(backgroundItem);
            notifyDataSetChanged();
        }

        /* renamed from: a */
        public BackgroundItem getBackgroundItem2() {
            return this.backgroundItem;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: c */
        public void setBackgroundItem(BackgroundItem backgroundItem) {
            this.backgroundItem = backgroundItem;
        }

        /* renamed from: d */
        public void refreshListData18(BackgroundItem backgroundItem) {
            Bitmap getBlurBitmap = backgroundItem.getBlurBitmap();
            if (getBlurBitmap != null && !getBlurBitmap.isRecycled()) {
                getBlurBitmap.recycle();
                backgroundItem.setDrawable((Drawable) null);
            }
            this.backgroundItemList.remove(backgroundItem);
            notifyDataSetChanged();
        }

        /* renamed from: b */
        public ArrayList<BackgroundItem> getBackgroundItemList() {
            return this.backgroundItemList;
        }

        /* renamed from: c */
        public String getText16() {
            return this.text16;
        }

        /* renamed from: d */
        public boolean loadPreferenceValue2() {
            String str = this.text16;
            this.text16 = Preferences.getBackgroundPath();
            return !this.text16.equals(str);
        }

        /* renamed from: e */
        public void handleBackgroundItem(BackgroundItem backgroundItem) {
            this.backgroundItemList.add(backgroundItem);
        }

        /* renamed from: a */
        public void showActionPopup13(DownloadTaskInfo downloadTaskInfo) {
            int intValue = downloadTaskInfo.getState().intValue();
            String fileName = downloadTaskInfo.getFileName();
            BackgroundItem backgroundItem = (BackgroundItem) downloadTaskInfo.getTag();
            if (intValue == 4 && backgroundItem.getTaskInfo() != null) {
                backgroundItem.setResourceTypeEnum(BackgroundItem.ResourceTypeEnum.ADD_BY_USER);
                backgroundItem.setTaskInfo((TaskInfo) null);
                BackgroundBaseFragment.this.doStatistic(backgroundItem.getOnlineSkinItem());
                if (backgroundItem.equals(BackgroundBaseFragment.sLastRequestItem)) {
                    BackgroundBaseFragment.this.setSelectedBackground(backgroundItem);
                    BackgroundItem unused = BackgroundBaseFragment.sLastRequestItem = null;
                }
                PopupsUtils.showPopup2(fileName + " " + BackgroundBaseFragment.this.getResources().getString(R.string.download_finished));
            } else if (intValue == 3 || intValue == 5) {
                PopupsUtils.showPopup2(BackgroundBaseFragment.this.getString(R.string.unknown_error));
                backgroundItem.setTaskInfo((TaskInfo) null);
                BackgroundItem unused2 = BackgroundBaseFragment.sLastRequestItem = null;
            }
        }
    }
}
