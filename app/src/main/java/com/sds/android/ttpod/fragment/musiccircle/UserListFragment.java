package com.sds.android.ttpod.fragment.musiccircle;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.sds.android.cloudapi.ttpod.data.TTPodUser;
import com.sds.android.sdk.lib.request.BaseResult;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.activities.musiccircle.MusiccircleFooter;
import com.sds.android.ttpod.adapter.p073e.UserListAdapter;
import com.sds.android.ttpod.component.RequestState;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.framework.base.BaseFragment;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.p106a.Pager;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.utils.EntryUtils;
import com.sds.android.ttpod.utils.ListViewUtils;
import com.sds.android.ttpod.widget.StateView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class UserListFragment<Data extends TTPodUser> extends BaseFragment implements AdapterView.OnItemClickListener {
    public static final int PAGE_SIZE = 50;
    private UserListAdapter<Data> mAdapter;
    private MusiccircleFooter mFooter;
    private ListView mListView;
    private View mReloadView;
    private StateView mStateView;
    private List<Data> mUsers = new ArrayList();
    private Pager mPager = new Pager();
    private RequestState mRequestState = RequestState.IDLE;

    protected abstract UserListAdapter<Data> onCreateAdapter(List<Data> list);

    protected abstract void onRequestData(int i, int i2);

    @Override // com.sds.android.ttpod.framework.base.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TTPodUser getUserInfo = Preferences.getUserInfo();
        if (getUserInfo != null) {
            CommandCenter.getInstance().execute(new Command(CommandID.SET_LOGIN_UID, Long.valueOf(getUserInfo.getUserId())));
        }
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.musiccircle_user_list_layout, (ViewGroup) null, false);
        this.mStateView = (StateView) inflate.findViewById(R.id.user_loadingview);
        this.mListView = (ListView) this.mStateView.findViewById(R.id.user_listview);
        this.mListView.setOnItemClickListener(this);
        this.mListView.setOnScrollListener(new AbsListView.OnScrollListener() { // from class: com.sds.android.ttpod.fragment.musiccircle.UserListFragment.1
            @Override // android.widget.AbsListView.OnScrollListener
            public void onScrollStateChanged(AbsListView absListView, int i) {
            }

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScroll(AbsListView absListView, int i, int i2, int i3) {
                if (ListViewUtils.isNearBottom(i, i2, i3) && UserListFragment.this.mRequestState != RequestState.REQUESTING) {
                    int getNextPage = UserListFragment.this.mPager.getNextPage();
                    if (!UserListFragment.this.mPager.isBeyondLastPage(getNextPage)) {
                        UserListFragment.this.mPager.setCurrentPage(getNextPage);
                        UserListFragment.this.requestData(UserListFragment.this.mPager.getCurrentPage(), 50);
                    }
                }
            }
        });
        this.mReloadView = this.mStateView.findViewById(R.id.loadingview_failed);
        this.mReloadView.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.fragment.musiccircle.UserListFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (EnvironmentUtils.DeviceConfig.isConnected()) {
                    UserListFragment.this.reload();
                } else {
                    PopupsUtils.updateContent((int) R.string.network_error);
                }
            }
        });
        this.mFooter = new MusiccircleFooter(layoutInflater, new View.OnClickListener() { // from class: com.sds.android.ttpod.fragment.musiccircle.UserListFragment.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                UserListFragment.this.reload();
            }
        });
        this.mListView.addFooterView(this.mFooter.getView11());
        this.mAdapter = onCreateAdapter(this.mUsers);
        this.mListView.setAdapter((ListAdapter) this.mAdapter);
        return inflate;
    }

    public int getDataCount() {
        return this.mUsers.size();
    }

    public void addData(List<Data> list, boolean z) {
        if (list.isEmpty()) {
            this.mRequestState = RequestState.REQUESTED_FAIL;
            this.mFooter.updateContent56(true, 8, "加载失败，点击重试...");
            setLoadingState(StateView.ResultStatus.FAILED);
            return;
        }
        if (!z) {
            this.mUsers.clear();
        }
        this.mUsers.addAll(list);
        this.mAdapter.setDataList((List<Data>) this.mUsers);
        this.mRequestState = RequestState.REQUESTED_SUCCESS;
        this.mFooter.updateContent56(false, 8, this.mUsers.size() + " 条数据");
        setLoadingState(StateView.ResultStatus.SUCCESS);
    }

    public void notifyDataSetChanged() {
        this.mAdapter.notifyDataSetChanged();
    }

    public void setPageTotal(int i) {
        if (i >= 1) {
            this.mPager.setTotalPages(i);
        }
    }

    public void setPageStart(int i) {
        this.mPager.setStartPage(i);
    }

    public void setPageCurrent(int i) {
        this.mPager.setCurrentPage(i);
    }

    public void setLoadingState(StateView.ResultStatus enumC2248b) {
        this.mStateView.setState(enumC2248b);
    }

    public void requestData(int i, int i2) {
        this.mRequestState = RequestState.REQUESTING;
        this.mFooter.updateContent56(false, 0, getString(R.string.loading));
        onRequestData(i, i2);
    }

    public void reload() {
        this.mUsers.clear();
        this.mStateView.setState(StateView.ResultStatus.LOADING);
        requestData(this.mPager.getCurrentPage(), 50);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        int getDataPosition = ListViewUtils.getDataPosition(this.mListView.getHeaderViewsCount(), i, this.mAdapter.getCount());
        if (getDataPosition > -1) {
            this.mListView.getContext();
            if (Preferences.getUserInfo() != null) {
                WrapUserPostListFragment createUserPostListFragmentByUser = WrapUserPostListFragment.createUserPostListFragmentByUser((TTPodUser) this.mAdapter.getItem(getDataPosition), onCreateOrigin());
                createUserPostListFragmentByUser.getArguments().putString("title", onCreateTitle());
                launchFragment(createUserPostListFragmentByUser);
                onItemClickEvent(adapterView, view, getDataPosition, j);
                return;
            }
            EntryUtils.launchLogin(true);
        }
    }

    protected String onCreateOrigin() {
        return "";
    }

    protected String onCreateTitle() {
        return "";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onItemClickEvent(AdapterView<?> adapterView, View view, int i, long j) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.framework.base.BaseFragment
    public void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        super.onLoadCommandMap(map);
        Class<?> cls = getClass();
        map.put(CommandID.UPDATE_SYNC_FOLLOWING_FINISHED, ReflectUtils.loadMethod(cls, "updateSyncFollowingFinished", new Class[0]));
        map.put(CommandID.UPDATE_FOLLOW_FRIEND, ReflectUtils.loadMethod(cls, "updateFollow", BaseResult.class, String.class));
        map.put(CommandID.UPDATE_UNFOLLOW_FRIEND, ReflectUtils.loadMethod(cls, "updateUnFollow", BaseResult.class, String.class));
    }

    public void updateFollow(BaseResult baseResult, String str) {
        this.mAdapter.notifyDataSetChanged();
    }

    public void updateUnFollow(BaseResult baseResult, String str) {
        this.mAdapter.notifyDataSetChanged();
    }

    public void updateSyncFollowingFinished() {
        this.mAdapter.notifyDataSetChanged();
    }
}
