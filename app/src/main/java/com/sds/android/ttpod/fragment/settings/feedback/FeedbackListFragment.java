package com.sds.android.ttpod.fragment.settings.feedback;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.sds.android.cloudapi.ttpod.data.FeedbackItem;
import com.sds.android.cloudapi.ttpod.data.FeedbackMessage;
import com.sds.android.sdk.lib.p060b.BaseResultRest;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.activities.setting.FeedbackChatActivity;
import com.sds.android.ttpod.adapter.BaseListAdapter;
import com.sds.android.ttpod.common.widget.IconTextView;
import com.sds.android.ttpod.component.RequestState;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.framework.base.BaseFragment;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.storage.p133a.Cache;
import com.sds.android.ttpod.utils.ListViewUtils;
import com.sds.android.ttpod.utils.TimeUtils;
import com.sds.android.ttpod.widget.StateView;
import com.sds.android.ttpod.widget.dragupdatelist.DragUpdateHelper;
import com.sds.android.ttpod.widget.dragupdatelist.DragUpdateListView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class FeedbackListFragment extends BaseFragment implements AdapterView.OnItemClickListener {
    private static final int LIST_DIVIDER_HEIGHT = 2;
    private ListItemAdapter31 mAdapter;
    private FeedbackItem mClickedFeedbackItem;
    private DragUpdateListView mListView;
    private View mReloadView;
    private RequestState mRequestState = RequestState.IDLE;
    private StateView mStateView;
    private TextView mTvHint;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.framework.base.BaseFragment
    public void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        super.onLoadCommandMap(map);
        Class<?> cls = getClass();
        map.put(CommandID.REQUEST_FEEDBACK_LIST_FINISH, ReflectUtils.loadMethod(cls, "updateFeedbackList", BaseResultRest.class, List.class, Boolean.class));
        map.put(CommandID.PROPOSAL_FEEDBACK_FINISH, ReflectUtils.loadMethod(cls, "onProposalFeedbackFinish", BaseResultRest.class, FeedbackItem.class));
        map.put(CommandID.SEND_FEEDBACK_MESSAGE_FINISH, ReflectUtils.loadMethod(cls, "onSendMessageFinish", BaseResultRest.class, FeedbackMessage.class));
        map.put(CommandID.REQUEST_FEEDBACK_MESSAGES_FINISH, ReflectUtils.loadMethod(cls, "onRequestMessagesFinished", BaseResultRest.class, List.class, Boolean.class));
        map.put(CommandID.NEW_REPLYIED_FEEDBACKS_RECEIVED, ReflectUtils.loadMethod(cls, "onRequestNewRepliedMessagesFinished", List.class));
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_feedback_list, (ViewGroup) null);
    }

    @Override // com.sds.android.ttpod.framework.base.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mTvHint = (TextView) view.findViewById(R.id.tv_feedback_history_hint);
        this.mStateView = (StateView) view.findViewById(R.id.feedback_list_loadingview);
        this.mReloadView = this.mStateView.findViewById(R.id.loadingview_failed);
        this.mReloadView.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.fragment.settings.feedback.FeedbackListFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (EnvironmentUtils.DeviceConfig.isConnected()) {
                    FeedbackListFragment.this.requestFeedbackList();
                } else {
                    PopupsUtils.updateContent((int) R.string.network_error);
                }
            }
        });
        this.mListView = (DragUpdateListView) this.mStateView.findViewById(R.id.dragupdate_listview);
        this.mListView.setHeaderDividersEnabled(true);
        this.mListView.setDivider(getResources().getDrawable(R.color.listDivider_feedback_list));
        this.mListView.setDividerHeight(2);
        this.mListView.setOnStartRefreshListener(new DragUpdateHelper.ActionCallback24() { // from class: com.sds.android.ttpod.fragment.settings.feedback.FeedbackListFragment.2
            @Override // com.sds.android.ttpod.widget.dragupdatelist.DragUpdateHelper.InterfaceC2273c
            public void onStartRefreshEvent() {
                if (EnvironmentUtils.DeviceConfig.isConnected()) {
                    if (FeedbackListFragment.this.mRequestState != RequestState.REQUESTING) {
                        FeedbackListFragment.this.requestFeedbackList();
                        return;
                    }
                    return;
                }
                PopupsUtils.updateContent((int) R.string.network_error);
            }
        });
        this.mListView.setOnItemClickListener(this);
        this.mAdapter = new ListItemAdapter31();
        this.mListView.setAdapter((ListAdapter) this.mAdapter);
        loadFeedbackCache();
        if (EnvironmentUtils.DeviceConfig.isConnected()) {
            requestFeedbackList();
        }
    }

    @Override // com.sds.android.ttpod.framework.base.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        HashMap hashMap = new HashMap();
        if (this.mAdapter != null) {
            for (FeedbackItem feedbackItem : this.mAdapter.getDataList()) {
                hashMap.put(feedbackItem.getId(), feedbackItem);
            }
        }
        Cache.getInstance().setFeedback((Map<String, FeedbackItem>) hashMap);
        super.onDestroyView();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        if (!EnvironmentUtils.DeviceConfig.isConnected()) {
            PopupsUtils.updateContent((int) R.string.network_error);
            return;
        }
        int getDataPosition = ListViewUtils.getDataPosition(this.mListView.getHeaderViewsCount(), i, this.mAdapter.getCount());
        if (getDataPosition > -1) {
            this.mClickedFeedbackItem = this.mAdapter.getItem(getDataPosition);
            startActivity(new Intent(getActivity(), FeedbackChatActivity.class).putExtra(FeedbackChatActivity.FEEDBACK_ITEM, this.mClickedFeedbackItem));
            this.mAdapter.notifyDataSetChanged();
        }
    }

    public void updateFeedbackList(BaseResultRest baseResultRest, List list, Boolean bool) {
        this.mListView.performAction();
        if (baseResultRest.isConnected()) {
            this.mStateView.setState(StateView.ResultStatus.SUCCESS);
            if (!bool.booleanValue()) {
                this.mRequestState = RequestState.IDLE;
                return;
            }
            if (list != null && list.size() > 0) {
                this.mTvHint.setText(R.string.feedback_history_hint);
            } else {
                this.mTvHint.setText(R.string.feedback_history_empty);
            }
            sortFeedbackItems(list);
            this.mAdapter.setDataList(list);
        } else {
            this.mStateView.setState(StateView.ResultStatus.FAILED);
        }
        this.mRequestState = RequestState.IDLE;
    }

    public void onProposalFeedbackFinish(BaseResultRest baseResultRest, FeedbackItem feedbackItem) {
        this.mListView.performAction();
        if (baseResultRest.isConnected()) {
            this.mTvHint.setText(R.string.feedback_history_hint);
            synchronized (this.mAdapter) {
                this.mAdapter.getDataList().add(0, feedbackItem);
                this.mAdapter.notifyDataSetChanged();
            }
        }
    }

    public void onRequestMessagesFinished(BaseResultRest baseResultRest, List list, Boolean bool) {
        if (baseResultRest.isConnected() && this.mClickedFeedbackItem.isUnread()) {
            this.mClickedFeedbackItem.setUnread(false);
            this.mAdapter.notifyDataSetChanged();
        }
    }

    public void onSendMessageFinish(BaseResultRest baseResultRest, FeedbackMessage feedbackMessage) {
        if (baseResultRest.isConnected()) {
            this.mClickedFeedbackItem.setLastUpdated(feedbackMessage.getTimestamp());
            this.mAdapter.getDataList().remove(this.mClickedFeedbackItem);
            this.mAdapter.getDataList().add(0, this.mClickedFeedbackItem);
            this.mAdapter.notifyDataSetChanged();
        }
    }

    public void onRequestNewRepliedMessagesFinished(List<FeedbackItem> list) {
        loadFeedbackCache();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestFeedbackList() {
        this.mRequestState = RequestState.REQUESTING;
        CommandCenter m4607a = CommandCenter.getInstance();
        CommandID commandID = CommandID.REQUEST_FEEDBACK_LIST;
        Object[] objArr = new Object[2];
        objArr[0] = Long.valueOf(Cache.getInstance().getFeedback() == null ? 0L : Preferences.getFeedbackLastUpdateTime());
        objArr[1] = null;
        m4607a.postInvokeResult(new Command(commandID, objArr));
    }

    private void loadFeedbackCache() {
        Map<String, FeedbackItem> getFeedback = Cache.getInstance().getFeedback();
        if (getFeedback != null && getFeedback.size() != 0) {
            this.mTvHint.setText(R.string.feedback_history_hint);
            ArrayList arrayList = new ArrayList(getFeedback.values());
            sortFeedbackItems(arrayList);
            this.mAdapter.setDataList((List) arrayList);
            this.mStateView.setState(StateView.ResultStatus.SUCCESS);
        }
    }

    private void sortFeedbackItems(List<FeedbackItem> list) {
        Collections.sort(list, new Comparator<FeedbackItem>() { // from class: com.sds.android.ttpod.fragment.settings.feedback.FeedbackListFragment.3
            @Override // java.util.Comparator
            /* renamed from: a */
            public int compare(FeedbackItem feedbackItem, FeedbackItem feedbackItem2) {
                return -computeValue28(feedbackItem.getLastUpdated(), feedbackItem2.getLastUpdated());
            }

            /* renamed from: a */
            private int computeValue28(long j, long j2) {
                if (j > j2) {
                    return 1;
                }
                if (j == j2) {
                    return 0;
                }
                return -1;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sds.android.ttpod.fragment.settings.feedback.FeedbackListFragment$a */
    /* loaded from: classes.dex */
    public class ListItemAdapter31 extends BaseListAdapter<FeedbackItem> {

        /* renamed from: e */
        private String[] stringArray2;

        /* renamed from: f */
        private int[] intArray5 = {R.color.text_background_feedback_status_waiting, R.color.text_background_feedback_status_solving, R.color.text_background_feedback_status_solved, R.color.text_background_feedback_status_recorded, R.color.text_background_feedback_status_not_now};

        ListItemAdapter31() {
            this.stringArray2 = FeedbackListFragment.this.getResources().getStringArray(R.array.feedback_status);
        }

        @Override // com.sds.android.ttpod.adapter.BaseListAdapter, android.widget.Adapter
        public int getCount() {
            return this.dataList.size();
        }

        @Override // com.sds.android.ttpod.adapter.BaseListAdapter, android.widget.Adapter
        /* renamed from: a */
        public FeedbackItem getItem(int i) {
            return (FeedbackItem) this.dataList.get(i);
        }

        @Override // com.sds.android.ttpod.adapter.BaseListAdapter, android.widget.Adapter
        public long getItemId(int i) {
            return 0L;
        }

        @Override // com.sds.android.ttpod.adapter.BaseListAdapter
        /* renamed from: a */
        protected View getConvertView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            View inflate = layoutInflater.inflate(R.layout.feedback_item, (ViewGroup) null);
            inflate.setTag(new ViewHolder25((ViewGroup) inflate));
            return inflate;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.sds.android.ttpod.adapter.BaseListAdapter
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void buildDataUI(View view, FeedbackItem feedbackItem, int i) {
            ViewHolder25 c1733b = (ViewHolder25) view.getTag();
            c1733b.tvFeedbackTopic.setText(feedbackItem.getProposalContent());
            c1733b.tvFeedbackUpdateTime.setText(TimeUtils.formatTime(feedbackItem.getLastUpdated(), "yyyy-MM-dd hh:mm:ss a"));
            c1733b.newFlag.setVisibility(feedbackItem.isUnread() ? View.VISIBLE : View.INVISIBLE);
            int status = feedbackItem.getStatus();
            c1733b.tvFeedbackStatus.setText(status < this.stringArray2.length ? this.stringArray2[status] : FeedbackListFragment.this.getResources().getString(R.string.unknown_status));
            c1733b.tvFeedbackStatus.setBackgroundResource(status < this.intArray5.length ? this.intArray5[status] : this.intArray5[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sds.android.ttpod.fragment.settings.feedback.FeedbackListFragment$b */
    /* loaded from: classes.dex */
    public class ViewHolder25 {

        /* renamed from: b */
        private IconTextView newFlag;

        /* renamed from: c */
        private TextView tvFeedbackTopic;

        /* renamed from: d */
        private TextView tvFeedbackUpdateTime;

        /* renamed from: e */
        private TextView tvFeedbackStatus;

        ViewHolder25(ViewGroup viewGroup) {
            this.newFlag = (IconTextView) viewGroup.findViewById(R.id.new_flag);
            this.newFlag.setVisibility(View.INVISIBLE);
            this.tvFeedbackTopic = (TextView) viewGroup.findViewById(R.id.tv_feedback_topic);
            this.tvFeedbackUpdateTime = (TextView) viewGroup.findViewById(R.id.tv_feedback_update_time);
            this.tvFeedbackStatus = (TextView) viewGroup.findViewById(R.id.tv_feedback_status);
        }
    }
}
