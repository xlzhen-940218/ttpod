package com.sds.android.ttpod.activities.musiccircle.message;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.sds.android.cloudapi.ttpod.data.NewNoticeCount;
import com.sds.android.cloudapi.ttpod.data.PrivateMessageOverView;
import com.sds.android.cloudapi.ttpod.data.TTPodUser;
import com.sds.android.cloudapi.ttpod.api.NoticeAPI;
import com.sds.android.cloudapi.ttpod.api.PrivateMessageAPI;
import com.sds.android.cloudapi.ttpod.result.NewNoticeCountResult;
import com.sds.android.cloudapi.ttpod.result.PrivateMessageOverViewListResult;

import com.sds.android.sdk.lib.request.BaseResult;
import com.sds.android.sdk.lib.request.Request;
import com.sds.android.sdk.lib.request.RequestCallback;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.activities.musiccircle.p068a.CheckerManager;
import com.sds.android.ttpod.adapter.p073e.p074a.MessageEntryAdapter;
import com.sds.android.ttpod.component.RequestState;
import com.sds.android.ttpod.component.p085b.ActionItem;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.fragment.base.SlidingClosableFragment;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.p124f.NoticeType;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.utils.ListViewUtils;
import com.sds.android.ttpod.widget.dragupdatelist.DragUpdateHelper;
import com.sds.android.ttpod.widget.dragupdatelist.DragUpdateListView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class MessageEntryFragment extends SlidingClosableFragment implements AbsListView.OnScrollListener, AdapterView.OnItemClickListener, AdapterView.OnItemLongClickListener {
    private static final int PAGE_SIZE = 20;
    private static final long REFRESH_INTERVAL = 300000;
    private MessageEntryAdapter mAdapter;
    private ViewHolder6 mCommentNoticeHeader;
    private boolean mIsRefreshing;
    private DragUpdateListView mListView;
    private NewNoticeCount mNewNoticeCount;
    private SlidingClosableFragment mOriginFragment;
    private ViewHolder6 mRepostNoticeHeader;
    private int mRequestCode;
    private ViewHolder6 mSystemNoticeHeader;
    private List<PrivateMessageOverView> mPrivateMessages = new ArrayList();
    private Handler mRefreshHandler = new Handler();
    private RequestState mRequestState = RequestState.IDLE;
    private Runnable mRefreshNewNoticeCountRunnable = new Runnable() { // from class: com.sds.android.ttpod.activities.musiccircle.message.MessageEntryFragment.2
        @Override // java.lang.Runnable
        public void run() {
            if (MessageEntryFragment.this.isAdded()) {
                MessageEntryFragment.this.mRefreshHandler.postDelayed(MessageEntryFragment.this.mRefreshNewNoticeCountRunnable, MessageEntryFragment.REFRESH_INTERVAL);
                MessageEntryFragment.this.refreshNewNoticeCount();
            }
        }
    };
    private View.OnClickListener mHeaderItemClickListener = new View.OnClickListener() { // from class: com.sds.android.ttpod.activities.musiccircle.message.MessageEntryFragment.4
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Bundle bundle = new Bundle();
            int id = view.getId();
            if (id == R.id.repost_notice) {
                NoticeFragment noticeFragment = new NoticeFragment();
                bundle.putInt("id", NoticeType.REPOST.value());
                noticeFragment.setArguments(bundle);
                noticeFragment.setOriginFragment(MessageEntryFragment.this);
                MessageEntryFragment.this.launchFragment(noticeFragment);
                //new SUserEvent("PAGE_CLICK", SAction.ACTION_CIRCLE_MESSAGE_CLICK_NOTIFICATION.getValue(), SPage.PAGE_CIRCLE_MESSAGE.getValue()).post();
            } else if (id == R.id.comment_notice) {
                MyCommentsFragment myCommentsFragment = new MyCommentsFragment();
                bundle.putInt("id", NoticeType.COMMENT.value());
                myCommentsFragment.setArguments(bundle);
                myCommentsFragment.setOriginFragment(MessageEntryFragment.this);
                MessageEntryFragment.this.launchFragment(myCommentsFragment);
                //new SUserEvent("PAGE_CLICK", SAction.ACTION_CIRCLE_MESSAGE_CLICK_COMMENT.getValue(), SPage.PAGE_CIRCLE_MESSAGE.getValue()).post();
            } else if (id == R.id.system_notice) {
                MessageEntryFragment.this.launchFragment(new SystemMessageFragment());
                //new SUserEvent("PAGE_CLICK", SAction.ACTION_CIRCLE_MESSAGE_CLICK_SYS_INFORM.getValue(), SPage.PAGE_CIRCLE_MESSAGE.getValue()).post();
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.fragment.base.ActionBarFragment
    public View onCreateContentView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        getActionBarController().updateContent18(R.string.musiccircle_entry_title);
        this.mNewNoticeCount = (NewNoticeCount) getArguments().getSerializable("new_notice_count");
        this.mRequestCode = getArguments().getInt("id");
        View inflate = layoutInflater.inflate(R.layout.musiccircle_message_entry, viewGroup, false);
        View inflate2 = layoutInflater.inflate(R.layout.musiccircle_message_entry_header, (ViewGroup) null, false);
        this.mRepostNoticeHeader = new ViewHolder6(inflate2.findViewById(R.id.repost_notice));
        this.mCommentNoticeHeader = new ViewHolder6(inflate2.findViewById(R.id.comment_notice));
        this.mSystemNoticeHeader = new ViewHolder6(inflate2.findViewById(R.id.system_notice));
        bindNoticeHeader(this.mRepostNoticeHeader, getString(R.string.musiccircle_notice), 0, R.drawable.img_musiccircle_message_entry_notice, this.mHeaderItemClickListener);
        bindNoticeHeader(this.mCommentNoticeHeader, getString(R.string.musiccircle_comment), 0, R.drawable.img_musiccircle_message_entry_comment, this.mHeaderItemClickListener);
        bindNoticeHeader(this.mSystemNoticeHeader, getString(R.string.musiccircle_system_notice), 0, R.drawable.img_musiccircle_message_entry_system, this.mHeaderItemClickListener);
        this.mListView = (DragUpdateListView) inflate.findViewById(R.id.message_listview);
        this.mListView.addHeaderView(inflate2);
        this.mListView.setOnItemClickListener(this);
        this.mListView.setOnItemLongClickListener(this);
        this.mListView.setOnScrollListener(this);
        this.mListView.setOnStartRefreshListener(new DragUpdateHelper.ActionCallback24() { // from class: com.sds.android.ttpod.activities.musiccircle.message.MessageEntryFragment.1
            @Override // com.sds.android.ttpod.widget.dragupdatelist.DragUpdateHelper.InterfaceC2273c
            public void onStartRefreshEvent() {
                if (MessageEntryFragment.this.mRequestState != RequestState.REQUESTING) {
                    MessageEntryFragment.this.requestPrivateMessages(0L);
                }
            }
        });
        this.mAdapter = new MessageEntryAdapter(getActivity(), this.mPrivateMessages);
        this.mListView.setAdapter((ListAdapter) this.mAdapter);
        requestPrivateMessages(0L);
        return inflate;
    }

    @Override // com.sds.android.ttpod.framework.base.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        CheckerManager.getCheckerManager().performAction4();
        refreshNewNoticeCount();
        this.mRefreshHandler.postDelayed(this.mRefreshNewNoticeCountRunnable, REFRESH_INTERVAL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void flushCountViewFlag() {
        if (this.mNewNoticeCount != null) {
            int newRepostCount = this.mNewNoticeCount.getNewRepostCount() + this.mNewNoticeCount.getNewFollowerCount();
            this.mRepostNoticeHeader.textCount.setText(String.valueOf(newRepostCount));
            this.mRepostNoticeHeader.textCount.setVisibility(newRepostCount > 0 ? View.VISIBLE : View.GONE);
            this.mCommentNoticeHeader.textCount.setText(String.valueOf(this.mNewNoticeCount.getNewCommentCount()));
            this.mCommentNoticeHeader.textCount.setVisibility(this.mNewNoticeCount.getNewCommentCount() > 0 ? View.VISIBLE : View.GONE);
            this.mSystemNoticeHeader.textCount.setText(String.valueOf(this.mNewNoticeCount.getSystemNoticeCount()));
            this.mSystemNoticeHeader.textCount.setVisibility(this.mNewNoticeCount.getSystemNoticeCount() <= 0 ? View.GONE : View.VISIBLE);
        }
    }

    @Override // com.sds.android.ttpod.fragment.base.SlidingClosableFragment, com.sds.android.ttpod.fragment.base.ActionBarFragment, com.sds.android.ttpod.framework.base.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.mRefreshHandler.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshNewNoticeCount() {
        TTPodUser getUserInfo = Preferences.getUserInfo();
        if (getUserInfo != null) {
            final Request<NewNoticeCountResult> getNoticeTips = NoticeAPI.getNoticeTips(getUserInfo.getAccessToken());
            getNoticeTips.executeAsync(new RequestCallback<NewNoticeCountResult>() { // from class: com.sds.android.ttpod.activities.musiccircle.message.MessageEntryFragment.3
                @Override // com.sds.android.sdk.lib.request.RequestCallback
                /* renamed from: a */
                public void onRequestSuccess(NewNoticeCountResult newNoticeCountResult) {
                    if (MessageEntryFragment.this.isViewAccessAble()) {
                        MessageEntryFragment.this.mNewNoticeCount = newNoticeCountResult.getData();
                        MessageEntryFragment.this.flushCountViewFlag();
                        MessageEntryFragment.this.mListView.performAction();
                    }
                }

                @Override // com.sds.android.sdk.lib.request.RequestCallback
                /* renamed from: b */
                public void onRequestFailure(NewNoticeCountResult newNoticeCountResult) {
                    if (MessageEntryFragment.this.isViewAccessAble()) {
                        MessageEntryFragment.this.mNewNoticeCount = null;
                        MessageEntryFragment.this.mListView.performAction();
                        //ErrorStatistic.m5232g(getNoticeTips.getFinalUri());
                    }
                }
            });
        }
    }

    @Override // com.sds.android.ttpod.framework.base.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        CheckerManager.getCheckerManager().performAction5();
    }

    private void bindNoticeHeader(ViewHolder6 c0804a, String str, int i, int i2, View.OnClickListener onClickListener) {
        c0804a.imageAvatar2.setImageResource(i2);
        c0804a.tvText.setText(str);
        c0804a.textCount.setText(String.valueOf(i));
        c0804a.view12.setOnClickListener(onClickListener);
        c0804a.textCount.setVisibility(View.GONE);
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean z = true;
        super.onActivityResult(i, i2, intent);
        if (this.mNewNoticeCount != null) {
            if (NoticeType.REPOST.value() == i) {
                if (i2 != this.mNewNoticeCount.getNewRepostCount()) {
                    this.mNewNoticeCount.setNewRepostCount(i2);
                }
                z = false;
            } else {
                if (NoticeType.COMMENT.value() == i && i2 != this.mNewNoticeCount.getNewCommentCount()) {
                    this.mNewNoticeCount.setNewCommentCount(i2);
                }
                z = false;
            }
            if (z) {
                flushCountViewFlag();
            }
        }
    }

    @Override // com.sds.android.ttpod.fragment.base.ActionBarFragment
    protected boolean needSearchAction() {
        return false;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        int getDataPosition = ListViewUtils.getDataPosition(this.mListView.getHeaderViewsCount(), i, this.mAdapter.getCount());
        if (getDataPosition > -1) {
            PrivateMessageFragment privateMessageFragment = new PrivateMessageFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("user", this.mAdapter.getItem(getDataPosition).getUser());
            privateMessageFragment.setArguments(bundle);
            launchFragment(privateMessageFragment);
        }
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long j) {
        int getDataPosition = ListViewUtils.getDataPosition(this.mListView.getHeaderViewsCount(), i, this.mAdapter.getCount());
        if (getDataPosition > -1) {
            final PrivateMessageOverView item = this.mAdapter.getItem(getDataPosition);
            PopupsUtils.getListDialog(getActivity(), new ActionItem[]{new ActionItem(1, 0, "删除")}, "删除信息", new ActionItem.ActionCallback() { // from class: com.sds.android.ttpod.activities.musiccircle.message.MessageEntryFragment.5
                @Override // com.sds.android.ttpod.component.p085b.ActionItem.InterfaceC1135b
                /* renamed from: a */
                public void savePreferenceValue5(ActionItem actionItem, int i2) {
                    TTPodUser getUserInfo;
                    if (actionItem.getStateValue() == 1 && (getUserInfo = Preferences.getUserInfo()) != null) {
                        final Request<BaseResult> deleteMessageList = PrivateMessageAPI.deleteMessageList(getUserInfo.getAccessToken(), item.getUser().getUserId());
                        deleteMessageList.executeAsync(new RequestCallback<BaseResult>() { // from class: com.sds.android.ttpod.activities.musiccircle.message.MessageEntryFragment.5.1
                            @Override // com.sds.android.sdk.lib.request.RequestCallback
                            public void onRequestSuccess(BaseResult baseResult) {
                                PopupsUtils.showPopup2("删除成功");
                                int size = MessageEntryFragment.this.mPrivateMessages.size() - 1;
                                while (true) {
                                    if (size < 0) {
                                        break;
                                    } else if (((PrivateMessageOverView) MessageEntryFragment.this.mPrivateMessages.get(size)).getUser().getUserId() == item.getUser().getUserId()) {
                                        MessageEntryFragment.this.mPrivateMessages.remove(size);
                                        break;
                                    } else {
                                        size--;
                                    }
                                }
                                MessageEntryFragment.this.mAdapter.setDataList(MessageEntryFragment.this.mPrivateMessages);
                            }

                            @Override // com.sds.android.sdk.lib.request.RequestCallback
                            public void onRequestFailure(BaseResult baseResult) {
                                PopupsUtils.showPopup2("删除失败");
                                //ErrorStatistic.m5232g(deleteMessageList.getFinalUri());
                            }
                        });
                    }
                }
            });
        }
        return true;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        if (i3 > i2 && i + i2 + 1 >= i3 && this.mRequestState != RequestState.REQUESTING) {
            requestPrivateMessages(this.mPrivateMessages.isEmpty() ? 0L : this.mPrivateMessages.get(this.mPrivateMessages.size() - 1).getLastModified());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.fragment.base.SlidingClosableFragment, com.sds.android.ttpod.fragment.base.ActionBarFragment, com.sds.android.ttpod.framework.base.BaseFragment
    public void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        super.onLoadCommandMap(map);
        map.put(CommandID.UPDATE_PRIVATE_MESSAGE_LIST, ReflectUtils.loadMethod(getClass(), "updatePrivateMessages", PrivateMessageOverViewListResult.class, String.class));
    }

    public void updatePrivateMessages(PrivateMessageOverViewListResult privateMessageOverViewListResult, String str) {
        if ("private_message".equals(str)) {
            ArrayList<PrivateMessageOverView> dataList = privateMessageOverViewListResult.getDataList();
            if (!dataList.isEmpty()) {
                if (this.mIsRefreshing) {
                    this.mPrivateMessages.clear();
                }
                if (this.mPrivateMessages.size() == 0) {
                    this.mPrivateMessages = dataList;
                } else {
                    addMessages(dataList);
                }
                this.mAdapter.setDataList((List) this.mPrivateMessages);
                this.mRequestState = RequestState.REQUESTED_SUCCESS;
            } else {
                this.mRequestState = RequestState.REQUESTED_FAIL;
            }
            this.mIsRefreshing = false;
            this.mListView.performAction();
        }
    }

    private void addMessages(ArrayList<PrivateMessageOverView> arrayList) {
        boolean z;
        ArrayList arrayList2 = new ArrayList();
        Iterator<PrivateMessageOverView> it = arrayList.iterator();
        while (it.hasNext()) {
            PrivateMessageOverView next = it.next();
            boolean z2 = true;
            Iterator<PrivateMessageOverView> it2 = this.mPrivateMessages.iterator();
            while (true) {
                z = z2;
                if (!it2.hasNext()) {
                    break;
                }
                z2 = it2.next().getLastModified() == next.getLastModified() ? false : z;
            }
            if (z) {
                arrayList2.add(next);
            }
        }
        this.mPrivateMessages.addAll(arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestPrivateMessages(long j) {
        this.mIsRefreshing = j <= 0;
        this.mRequestState = RequestState.REQUESTING;
        CommandCenter.getInstance().execute(new Command(CommandID.REQUEST_PRIVATE_MESSAGES, Long.valueOf(j), 20, "private_message"));
    }

    public void setOriginFragment(SlidingClosableFragment slidingClosableFragment) {
        this.mOriginFragment = slidingClosableFragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.fragment.base.SlidingClosableFragment
    public void onSlidingClosed() {
        super.onSlidingClosed();
        setResults();
    }

    private void setResults() {
        if (this.mOriginFragment != null) {
            SlidingClosableFragment slidingClosableFragment = this.mOriginFragment;
            int i = this.mRequestCode;
            getActivity();
            slidingClosableFragment.onActivityResult(i, -1, new Intent().putExtra("new_notice_count", this.mNewNoticeCount));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sds.android.ttpod.activities.musiccircle.message.MessageEntryFragment$a */
    /* loaded from: classes.dex */
    public class ViewHolder6 {

        /* renamed from: b */
        private TextView textCount;

        /* renamed from: c */
        private TextView tvText;

        /* renamed from: d */
        private ImageView imageAvatar2;

        /* renamed from: e */
        private View view12;

        public ViewHolder6(View view) {
            this.view12 = view;
            this.textCount = (TextView) view.findViewById(R.id.text_count);
            this.tvText = (TextView) view.findViewById(R.id.tv_text);
            this.imageAvatar2 = (ImageView) view.findViewById(R.id.image_avatar);
        }
    }
}
