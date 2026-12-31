package com.sds.android.ttpod.framework.modules.p126h;

import com.sds.android.cloudapi.ttpod.data.UnicomFlow;
import com.sds.android.cloudapi.ttpod.api.UnicomFlowAPI;
import com.sds.android.cloudapi.ttpod.result.UnicomFlowResult;

import com.sds.android.sdk.lib.p059a.HttpRequest;
import com.sds.android.sdk.lib.request.RequestCallback;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.framework.base.BaseModule;
import com.sds.android.ttpod.framework.base.CommonResult;
import com.sds.android.ttpod.framework.base.ErrCode;
import com.sds.android.ttpod.framework.base.ObserverCommandID;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.ModuleID;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.storage.p133a.Cache;
import com.sds.android.ttpod.framework.support.SupportFactory;

import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import java.util.UUID;

@ObserverCommandID(getCommandIDArray = {CommandID.NET_WORK_TYPE_CHANGED})
/* renamed from: com.sds.android.ttpod.framework.modules.h.c */
/* loaded from: classes.dex */
public class UnicomFlowModule extends BaseModule {
    public static final String PASSWORD = "BDAAAD9B739D3B3F";
    public static final String PROXY_HOST = "58.254.132.93";
    public static final String PROXY_WAP_HOST = "10.123.254.46";
    public static final String USERNAME = "3000004550";
    public static final Integer HTTP_PROXY_PORT = 8080;
    public static final Integer TCP_PROXY_PORT = 8143;

    /* renamed from: a */
    private static final String TAG = UnicomFlowModule.class.getName();

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    /* renamed from: id */
    protected ModuleID id() {
        return ModuleID.UNICOM_FLOW;
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    public long timeOutInMills() {
        return 60000;
    }

    public void netWorkTypeChanged() {
        if (UnicomFlowUtil.isUnicomSimCard() && EnvironmentUtils.DeviceConfig.isConnected()) {
            //UnicomFlowStatistic.m4854J();
            //new SUserEvent("PAGE_CLICK", 1143, 0).post();
            HttpRequest.setHasNetwork(UnicomFlowUtil.hasNetwork());
            setProxyEnabled(UnicomFlowUtil.shouldUseUnicomProxy());
            requestConfigIfExpired();
            isImsiChanged();
            checkStatus();
            LogUtils.debug(TAG, "unicom flow save imsi:" + EnvironmentUtils.DeviceConfig.getSubscriberId());
            Cache.getInstance().setUnicomImsi(EnvironmentUtils.DeviceConfig.getSubscriberId());
        }
    }

    public void checkUseGprsPopDialog() {
        boolean z = UnicomFlowUtil.isUnicomNetworkAvailable() && ((new Date().getTime() > Cache.getInstance().getUnicomFlowIsPopupDialogDate().getTime() ? 1 : (new Date().getTime() == Cache.getInstance().getUnicomFlowIsPopupDialogDate().getTime() ? 0 : -1)) >= 0 && Cache.getInstance().isUnicomFlowIsPopupDialog()) && !UnicomFlowUtil.isUnicomFlowActive();
        LogUtils.debug(TAG, "unicom flow check use popup dialog :" + z);
        if (z) {
            Cache.getInstance().setUnicomFlowIsPopupDialog(false);
            UnicomFlowUtil.recordPopupDialogDate();
            CommandCenter.getInstance().postInvokeResult(new Command(CommandID.UNICOM_FLOW_POPUP_DIALOG, (Cache.getInstance().isUnicomFlowTrialEnable() && FlowTrialStatus.UN_TRIAL.ordinal() == Cache.getInstance().getUnicomFlowTrial()) ? UnicomFlowDialogType.DIALOG_TRIAL_TYPE : UnicomFlowDialogType.DIALOG_OPEN_TYPE), ModuleID.UNICOM_FLOW);
        }
    }

    public void popupFlowGreaterThan30MDialog() {
        boolean z = UnicomFlowUtil.isUnicomNetworkAvailable() && !UnicomFlowUtil.isUnicomFlowActive() && Cache.getInstance().isUnicomFlow30mDialog();
        LogUtils.debug(TAG, "unicom flow greater than 30M popup dialog :" + z);
        if (z) {
            Cache.getInstance().setUnicomFlow30mDialog(false);
            CommandCenter.getInstance().postInvokeResult(new Command(CommandID.UNICOM_FLOW_POPUP_DIALOG, UnicomFlowDialogType.DIALOG_30M_TYPE), ModuleID.UNICOM_FLOW);
        }
    }

    public void checkBeginMonthPopDialog() {
        boolean z = UnicomFlowUtil.isUnicomFlowEnabled() && ((new Date().getTime() > Cache.getInstance().getUnicomFlowBeginMonthDialogDate(UnicomFlowUtil.getNextMonthFirstDay()).getTime() ? 1 : (new Date().getTime() == Cache.getInstance().getUnicomFlowBeginMonthDialogDate(UnicomFlowUtil.getNextMonthFirstDay()).getTime() ? 0 : -1)) >= 0 && Cache.getInstance().isUnicomFlowBeginMonthDialog() && UnicomFlowUtil.isEarlyMonth()) && Cache.getInstance().getUnicomFlowOpen() != UnicomFlowStatus.OPEN.ordinal();
        LogUtils.debug(TAG, "unicom flow checkStatus begin month popup dialog:" + z);
        if (z) {
            Cache.getInstance().setUnicomFlowBeginMonthDialog(false);
            UnicomFlowUtil.recordBeginMonthDialogDate();
            CommandCenter.getInstance().postInvokeResult(new Command(CommandID.UNICOM_FLOW_POPUP_DIALOG, UnicomFlowDialogType.DIALOG_MONTH_TYPE), ModuleID.UNICOM_FLOW);
        }
    }

    /* renamed from: b */
    private void requestConfigIfExpired() {
        if (new Date().getTime() <= Preferences.getUnicomFlowConfigLastTime().getTime() + 86400000) {
            LogUtils.debug(TAG, "unicom flow already request config:");
            return;
        }
        LogUtils.debug(TAG, "unicom flow request config:");
        UnicomFlowAPI.getConfig().executeAsync(new RequestCallback<UnicomFlowResult>() { // from class: com.sds.android.ttpod.framework.modules.h.c.1
            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: a */
            public void onRequestSuccess(UnicomFlowResult unicomFlowResult) {
                boolean isValidOpen = unicomFlowResult.getUnicomFlow().isValidOpen();
                boolean isTrial = unicomFlowResult.getUnicomFlow().isTrial();
                boolean z = isValidOpen && Cache.getInstance().isUnicomFlowUsable();
                LogUtils.debug(UnicomFlowModule.TAG, "unicom flow request config success: " + isValidOpen + " isEnable:" + z + "   trial:" + isTrial);
                Preferences.setUnicomFlowConfigLastTime(new Date());
                Cache.getInstance().setUnicomFlowEnable(isValidOpen);
                Cache.getInstance().setUnicomFlowTrialEnable(isTrial);
                Cache.getInstance().setUnicomFlowPrice(UnicomFlowModule.this.parseIntSafe(unicomFlowResult.getUnicomFlow().getPrice(), 9));
                Cache.getInstance().setTrialDay(UnicomFlowModule.this.parseIntSafe(unicomFlowResult.getUnicomFlow().getTrialDay(), 3));
                Cache.getInstance().setMattersAttention(unicomFlowResult.getUnicomFlow().getAttention());
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.UPDATE_UNICOM_FLOW_STATUS, Boolean.valueOf(z)), ModuleID.UNICOM_FLOW);
            }

            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: b */
            public void onRequestFailure(UnicomFlowResult unicomFlowResult) {
                LogUtils.debug(UnicomFlowModule.TAG, "unicom flow request config fail:");
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.UPDATE_UNICOM_FLOW_STATUS, Boolean.valueOf(UnicomFlowUtil.isUnicomFlowEnabled())), ModuleID.UNICOM_FLOW);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int parseIntSafe(String str, int i) {
        try {
            return Integer.parseInt(str);
        } catch (Exception e) {
            return i;
        }
    }

    /* renamed from: c */
    private boolean isImsiChanged() {
        String getUnicomImsi = Cache.getInstance().getUnicomImsi();
        if (StringUtils.isEmpty(getUnicomImsi) || StringUtils.isEmpty(EnvironmentUtils.DeviceConfig.getSubscriberId()) || getUnicomImsi.equals(EnvironmentUtils.DeviceConfig.getSubscriberId())) {
            return false;
        }
        Cache.getInstance().setPhone(UnicomFlowUtil.getStatusDescription());
        Cache.getInstance().setUnicomFlowOpen(UnicomFlowStatus.UN_OPEN.ordinal());
        Cache.getInstance().setUnicomFlowTrial(FlowTrialStatus.UN_TRIAL.ordinal());
        return true;
    }

    public void checkStatus() {
        String getStatusDescription = UnicomFlowUtil.getStatusDescription();
        if (StringUtils.isEmpty(getStatusDescription)) {
            getStatusDescription = Cache.getInstance().getPhone();
        }
        if (StringUtils.isEmpty(getStatusDescription) && StringUtils.isEmpty(EnvironmentUtils.DeviceConfig.getSubscriberId())) {
            LogUtils.debug(TAG, "unicom flow already checkStatus imsi:" + EnvironmentUtils.DeviceConfig.getSubscriberId() + " phone:" + getStatusDescription);
            return;
        }
        LogUtils.debug(TAG, "unicom flow checkStatus");
        UnicomFlowAPI.checkStatus(getStatusDescription, EnvironmentUtils.DeviceConfig.getSubscriberId()).executeAsync(new RequestCallback<UnicomFlowResult>() { // from class: com.sds.android.ttpod.framework.modules.h.c.2
            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: a */
            public void onRequestSuccess(UnicomFlowResult unicomFlowResult) {
                Preferences.setUnicomFlowCheckLastTime(new Date());
                String openTime = unicomFlowResult.getUnicomFlow().getOpenTime();
                String trialTime = unicomFlowResult.getUnicomFlow().getTrialTime();
                String serverTime = unicomFlowResult.getUnicomFlow().getServerTime();
                String unsubscribeTime = unicomFlowResult.getUnicomFlow().getUnsubscribeTime();
                int openStatus = unicomFlowResult.getUnicomFlow().getOpenStatus();
                int trialStatus = unicomFlowResult.getUnicomFlow().getTrialStatus();
                Cache.getInstance().setUnicomFlowOpen(openStatus);
                Cache.getInstance().setUnicomFlowTrial(trialStatus);
                if (!StringUtils.isEmpty(openTime)) {
                    Cache.getInstance().setUnicomFlowOpenTime(openTime);
                }
                if (!StringUtils.isEmpty(trialTime)) {
                    Cache.getInstance().setUnicomFlowTrialTime(trialTime);
                }
                if (!StringUtils.isEmpty(unsubscribeTime)) {
                    Cache.getInstance().setUnicomFlowUnsubscribeTime(unsubscribeTime);
                }
                if (!StringUtils.isEmpty(serverTime)) {
                    UnicomFlowModule.this.checkStatusByPhone(serverTime);
                    Cache.getInstance().setUnicomServerTime(serverTime);
                }
                boolean isValidOpen = unicomFlowResult.getUnicomFlow().isValidOpen();
                Cache.getInstance().setUnicomFlowUsable(isValidOpen);
                boolean z = isValidOpen && Cache.getInstance().isUnicomFlowEnable();
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.UPDATE_UNICOM_FLOW_STATUS, Boolean.valueOf(z)), ModuleID.UNICOM_FLOW);
                boolean shouldUseUnicomProxy = UnicomFlowUtil.shouldUseUnicomProxy();
                if (shouldUseUnicomProxy) {
                    //UnicomFlowStatistic.m4853K();
                    //new SUserEvent("PAGE_CLICK", 1144, 0).post();
                }
                UnicomFlowModule.this.setProxyEnabled(shouldUseUnicomProxy);
                LogUtils.debug(UnicomFlowModule.TAG, "unicom flow checkStatus success openTime:" + openTime + " trialTime:" + trialTime + " unsubscribeTime:" + unsubscribeTime + " openStatus:" + openStatus + " trialStatus:" + trialStatus + " valid:" + isValidOpen + " isEnable:" + z);
            }

            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: b */
            public void onRequestFailure(UnicomFlowResult unicomFlowResult) {
                LogUtils.debug(UnicomFlowModule.TAG, "unicom flow checkStatus failure");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void checkStatusByPhone(String str) {
        try {
            LogUtils.debug(TAG, "unicom flow handler current month flow size:" + str);
            String getUnicomServerTime = Cache.getInstance().getUnicomServerTime();
            if (!StringUtils.isEmpty(str) && !StringUtils.isEmpty(getUnicomServerTime)) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                int month = simpleDateFormat.parse(str).getMonth();
                int month2 = simpleDateFormat.parse(getUnicomServerTime).getMonth();
                if (month != month2) {
                    LogUtils.debug(TAG, "unicom flow handler change month clear flow size currentMonth:" + (month + 1) + "  lastMonth:" + (month2 + 1));
                    CommandCenter.getInstance().execute(new Command(CommandID.CLEAR_UNICOM_TOTAL_FLOW, new Object[0]));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void setProxyEnabled(boolean z) {
        String hostname = UnicomFlowUtil.isWap() ? PROXY_WAP_HOST : PROXY_HOST;
        HttpRequest.setData(hostname, HTTP_PROXY_PORT.intValue(), USERNAME, PASSWORD);
        HttpRequest.setProxy(z);
        LogUtils.debug(TAG, "unicom flow set http proxy host:" + hostname + " isUseProxy:" + z);
        UnicomProxyData unicomProxyData = new UnicomProxyData();
        unicomProxyData.setHostName(hostname);
        unicomProxyData.setTcpPort(TCP_PROXY_PORT.intValue());
        unicomProxyData.setHttpPort(HTTP_PROXY_PORT.intValue());
        unicomProxyData.setUsername(USERNAME);
        unicomProxyData.setPassword(PASSWORD);
        SupportFactory.getInstance(sContext).setUnicomProxy(unicomProxyData, z);
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    protected void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        Class<?> cls = getClass();
        map.put(CommandID.CHECK_STATUS, ReflectUtils.loadMethod(cls, "checkStatus", new Class[0]));
        map.put(CommandID.SEND_VERIFY_CODE, ReflectUtils.loadMethod(cls, "sendVerifyCode", String.class, Integer.class));
        map.put(CommandID.OPEN_UNICOM_FLOW, ReflectUtils.loadMethod(cls, "open", String.class, String.class, String.class));
        map.put(CommandID.TRIAL_UNICOM_FLOW, ReflectUtils.loadMethod(cls, "trial", String.class, String.class));
        map.put(CommandID.UNSUBSCRIBE_UNICOM_FLOW, ReflectUtils.loadMethod(cls, "unsubscribe", String.class, Integer.class, String.class, String.class));
        map.put(CommandID.CHECK_USE_GPRS_POPUP_DIALOG, ReflectUtils.loadMethod(cls, "checkUseGprsPopDialog", new Class[0]));
        map.put(CommandID.UNICOM_FLOW_30M_DIALOG, ReflectUtils.loadMethod(cls, "popupFlowGreaterThan30MDialog", new Class[0]));
        map.put(CommandID.CHECK_BEGIN_MONTH_POPUP_DIALOG, ReflectUtils.loadMethod(cls, "checkBeginMonthPopDialog", new Class[0]));
        map.put(CommandID.NET_AUTHORIZE, ReflectUtils.loadMethod(cls, "netAuthorize", new Class[0]));
        map.put(CommandID.NET_WORK_TYPE_CHANGED, ReflectUtils.loadMethod(cls, "netWorkTypeChanged", new Class[0]));
        map.put(CommandID.SAVE_UNICOM_TOTAL_FLOW, ReflectUtils.loadMethod(cls, "saveTotalFlow", new Class[0]));
        map.put(CommandID.CLEAR_UNICOM_TOTAL_FLOW, ReflectUtils.loadMethod(cls, "clearTotalFlow", new Class[0]));
        map.put(CommandID.GET_UNICOM_TOTAL_FLOW, ReflectUtils.loadMethod(cls, "getTotalFlow", new Class[0]));
    }

    public void open(final String str, String str2, String str3) {
        UnicomFlowAPI.openFlow(str, str2, str3, EnvironmentUtils.DeviceConfig.getSubscriberId()).executeAsync(new RequestCallback<UnicomFlowResult>() { // from class: com.sds.android.ttpod.framework.modules.h.c.3
            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: a */
            public void onRequestSuccess(UnicomFlowResult unicomFlowResult) {
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.OPEN_UNICOM_FLOW_RESULT, new CommonResult(ErrCode.ErrNone, unicomFlowResult.getMessage(), unicomFlowResult.getUnicomFlow())), ModuleID.UNICOM_FLOW);
                UnicomFlowModule.this.applyOpenStatus(str, unicomFlowResult.getUnicomFlow());
            }

            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: b */
            public void onRequestFailure(UnicomFlowResult unicomFlowResult) {
                ErrCode errCode = unicomFlowResult.getCode() == 2 ? ErrCode.ErrAlreadyExists : ErrCode.ErrGeneral;
                if (ErrCode.ErrAlreadyExists == errCode) {
                    UnicomFlowModule.this.applyOpenStatus(str, unicomFlowResult.getUnicomFlow());
                }
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.OPEN_UNICOM_FLOW_RESULT, new CommonResult(errCode, unicomFlowResult.getMessage(), unicomFlowResult.getUnicomFlow())), ModuleID.UNICOM_FLOW);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void applyOpenStatus(String str, UnicomFlow unicomFlow) {
        LogUtils.debug(TAG, "unicom flow set open status");
        Cache.getInstance().setPhone(str);
        Cache.getInstance().setUnicomImsi(EnvironmentUtils.DeviceConfig.getSubscriberId());
        String openTime = unicomFlow.getOpenTime();
        if (!StringUtils.isEmpty(openTime)) {
            Cache.getInstance().setUnicomFlowOpenTime(openTime);
        }
        Cache.getInstance().setUnicomFlowOpen(UnicomFlowStatus.OPEN.ordinal());
        Cache.getInstance().setUnicomFlowBeginMonthDialogDate(UnicomFlowUtil.getNextMonthFirstDay());
        CommandCenter.getInstance().execute(new Command(CommandID.CLEAR_UNICOM_TOTAL_FLOW, new Object[0]));
        setProxyEnabled(UnicomFlowUtil.shouldUseUnicomProxy());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void applyTrialStatus(String str, UnicomFlow unicomFlow) {
        LogUtils.debug(TAG, "unicom flow set trial status");
        Cache.getInstance().setPhone(str);
        Cache.getInstance().setUnicomImsi(EnvironmentUtils.DeviceConfig.getSubscriberId());
        String trialTime = unicomFlow.getTrialTime();
        if (!StringUtils.isEmpty(trialTime)) {
            Cache.getInstance().setUnicomFlowTrialTime(trialTime);
        }
        Cache.getInstance().setUnicomFlowTrial(FlowTrialStatus.TRIAL.ordinal());
        setProxyEnabled(UnicomFlowUtil.shouldUseUnicomProxy());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void applyUnsubscribeStatus(UnicomFlow unicomFlow) {
        LogUtils.debug(TAG, "unicom flow set unsubscribe status");
        String unsubscribeTime = unicomFlow.getUnsubscribeTime();
        if (!StringUtils.isEmpty(unsubscribeTime)) {
            Cache.getInstance().setUnicomFlowUnsubscribeTime(unsubscribeTime);
        }
        Cache.getInstance().setUnicomFlowOpen(UnicomFlowStatus.UNSUBSCRIBE.ordinal());
        setProxyEnabled(UnicomFlowUtil.shouldUseUnicomProxy());
    }

    public void trial(final String str, String str2) {
        UnicomFlowAPI.openTrial(str, str2).executeAsync(new RequestCallback<UnicomFlowResult>() { // from class: com.sds.android.ttpod.framework.modules.h.c.4
            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: a */
            public void onRequestSuccess(UnicomFlowResult unicomFlowResult) {
                LogUtils.debug(UnicomFlowModule.TAG, "unicom flow trial sucess");
                CommonResult commonResult = new CommonResult(ErrCode.ErrNone, unicomFlowResult.getMessage(), unicomFlowResult.getUnicomFlow());
                UnicomFlowModule.this.applyTrialStatus(str, unicomFlowResult.getUnicomFlow());
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.TRIAL_UNICOM_FLOW_RESULT, commonResult), ModuleID.UNICOM_FLOW);
            }

            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: b */
            public void onRequestFailure(UnicomFlowResult unicomFlowResult) {
                LogUtils.debug(UnicomFlowModule.TAG, "unicom flow trial fail");
                ErrCode errCode = ErrCode.ErrGeneral;
                if (unicomFlowResult.getCode() == 2) {
                    UnicomFlowModule.this.applyTrialStatus(str, unicomFlowResult.getUnicomFlow());
                    errCode = ErrCode.ErrAlreadyExists;
                }
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.TRIAL_UNICOM_FLOW_RESULT, new CommonResult(errCode, unicomFlowResult.getMessage(), unicomFlowResult.getUnicomFlow())), ModuleID.UNICOM_FLOW);
            }
        });
    }

    public void sendVerifyCode(String str, Integer num) {
        UnicomFlowAPI.sendVerifyCode(str, num.intValue()).executeAsync(new RequestCallback<UnicomFlowResult>() { // from class: com.sds.android.ttpod.framework.modules.h.c.5
            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: a */
            public void onRequestSuccess(UnicomFlowResult unicomFlowResult) {
                LogUtils.debug(UnicomFlowModule.TAG, "unicom flow sendVerifyCode sucess");
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.SEND_VERIFY_CODE_RESULT, new CommonResult(ErrCode.ErrNone, unicomFlowResult.getMessage(), unicomFlowResult.getUnicomFlow())), ModuleID.UNICOM_FLOW);
            }

            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: b */
            public void onRequestFailure(UnicomFlowResult unicomFlowResult) {
                LogUtils.debug(UnicomFlowModule.TAG, "unicom flow sendVerifyCode fail");
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.SEND_VERIFY_CODE_RESULT, new CommonResult(ErrCode.ErrGeneral, unicomFlowResult.getMessage(), unicomFlowResult.getUnicomFlow())), ModuleID.UNICOM_FLOW);
            }
        });
    }

    public void unsubscribe(String str, Integer num, String str2, String str3) {
        UnicomFlowAPI.unsubscribe(str, num.intValue(), str2, str3).executeAsync(new RequestCallback<UnicomFlowResult>() { // from class: com.sds.android.ttpod.framework.modules.h.c.6
            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: a */
            public void onRequestSuccess(UnicomFlowResult unicomFlowResult) {
                LogUtils.debug(UnicomFlowModule.TAG, "unicom flow unsubscribe success");
                UnicomFlowModule.this.applyUnsubscribeStatus(unicomFlowResult.getUnicomFlow());
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.UNSUBSCRIBE_UNICOM_FLOW_RESULT, new CommonResult(ErrCode.ErrNone, unicomFlowResult.getMessage(), unicomFlowResult.getUnicomFlow())), ModuleID.UNICOM_FLOW);
            }

            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: b */
            public void onRequestFailure(UnicomFlowResult unicomFlowResult) {
                LogUtils.debug(UnicomFlowModule.TAG, "unicom flow unsubscribe fail");
                ErrCode errCode = unicomFlowResult.getCode() == 2 ? ErrCode.ErrAlreadyExists : ErrCode.ErrGeneral;
                if (ErrCode.ErrAlreadyExists == errCode) {
                    UnicomFlowModule.this.applyUnsubscribeStatus(unicomFlowResult.getUnicomFlow());
                }
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.UNSUBSCRIBE_UNICOM_FLOW_RESULT, new CommonResult(errCode, unicomFlowResult.getMessage(), unicomFlowResult.getUnicomFlow())), ModuleID.UNICOM_FLOW);
            }
        });
    }

    public void netAuthorize() {
        UnicomFlowAPI.getAuthToken(generateRequestId(), EnvironmentUtils.DeviceConfig.getSubscriberId()).executeAsync(new RequestCallback<UnicomFlowResult>() { // from class: com.sds.android.ttpod.framework.modules.h.c.7
            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: a */
            public void onRequestSuccess(UnicomFlowResult unicomFlowResult) {
                LogUtils.debug(UnicomFlowModule.TAG, "unicom flow net auth success");
                CommonResult commonResult = new CommonResult(ErrCode.ErrNone, unicomFlowResult.getMessage(), unicomFlowResult.getUnicomFlow());
                String phone = unicomFlowResult.getUnicomFlow().getPhone();
                String token = unicomFlowResult.getUnicomFlow().getToken();
                if (!StringUtils.isEmpty(phone)) {
                    Cache.getInstance().setPhone(phone);
                }
                if (!StringUtils.isEmpty(token)) {
                    Cache.getInstance().setToken(token);
                }
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.NET_AUTHORIZE_RESULT, commonResult), ModuleID.UNICOM_FLOW);
            }

            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: b */
            public void onRequestFailure(UnicomFlowResult unicomFlowResult) {
                LogUtils.debug(UnicomFlowModule.TAG, "unicom flow net auth fail");
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.NET_AUTHORIZE_RESULT, new CommonResult(ErrCode.ErrGeneral, unicomFlowResult.getMessage(), unicomFlowResult.getUnicomFlow())), ModuleID.UNICOM_FLOW);
            }
        });
    }

    public void saveTotalFlow() {
        if (HttpRequest.hasNetwork()) {
            long getNetworkTraffic = SupportFactory.getInstance(sContext).getNetworkTraffic() + HttpRequest.getContentLength() + Cache.getInstance().getUnicomProxyTotalFlow();
            LogUtils.debug(TAG, "unicom flow save total flow size:" + getNetworkTraffic);
            HttpRequest.setContentLength(0L);
            SupportFactory.getInstance(sContext).setNetworkTraffic(0L);
            if (HttpRequest.isProxy()) {
                Cache.getInstance().setUnicomProxyTotalFlow(getNetworkTraffic);
            } else {
                Cache.getInstance().setUnicomGprsTotalFlow(getNetworkTraffic);
            }
        }
    }

    public void clearTotalFlow() {
        LogUtils.debug(TAG, "unicom flow clear total flow size:");
        SupportFactory.getInstance(sContext).setNetworkTraffic(0L);
        HttpRequest.setContentLength(0L);
        Cache.getInstance().setUnicomProxyTotalFlow(0L);
        Cache.getInstance().setUnicomGprsTotalFlow(0L);
    }

    public void getTotalFlow() {
        long getNetworkTraffic = SupportFactory.getInstance(sContext).getNetworkTraffic();
        long m8718a = HttpRequest.getContentLength();
        long getUnicomProxyTotalFlow = Cache.getInstance().getUnicomProxyTotalFlow();
        LogUtils.debug(TAG, "unicom flow get Total supportFlow:" + getNetworkTraffic + " httpFlow:" + m8718a + " cacheFlow:" + getUnicomProxyTotalFlow);
        //UnicomFlowStatistic.m4846a(getNetworkTraffic + m8718a);
        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.GET_UNICOM_TOTAL_FLOW_RESULT, new Long(getNetworkTraffic + m8718a + getUnicomProxyTotalFlow)), ModuleID.UNICOM_FLOW);
    }

    /* renamed from: d */
    private String generateRequestId() {
        return UUID.randomUUID().toString().replaceAll("-", "");
    }
}
