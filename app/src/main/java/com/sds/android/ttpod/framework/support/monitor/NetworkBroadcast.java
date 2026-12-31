package com.sds.android.ttpod.framework.support.monitor;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;


import com.sds.android.sdk.lib.p059a.HttpRequest;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.framework.modules.p126h.UnicomFlowModule;
import com.sds.android.ttpod.framework.modules.p126h.UnicomFlowUtil;
import com.sds.android.ttpod.framework.support.SupportService;

/* loaded from: classes.dex */
public class NetworkBroadcast extends BroadcastReceiver {

    /* renamed from: a */
    private static final String TAG = NetworkBroadcast.class.getSimpleName();

    /* renamed from: b */
    private SupportService supportService;

    public NetworkBroadcast(SupportService supportService) {
        this.supportService = supportService;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (EnvironmentUtils.DeviceConfig.isConnected() && UnicomFlowUtil.isUnicomSimCard()) {
            notifyServiceNetworkChanged();
            UnicomFlowUtil.startProxyIfNeeded(context);
            updateNetworkState();
        }
    }

    /* renamed from: b */
    private void updateNetworkState() {
        boolean hasNetwork = UnicomFlowUtil.hasNetwork();
        HttpRequest.setHasNetwork(hasNetwork);
    }

    /* renamed from: c */
    private void notifyServiceNetworkChanged() {
        if (this.supportService != null) {
            String str = UnicomFlowUtil.isWap() ? UnicomFlowModule.PROXY_WAP_HOST : UnicomFlowModule.PROXY_HOST;
            boolean shouldUseUnicomProxy = UnicomFlowUtil.shouldUseUnicomProxy();
            LogUtils.debug(TAG, "network change check unicom flow status isUseProxy:" + shouldUseUnicomProxy);
            this.supportService.bindProxyServer(str, UnicomFlowModule.HTTP_PROXY_PORT.intValue()
                    , UnicomFlowModule.TCP_PROXY_PORT.intValue(), UnicomFlowModule.USERNAME, UnicomFlowModule.PASSWORD, shouldUseUnicomProxy);
        }
    }

    /* renamed from: a */
    public static IntentFilter createIntentFilter() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        return intentFilter;
    }
}
