package com.sds.android.cloudapi.ttpod.api;

import com.sds.android.cloudapi.ttpod.data.User;
import com.sds.android.cloudapi.ttpod.result.AlikeUserListResult;
import com.sds.android.cloudapi.ttpod.result.PostFileResult;
import com.sds.android.cloudapi.ttpod.result.TTPodUserResult;
import com.sds.android.cloudapi.ttpod.result.UserListResult;
import com.sds.android.cloudapi.ttpod.result.UserResult;
import com.sds.android.sdk.lib.request.BaseResult;
import com.sds.android.sdk.lib.request.GetMethodRequest;
import com.sds.android.sdk.lib.request.PostMethodRequest;
import com.sds.android.sdk.lib.request.PostMethodRequestV2;
import com.sds.android.sdk.lib.request.Request;
import com.sds.android.sdk.lib.request.RequestCallback;
import com.sds.android.sdk.lib.util.LogUtils;


import java.io.File;

/* renamed from: com.sds.android.cloudapi.ttpod.a.ab */
/* loaded from: classes.dex */
public class UserSystemAPI {
    /* renamed from: a */
    public static Request<UserResult> login(String str, String str2) {
        return new PostMethodRequest(UserResult.class, "http://v2.ttus.ttpod.com/ttus/user", "login").putParams(User.KEY_USER_EMAIL, str).putParams("password", str2);
    }

    /* renamed from: a */
    public static Request<UserResult> loginByQQ(String str, String str2, String str3) {
        return new PostMethodRequestV2(UserResult.class, "http://ttus.ttpod.com/third/login/qq").putParams("access_token", str).putParams("expires_in", str3).putParams("openid", str2);
    }

    /* renamed from: b */
    public static Request<UserResult> loginBySina(String str, String str2, String str3) {
        return new PostMethodRequestV2(UserResult.class, "http://ttus.ttpod.com/third/login/sina").putParams("access_token", str).putParams("expires_in", str3).putParams("openid", str2);
    }

    /* renamed from: c */
    public static Request<UserResult> register(String str, String str2, String str3) {
        return new PostMethodRequest(UserResult.class, "http://v2.ttus.ttpod.com/ttus/user", "register").putParams(User.KEY_USER_EMAIL, str).putParams("password", str2).putParams(User.KEY_NICK_NAME, str3);
    }

    /* renamed from: b */
    public static Request<UserListResult> searchUsers(String str, String str2) {
        return new PostMethodRequest(UserListResult.class, "http://v2.ttus.ttpod.com/ttus/user", "search").putJsonField("access_token", str).putParams(User.KEY_NICK_NAME, str2);
    }

    /* renamed from: a */
    public static Request<TTPodUserResult> showUser(String str) {
        return new PostMethodRequest(TTPodUserResult.class, "http://v2.ttus.ttpod.com/ttus/user", "show").putJsonField("access_token", str);
    }

    /* renamed from: a */
    public static Request<TTPodUserResult> getUserInfo(String str, long j) {
        return new PostMethodRequest(TTPodUserResult.class, "http://v2.ttus.ttpod.com/ttus/user", "info").putJsonField("access_token", str).putParams(User.KEY_USER_ID, Long.valueOf(j));
    }

    /* renamed from: b */
    public static Request<BaseResult> checkEmail(String str) {
        return new PostMethodRequest(BaseResult.class, "http://v2.ttus.ttpod.com/ttus/user", "checkname").putParams(User.KEY_USER_EMAIL, str);
    }

    /* renamed from: c */
    public static Request<BaseResult> findPassword(String str) {
        return new PostMethodRequest(BaseResult.class, "http://v2.ttus.ttpod.com/ttus/user", "find_pwd").putParams(User.KEY_USER_EMAIL, str);
    }

    /* renamed from: d */
    public static Request<BaseResult> createAlterRequest(String str) {
        return new PostMethodRequest(BaseResult.class, "http://v2.ttus.ttpod.com/ttus/user", "alter").putJsonField("access_token", str);
    }

    /* renamed from: d */
    public static Request<BaseResult> loginBind(String str, String str2, String str3) {
        return new PostMethodRequest(BaseResult.class, "http://v2.ttus.ttpod.com/ttus/user", "loginbind").putJsonField("access_token", str).putParams(User.KEY_USER_EMAIL, str2).putParams("password", str3);
    }

    /* renamed from: a */
    private static Request<BaseResult> putEmailAndPassword(Request<BaseResult> request, String str, String str2) {
        return request.putParams(User.KEY_USER_EMAIL, str).putParams("password", str2);
    }

    /* renamed from: a */
    private static Request<BaseResult> putNickName(Request<BaseResult> request, String str) {
        return request.putParams(User.KEY_NICK_NAME, str);
    }

    /* renamed from: a */
    public static Request<BaseResult> putSex(Request<BaseResult> request, int i) {
        return request.putParams(User.KEY_SEX, Integer.valueOf(i));
    }

    /* renamed from: a */
    public static Request<BaseResult> putBirthday(Request<BaseResult> request, long j) {
        return request.putParams(User.KEY_BIRTHDAY, Long.valueOf(j));
    }

    /* renamed from: e */
    public static Request<BaseResult> alterEmailAndPassword(String str, String str2, String str3) {
        Request<BaseResult> createAlterRequest = createAlterRequest(str);
        putEmailAndPassword(createAlterRequest, str2, str3);
        return createAlterRequest;
    }

    /* renamed from: f */
    public static Request<BaseResult> alterPassword(String str, String str2, String str3) {
        return new PostMethodRequest(BaseResult.class, "http://v2.ttus.ttpod.com/ttus/user", "alter_pwd").putJsonField("access_token", str).putParams("old_password", str2).putParams("password", str3);
    }

    /* renamed from: c */
    public static Request<BaseResult> alterNickName(String str, String str2) {
        Request<BaseResult> createAlterRequest = createAlterRequest(str);
        putNickName(createAlterRequest, str2);
        return createAlterRequest;
    }

    /* renamed from: a */
    public static Request<PostFileResult> uploadCover(String str, File file, RequestCallback<PostFileResult> requestCallback) {
        if (isValidFileForPost(file)) {
            Request<PostFileResult> createUploadCoverRequest = createUploadCoverRequest(str, file);
            createUploadCoverRequest.executeAsync(requestCallback);
            return createUploadCoverRequest;
        }
        requestCallback.onRequestFailure(new PostFileResult());
        return null;
    }

    /* renamed from: b */
    public static Request<PostFileResult> uploadAvatar(String str, File file, RequestCallback<PostFileResult> requestCallback) {
        if (isValidFileForPost(file)) {
            Request<PostFileResult> createUploadAvatarRequest = createUploadAvatarRequest(str, file);
            createUploadAvatarRequest.executeAsync(requestCallback);
            return createUploadAvatarRequest;
        }
        requestCallback.onRequestFailure(new PostFileResult());
        return null;
    }

    /* renamed from: a */
    private static Request<PostFileResult> createUploadCoverRequest(String str, File file) {
        return new PostMethodRequest(PostFileResult.class, "http://v2.ttus.ttpod.com/ttus/user", "cover").putFilePart("image", file).putJsonField("access_token", str).addPathSegment("alter_image/cover");
    }

    /* renamed from: b */
    private static Request<PostFileResult> createUploadAvatarRequest(String str, File file) {
        return new PostMethodRequest(PostFileResult.class, "http://v2.ttus.ttpod.com/ttus/user", "avatar").putFilePart("image", file).putJsonField("access_token", str).addPathSegment("alter_image/avatar");
    }

    /* renamed from: a */
    private static boolean isValidFileForPost(File file) {
        if (file == null || !file.exists() || file.length() == 0 || file.length() > 1048576) {
            Object[] objArr = new Object[3];
            objArr[0] = file != null ? file.getPath() : "null";
            objArr[1] = Boolean.valueOf(file != null && file.exists());
            objArr[2] = Long.valueOf(file != null ? file.length() : -1L);
            LogUtils.info("UserSystemAPI", "isValidFileForPost path=%s %b %d CropImageView", objArr);
            return false;
        }
        return true;
    }

    /* renamed from: e */
    public static Request<AlikeUserListResult> getAlikeUsers(String str) {
        return new GetMethodRequest(AlikeUserListResult.class, "http://v1.ard.y.itlily.com/user", "alike_infos").putParams("access_token", str);
    }
}
