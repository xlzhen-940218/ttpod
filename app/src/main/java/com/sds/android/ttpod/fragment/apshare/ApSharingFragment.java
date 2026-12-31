package com.sds.android.ttpod.fragment.apshare;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.sds.android.sdk.lib.p065e.TaskScheduler;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.adapter.p069a.ApSharingAdapter;
import com.sds.android.ttpod.common.p082a.BaseDialog;
import com.sds.android.ttpod.component.apshare.ApShareUtils;
import com.sds.android.ttpod.component.apshare.ClientConnectListener;
import com.sds.android.ttpod.component.apshare.ClientModel;
import com.sds.android.ttpod.component.apshare.ShareSongServer;
import com.sds.android.ttpod.component.apshare.SocketClient;
import com.sds.android.ttpod.component.apshare.WifiAPManager;
import com.sds.android.ttpod.component.p085b.ActionItem;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.component.p087d.p088a.ActionListDialog;
import com.sds.android.ttpod.component.p087d.p088a.MessageDialog;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.widget.StateView;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* loaded from: classes.dex */
public class ApSharingFragment extends ApShareBaseFragment implements ApSharingAdapter.ActionCallback13, ClientConnectListener {
    private static final int BACK_PRESS_DELAY = 200;
    private static final String TAG = "ApSharingFragment";
    private ApSharingAdapter mAdapter;
    private List<String> mClientBlackList;
    private Map<String, String> mClients;
    private Map<String, Integer> mDownloadCount;
    private ListView mListView;
    private ShareSongServer mServer;
    private ArrayList<MediaItem> mSharedList;
    private StateView mStateView;
    private TextView mTvConnected;
    private TextView mTvStopShare;
    private long mViewCreateTime;
    private WifiAPManager mWifiApManager;
    private ExecutorService mExecutor = Executors.newSingleThreadExecutor();
    private Handler mUIHandler = new Handler(Looper.getMainLooper());
    private View.OnClickListener mOnClickListener = new View.OnClickListener() { // from class: com.sds.android.ttpod.fragment.apshare.ApSharingFragment.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view == ApSharingFragment.this.mTvStopShare) {
                ApSharingFragment.this.exitDialog();
            } else if (view == ApSharingFragment.this.mTvConnected) {
                if (ApSharingFragment.this.mClients.size() > 0) {
                    ApSharingFragment.this.popConnectedDeviceDialog();
                } else {
                    PopupsUtils.updateContent((int) R.string.share_prompt_no_connected_device);
                }
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.fragment.apshare.ApShareBaseFragment, com.sds.android.ttpod.fragment.base.ActionBarFragment
    public View onCreateContentView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateContentView(layoutInflater, viewGroup, bundle);
        getActionBarController().updateContent18(R.string.share_sharing);
        View inflate = layoutInflater.inflate(R.layout.apshare_sharing_main, (ViewGroup) null);
        this.mStateView = (StateView) inflate.findViewById(R.id.stateview);
        this.mStateView.setState(StateView.ResultStatus.NO_DATA);
        this.mListView = (ListView) this.mStateView.findViewById(R.id.listview);
        this.mTvStopShare = (TextView) inflate.findViewById(R.id.tv_stop_share);
        this.mTvConnected = (TextView) inflate.findViewById(R.id.tv_connected);
        this.mAdapter = new ApSharingAdapter(layoutInflater.getContext());
        this.mListView.setAdapter((ListAdapter) this.mAdapter);
        this.mTvStopShare.setOnClickListener(this.mOnClickListener);
        this.mTvConnected.setText(getString(R.string.share_connected_device, 0));
        this.mTvConnected.setOnClickListener(this.mOnClickListener);
        this.mWifiApManager = WifiAPManager.getWifiAPManager(getActivity());
        this.mWifiApManager.updateContent2(false);
        this.mClients = new HashMap();
        this.mClientBlackList = new ArrayList();
        this.mDownloadCount = new HashMap();
        this.mAdapter.setActionCallback13(this);
        return inflate;
    }

    @Override // com.sds.android.ttpod.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mSharedList = getArguments().getParcelableArrayList("key_data");
        this.mTvStopShare.setText(getString(R.string.share_stop, Integer.valueOf(this.mSharedList.size())));
        this.mServer = new ShareSongServer(this.mSharedList, this.mAdapter, this, 5001);
        this.mTvStopShare.setText(getString(R.string.share_stop, Integer.valueOf(this.mSharedList.size())));
        this.mViewCreateTime = SystemClock.currentThreadTimeMillis();
    }

    @Override // com.sds.android.ttpod.fragment.apshare.ApShareBaseFragment, com.sds.android.ttpod.fragment.base.ActionBarFragment
    protected boolean needSearchAction() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.framework.base.BaseFragment
    public void onBackPressed() {
        exitDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void exitDialog() {
        FragmentActivity activity;
        if (SystemClock.currentThreadTimeMillis() - this.mViewCreateTime >= 200 && (activity = getActivity()) != null) {
            MessageDialog messageDialog = new MessageDialog(activity, (int) R.string.share_prompt_cancel, new BaseDialog.OnClickListener<MessageDialog>() { // from class: com.sds.android.ttpod.fragment.apshare.ApSharingFragment.2
                @Override // com.sds.android.ttpod.common.p082a.BaseDialog.InterfaceC1064a
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void onClick(MessageDialog messageDialog2) {
                    TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.fragment.apshare.ApSharingFragment.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (ApSharingFragment.this.mWifiApManager != null && ApSharingFragment.this.mWifiApManager.checkCondition4()) {
                                ApSharingFragment.this.mWifiApManager.performAction4();
                            }
                            if (ApSharingFragment.this.mServer != null) {
                                ApSharingFragment.this.mServer.performAction3();
                            }
                            ApShareUtils.handleWifiAPManager(ApSharingFragment.this.mWifiApManager);
                            if (ApSharingFragment.this.mWifiApManager != null) {
                                ApSharingFragment.this.mWifiApManager.updateContent3(ApShareUtils.getTextValue());
                            }
                        }
                    });
                    ApSharingFragment.this.finish();
                }
            }, (BaseDialog.OnClickListener<MessageDialog>) null);
            messageDialog.setTitle(R.string.prompt_title);
            messageDialog.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void popConnectedDeviceDialog() {
        ArrayList arrayList = new ArrayList();
        for (String str : this.mClients.keySet()) {
            ActionItem actionItem = new ActionItem(0, 0, this.mClients.get(str), "下载了" + this.mDownloadCount.get(str) + "首");
            actionItem.getT3(new ClientModel(str, this.mClients.get(str)));
            arrayList.add(actionItem);
        }
        ActionListDialog actionListDialog = new ActionListDialog(getActivity(), arrayList, new ActionListDialog.ActionCallback() { // from class: com.sds.android.ttpod.fragment.apshare.ApSharingFragment.3
            @Override // com.sds.android.ttpod.component.p087d.p088a.ActionListDialog.InterfaceC1142a
            /* renamed from: a */
            public void handleActionItem(ActionItem actionItem2) {
                ApSharingFragment.this.finishConnections((ClientModel) actionItem2.getDataValue());
            }
        }, null, null);
        actionListDialog.setMiddleButton(R.string.cancel, null);
        actionListDialog.setTitle(R.string.share_dlg_connected_device);
        actionListDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Future<Boolean> finishConnections(final ClientModel clientModel) {
        return this.mExecutor.submit(new Callable<Boolean>() { // from class: com.sds.android.ttpod.fragment.apshare.ApSharingFragment.4
            @Override // java.util.concurrent.Callable
            /* renamed from: a */
            public Boolean call() throws Exception {
                try {
                    final SocketClient socketClient = new SocketClient(clientModel.getTextValue(), 5002);
                    ApSharingFragment.this.mServer.setStringList(ApSharingFragment.this.mClientBlackList);
                    socketClient.handleInterfaceC1127b(new SocketClient.ActionCallback3() { // from class: com.sds.android.ttpod.fragment.apshare.ApSharingFragment.4.1
                        @Override // com.sds.android.ttpod.component.apshare.SocketClient.InterfaceC1127b
                        /* renamed from: a */
                        public void handleOutputStream2(OutputStream outputStream) {
                            PrintWriter printWriter = new PrintWriter(outputStream);
                            printWriter.print("finished\r\n");
                            printWriter.flush();
                            socketClient.performAction();
                        }
                    });
                    ApSharingFragment.this.mClients.remove(clientModel.getTextValue());
                    ApSharingFragment.this.mClientBlackList.add(clientModel.getTextValue());
                    LogUtils.info(ApSharingFragment.TAG, "size of clients = " + ApSharingFragment.this.mClients.size() + ", black list size = " + ApSharingFragment.this.mClientBlackList.size());
                    ApSharingFragment.this.mUIHandler.post(new Runnable() { // from class: com.sds.android.ttpod.fragment.apshare.ApSharingFragment.4.2
                        @Override // java.lang.Runnable
                        public void run() {
                            PopupsUtils.showPopup2(ApSharingFragment.this.getString(R.string.share_add_to_blacklist, clientModel.getText2()));
                            ApSharingFragment.this.mTvConnected.setText(ApSharingFragment.this.getString(R.string.share_connected_device, Integer.valueOf(ApSharingFragment.this.mClients.size())));
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                    PopupsUtils.updateContent((int) R.string.share_finish_connection_error);
                }
                return true;
            }
        });
    }

    @Override // com.sds.android.ttpod.component.apshare.ClientConnectListener
    public void onConnected(ClientModel clientModel) {
        if (getActivity() != null) {
            this.mClients.put(clientModel.getTextValue(), clientModel.getText2());
            LogUtils.info(TAG, "add a client: " + clientModel.getText2() + ", " + clientModel.getTextValue() + ", size=" + this.mClients.size());
            PopupsUtils.showPopup2(getString(R.string.share_add_a_client, clientModel.getText2()));
            this.mDownloadCount.put(clientModel.getTextValue(), 0);
            this.mTvConnected.setText(getString(R.string.share_connected_device, Integer.valueOf(this.mClients.size())));
        }
    }

    @Override // com.sds.android.ttpod.component.apshare.ClientConnectListener
    public void onDisconnected(ClientModel clientModel) {
        if (getActivity() != null) {
            this.mClients.remove(clientModel.getTextValue());
            this.mTvConnected.setText(getString(R.string.share_connected_device, Integer.valueOf(this.mClients.size())));
            LogUtils.info(TAG, clientModel.getText2() + " is leave , ip = " + clientModel.getTextValue() + ", size =" + this.mClients.size());
        }
    }

    @Override // com.sds.android.ttpod.adapter.p069a.ApSharingAdapter.InterfaceC0957a
    public void onTransmitBegin(TransmittableMediaItem transmittableMediaItem) {
        this.mStateView.setState(StateView.ResultStatus.SUCCESS);
    }

    @Override // com.sds.android.ttpod.adapter.p069a.ApSharingAdapter.InterfaceC0957a
    public void onTransmitComplete(TransmittableMediaItem transmittableMediaItem) {
        if (!this.mDownloadCount.containsKey(transmittableMediaItem.getText3())) {
            this.mDownloadCount.put(transmittableMediaItem.getText3(), 0);
        }
        this.mDownloadCount.put(transmittableMediaItem.getText3(), Integer.valueOf(this.mDownloadCount.get(transmittableMediaItem.getText3()).intValue() + 1));
    }
}
