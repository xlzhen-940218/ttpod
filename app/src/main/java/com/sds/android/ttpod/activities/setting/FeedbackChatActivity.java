package com.sds.android.ttpod.activities.setting;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.sds.android.cloudapi.ttpod.data.FeedbackItem;
import com.sds.android.cloudapi.ttpod.data.FeedbackMessage;
import com.sds.android.sdk.lib.p060b.BaseResultRest;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.activities.base.SlidingClosableActivity;
import com.sds.android.ttpod.adapter.BaseListAdapter;
import com.sds.android.ttpod.component.RequestState;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.utils.TimeUtils;
import com.sds.android.ttpod.widget.StateView;
import com.sds.android.ttpod.widget.dragupdatelist.DragUpdateHelper;
import com.sds.android.ttpod.widget.dragupdatelist.DragUpdateListView;
import java.lang.reflect.Method;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class FeedbackChatActivity extends SlidingClosableActivity {
    public static final String FEEDBACK_ITEM = "feedback_item";
    private ListItemAdapter11 mAdapter;
    private Button mBtnSend;
    private EditText mEtInput;
    private FeedbackItem mFeedbackItem;
    private boolean mIsRequestingMessage;
    private DragUpdateListView mListView;
    private Long mNewMessageTimestamp;
    private View mReloadView;
    private RequestState mRequestState = RequestState.IDLE;
    private StateView mStateView;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.activities.base.SlidingClosableActivity, com.sds.android.ttpod.activities.base.ActionBarActivity, com.sds.android.ttpod.framework.base.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mFeedbackItem = (FeedbackItem) getIntent().getSerializableExtra(FEEDBACK_ITEM);
        setContentView(R.layout.activity_feedback_chat);
        getActionBarController().updateContent18(R.string.add_feedback_description);
        getActionBarController().performAction12();
        initViews();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.activities.base.ThemeActivity, com.sds.android.ttpod.framework.base.BaseActivity
    public void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        super.onLoadCommandMap(map);
        Class<?> cls = getClass();
        map.put(CommandID.REQUEST_FEEDBACK_MESSAGES_FINISH, ReflectUtils.loadMethod(cls, "onRequestMessagesFinished", BaseResultRest.class, List.class, Boolean.class));
        map.put(CommandID.SEND_FEEDBACK_MESSAGE_FINISH, ReflectUtils.loadMethod(cls, "onSendMessageFinish", BaseResultRest.class, FeedbackMessage.class));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.framework.base.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (EnvironmentUtils.DeviceConfig.isConnected()) {
            requestNewestMessage(this.mNewMessageTimestamp, null);
        } else {
            PopupsUtils.updateContent((int) R.string.network_error);
        }
    }

    public void onRequestMessagesFinished(BaseResultRest baseResultRest, List list, Boolean bool) {
        this.mListView.performAction();
        if (baseResultRest.isConnected()) {
            if (bool.booleanValue()) {
                List<FeedbackMessage> b = this.mAdapter.getDataList();
                b.addAll(list);
                this.mAdapter.setDataList((List) b);
            } else {
                this.mStateView.setState(StateView.ResultStatus.SUCCESS);
                this.mAdapter.setDataList(list);
                if (list.size() > 0) {
                    this.mNewMessageTimestamp = Long.valueOf(((FeedbackMessage) list.get(list.size() - 1)).getTimestamp() + 1);
                }
            }
        } else {
            PopupsUtils.updateContent((int) R.string.request_feedback_message_fail);
        }
        this.mRequestState = RequestState.IDLE;
        this.mIsRequestingMessage = false;
    }

    public void onSendMessageFinish(BaseResultRest baseResultRest, FeedbackMessage feedbackMessage) {
        this.mListView.performAction();
        if (baseResultRest.getCode() == 201) {
            synchronized (this.mAdapter) {
                this.mAdapter.getDataList().add(feedbackMessage);
                this.mNewMessageTimestamp = Long.valueOf(feedbackMessage.getTimestamp() + 1);
            }
            this.mAdapter.notifyDataSetChanged();
            this.mEtInput.setText("");
        } else {
            PopupsUtils.updateContent((int) R.string.send_feedback_message_fail);
        }
        this.mBtnSend.setClickable(true);
    }

    private void initViews() {
        this.mEtInput = (EditText) findViewById(R.id.et_input);
        this.mBtnSend = (Button) findViewById(R.id.btn_send);
        this.mBtnSend.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.activities.setting.FeedbackChatActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (EnvironmentUtils.DeviceConfig.isConnected()) {
                    String obj = FeedbackChatActivity.this.mEtInput.getText().toString();
                    if (!StringUtils.isEmpty(obj)) {
                        FeedbackChatActivity.this.mBtnSend.setClickable(false);
                        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.SEND_FEEDBACK_MESSAGE, new FeedbackMessage(FeedbackChatActivity.this.mFeedbackItem.getId(), FeedbackMessage.TYPE_TEXT, obj)));
                        return;
                    }
                    return;
                }
                PopupsUtils.updateContent((int) R.string.network_error);
            }
        });
        this.mStateView = (StateView) findViewById(R.id.chat_loadingview);
        this.mReloadView = this.mStateView.findViewById(R.id.loadingview_failed);
        this.mReloadView.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.activities.setting.FeedbackChatActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (EnvironmentUtils.DeviceConfig.isConnected()) {
                    FeedbackChatActivity.this.mStateView.setState(StateView.ResultStatus.LOADING);
                    FeedbackChatActivity.this.requestNewestMessage();
                    return;
                }
                PopupsUtils.updateContent((int) R.string.network_error);
            }
        });
        this.mListView = (DragUpdateListView) this.mStateView.findViewById(R.id.dragupdate_listview);
        this.mListView.setOnStartRefreshListener(new DragUpdateHelper.ActionCallback24() { // from class: com.sds.android.ttpod.activities.setting.FeedbackChatActivity.3
            @Override // com.sds.android.ttpod.widget.dragupdatelist.DragUpdateHelper.InterfaceC2273c
            public void onStartRefreshEvent() {
                FeedbackChatActivity.this.requestNewestMessage(FeedbackChatActivity.this.mNewMessageTimestamp, null);
            }
        });
        this.mListView.setTranscriptMode(2);
        this.mAdapter = new ListItemAdapter11();
        this.mListView.setAdapter((ListAdapter) this.mAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestNewestMessage() {
        requestNewestMessage(null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestNewestMessage(Long l, Boolean bool) {
        if (!this.mIsRequestingMessage) {
            this.mRequestState = RequestState.REQUESTING;
            this.mIsRequestingMessage = true;
            CommandCenter.getInstance().postInvokeResult(new Command(CommandID.REQUEST_FEEDBACK_MESSAGES, this.mFeedbackItem.getId(), l, bool));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sds.android.ttpod.activities.setting.FeedbackChatActivity$b */
    /* loaded from: classes.dex */
    public class ListItemAdapter11 extends BaseListAdapter<FeedbackMessage> {
        ListItemAdapter11() {
        }

        @Override // com.sds.android.ttpod.adapter.BaseListAdapter
        /* renamed from: a */
        protected View getConvertView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            View inflate = layoutInflater.inflate(R.layout.feedback_chat_item, (ViewGroup) null);
            inflate.setTag(new ViewHolder9(inflate));
            return inflate;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.sds.android.ttpod.adapter.BaseListAdapter
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void buildDataUI(View view, FeedbackMessage feedbackMessage, int i) {
            ViewHolder8 c0876a;
            ViewHolder9 c0878c = (ViewHolder9) view.getTag();
            boolean z = 1 == feedbackMessage.getMsgSource();
            if (i == 0 || checkCondition30(feedbackMessage.getTimestamp(), getItem(i - 1).getTimestamp())) {
                c0878c.tvChatDate.setText(TimeUtils.formatDateWithWeekday(TimeUnit.MILLISECONDS.toSeconds(feedbackMessage.getTimestamp())));
                c0878c.tvChatDate.setVisibility(View.VISIBLE);
            } else {
                c0878c.tvChatDate.setVisibility(View.GONE);
            }
            if (z) {
                ViewHolder8 c0876a2 = c0878c.viewHolder8;
                c0878c.viewHolder82.view13.setVisibility(View.GONE);
                c0876a = c0876a2;
            } else {
                ViewHolder8 c0876a3 = c0878c.viewHolder82;
                c0878c.viewHolder8.view13.setVisibility(View.GONE);
                c0876a = c0876a3;
            }
            c0876a.view13.setVisibility(View.VISIBLE);
            c0876a.textContent2.setText(feedbackMessage.getContent());
            c0876a.textTime2.setText(TimeUtils.formatHourMinute(TimeUnit.MILLISECONDS.toSeconds(feedbackMessage.getTimestamp())));
        }

        /* renamed from: a */
        private boolean checkCondition30(long j, long j2) {
            return new Date(j).getDate() > new Date(j2).getDate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sds.android.ttpod.activities.setting.FeedbackChatActivity$c */
    /* loaded from: classes.dex */
    public class ViewHolder9 {

        /* renamed from: b */
        private TextView tvStaffName;

        /* renamed from: c */
        private TextView tvChatDate;

        /* renamed from: d */
        private ViewHolder8 viewHolder8;

        /* renamed from: e */
        private ViewHolder8 viewHolder82;

        public ViewHolder9(View view) {
            this.tvStaffName = (TextView) view.findViewById(R.id.tv_staff_name);
            this.tvChatDate = (TextView) view.findViewById(R.id.tv_chat_date);
            this.viewHolder8 = new ViewHolder8(view.findViewById(R.id.chatting_left));
            this.viewHolder82 = new ViewHolder8(view.findViewById(R.id.chatting_right));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sds.android.ttpod.activities.setting.FeedbackChatActivity$a */
    /* loaded from: classes.dex */
    public class ViewHolder8 {

        /* renamed from: b */
        private View view13;

        /* renamed from: c */
        private TextView textContent2;

        /* renamed from: d */
        private TextView textTime2;

        public ViewHolder8(View view) {
            this.view13 = view;
            this.textContent2 = (TextView) view.findViewById(R.id.text_content);
            this.textTime2 = (TextView) view.findViewById(R.id.text_time);
        }
    }
}
