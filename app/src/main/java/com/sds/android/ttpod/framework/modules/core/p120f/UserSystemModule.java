package com.sds.android.ttpod.framework.modules.core.p120f;


import com.sds.android.cloudapi.ttpod.data.TTPodUser;
import com.sds.android.cloudapi.ttpod.data.User;
import com.sds.android.cloudapi.ttpod.api.UserSystemAPI;
import com.sds.android.cloudapi.ttpod.result.PostFileResult;
import com.sds.android.cloudapi.ttpod.result.TTPodUserResult;
import com.sds.android.cloudapi.ttpod.result.UserResult;
import com.sds.android.sdk.lib.p065e.TaskScheduler;
import com.sds.android.sdk.lib.request.BaseResult;
import com.sds.android.sdk.lib.request.Request;
import com.sds.android.sdk.lib.request.RequestCallback;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.ttpod.framework.base.BaseModule;
import com.sds.android.ttpod.framework.base.CommonResult;
import com.sds.android.ttpod.framework.base.ErrCode;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.ModuleID;
import com.sds.android.ttpod.framework.p106a.ImageCacheUtils;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.media.mediastore.GroupType;
import com.sds.android.ttpod.media.mediastore.MediaStorage;
import java.io.File;
import java.lang.reflect.Method;
import java.util.Map;

/* renamed from: com.sds.android.ttpod.framework.modules.core.f.a */
/* loaded from: classes.dex */
public final class UserSystemModule extends BaseModule {

    /* renamed from: a */
    private Request request;

    /* renamed from: b */
    private Request request2;

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    /* renamed from: id */
    protected ModuleID id() {
        return ModuleID.USER_SYSTEM;
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    public long timeOutInMills() {
        return 15000L;
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    protected void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        Class<?> cls = getClass();
        map.put(CommandID.RESISTER, ReflectUtils.loadMethod(cls, "register", String.class, String.class, String.class));
        map.put(CommandID.LOGIN, ReflectUtils.loadMethod(cls, "login", String.class, String.class));
        map.put(CommandID.QQ_LOGIN, ReflectUtils.loadMethod(cls, "qqLogin", String.class, String.class, String.class));
        map.put(CommandID.SINA_LOGIN, ReflectUtils.loadMethod(cls, "sinaLogin", String.class, String.class, String.class));
        map.put(CommandID.LOGOUT, ReflectUtils.loadMethod(cls, "logout", new Class[0]));
        map.put(CommandID.FIND_PASSWORD, ReflectUtils.loadMethod(cls, "findPassword", String.class));
        map.put(CommandID.MODIFY_NICKNAME, ReflectUtils.loadMethod(cls, "modifyNickName", String.class));
        map.put(CommandID.MODIFY_USER_EMAIL, ReflectUtils.loadMethod(cls, "modifyUserMail", String.class, String.class));
        map.put(CommandID.BIND_USER_EMAIL, ReflectUtils.loadMethod(cls, "bindUserMail", String.class, String.class));
        map.put(CommandID.MODIFY_PASSWORD, ReflectUtils.loadMethod(cls, "modifyPassword", String.class, String.class));
        map.put(CommandID.MODIFY_COVER, ReflectUtils.loadMethod(cls, "modifyCover", String.class, Integer.class, Integer.class));
        map.put(CommandID.MODIFY_AVATAR, ReflectUtils.loadMethod(cls, "modifyAvatar", String.class, Integer.class, Integer.class));
        map.put(CommandID.MODIFY_SEX_BIRTHDAY, ReflectUtils.loadMethod(cls, "modifySexAndBirthday", TTPodUser.class, Boolean.class, Boolean.class));
        map.put(CommandID.REFRESH_INFORMATION, ReflectUtils.loadMethod(cls, "refreshInformation", new Class[0]));
        map.put(CommandID.GET_USER_INFO_BY_ID, ReflectUtils.loadMethod(cls, "getUserInfoById", String.class, Long.class));
    }

    public void register(String str, String str2, String str3) {
        final Request<UserResult> register = UserSystemAPI.register(str, str2, str3);
        register.executeAsync(new RequestCallback<UserResult>() { // from class: com.sds.android.ttpod.framework.modules.core.f.a.1
            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: a */
            public void onRequestSuccess(UserResult userResult) {
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.RESISTER_FINISHED, new CommonResult(ErrCode.ErrNone, "register ok", userResult)), ModuleID.USER_SYSTEM);
                //UTAnalytics.getInstance().userRegister(userResult.getData().getNickName());
                UserSystemModule.this.onLoginSuccess(userResult);
            }

            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: b */
            public void onRequestFailure(UserResult userResult) {
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.RESISTER_FINISHED, new CommonResult(ErrCode.ErrGeneral, "register fail", userResult)), ModuleID.USER_SYSTEM);
                //ErrorStatistic.m5234e(register.getFinalUri());
                //ErrorStatistic.m5239a("user", register.getFinalUri());
            }
        });
    }

    public void login(final String str, final String str2) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.core.f.a.7
            @Override // java.lang.Runnable
            public void run() {
                BaseResult m8531f = UserSystemAPI.checkEmail(str).execute();
                if (m8531f.getCode() != 30307) {
                    if (m8531f.getCode() == -1) {
                        CommandCenter.getInstance().executeOnModule(new Command(CommandID.LOGIN_FINISHED, new CommonResult(ErrCode.ErrPathNotFound, m8531f.getMessage())), ModuleID.USER_SYSTEM);
                        return;
                    } else {
                        CommandCenter.getInstance().executeOnModule(new Command(CommandID.LOGIN_FINISHED, new CommonResult(ErrCode.ErrNotFound)), ModuleID.USER_SYSTEM);
                        return;
                    }
                }
                UserResult m8531f2 = UserSystemAPI.login(str, str2).execute();
                if (m8531f2.isSuccess()) {
                    UserSystemModule.this.onLoginSuccess(m8531f2);
                } else {
                    UserSystemModule.this.onLogoutSuccess(m8531f2);
                }
            }
        });
    }

    public void qqLogin(String str, String str2, String str3) {
        final Request<UserResult> loginByQQ = UserSystemAPI.loginByQQ(str, str2, str3);
        loginByQQ.executeAsync(new RequestCallback<UserResult>() { // from class: com.sds.android.ttpod.framework.modules.core.f.a.8
            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: a */
            public void onRequestFailure(UserResult userResult) {
                UserSystemModule.this.onLogoutSuccess(userResult);
                //ErrorStatistic.m5234e(loginByQQ.getFinalUri());
                //ErrorStatistic.m5239a("user", loginByQQ.getFinalUri());
            }

            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: b */
            public void onRequestSuccess(UserResult userResult) {
                UserSystemModule.this.onLoginSuccess(userResult);
            }
        });
    }

    public void sinaLogin(String str, String str2, String str3) {
        final Request<UserResult> loginBySina = UserSystemAPI.loginBySina(str, str2, str3);
        loginBySina.executeAsync(new RequestCallback<UserResult>() { // from class: com.sds.android.ttpod.framework.modules.core.f.a.9
            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: a */
            public void onRequestSuccess(UserResult userResult) {
                UserSystemModule.this.onLoginSuccess(userResult);
            }

            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: b */
            public void onRequestFailure(UserResult userResult) {
                UserSystemModule.this.onLogoutSuccess(userResult);
                //ErrorStatistic.m5234e(loginBySina.getFinalUri());
                //ErrorStatistic.m5239a("user", loginBySina.getFinalUri());
            }
        });
    }

    public void findPassword(String str) {
        final Request<BaseResult> findPassword = UserSystemAPI.findPassword(str);
        findPassword.executeAsync(new RequestCallback<BaseResult>() { // from class: com.sds.android.ttpod.framework.modules.core.f.a.10
            @Override // com.sds.android.sdk.lib.request.RequestCallback
            public void onRequestSuccess(BaseResult baseResult) {
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.FIND_PASSWORD_FINISHED, new CommonResult(ErrCode.ErrNone)), ModuleID.USER_SYSTEM);
            }

            @Override // com.sds.android.sdk.lib.request.RequestCallback
            public void onRequestFailure(BaseResult baseResult) {
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.FIND_PASSWORD_FINISHED, new CommonResult(ErrCode.ErrGeneral)), ModuleID.USER_SYSTEM);
                //ErrorStatistic.m5234e(findPassword.getFinalUri());
                //ErrorStatistic.m5239a("user", findPassword.getFinalUri());
            }
        });
    }

    public void logout() {
        //UTAnalytics.getInstance().updateUserAccount("", "");
        Preferences.setUserInfo((User) null);
        EnvironmentUtils.UUIDConfig.setTid(0L);
        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.LOGOUT_FINISHED, new Object[0]), ModuleID.USER_SYSTEM);
    }

    public void modifyNickName(final String str) {
        final TTPodUser getUserInfo = Preferences.getUserInfo();
        final Request<BaseResult> alterNickName = UserSystemAPI.alterNickName(getUserInfo.getAccessToken(), str);
        alterNickName.executeAsync(new RequestCallback<BaseResult>() { // from class: com.sds.android.ttpod.framework.modules.core.f.a.11
            @Override // com.sds.android.sdk.lib.request.RequestCallback
            public void onRequestSuccess(BaseResult baseResult) {
                if (Preferences.getUserInfo() != null) {
                    getUserInfo.setNickName(str);
                    Preferences.setUserInfo(getUserInfo);
                    CommandCenter.getInstance().postInvokeResult(new Command(CommandID.MODIFY_NICKNAME_FINISHED, new CommonResult(ErrCode.ErrNone, str, baseResult)), ModuleID.USER_SYSTEM);
                }
            }

            @Override // com.sds.android.sdk.lib.request.RequestCallback
            public void onRequestFailure(BaseResult baseResult) {
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.MODIFY_NICKNAME_FINISHED, new CommonResult(ErrCode.ErrGeneral, str, baseResult)), ModuleID.USER_SYSTEM);
                //ErrorStatistic.m5234e(alterNickName.getFinalUri());
                //ErrorStatistic.m5239a("user", alterNickName.getFinalUri());
            }
        });
    }

    public void bindUserMail(final String str, String str2) {
        final TTPodUser getUserInfo = Preferences.getUserInfo();
        final Request<BaseResult> loginBind = UserSystemAPI.loginBind(getUserInfo.getAccessToken(), str, str2);
        loginBind.executeAsync(new RequestCallback<BaseResult>() { // from class: com.sds.android.ttpod.framework.modules.core.f.a.12
            @Override // com.sds.android.sdk.lib.request.RequestCallback
            public void onRequestSuccess(BaseResult baseResult) {
                if (Preferences.getUserInfo() != null) {
                    getUserInfo.setUserName(str);
                    Preferences.setUserInfo(getUserInfo);
                    CommandCenter.getInstance().postInvokeResult(new Command(CommandID.MODIFY_USER_EMAIL_FINISHED, new CommonResult(ErrCode.ErrNone, str, baseResult)), ModuleID.USER_SYSTEM);
                }
            }

            @Override // com.sds.android.sdk.lib.request.RequestCallback
            public void onRequestFailure(BaseResult baseResult) {
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.MODIFY_USER_EMAIL_FINISHED, new CommonResult(ErrCode.ErrGeneral, str, baseResult)), ModuleID.USER_SYSTEM);
                //ErrorStatistic.m5234e(loginBind.getFinalUri());
                //ErrorStatistic.m5239a("user", loginBind.getFinalUri());
            }
        });
    }

    public void modifyUserMail(final String str, String str2) {
        final TTPodUser getUserInfo = Preferences.getUserInfo();
        final Request<BaseResult> alterEmailAndPassword = UserSystemAPI.alterEmailAndPassword(getUserInfo.getAccessToken(), str, str2);
        alterEmailAndPassword.executeAsync(new RequestCallback<BaseResult>() { // from class: com.sds.android.ttpod.framework.modules.core.f.a.13
            @Override // com.sds.android.sdk.lib.request.RequestCallback
            public void onRequestSuccess(BaseResult baseResult) {
                if (Preferences.getUserInfo() != null) {
                    getUserInfo.setUserName(str);
                    Preferences.setUserInfo(getUserInfo);
                    CommandCenter.getInstance().postInvokeResult(new Command(CommandID.MODIFY_USER_EMAIL_FINISHED, new CommonResult(ErrCode.ErrNone, str, baseResult)), ModuleID.USER_SYSTEM);
                }
            }

            @Override // com.sds.android.sdk.lib.request.RequestCallback
            public void onRequestFailure(BaseResult baseResult) {
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.MODIFY_USER_EMAIL_FINISHED, new CommonResult(ErrCode.ErrGeneral, str, baseResult)), ModuleID.USER_SYSTEM);
                //ErrorStatistic.m5234e(alterEmailAndPassword.getFinalUri());
                //ErrorStatistic.m5239a("user", alterEmailAndPassword.getFinalUri());
            }
        });
    }

    public void modifyPassword(String str, String str2) {
        final Request<BaseResult> alterPassword = UserSystemAPI.alterPassword(Preferences.getUserInfo().getAccessToken(), str, str2);
        alterPassword.executeAsync(new RequestCallback<BaseResult>() { // from class: com.sds.android.ttpod.framework.modules.core.f.a.14
            @Override // com.sds.android.sdk.lib.request.RequestCallback
            public void onRequestSuccess(BaseResult baseResult) {
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.MODIFY_PASSWORD_FINISHED, new CommonResult(ErrCode.ErrNone, "", "")), ModuleID.USER_SYSTEM);
            }

            @Override // com.sds.android.sdk.lib.request.RequestCallback
            public void onRequestFailure(BaseResult baseResult) {
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.MODIFY_PASSWORD_FINISHED, new CommonResult(ErrCode.ErrGeneral, "", baseResult)), ModuleID.USER_SYSTEM);
                //ErrorStatistic.m5234e(alterPassword.getFinalUri());
                //ErrorStatistic.m5239a("user", alterPassword.getFinalUri());
            }
        });
    }

    public void modifyCover(final String str, final Integer num, final Integer num2) {
        final TTPodUser getUserInfo = Preferences.getUserInfo();
        if (getUserInfo != null) {
            this.request = UserSystemAPI.uploadCover(getUserInfo.getAccessToken(), new File(str), new RequestCallback<PostFileResult>() { // from class: com.sds.android.ttpod.framework.modules.core.f.a.2
                @Override // com.sds.android.sdk.lib.request.RequestCallback
                /* renamed from: a */
                public void onRequestSuccess(PostFileResult postFileResult) {
                    getUserInfo.setProfileCoverUrl(postFileResult.getUrl());
                    Preferences.setUserInfo(getUserInfo);
                    ImageCacheUtils.removeCache(getUserInfo.getProfileCoverUrl(), str, num.intValue(), num2.intValue());
                    CommandCenter.getInstance().postInvokeResult(new Command(CommandID.MODIFY_COVER_FINISHED, new CommonResult(ErrCode.ErrNone, "", postFileResult)), ModuleID.USER_SYSTEM);
                }

                @Override // com.sds.android.sdk.lib.request.RequestCallback
                /* renamed from: b */
                public void onRequestFailure(PostFileResult postFileResult) {
                    CommandCenter.getInstance().postInvokeResult(new Command(CommandID.MODIFY_COVER_FINISHED, new CommonResult(ErrCode.ErrGeneral, "", postFileResult)), ModuleID.USER_SYSTEM);
                    //ErrorStatistic.m5234e(UserSystemModule.this.f6031a == null ? str : UserSystemModule.this.f6031a.getFinalUri());
                    //ErrorStatistic.m5239a("user", UserSystemModule.this.f6031a == null ? str : UserSystemModule.this.f6031a.getFinalUri());
                }
            });
        }
    }

    public void modifyAvatar(final String str, final Integer num, final Integer num2) {
        final TTPodUser getUserInfo = Preferences.getUserInfo();
        if (getUserInfo != null) {
            this.request2 = UserSystemAPI.uploadAvatar(getUserInfo.getAccessToken(), new File(str), new RequestCallback<PostFileResult>() { // from class: com.sds.android.ttpod.framework.modules.core.f.a.3
                @Override // com.sds.android.sdk.lib.request.RequestCallback
                /* renamed from: a */
                public void onRequestSuccess(PostFileResult postFileResult) {
                    getUserInfo.setAvatarUrl(postFileResult.getUrl());
                    Preferences.setUserInfo(getUserInfo);
                    ImageCacheUtils.removeCache(getUserInfo.getAvatarUrl(), str, num.intValue(), num2.intValue());
                    CommandCenter.getInstance().postInvokeResult(new Command(CommandID.MODIFY_AVATAR_FINISHED, new CommonResult(ErrCode.ErrNone, "", postFileResult)), ModuleID.USER_SYSTEM);
                }

                @Override // com.sds.android.sdk.lib.request.RequestCallback
                /* renamed from: b */
                public void onRequestFailure(PostFileResult postFileResult) {
                    CommandCenter.getInstance().postInvokeResult(new Command(CommandID.MODIFY_AVATAR_FINISHED, new CommonResult(ErrCode.ErrGeneral, "", postFileResult)), ModuleID.USER_SYSTEM);
                    if (UserSystemModule.this.request2 != null) {
                        //ErrorStatistic.m5234e(UserSystemModule.this.f6032b.getFinalUri());
                        //ErrorStatistic.m5239a("user", UserSystemModule.this.f6032b.getFinalUri());
                    }
                }
            });
        }
    }

    public void modifySexAndBirthday(final TTPodUser tTPodUser, Boolean bool, Boolean bool2) {
        if (bool.booleanValue() || bool2.booleanValue()) {
            final Request<BaseResult> createAlterRequest = UserSystemAPI.createAlterRequest(tTPodUser.getAccessToken());
            if (bool.booleanValue()) {
                UserSystemAPI.putSex(createAlterRequest, tTPodUser.getSex());
            }
            if (bool2.booleanValue()) {
                UserSystemAPI.putBirthday(createAlterRequest, tTPodUser.getBirthdayInSecond());
            }
            createAlterRequest.executeAsync(new RequestCallback<BaseResult>() { // from class: com.sds.android.ttpod.framework.modules.core.f.a.4
                @Override // com.sds.android.sdk.lib.request.RequestCallback
                public void onRequestSuccess(BaseResult baseResult) {
                    if (Preferences.getUserInfo() != null) {
                        Preferences.setUserInfo(tTPodUser);
                        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.MODIFY_SEX_BIRTHDAY_FINISHED, new CommonResult(ErrCode.ErrNone, "", baseResult)), ModuleID.USER_SYSTEM);
                    }
                }

                @Override // com.sds.android.sdk.lib.request.RequestCallback
                public void onRequestFailure(BaseResult baseResult) {
                    CommandCenter.getInstance().postInvokeResult(new Command(CommandID.MODIFY_SEX_BIRTHDAY_FINISHED, new CommonResult(ErrCode.ErrGeneral, "", baseResult)), ModuleID.USER_SYSTEM);
                    //ErrorStatistic.m5234e(createAlterRequest.getFinalUri());
                    //ErrorStatistic.m5239a("user", createAlterRequest.getFinalUri());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void onLoginSuccess(UserResult userResult) {
        User data = userResult.getData();
        long userId = data.getUserId();
        Preferences.setUserInfo(data);
        EnvironmentUtils.UUIDConfig.setTid(userId);
        if (!MediaStorage.isGroupExisted(sContext, MediaStorage.buildOnlineFavGroupID())) {
            MediaStorage.insertGroup(sContext, MediaStorage.GROUP_NAME_FAV_ONLINE, MediaStorage.buildOnlineFavGroupID(), GroupType.CUSTOM_ONLINE);
        }
        //UTAnalytics.getInstance().updateUserAccount(data.getNickName(), String.valueOf(userId));
        CommandCenter.getInstance().executeOnModule(new Command(CommandID.LOGIN_FINISHED, new CommonResult(ErrCode.ErrNone, "", userResult)), ModuleID.USER_SYSTEM);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void onLogoutSuccess(UserResult userResult) {
        Preferences.setUserInfo((User) null);
        CommandCenter.getInstance().executeOnModule(new Command(CommandID.LOGIN_FINISHED, new CommonResult(ErrCode.ErrGeneral, "", userResult)), ModuleID.USER_SYSTEM);
    }

    public void refreshInformation() {
        TTPodUser getUserInfo = Preferences.getUserInfo();
        if (getUserInfo != null) {
            final Request<TTPodUserResult> showUser = UserSystemAPI.showUser(getUserInfo.getAccessToken());
            showUser.executeAsync(new RequestCallback<TTPodUserResult>() { // from class: com.sds.android.ttpod.framework.modules.core.f.a.5
                @Override // com.sds.android.sdk.lib.request.RequestCallback
                /* renamed from: a */
                public void onRequestSuccess(TTPodUserResult tTPodUserResult) {
                    if (Preferences.getUserInfo() != null) {
                        Preferences.setUserInfo(tTPodUserResult.getData());
                        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.REFRESH_INFORMATION_FINISHED, new Object[0]), ModuleID.USER_SYSTEM);
                    }
                }

                @Override // com.sds.android.sdk.lib.request.RequestCallback
                /* renamed from: b */
                public void onRequestFailure(TTPodUserResult tTPodUserResult) {
                    //ErrorStatistic.m5234e(showUser.getFinalUri());
                    //ErrorStatistic.m5239a("user", showUser.getFinalUri());
                }
            });
        }
    }

    public void getUserInfoById(String str, Long l) {
        UserSystemAPI.getUserInfo(str, l.longValue()).executeAsync(new RequestCallback<TTPodUserResult>() { // from class: com.sds.android.ttpod.framework.modules.core.f.a.6
            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: a */
            public void onRequestSuccess(TTPodUserResult tTPodUserResult) {
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.UPDATE_USER_INFO_BY_ID, tTPodUserResult), UserSystemModule.this.id());
            }

            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: b */
            public void onRequestFailure(TTPodUserResult tTPodUserResult) {
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.UPDATE_USER_INFO_BY_ID, tTPodUserResult), UserSystemModule.this.id());
            }
        });
    }
}
