package com.sds.android.sdk.lib.fakebuild;

import android.content.Context;
import android.text.TextUtils;

import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.framework.base.BaseApplication;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.nanohttpd.protocols.http.IHTTPSession;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/**
 * Built-in local HTTP authentication & user profile server backing UserSystemAPI.
 * Persists registered users and session tokens to app-private filesDir/local_auth_users.json.
 */
public final class LocalAuthService {
    private static final String TAG = "LocalAuthService";
    private static final String DB_FILE_NAME = "local_auth_users.json";
    private static final int CODE_SUCCESS = 1;
    private static final int CODE_EMAIL_EXISTS = 30307;
    private static final int CODE_INVALID_CREDENTIALS = 30302;
    private static final int CODE_USER_NOT_FOUND = 30301;
    private static final int CODE_BAD_REQUEST = 30300;

    private static volatile LocalAuthService sInstance;

    private final Map<String, LocalAccount> mUsersByEmail = new HashMap<>();
    private final Map<String, LocalAccount> mUsersByToken = new HashMap<>();
    private final Map<Long, LocalAccount> mUsersById = new HashMap<>();
    private long mNextUserId = 10001L;
    private boolean mLoaded = false;

    private static final class LocalAccount {
        long userId;
        String email;
        String nickName;
        String passwordSalt;
        String passwordHash;
        String accessToken;
        String avatarUrl;
        String coverUrl;
        int sex;
        long birthday;
        long createAt;
        long expiresAt;

        JSONObject toUserJson() throws JSONException {
            JSONObject obj = new JSONObject();
            obj.put("tuid", userId);
            obj.put("user_name", email != null ? email : "");
            obj.put("nick_name", nickName != null ? nickName : "");
            obj.put("access_token", accessToken != null ? accessToken : "");
            obj.put("pic", avatarUrl != null ? avatarUrl : "");
            obj.put("cover_url", coverUrl != null ? coverUrl : "");
            obj.put("sex", sex);
            obj.put("birthday", birthday);
            obj.put("create_at", createAt);
            obj.put("expires_at", expiresAt);
            obj.put("is_local_bind", 1);
            obj.put("vip", 1);
            obj.put("followers_count", 0);
            obj.put("followings_count", 0);
            obj.put("v", false);
            return obj;
        }

        JSONObject toStorageJson() throws JSONException {
            JSONObject obj = toUserJson();
            obj.put("password_salt", passwordSalt != null ? passwordSalt : "");
            obj.put("password_hash", passwordHash != null ? passwordHash : "");
            return obj;
        }

        static LocalAccount fromStorageJson(JSONObject obj) {
            LocalAccount acc = new LocalAccount();
            acc.userId = obj.optLong("tuid", 10001L);
            acc.email = obj.optString("user_name", "");
            acc.nickName = obj.optString("nick_name", "");
            acc.accessToken = obj.optString("access_token", "");
            acc.avatarUrl = obj.optString("pic", "");
            acc.coverUrl = obj.optString("cover_url", "");
            acc.sex = obj.optInt("sex", 1);
            acc.birthday = obj.optLong("birthday", 0L);
            acc.createAt = obj.optLong("create_at", System.currentTimeMillis() / 1000L);
            acc.expiresAt = obj.optLong("expires_at", acc.createAt + 365L * 86400L);
            acc.passwordSalt = obj.optString("password_salt", "");
            acc.passwordHash = obj.optString("password_hash", "");
            return acc;
        }
    }

    private LocalAuthService() {
    }

    public static LocalAuthService getInstance() {
        if (sInstance == null) {
            synchronized (LocalAuthService.class) {
                if (sInstance == null) {
                    sInstance = new LocalAuthService();
                }
            }
        }
        return sInstance;
    }

    private synchronized void ensureLoaded() {
        if (mLoaded) {
            return;
        }
        mLoaded = true;
        File file = getDbFile();
        if (file != null && file.exists()) {
            try (FileInputStream fis = new FileInputStream(file)) {
                byte[] bytes = new byte[(int) file.length()];
                int read = fis.read(bytes);
                if (read > 0) {
                    JSONObject root = new JSONObject(new String(bytes, 0, read, StandardCharsets.UTF_8));
                    mNextUserId = root.optLong("next_user_id", 10001L);
                    JSONArray arr = root.optJSONArray("users");
                    if (arr != null) {
                        for (int i = 0; i < arr.length(); i++) {
                            LocalAccount acc = LocalAccount.fromStorageJson(arr.getJSONObject(i));
                            indexAccount(acc);
                        }
                    }
                }
            } catch (Exception e) {
                LogUtils.error(TAG, "Failed to load local auth DB: " + e.getMessage());
            }
        }
        // Seed default local demo account on first launch
        if (mUsersByEmail.isEmpty()) {
            createAccountInternal("ttpod@local.com", "123456", "天天动听");
            saveToDisk();
        }
    }

    private File getDbFile() {
        Context app = BaseApplication.getApplication();
        if (app == null) {
            return null;
        }
        return new File(app.getFilesDir(), DB_FILE_NAME);
    }

    private void indexAccount(LocalAccount acc) {
        if (!TextUtils.isEmpty(acc.email)) {
            mUsersByEmail.put(normalizeEmail(acc.email), acc);
        }
        if (!TextUtils.isEmpty(acc.accessToken)) {
            mUsersByToken.put(acc.accessToken, acc);
        }
        mUsersById.put(acc.userId, acc);
        if (acc.userId >= mNextUserId) {
            mNextUserId = acc.userId + 1;
        }
    }

    private void saveToDisk() {
        File file = getDbFile();
        if (file == null) {
            return;
        }
        try {
            JSONObject root = new JSONObject();
            root.put("next_user_id", mNextUserId);
            JSONArray arr = new JSONArray();
            for (LocalAccount acc : mUsersById.values()) {
                arr.put(acc.toStorageJson());
            }
            root.put("users", arr);
            try (FileOutputStream fos = new FileOutputStream(file)) {
                fos.write(root.toString().getBytes(StandardCharsets.UTF_8));
                fos.flush();
            }
        } catch (Exception e) {
            LogUtils.error(TAG, "Failed to save local auth DB: " + e.getMessage());
        }
    }

    private static String normalizeEmail(String email) {
        return email == null ? "" : email.trim().toLowerCase(Locale.US);
    }

    private static String sha256(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] digest = md.digest(input.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder(digest.length * 2);
            for (byte b : digest) {
                sb.append(String.format(Locale.US, "%02x", b & 0xff));
            }
            return sb.toString();
        } catch (Exception e) {
            return input;
        }
    }

    private LocalAccount createAccountInternal(String email, String password, String nickName) {
        LocalAccount acc = new LocalAccount();
        acc.userId = mNextUserId++;
        acc.email = email.trim();
        acc.nickName = TextUtils.isEmpty(nickName) ? acc.email.split("@")[0] : nickName.trim();
        acc.passwordSalt = UUID.randomUUID().toString().replace("-", "").substring(0, 12);
        acc.passwordHash = sha256(acc.passwordSalt + ":" + password);
        acc.accessToken = "local_" + UUID.randomUUID().toString().replace("-", "");
        acc.sex = 1;
        acc.createAt = System.currentTimeMillis() / 1000L;
        acc.expiresAt = acc.createAt + 365L * 86400L;
        indexAccount(acc);
        return acc;
    }

    public synchronized String handleUserRequest(IHTTPSession session) {
        ensureLoaded();
        try {
            Map<String, String> bodyMap = new HashMap<>();
            session.parseBody(bodyMap);

            String rawJson = bodyMap.get("postData");
            if (TextUtils.isEmpty(rawJson)) {
                Map<String, List<String>> params = session.getParameters();
                if (params != null && params.containsKey("json_data") && !params.get("json_data").isEmpty()) {
                    rawJson = params.get("json_data").get(0);
                }
            }
            if (TextUtils.isEmpty(rawJson)) {
                return buildError(CODE_BAD_REQUEST, "请求体为空");
            }

            JSONObject req = new JSONObject(rawJson);
            String method = req.optString("method", "");
            String accessToken = req.optString("access_token", "");
            JSONObject args = req.optJSONObject("args");
            if (args == null) {
                args = new JSONObject();
            }

            switch (method) {
                case "checkname":
                    return handleCheckName(args);
                case "register":
                    return handleRegister(args);
                case "login":
                    return handleLogin(args);
                case "show":
                    return handleShow(accessToken);
                case "info":
                    return handleInfo(accessToken, args);
                case "alter":
                    return handleAlter(accessToken, args);
                case "alter_pwd":
                    return handleAlterPassword(accessToken, args);
                case "find_pwd":
                    return handleFindPassword(args);
                case "loginbind":
                    return handleLoginBind(accessToken, args);
                case "search":
                    return handleSearchUsers(args);
                case "cover":
                case "avatar":
                    return handleImageUpload(accessToken, method, bodyMap);
                default:
                    return buildSuccess("ok", null);
            }
        } catch (Exception e) {
            LogUtils.error(TAG, "handleUserRequest error: " + e.getMessage());
            return buildError(CODE_BAD_REQUEST, "本地认证服务处理异常: " + e.getMessage());
        }
    }

    public synchronized String handleThirdPartyLogin(IHTTPSession session, String provider) {
        ensureLoaded();
        try {
            Map<String, String> bodyMap = new HashMap<>();
            session.parseBody(bodyMap);
            String openId = "demo";
            Map<String, List<String>> params = session.getParameters();
            if (params != null && params.containsKey("openid") && !params.get("openid").isEmpty()) {
                openId = params.get("openid").get(0);
            }
            String email = provider + "_" + openId + "@local.com";
            LocalAccount acc = mUsersByEmail.get(normalizeEmail(email));
            if (acc == null) {
                acc = createAccountInternal(email, "123456", provider.toUpperCase(Locale.US) + "用户");
                saveToDisk();
            }
            return buildSuccess("登录成功", acc.toUserJson());
        } catch (Exception e) {
            return buildError(CODE_BAD_REQUEST, "第三方本地登录失败");
        }
    }

    private String handleCheckName(JSONObject args) throws JSONException {
        String email = normalizeEmail(args.optString("user_name", ""));
        if (TextUtils.isEmpty(email)) {
            return buildError(CODE_BAD_REQUEST, "邮箱不能为空");
        }
        if (mUsersByEmail.containsKey(email)) {
            return buildError(CODE_EMAIL_EXISTS, "该账号已注册");
        }
        return buildSuccess("账号可用", null);
    }

    private String handleRegister(JSONObject args) throws JSONException {
        String email = args.optString("user_name", "").trim();
        String password = args.optString("password", "");
        String nickName = args.optString("nick_name", "").trim();
        if (TextUtils.isEmpty(email) || TextUtils.isEmpty(password)) {
            return buildError(CODE_BAD_REQUEST, "邮箱和密码不能为空");
        }
        String key = normalizeEmail(email);
        if (mUsersByEmail.containsKey(key)) {
            return buildError(CODE_EMAIL_EXISTS, "该邮箱已被注册");
        }
        LocalAccount acc = createAccountInternal(email, password, nickName);
        saveToDisk();
        return buildSuccess("注册成功", acc.toUserJson());
    }

    private String handleLogin(JSONObject args) throws JSONException {
        String email = normalizeEmail(args.optString("user_name", ""));
        String password = args.optString("password", "");
        LocalAccount acc = mUsersByEmail.get(email);
        if (acc == null) {
            return buildError(CODE_USER_NOT_FOUND, "账号不存在");
        }
        String expectedHash = sha256(acc.passwordSalt + ":" + password);
        if (!expectedHash.equals(acc.passwordHash)) {
            return buildError(CODE_INVALID_CREDENTIALS, "密码错误");
        }
        // Refresh access token expiry
        if (TextUtils.isEmpty(acc.accessToken)) {
            acc.accessToken = "local_" + UUID.randomUUID().toString().replace("-", "");
            mUsersByToken.put(acc.accessToken, acc);
        }
        acc.expiresAt = (System.currentTimeMillis() / 1000L) + 365L * 86400L;
        saveToDisk();
        return buildSuccess("登录成功", acc.toUserJson());
    }

    private String handleShow(String accessToken) throws JSONException {
        LocalAccount acc = mUsersByToken.get(accessToken);
        if (acc == null) {
            return buildError(CODE_USER_NOT_FOUND, "登录已失效，请重新登录");
        }
        return buildSuccess("ok", acc.toUserJson());
    }

    private String handleInfo(String accessToken, JSONObject args) throws JSONException {
        long uid = args.optLong("tuid", -1L);
        LocalAccount acc = uid > 0 ? mUsersById.get(uid) : mUsersByToken.get(accessToken);
        if (acc == null) {
            return buildError(CODE_USER_NOT_FOUND, "用户不存在");
        }
        return buildSuccess("ok", acc.toUserJson());
    }

    private String handleAlter(String accessToken, JSONObject args) throws JSONException {
        LocalAccount acc = mUsersByToken.get(accessToken);
        if (acc == null) {
            return buildError(CODE_USER_NOT_FOUND, "未登录");
        }
        if (args.has("nick_name")) {
            acc.nickName = args.optString("nick_name", acc.nickName);
        }
        if (args.has("sex")) {
            acc.sex = args.optInt("sex", acc.sex);
        }
        if (args.has("birthday")) {
            acc.birthday = args.optLong("birthday", acc.birthday);
        }
        if (args.has("user_name")) {
            String newEmail = args.optString("user_name", "").trim();
            if (!TextUtils.isEmpty(newEmail)) {
                mUsersByEmail.remove(normalizeEmail(acc.email));
                acc.email = newEmail;
                mUsersByEmail.put(normalizeEmail(newEmail), acc);
            }
        }
        if (args.has("password")) {
            String newPwd = args.optString("password", "");
            if (!TextUtils.isEmpty(newPwd)) {
                acc.passwordHash = sha256(acc.passwordSalt + ":" + newPwd);
            }
        }
        saveToDisk();
        return buildSuccess("修改成功", acc.toUserJson());
    }

    private String handleAlterPassword(String accessToken, JSONObject args) throws JSONException {
        LocalAccount acc = mUsersByToken.get(accessToken);
        if (acc == null) {
            return buildError(CODE_USER_NOT_FOUND, "未登录");
        }
        String oldPwd = args.optString("old_password", "");
        String newPwd = args.optString("password", "");
        if (!sha256(acc.passwordSalt + ":" + oldPwd).equals(acc.passwordHash)) {
            return buildError(CODE_INVALID_CREDENTIALS, "原密码错误");
        }
        acc.passwordHash = sha256(acc.passwordSalt + ":" + newPwd);
        saveToDisk();
        return buildSuccess("密码修改成功", null);
    }

    private String handleFindPassword(JSONObject args) throws JSONException {
        String email = normalizeEmail(args.optString("user_name", ""));
        LocalAccount acc = mUsersByEmail.get(email);
        if (acc == null) {
            return buildError(CODE_USER_NOT_FOUND, "该邮箱未注册");
        }
        acc.passwordHash = sha256(acc.passwordSalt + ":123456");
        saveToDisk();
        return buildSuccess("密码已重置为 123456", null);
    }

    private String handleLoginBind(String accessToken, JSONObject args) throws JSONException {
        return handleAlter(accessToken, args);
    }

    private String handleSearchUsers(JSONObject args) throws JSONException {
        String query = args.optString("nick_name", "").trim().toLowerCase(Locale.US);
        JSONArray arr = new JSONArray();
        for (LocalAccount acc : mUsersById.values()) {
            if (TextUtils.isEmpty(query) || acc.nickName.toLowerCase(Locale.US).contains(query)) {
                arr.put(acc.toUserJson());
            }
        }
        JSONObject res = new JSONObject();
        res.put("code", CODE_SUCCESS);
        res.put("message", "ok");
        res.put("data", arr);
        return res.toString();
    }

    private String handleImageUpload(String accessToken, String type, Map<String, String> bodyMap) throws JSONException {
        LocalAccount acc = mUsersByToken.get(accessToken);
        String mediaUrl = "";
        String tempPath = bodyMap != null ? bodyMap.get("image") : null;
        if (!TextUtils.isEmpty(tempPath)) {
            File srcFile = new File(tempPath);
            Context app = BaseApplication.getApplication();
            if (srcFile.exists() && srcFile.length() > 0 && app != null) {
                File mediaDir = new File(app.getFilesDir(), "avatars");
                if (!mediaDir.exists()) {
                    mediaDir.mkdirs();
                }
                long uid = acc != null ? acc.userId : 0L;
                String fileName = uid + "_" + type + "_" + System.currentTimeMillis() + ".jpg";
                File destFile = new File(mediaDir, fileName);
                try (FileInputStream fis = new FileInputStream(srcFile);
                     FileOutputStream fos = new FileOutputStream(destFile)) {
                    byte[] buf = new byte[8192];
                    int len;
                    while ((len = fis.read(buf)) > 0) {
                        fos.write(buf, 0, len);
                    }
                    fos.flush();
                    mediaUrl = "http://127.0.0.1:18098/ttus/media/" + fileName;
                    if (acc != null) {
                        if ("cover".equals(type)) {
                            acc.coverUrl = mediaUrl;
                        } else {
                            acc.avatarUrl = mediaUrl;
                        }
                        saveToDisk();
                    }
                } catch (Exception e) {
                    LogUtils.error(TAG, "Failed to persist uploaded image: " + e.getMessage());
                }
            }
        }
        JSONObject res = new JSONObject();
        res.put("code", CODE_SUCCESS);
        res.put("message", "上传成功");
        res.put("url", mediaUrl);
        return res.toString();
    }

    public File getLocalMediaFile(String fileName) {
        if (TextUtils.isEmpty(fileName) || fileName.contains("..") || fileName.contains("/") || fileName.contains("\\")) {
            return null;
        }
        Context app = BaseApplication.getApplication();
        if (app == null) {
            return null;
        }
        File file = new File(new File(app.getFilesDir(), "avatars"), fileName);
        return file.exists() ? file : null;
    }

    private static String buildSuccess(String message, JSONObject data) {
        try {
            JSONObject res = new JSONObject();
            res.put("code", CODE_SUCCESS);
            res.put("message", message != null ? message : "ok");
            if (data != null) {
                res.put("data", data);
            }
            return res.toString();
        } catch (JSONException e) {
            return "{\"code\":1,\"message\":\"ok\"}";
        }
    }

    private static String buildError(int code, String message) {
        try {
            JSONObject res = new JSONObject();
            res.put("code", code);
            res.put("message", message != null ? message : "error");
            return res.toString();
        } catch (JSONException e) {
            return "{\"code\":" + code + ",\"message\":\"error\"}";
        }
    }
}
