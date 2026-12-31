package com.sds.android.ttpod.activities.musiccircle;

import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.sds.android.cloudapi.ttpod.data.Comment;
import com.sds.android.cloudapi.ttpod.data.TTPodUser;
import com.sds.android.cloudapi.ttpod.api.PostAPI;
import com.sds.android.cloudapi.ttpod.result.CommentListResult;
import com.sds.android.cloudapi.ttpod.result.CommentResult;
import com.sds.android.sdk.lib.request.BaseResult;
import com.sds.android.sdk.lib.request.IdListResult;
import com.sds.android.sdk.lib.request.RequestCallback;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.activities.musiccircle.message.MessageClickableSpan;
import com.sds.android.ttpod.adapter.p073e.CommentViewHolder;
import com.sds.android.ttpod.common.widget.IconTextView;
import com.sds.android.ttpod.component.emoticons.EmoticonConversionUtil;
import com.sds.android.ttpod.component.emoticons.EmoticonsWithInputLayout;
import com.sds.android.ttpod.component.p085b.ActionItem;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.fragment.base.SlidingClosableFragment;
import com.sds.android.ttpod.fragment.musiccircle.WrapUserPostListFragment;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import com.sds.android.ttpod.framework.p106a.ImageCacheUtils;
import com.sds.android.ttpod.framework.p106a.Pager;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.utils.EntryUtils;
import com.sds.android.ttpod.utils.ThemeUtils;
import com.sds.android.ttpod.utils.TimeUtils;
import com.sds.android.ttpod.widget.StateView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class CommentsFragment extends SlidingClosableFragment implements EmoticonsWithInputLayout.ActionCallback2 {
    private static final int CONTEXT_ACTION_ITEM_REPLAY_ID = 1;
    private static final int FIRST_PAGE = 1;
    private static final int PAGE_SIZE = 20;
    private StateView mCenterLoadingViewForFirstPage;
    private Comment mCommentWantToReply;
    private EmoticonsWithInputLayout mEmoticonsWithInputLayout;
    private MusiccircleFooter mFooterLoadingViewForNextPage;
    private ListView mListView;
    private View mRootView;
    private ArrayList<Comment> mCommentsDetails = new ArrayList<>();
    private List<Long> mCommentsIds = new ArrayList();
    private final ListItemAdapter7 mCommentAdapter = new ListItemAdapter7();
    private Pager mPager = new Pager();
    private boolean mCanRequestWhenScroll = false;
    private AbsListView.OnScrollListener mOnScrollListener = new AbsListView.OnScrollListener() { // from class: com.sds.android.ttpod.activities.musiccircle.CommentsFragment.5
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
            boolean z = i3 - i <= 20;
            if (CommentsFragment.this.mCanRequestWhenScroll && z) {
                CommentsFragment.this.requestNextPageWhenScrollToBottom();
            }
        }
    };

    /* renamed from: com.sds.android.ttpod.activities.musiccircle.CommentsFragment$b */
    /* loaded from: classes.dex */
    public interface ActionCallback29 {
        /* renamed from: a */
        void openTargetFragment3(long j, long j2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.fragment.base.ActionBarFragment
    public View onCreateContentView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mRootView = layoutInflater.inflate(R.layout.layout_comments_fragment, viewGroup, false);
        initListView(this.mRootView);
        initEmotionInputLayout();
        initCenterLoadingView();
        return this.mRootView;
    }

    private void initCenterLoadingView() {
        this.mCenterLoadingViewForFirstPage = (StateView) this.mRootView.findViewById(R.id.state_loading_view);
        this.mCenterLoadingViewForFirstPage.setOnRetryRequestListener(new StateView.ActionCallback22() { // from class: com.sds.android.ttpod.activities.musiccircle.CommentsFragment.1
            @Override // com.sds.android.ttpod.widget.StateView.InterfaceC2247a
            /* renamed from: a */
            public void performAction61() {
                CommentsFragment.this.requestBegin();
            }
        });
    }

    private void initEmotionInputLayout() {
        this.mEmoticonsWithInputLayout = (EmoticonsWithInputLayout) this.mRootView.findViewById(R.id.layout_comment_input);
        this.mEmoticonsWithInputLayout.bindViews(getSlidingContainer(), this.mRootView.findViewById(R.id.layout_empty), this);
    }

    private void initListView(View view) {
        this.mListView = (ListView) view.findViewById(R.id.comments_list_view);
        initFooterLoadingView(this.mListView);
        this.mListView.setAdapter((ListAdapter) this.mCommentAdapter);
        this.mListView.setOnScrollListener(this.mOnScrollListener);
        this.mListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.sds.android.ttpod.activities.musiccircle.CommentsFragment.2
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view2, int i, long j) {
                if (i < CommentsFragment.this.mCommentsDetails.size()) {
                    Comment comment = (Comment) CommentsFragment.this.mCommentsDetails.get(i);
                    if (CommentsFragment.this.isCommentOwner(comment)) {
                        CommentsFragment.this.showDeleteConfirmDialog(comment);
                    } else {
                        CommentsFragment.this.replyComment(comment);
                    }
                }
            }
        });
        this.mListView.setOnTouchListener(new View.OnTouchListener() { // from class: com.sds.android.ttpod.activities.musiccircle.CommentsFragment.3
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                CommentsFragment.this.mEmoticonsWithInputLayout.setIsShowCommentAvatarAnimation(true);
                CommentsFragment.this.mEmoticonsWithInputLayout.performAction6();
                return false;
            }
        });
    }

    private void initFooterLoadingView(ListView listView) {
        this.mFooterLoadingViewForNextPage = new MusiccircleFooter(getActivity().getLayoutInflater(), new View.OnClickListener() { // from class: com.sds.android.ttpod.activities.musiccircle.CommentsFragment.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (CommentsFragment.this.mCanRequestWhenScroll) {
                    CommentsFragment.this.requestNextPageWhenScrollToBottom();
                }
            }
        });
        this.mFooterLoadingViewForNextPage.onThemeLoaded();
        listView.addFooterView(this.mFooterLoadingViewForNextPage.getView11());
        this.mFooterLoadingViewForNextPage.getView11().setVisibility(View.GONE);
    }

    @Override // com.sds.android.ttpod.fragment.base.SlidingClosableFragment, com.sds.android.ttpod.framework.base.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        requestBegin();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.fragment.base.SlidingClosableFragment, com.sds.android.ttpod.fragment.base.ActionBarFragment, com.sds.android.ttpod.framework.base.BaseFragment
    public void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        super.onLoadCommandMap(map);
        Class<?> cls = getClass();
        map.put(CommandID.UPDATE_COMMENT_ID_LIST_BY_POST_ID, ReflectUtils.loadMethod(cls, "updateCommentIdList", IdListResult.class, String.class));
        map.put(CommandID.UPDATE_COMMENT_INFO_LIST_BY_ID_LIST, ReflectUtils.loadMethod(cls, "updateCommentsDetailsByPage", CommentListResult.class, String.class));
    }

    @Override // com.sds.android.ttpod.framework.base.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        this.mEmoticonsWithInputLayout.performAction5();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.framework.base.BaseFragment
    public void onBackPressed() {
        super.onBackPressed();
        this.mEmoticonsWithInputLayout.checkCondition6();
    }

    private void displayCommentCount(int i) {
        getActionBarController().updateContent20((CharSequence) String.format("%s (%d)", getString(R.string.musiccircle_comment), Integer.valueOf(i)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestBegin() {
        if (this.mCommentsIds.isEmpty()) {
            this.mCenterLoadingViewForFirstPage.setState(StateView.ResultStatus.LOADING);
        }
        CommandCenter.getInstance().execute(new Command(CommandID.REQUEST_COMMENT_IDS_BY_POST_ID, Long.valueOf(getPostId()), origin()));
    }

    public void updateCommentIdList(IdListResult idListResult, String str) {
        if (idListResult.isSuccess()) {
            if (idListResult.getDataList().isEmpty()) {
                displayCommentCount(0);
                this.mCenterLoadingViewForFirstPage.setState(StateView.ResultStatus.NO_DATA);
                return;
            }
            this.mCommentsIds = idListResult.getDataList();
            this.mPager.setTotalPages(((this.mCommentsIds.size() + 20) - 1) / 20);
            displayCommentCount(this.mCommentsIds.size());
            requestCommentsDetailsByPage(1);
            return;
        }
        this.mCenterLoadingViewForFirstPage.setState(StateView.ResultStatus.FAILED);
    }

    private void requestCommentsDetailsByPage(int i) {
        this.mCanRequestWhenScroll = false;
        int i2 = (i - 1) * 20;
        CommandCenter.getInstance().execute(new Command(CommandID.REQUEST_COMMENT_INFOS_BY_IDS, this.mCommentsIds.subList(i2, Math.min(i2 + 20, this.mCommentsIds.size())), origin()));
    }

    public void updateCommentsDetailsByPage(CommentListResult commentListResult, String str) {
        if (commentListResult.isSuccess()) {
            if (isFirstPage()) {
                this.mCommentsDetails = commentListResult.getDataList();
            } else {
                this.mCommentsDetails.addAll(commentListResult.getDataList());
            }
            updateCenterLoadingView();
            this.mCommentAdapter.notifyDataSetChanged();
            this.mPager.incrementPage();
        } else {
            onLoadCommentsDetailFailed();
        }
        this.mCanRequestWhenScroll = true;
    }

    private void updateCenterLoadingView() {
        if (this.mCommentsDetails.isEmpty() && !this.mPager.hasMorePages()) {
            this.mCenterLoadingViewForFirstPage.setState(StateView.ResultStatus.NO_DATA);
            return;
        }
        this.mCenterLoadingViewForFirstPage.setState(StateView.ResultStatus.SUCCESS);
        this.mCenterLoadingViewForFirstPage.setVisibility(View.GONE);
    }

    private void onLoadCommentsDetailFailed() {
        if (isFirstPage()) {
            this.mCenterLoadingViewForFirstPage.setState(StateView.ResultStatus.FAILED);
        } else {
            this.mFooterLoadingViewForNextPage.updateContent56(true, 8, getString(R.string.load_comment_fail));
        }
    }

    private boolean isFirstPage() {
        return this.mPager.getCurrentPage() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestNextPageWhenScrollToBottom() {
        if (this.mPager.hasMorePages()) {
            this.mFooterLoadingViewForNextPage.getView11().setVisibility(View.VISIBLE);
            this.mFooterLoadingViewForNextPage.updateContent56(false, 0, getString(R.string.loading));
            requestCommentsDetailsByPage(this.mPager.getCurrentPage());
            return;
        }
        this.mListView.removeFooterView(this.mFooterLoadingViewForNextPage.getView11());
        this.mListView.setOnScrollListener(null);
    }

    @Override // com.sds.android.ttpod.fragment.base.ActionBarFragment
    protected boolean needSearchAction() {
        return false;
    }

    private String origin() {
        return "post_comments";
    }

    @Override // com.sds.android.ttpod.fragment.base.SlidingClosableFragment, com.sds.android.ttpod.fragment.base.ActionBarFragment, com.sds.android.ttpod.framework.base.BaseFragment, com.sds.android.ttpod.framework.modules.theme.ThemeManager.OnThemeLoadedListener
    public void onThemeLoaded() {
        super.onThemeLoaded();
        this.mEmoticonsWithInputLayout.applyThemeStyle();
        this.mCenterLoadingViewForFirstPage.onThemeLoaded();
        this.mFooterLoadingViewForNextPage.onThemeLoaded();
        ThemeUtils.applyIconTextColor((IconTextView) this.mRootView.findViewById(R.id.comment_empty_icon), ThemeElement.COMMON_TITLE_TEXT);
        getActionBarController().onThemeLoaded();
        ThemeManager.applyTheme(this.mListView, "BackgroundMaskColor");
        ThemeManager.applyTheme(this.mListView, ThemeElement.COMMON_SEPARATOR);
        this.mCommentAdapter.notifyDataSetChanged();
    }

    @Override // com.sds.android.ttpod.component.emoticons.EmoticonsWithInputLayout.InterfaceC1207a
    public void onSend(String str) {
        if (!EnvironmentUtils.DeviceConfig.isConnected()) {
            PopupsUtils.updateContent((int) R.string.network_error);
            this.mEmoticonsWithInputLayout.setSendEnable(true);
        } else if (Preferences.getUserInfo() == null) {
            EntryUtils.launchLogin(true);
            this.mEmoticonsWithInputLayout.setSendEnable(true);
        } else if (getSendToUserId() > 0) {
            doSend(str, getSendToUserId(), getReplyCommentId(), Preferences.getUserInfo().getAccessToken());
        }
    }

    private long getReplyCommentId() {
        if (StringUtils.isEmpty(this.mEmoticonsWithInputLayout.getReplyTo()) || this.mCommentWantToReply == null) {
            return 0L;
        }
        return this.mCommentWantToReply.getId();
    }

    private long getSendToUserId() {
        return (this.mCommentWantToReply == null || this.mCommentWantToReply.getUser() == null) ? getPostOwnerUserId() : this.mCommentWantToReply.getUser().getUserId();
    }

    private void doSend(String str, long j, long j2, String str2) {
        PostAPI.comment(str2, getPostId(), str, j, j2).executeAsync(new RequestCallback<CommentResult>() { // from class: com.sds.android.ttpod.activities.musiccircle.CommentsFragment.6
            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: a */
            public void onRequestSuccess(CommentResult commentResult) {
                if (commentResult.isSuccess()) {
                    CommentsFragment.this.mEmoticonsWithInputLayout.performAction7();
                    PopupsUtils.updateContent((int) R.string.comment_send_success);
                }
            }

            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: b */
            public void onRequestFailure(CommentResult commentResult) {
                CommentsFragment.this.mEmoticonsWithInputLayout.setSendEnable(true);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteComment(final Comment comment) {
        PostAPI.deleteComment(Preferences.getUserInfo().getAccessToken(), getPostId(), comment.getId()).executeAsync(new RequestCallback<BaseResult>() { // from class: com.sds.android.ttpod.activities.musiccircle.CommentsFragment.7
            @Override // com.sds.android.sdk.lib.request.RequestCallback
            public void onRequestSuccess(BaseResult baseResult) {
                CommentsFragment.this.refreshUIAfterDeleteCommentSuccess(comment);
            }

            @Override // com.sds.android.sdk.lib.request.RequestCallback
            public void onRequestFailure(BaseResult baseResult) {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshUIAfterDeleteCommentSuccess(Comment comment) {
        this.mCommentsDetails.remove(comment);
        this.mCommentsIds.remove(Long.valueOf(comment.getId()));
        displayCommentCount(this.mCommentsIds.size());
        this.mCommentAdapter.notifyDataSetChanged();
    }

    private long getPostId() {
        return getArguments().getLong("post_id");
    }

    private long getPostOwnerUserId() {
        return getArguments().getLong("user_id");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDeleteConfirmDialog(final Comment comment) {
        PopupsUtils.getListDialog(getActivity(), new ActionItem[]{new ActionItem(2, 0, "删除评论")}, "评论", new ActionItem.ActionCallback() { // from class: com.sds.android.ttpod.activities.musiccircle.CommentsFragment.8
            @Override // com.sds.android.ttpod.component.p085b.ActionItem.InterfaceC1135b
            /* renamed from: a */
            public void savePreferenceValue5(ActionItem actionItem, int i) {
                CommentsFragment.this.deleteComment(comment);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isCommentOwner(Comment comment) {
        return Preferences.getUserInfo() != null && comment.getUser().getUserId() == Preferences.getUserInfo().getUserId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replyComment(Comment comment) {
        this.mCommentWantToReply = comment;
        if (this.mCommentWantToReply.getUser() != null) {
            String nickName = this.mCommentWantToReply.getUser().getNickName();
            String format = String.format("回复 %1$s:", nickName);
            this.mEmoticonsWithInputLayout.setReplyTo(format);
            SpannableString spannableString = new SpannableString(format);
            spannableString.setSpan(new ForegroundColorSpan(getHighLightColor()), 3, nickName.length() + 3, 33);
            this.mEmoticonsWithInputLayout.setSoftInputReplyTo(spannableString);
            this.mEmoticonsWithInputLayout.setIsShowCommentAvatarAnimation(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getHighLightColor() {
        return getResources().getColor(R.color.post_comments_user_name_high_light);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gotoUserHome(TTPodUser tTPodUser) {
        if (Preferences.getUserInfo() != null) {
            launchFragment(WrapUserPostListFragment.createUserPostListFragmentByUser(tTPodUser, origin()));
        } else {
            EntryUtils.launchLogin(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.sds.android.ttpod.activities.musiccircle.CommentsFragment$a */
    /* loaded from: classes.dex */
    public class ListItemAdapter7 extends BaseAdapter {
        private ListItemAdapter7() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return CommentsFragment.this.mCommentsDetails.size();
        }

        @Override // android.widget.Adapter
        /* renamed from: a */
        public Comment getItem(int i) {
            return (Comment) CommentsFragment.this.mCommentsDetails.get(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return getItem(i).getCommentId();
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = LayoutInflater.from(CommentsFragment.this.getActivity()).inflate(R.layout.musiccircle_comment_item, viewGroup, false);
                view.setTag(new CommentViewHolder(view));
            }
            CommentViewHolder commentViewHolder = (CommentViewHolder) view.getTag();
            ThemeManager.applyTheme(view, ThemeElement.SONG_LIST_ITEM_BACKGROUND);
            ThemeManager.applyTheme(commentViewHolder.getTvUserName(), ThemeElement.SONG_LIST_ITEM_TEXT);
            ThemeManager.applyTheme(commentViewHolder.getTvTweet(), ThemeElement.SONG_LIST_ITEM_SUB_TEXT);
            ThemeManager.applyTheme(commentViewHolder.getTvTime(), ThemeElement.SONG_LIST_ITEM_SUB_TEXT);
            updateContent57(i, commentViewHolder);
            updateContent58(i, commentViewHolder);
            updateContent59(i, commentViewHolder);
            setupClickListeners7(i, commentViewHolder);
            return view;
        }

        /* renamed from: a */
        private void setupClickListeners7(final int i, CommentViewHolder commentViewHolder) {
            commentViewHolder.getImageAvatar().setVFlagVisible(getTtPodUser(i) != null && getTtPodUser(i).isVerified());
            commentViewHolder.getImageAvatar().setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.activities.musiccircle.CommentsFragment.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    CommentsFragment.this.gotoUserHome(ListItemAdapter7.this.getTtPodUser(i));
                }
            });
            ImageCacheUtils.displayImage(commentViewHolder.getImageAvatar(), getTtPodUser(i) == null ? "" : getTtPodUser(i).getAvatarUrl(), commentViewHolder.getImageAvatar().getWidth(), commentViewHolder.getImageAvatar().getHeight(), (int) R.drawable.img_avatar_default);
        }

        /* renamed from: b */
        private void updateContent59(int i, CommentViewHolder commentViewHolder) {
            commentViewHolder.getTvUserName().setText(getTtPodUser(i) == null ? "" : getTtPodUser(i).getNickName());
        }

        /* renamed from: c */
        private void updateContent58(int i, CommentViewHolder commentViewHolder) {
            long createTimeInSecond = getItem(i).getCreateTimeInSecond();
            commentViewHolder.getTvTime().setText(createTimeInSecond > 0 ? TimeUtils.formatRelativeTime(CommentsFragment.this.getActivity(), createTimeInSecond) : "");
        }

        /* renamed from: d */
        private void updateContent57(int i, CommentViewHolder commentViewHolder) {
            commentViewHolder.getTvTweet().setText(resolveResult3(getItem(i)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public TTPodUser getTtPodUser(int i) {
            return getItem(i).getUser();
        }

        /* renamed from: a */
        private CharSequence resolveResult3(Comment comment) {
            CharSequence tweet = comment.getTweet();
            TTPodUser replyTo = comment.getReplyTo();
            if (replyTo != null && comment.getCommentId() != 0) {
                tweet = getSpannableString(tweet, replyTo);
            }
            SpannableString getSpannableString = EmoticonConversionUtil.getEmoticonConversionUtil().getSpannableString(CommentsFragment.this.getActivity(), tweet);
            return getSpannableString == null ? "" : getSpannableString;
        }

        /* renamed from: a */
        private SpannableString getSpannableString(CharSequence charSequence, TTPodUser tTPodUser) {
            String nickName = tTPodUser.getNickName();
            if (tTPodUser.isVerified()) {
                nickName = nickName + "v";
            }
            SpannableString spannableString = new SpannableString(String.format("回复 %1$s: %2$s", nickName, charSequence));
            int length = CommentViewHolder.CONST_VALUE + tTPodUser.getNickName().length();
            MessageClickableSpan messageClickableSpan = new MessageClickableSpan(tTPodUser, new WrapUserPostListFragment.ActionCallback43() { // from class: com.sds.android.ttpod.activities.musiccircle.CommentsFragment.a.2
                @Override // com.sds.android.ttpod.fragment.musiccircle.WrapUserPostListFragment.InterfaceC1704a
                /* renamed from: a */
                public void openTargetFragment2(TTPodUser tTPodUser2) {
                    CommentsFragment.this.gotoUserHome(tTPodUser2);
                }
            });
            MessageClickableSpan.setStateValue(CommentsFragment.this.getHighLightColor());
            spannableString.setSpan(messageClickableSpan, CommentViewHolder.CONST_VALUE, length, 33);
            if (tTPodUser.isVerified()) {
                spannableString.setSpan(new ImageSpan(CommentsFragment.this.getActivity(), (int) R.drawable.img_user_v, 1), length, length + 1, 33);
            }
            return spannableString;
        }
    }

    public static CommentsFragment createCommentsFragment(long j, long j2) {
        Bundle bundle = new Bundle();
        bundle.putLong("post_id", j);
        bundle.putLong("user_id", j2);
        CommentsFragment commentsFragment = new CommentsFragment();
        commentsFragment.setArguments(bundle);
        return commentsFragment;
    }
}
