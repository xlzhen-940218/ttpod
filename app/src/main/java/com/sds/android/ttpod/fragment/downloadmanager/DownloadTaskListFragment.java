package com.sds.android.ttpod.fragment.downloadmanager;

import android.os.Bundle;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.p082a.BaseDialog;
import com.sds.android.ttpod.common.widget.IconTextView;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.component.p087d.p088a.MessageDialog;
import com.sds.android.ttpod.framework.base.BaseFragment;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import com.sds.android.ttpod.framework.support.download.DownloadTaskInfo;
import com.sds.android.ttpod.media.mediastore.AudioQuality;
import com.sds.android.ttpod.utils.ListViewUtils;
import com.sds.android.ttpod.utils.ThemeUtils;
import com.sds.android.ttpod.widget.StateView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class DownloadTaskListFragment extends BaseFragment {
    protected int mDownloadType;
    private View mFailedView;
    private View mLeftActionView;
    private View mRightActionView;
    private View mRootView;
    private StateView mStateView;
    protected ListItemAdapter15 mTaskAdapter;
    private ActionCallback35 mTaskCountChangeListener;
    protected ListView mTaskListView;
    protected View mTopActionPanel;
    protected List<DownloadTaskInfo> mTasks = new ArrayList();
    private int mIconResId = R.string.icon_male;
    private int mNoDataMessage = R.string.no_song_go_recommend;

    /* renamed from: com.sds.android.ttpod.fragment.downloadmanager.DownloadTaskListFragment$b */
    /* loaded from: classes.dex */
    public interface ActionCallback35 {
        /* renamed from: a */
        void updateContent68(int i);
    }

    public abstract void onDropDownMenuClicked(int i);

    protected abstract List<DownloadTaskInfo> readTaskList();

    public abstract void updateTaskState(DownloadTaskInfo downloadTaskInfo);

    @Override // com.sds.android.ttpod.framework.base.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mDownloadType = getArguments().getInt(DownloadManagerFragment.DOWNLOAD_TYPE);
        if (this.mDownloadType == DownloadTaskInfo.TYPE_APP.intValue()) {
            setNoDataMessage(R.string.icon_no_playing, R.string.no_content);
        } else if (this.mDownloadType == DownloadTaskInfo.TYPE_VIDEO.intValue()) {
            setNoDataMessage(R.string.icon_no_playing, R.string.no_mv_download);
        }
    }

    @Override // com.sds.android.ttpod.framework.base.BaseFragment, com.sds.android.ttpod.framework.modules.theme.ThemeManager.OnThemeLoadedListener
    public void onThemeLoaded() {
        super.onThemeLoaded();
        ThemeManager.applyTheme(this.mRootView, "BackgroundMaskColor");
        ThemeManager.applyTheme(this.mTaskListView, ThemeElement.COMMON_SEPARATOR);
        this.mStateView.onThemeLoaded();
        this.mTaskAdapter.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.framework.base.BaseFragment
    public void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        map.put(CommandID.UPDATE_DOWNLOAD_TASK_STATE, ReflectUtils.loadMethod(getClass(), "updateTaskState", DownloadTaskInfo.class));
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mRootView = layoutInflater.inflate(R.layout.download_task_list_view, viewGroup, false);
        return this.mRootView;
    }

    @Override // com.sds.android.ttpod.framework.base.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mStateView = (StateView) view.findViewById(R.id.media_task_loading_view);
        this.mFailedView = onCreateFailedView(getLayoutInflater(bundle));
        this.mStateView.setFailedView(this.mFailedView);
        this.mTaskListView = (ListView) view.findViewById(R.id.task_list);
        this.mTopActionPanel = getLayoutInflater(bundle).inflate(R.layout.download_list_header, (ViewGroup) this.mTaskListView, false);
        this.mTaskListView.addHeaderView(this.mTopActionPanel);
        this.mTaskAdapter = new ListItemAdapter15(getLayoutInflater(bundle));
        updateStateViews();
        this.mTasks = readTaskList();
        updateListVisibility();
        notifyTaskListChanged();
        this.mTaskListView.setAdapter((ListAdapter) this.mTaskAdapter);
        this.mTaskListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.sds.android.ttpod.fragment.downloadmanager.DownloadTaskListFragment.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view2, int i, long j) {
                DownloadTaskInfo downloadTaskInfo = DownloadTaskListFragment.this.mTasks.get(ListViewUtils.getDataPosition(DownloadTaskListFragment.this.mTaskListView.getHeaderViewsCount(), i, DownloadTaskListFragment.this.mTasks.size()));
                switch (downloadTaskInfo.getState().intValue()) {
                    case 0:
                    case 1:
                    case 2:
                        //SUserUtils.m4956a(SAction.ACTION_DOWNING_SINGLE_PAUSE, SPage.PAGE_NONE);
                        CommandCenter.getInstance().execute(new Command(CommandID.CANCEL_DOWNLOAD_TASK, downloadTaskInfo));
                        return;
                    case 3:
                    case 5:
                        CommandCenter.getInstance().execute(new Command(CommandID.ADD_DOWNLOAD_TASK, downloadTaskInfo));
                        return;
                    case 4:
                    default:
                        return;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setTopActionPanelVisible(int i) {
        this.mTopActionPanel.setVisibility(i);
    }

    protected void setLeftTopAction(int i, int i2, View.OnClickListener onClickListener) {
        this.mLeftActionView = this.mTopActionPanel.findViewById(R.id.left_action);
        this.mLeftActionView.setOnClickListener(onClickListener);
        ((TextView) this.mTopActionPanel.findViewById(R.id.left_action_name)).setText(i);
        ((ImageView) this.mTopActionPanel.findViewById(R.id.left_action_icon)).setImageResource(i2);
    }

    protected void setRightTopAction(int i, int i2, View.OnClickListener onClickListener) {
        this.mRightActionView = this.mTopActionPanel.findViewById(R.id.right_action);
        this.mRightActionView.setOnClickListener(onClickListener);
        ((TextView) this.mTopActionPanel.findViewById(R.id.right_action_name)).setText(i);
        ((ImageView) this.mTopActionPanel.findViewById(R.id.right_action_icon)).setImageResource(i2);
    }

    public void setOnTaskCountChangeListener(ActionCallback35 interfaceC1436b) {
        this.mTaskCountChangeListener = interfaceC1436b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public View getTopActionPanel() {
        return this.mTopActionPanel;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addTask(DownloadTaskInfo downloadTaskInfo) {
        addTask(this.mTasks.size(), downloadTaskInfo);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addTask(int i, DownloadTaskInfo downloadTaskInfo) {
        this.mTasks.add(i, downloadTaskInfo);
        updateListVisibility();
        notifyTaskListChanged();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void removeTask(DownloadTaskInfo downloadTaskInfo) {
        this.mTasks.remove(downloadTaskInfo);
        updateListVisibility();
        notifyTaskListChanged();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void clear() {
        this.mTasks.clear();
        updateListVisibility();
        notifyTaskListChanged();
    }

    protected void updateListVisibility() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void notifyTaskListChanged() {
        if (this.mTaskCountChangeListener != null) {
            this.mTaskCountChangeListener.updateContent68(this.mTasks.size());
        }
        this.mTaskAdapter.refreshListData26(this.mTasks);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateStateViews() {
        if (needFailedState()) {
            if (this.mTasks == null) {
                this.mStateView.setState(StateView.ResultStatus.LOADING);
                return;
            } else if (this.mTasks.size() == 0) {
                this.mStateView.setState(StateView.ResultStatus.FAILED);
                configFailedView(this.mFailedView);
                return;
            } else if (this.mTasks.size() > 0) {
                this.mStateView.setState(StateView.ResultStatus.SUCCESS);
                return;
            } else {
                return;
            }
        }
        this.mStateView.setState(StateView.ResultStatus.SUCCESS);
    }

    protected boolean needFailedState() {
        return true;
    }

    protected void configFailedView(View view) {
        configNoDataView((IconTextView) view.findViewById(R.id.no_media_icon), (TextView) view.findViewById(R.id.textview_load_failed), (TextView) view.findViewById(R.id.no_data_action_view));
    }

    protected View onCreateFailedView(LayoutInflater layoutInflater) {
        return layoutInflater.inflate(R.layout.stateview_fail_local_media, (ViewGroup) null);
    }

    protected void configNoDataView(IconTextView iconTextView, TextView textView, TextView textView2) {
        iconTextView.setText(this.mIconResId);
        textView.setText(this.mNoDataMessage);
        textView2.setVisibility(View.INVISIBLE);
    }

    private void setNoDataMessage(int i, int i2) {
        this.mIconResId = i;
        this.mNoDataMessage = i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sds.android.ttpod.fragment.downloadmanager.DownloadTaskListFragment$a */
    /* loaded from: classes.dex */
    public class ListItemAdapter15 extends BaseAdapter {

        /* renamed from: c */
        private final LayoutInflater layoutInflater;

        /* renamed from: b */
        private SparseArray sparseArray = new SparseArray();

        /* renamed from: d */
        private List<DownloadTaskInfo> downloadTaskInfoList = new ArrayList();

        public ListItemAdapter15(LayoutInflater layoutInflater) {
            this.layoutInflater = layoutInflater;
            this.sparseArray.append(3, DownloadTaskListFragment.this.getString(R.string.download_paused));
            this.sparseArray.append(5, DownloadTaskListFragment.this.getString(R.string.download_failed));
            this.sparseArray.append(0, DownloadTaskListFragment.this.getString(R.string.download_waiting));
        }

        /* renamed from: a */
        public void refreshListData26(List<DownloadTaskInfo> list) {
            DownloadTaskListFragment.this.updateStateViews();
            this.downloadTaskInfoList = list;
            DownloadTaskListFragment.this.mTaskAdapter.notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.downloadTaskInfoList.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return this.downloadTaskInfoList.get(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return 0L;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            CustomThemeObserver3 c1435a;
            View view2;
            if (view == null) {
                view2 = this.layoutInflater.inflate(R.layout.download_list_item, viewGroup, false);
                CustomThemeObserver3 c1435a2 = new CustomThemeObserver3((ViewGroup) view2);
                view2.setTag(c1435a2);
                c1435a = c1435a2;
            } else {
                c1435a = (CustomThemeObserver3) view.getTag();
                view2 = view;
            }
            executeDeleteDownloadTask(i, c1435a);
            return view2;
        }

        /* renamed from: a */
        private void executeDeleteDownloadTask(int i, CustomThemeObserver3 c1435a) {
            final DownloadTaskInfo downloadTaskInfo = (DownloadTaskInfo) getItem(i);
            handleC1435a(c1435a, downloadTaskInfo);
            if (!StringUtils.isEmpty(downloadTaskInfo.getAudioQuality())) {
                handleIconTextView(c1435a.flagQualityView2, downloadTaskInfo);
            } else {
                c1435a.flagQualityView2.setVisibility(View.GONE);
            }
            c1435a.downloadDelete.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.fragment.downloadmanager.DownloadTaskListFragment.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    //SUserUtils.m4956a(SAction.ACTION_DOWNING_SINGLE_CLICK_DELETE, SPage.PAGE_NONE);
                    PopupsUtils.handleContext2(DownloadTaskListFragment.this.getActivity(), ListItemAdapter15.this.buildText7(downloadTaskInfo), new BaseDialog.OnClickListener<MessageDialog>() { // from class: com.sds.android.ttpod.fragment.downloadmanager.DownloadTaskListFragment.a.1.1
                        @Override // com.sds.android.ttpod.common.p082a.BaseDialog.InterfaceC1064a
                        /* renamed from: a  reason: avoid collision after fix types in other method */
                        public void onClick(MessageDialog messageDialog) {
                            //SUserUtils.m4956a(SAction.ACTION_DOWNING_SINGLE_CLICK_DELETE_SURE, SPage.PAGE_NONE);
                            CommandCenter.getInstance().execute(new Command(CommandID.DELETE_DOWNLOAD_TASK, downloadTaskInfo, true));
                            DownloadTaskListFragment.this.removeTask(downloadTaskInfo);
                        }
                    });
                }
            });
            executeGetTaskDownloadedLength(downloadTaskInfo, c1435a);
            c1435a.notifyThemeChanged(ThemeUtils.getSkinProtocolPath());
        }

        /* renamed from: a */
        private void handleC1435a(CustomThemeObserver3 c1435a, DownloadTaskInfo downloadTaskInfo) {
            c1435a.textviewDownloadItemFilename.setText(buildText7(downloadTaskInfo));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public String buildText7(DownloadTaskInfo downloadTaskInfo) {
            String m8401k = FileUtils.getFilenameWithoutExtension(downloadTaskInfo.getSavePath());
            if (DownloadTaskInfo.TYPE_AUDIO.equals(downloadTaskInfo.getType())) {
                List<String> m8335c = StringUtils.stringToArray(m8401k, "-");
                return m8335c.size() > 1 ? m8335c.get(1).trim() : m8335c.get(0).trim();
            }
            return m8401k;
        }

        /* renamed from: a */
        private void executeGetTaskDownloadedLength(DownloadTaskInfo downloadTaskInfo, CustomThemeObserver3 c1435a) {
            int i;
            int i2;
            Integer fileLength = downloadTaskInfo.getFileLength();
            int downloadLength = downloadTaskInfo.getDownloadLength();
            switch (downloadTaskInfo.getState().intValue()) {
                case 1:
                case 2:
                    int intValue = ((Integer) CommandCenter.getInstance().syncExecute(new Command(CommandID.GET_TASK_DOWNLOADED_LENGTH, downloadTaskInfo), Integer.class)).intValue();
                    downloadTaskInfo.setDownloadLength(intValue);
                    i = 0;
                    i2 = intValue;
                    break;
                default:
                    i = 8;
                    i2 = downloadLength;
                    break;
            }
            if (i == 0) {
                c1435a.progressbarDownloadItem.setProgress(downloadTaskInfo.getDownloadProgress().intValue());
            }
            c1435a.progressbarDownloadItem.setVisibility(i);
            c1435a.textviewDownloadItemHintInfo.setText((String) this.sparseArray.get(downloadTaskInfo.getState().intValue()));
            c1435a.textviewDownloadItemHintInfo.setVisibility(8 == i ? View.VISIBLE : View.GONE);
            if (fileLength == null || fileLength.intValue() <= 0) {
                c1435a.textivewDownloadItemProgress.setVisibility(View.GONE);
                return;
            }
            c1435a.textivewDownloadItemProgress.setText(DownloadTaskListFragment.this.getString(R.string.download_size_ratio, String.format("%.1f", Float.valueOf((i2 >> 16) / 16.0f)), String.format("%.1f", Float.valueOf((fileLength.intValue() >> 16) / 16.0f))));
            c1435a.textivewDownloadItemProgress.setVisibility(View.VISIBLE);
        }

        /* renamed from: a */
        private void handleIconTextView(IconTextView iconTextView, DownloadTaskInfo downloadTaskInfo) {
            AudioQuality valueOf = AudioQuality.valueOf(downloadTaskInfo.getAudioQuality());
            if (valueOf.ordinal() >= AudioQuality.SUPER.ordinal()) {
                iconTextView.setVisibility(View.VISIBLE);
                iconTextView.setText(valueOf == AudioQuality.LOSSLESS ? R.string.icon_text_wusun : R.string.icon_text_gaozhi);
                iconTextView.setTextColor(valueOf == AudioQuality.LOSSLESS ? -2185667 : -8665764);
                return;
            }
            iconTextView.setVisibility(View.GONE);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.sds.android.ttpod.fragment.downloadmanager.DownloadTaskListFragment$a$a */
        /* loaded from: classes.dex */
        public final class CustomThemeObserver3 extends ThemeManager.ThemeObserver {

            /* renamed from: b */
            private View view14;

            /* renamed from: c */
            private TextView textviewDownloadItemFilename;

            /* renamed from: d */
            private ProgressBar progressbarDownloadItem;

            /* renamed from: e */
            private TextView textivewDownloadItemProgress;

            /* renamed from: f */
            private TextView textviewDownloadItemHintInfo;

            /* renamed from: g */
            private IconTextView flagQualityView2;

            /* renamed from: h */
            private IconTextView downloadDelete;

            private CustomThemeObserver3(ViewGroup viewGroup) {
                this.view14 = viewGroup;
                this.textviewDownloadItemFilename = (TextView) viewGroup.findViewById(R.id.textview_download_item_filename);
                this.progressbarDownloadItem = (ProgressBar) viewGroup.findViewById(R.id.progressbar_download_item);
                this.textivewDownloadItemProgress = (TextView) viewGroup.findViewById(R.id.textivew_download_item_progress);
                this.textviewDownloadItemHintInfo = (TextView) viewGroup.findViewById(R.id.textview_download_item_hint_info);
                this.flagQualityView2 = (IconTextView) viewGroup.findViewById(R.id.flag_quality_view);
                this.downloadDelete = (IconTextView) viewGroup.findViewById(R.id.download_delete);
            }

            @Override // com.sds.android.ttpod.framework.modules.theme.ThemeManager.ThemeObserver
            /* renamed from: a */
            protected void onThemeLoaded() {
                ThemeManager.applyTheme(this.view14, ThemeElement.SONG_LIST_ITEM_BACKGROUND);
                ThemeManager.applyTheme(this.progressbarDownloadItem, ThemeElement.COMMON_PROGRESS_BAR);
                ThemeManager.applyTheme(this.textviewDownloadItemFilename, ThemeElement.SONG_LIST_ITEM_TEXT);
                ThemeManager.applyTheme(this.textivewDownloadItemProgress, ThemeElement.SONG_LIST_ITEM_SUB_TEXT);
                ThemeManager.applyTheme(this.textviewDownloadItemHintInfo, ThemeElement.SONG_LIST_ITEM_SUB_TEXT);
                ThemeUtils.applyIconTextColor(this.downloadDelete, ThemeElement.SONG_LIST_ITEM_SUB_TEXT);
            }
        }
    }
}
