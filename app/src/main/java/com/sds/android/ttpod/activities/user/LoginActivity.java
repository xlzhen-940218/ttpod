package com.sds.android.ttpod.activities.user;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.sds.android.cloudapi.ttpod.result.UserResult;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.activities.base.SlidingClosableActivity;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.framework.base.CommonResult;
import com.sds.android.ttpod.framework.base.ErrCode;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.share.p137b.AuthCallback;
import com.sds.android.ttpod.share.p137b.AuthHandler;
import com.sds.android.ttpod.share.p137b.QQZoneAuthHandler;
import com.sds.android.ttpod.share.p137b.SinaWeiboAuthHandler;
import com.sds.android.ttpod.share.p139d.AccessTokenUtil;
import com.sds.android.ttpod.widget.AutoCompleteView;

import java.lang.reflect.Method;
import java.util.Map;

/* loaded from: classes.dex */
public class LoginActivity extends SlidingClosableActivity {
    private static final String TAG = "LoginActivity";
    private AutoCompleteView mAutoCompleteView;
    private View mFindPasswordView;
    private View mLoginView;
    private EditText mPassWordEditText;
    private AuthHandler mQQAuthHandler;
    private View mQQLoginHtmlView;
    private View mQQLoginView;
    private View mRegister;
    private AuthHandler mSinaAuthHandler;
    private View mSinaLoginView;
    private EditText mUserNameEditText;
    private View.OnClickListener mOnClickListener = new View.OnClickListener() { // from class: com.sds.android.ttpod.activities.user.LoginActivity.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id = view.getId();
            if (id == R.id.textview_qq_login) {
                LoginActivity.this.qqLogin();
            } else if (id == R.id.textview_sina_login) {
                LoginActivity.this.sinaLogin();
            } else if (id == R.id.textview_register) {
                LoginActivity.this.startActivity(new Intent(LoginActivity.this, RegisterActivity.class).putExtra("key_username", LoginActivity.this.mUserNameEditText.getText().toString()));
            } else if (id == R.id.textview_login) {
                LoginActivity.this.login();
            } else if (id == R.id.textview_find_password) {
                LoginActivity.this.findPassword();
            } else if (id == R.id.textview_qq_login_html) {
                LoginActivity.this.qqLoginHtml();
            }
        }
    };
    private AuthCallback mQQAuthCallback = new AuthCallback() { // from class: com.sds.android.ttpod.activities.user.LoginActivity.4
        @Override // com.sds.android.ttpod.share.p137b.AuthCallback
        /* renamed from: a */
        public void onSuccess(Bundle bundle) {
            if (LoginActivity.this.status() == 2) {
                PopupsUtils.showActionPopup9(LoginActivity.this, (int) R.string.login_wait_message);
            }
            String string = bundle.getString("access_token");
            String string2 = bundle.getString("expires_in");
            String string3 = bundle.getString("openid");
            LogUtils.debug(LoginActivity.TAG, "mQQAuthCallback onAuthSuccess token=" + string + ",expiresIn=" + string2 + ",openId=" + string3);
            if (!StringUtils.isEmpty(string) && !StringUtils.isEmpty(string2) && !StringUtils.isEmpty(string3)) {
                AccessTokenUtil.savePreferenceValue2(LoginActivity.this, "TENTCANT_TTPOD_TOKEN", bundle);
                CommandCenter.getInstance().execute(new Command(CommandID.QQ_LOGIN, string, string3, string2));
            }
        }

        @Override // com.sds.android.ttpod.share.p137b.AuthCallback
        /* renamed from: a */
        public void onError(String errorMessage) {
            if (LoginActivity.this.status() == 2) {
                PopupsUtils.performAction();
            }
            PopupsUtils.showPopup2(errorMessage);
        }
    };

    @Override // com.sds.android.ttpod.activities.base.SlidingClosableActivity, com.sds.android.ttpod.activities.base.ActionBarActivity, com.sds.android.ttpod.framework.base.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle(R.string.login_title);
        setContentView(R.layout.activity_login);
        this.mSinaLoginView = findViewById(R.id.textview_sina_login);
        this.mSinaLoginView.setOnClickListener(this.mOnClickListener);
        this.mSinaLoginView.setTag(new SinaWeiboAuthHandler(this));
        this.mQQLoginView = findViewById(R.id.textview_qq_login);
        this.mQQLoginView.setOnClickListener(this.mOnClickListener);
        this.mQQLoginView.setTag(new QQZoneAuthHandler(this));
        initUserNameView();
        this.mPassWordEditText = (EditText) findViewById(R.id.edittext_password);
        this.mPassWordEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.sds.android.ttpod.activities.user.LoginActivity.2
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                LoginActivity.this.login();
                return false;
            }
        });
        this.mRegister = findViewById(R.id.textview_register);
        this.mRegister.setOnClickListener(this.mOnClickListener);
        this.mLoginView = findViewById(R.id.textview_login);
        this.mLoginView.setOnClickListener(this.mOnClickListener);
        this.mFindPasswordView = findViewById(R.id.textview_find_password);
        this.mFindPasswordView.setOnClickListener(this.mOnClickListener);
        this.mQQLoginHtmlView = findViewById(R.id.textview_qq_login_html);
        this.mQQLoginHtmlView.setOnClickListener(this.mOnClickListener);
        this.mQQAuthHandler = new QQZoneAuthHandler(this);
        this.mSinaAuthHandler = new SinaWeiboAuthHandler(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.activities.base.ActionBarActivity, com.sds.android.ttpod.framework.base.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStop() {
        PopupsUtils.dismissPopup2(this.mAutoCompleteView);
        super.onStop();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.activities.base.ThemeActivity, com.sds.android.ttpod.framework.base.BaseActivity
    public void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        super.onLoadCommandMap(map);
        map.put(CommandID.LOGIN_FINISHED, ReflectUtils.loadMethod(getClass(), "loginFinished", CommonResult.class));
    }

    private void initUserNameView() {
        this.mUserNameEditText = (EditText) findViewById(R.id.edittext_username);
        this.mAutoCompleteView = new AutoCompleteView(this);
        MyTextWatcher myTextWatcher = new MyTextWatcher(this, this.mUserNameEditText, this.mAutoCompleteView);
        this.mAutoCompleteView.setActionCallback3(new AutoCompleteView.ActionCallback3() { // from class: com.sds.android.ttpod.activities.user.LoginActivity.3
            @Override // com.sds.android.ttpod.widget.AutoCompleteView.InterfaceC2253a
            /* renamed from: a */
            public void updateContent40(String str) {
                LoginActivity.this.mUserNameEditText.setText(str);
                LoginActivity.this.mUserNameEditText.setSelection(str.length());
                LoginActivity.this.mAutoCompleteView.performAction();
            }
        });
        this.mUserNameEditText.addTextChangedListener(myTextWatcher);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qqLogin() {
        this.mQQAuthHandler.handleAuthCallback3(this.mQQAuthCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sinaLogin() {
        this.mSinaAuthHandler.handleAuthCallback3(new AuthCallback() { // from class: com.sds.android.ttpod.activities.user.LoginActivity.5
            @Override // com.sds.android.ttpod.share.p137b.AuthCallback
            /* renamed from: a */
            public void onSuccess(Bundle bundle) {
                if (LoginActivity.this.status() == 2) {
                    PopupsUtils.showActionPopup9(LoginActivity.this, (int) R.string.login_wait_message);
                }
                String string = bundle.getString("access_token");
                String string2 = bundle.getString("expires_in");
                String string3 = bundle.getString("uid");
                LogUtils.debug(LoginActivity.TAG, "mQQAuthCallback onAuthSuccess token=" + string + ",expiresIn=" + string2 + ",openId=" + string3);
                if (!StringUtils.isEmpty(string) && !StringUtils.isEmpty(string2) && !StringUtils.isEmpty(string3)) {
                    AccessTokenUtil.savePreferenceValue2(LoginActivity.this, "SINA_TTPOD_TOKEN", bundle);
                    CommandCenter.getInstance().execute(new Command(CommandID.SINA_LOGIN, string, string3, string2));
                }
            }

            @Override // com.sds.android.ttpod.share.p137b.AuthCallback
            /* renamed from: a */
            public void onError(String errorMessage) {
                if (LoginActivity.this.status() == 2) {
                    PopupsUtils.performAction();
                }
                PopupsUtils.updateContent((int) R.string.auth_failed);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void login() {
        String obj = this.mUserNameEditText.getText().toString();
        String obj2 = this.mPassWordEditText.getText().toString();
        if (validate(obj, obj2)) {
            if (!EnvironmentUtils.DeviceConfig.isConnected()) {
                PopupsUtils.updateContent((int) R.string.network_unavailable);
                return;
            }
            PopupsUtils.showActionPopup9(this, (int) R.string.login_wait_message);
            CommandCenter.getInstance().execute(new Command(CommandID.LOGIN, obj, obj2));
        }
    }

    private boolean validate(String str, String str2) {
        return ValidateUtil.checkCondition(str, R.string.use_name_hint_text, R.string.email_format, this.mUserNameEditText, R.anim.shake, ValidateUtil.CONST_ACTION_CALLBACK2) && ValidateUtil.checkCondition(str2, R.string.pass_word_hint_text, R.string.password_length, this.mPassWordEditText, R.anim.shake, ValidateUtil.CONST_ACTION_CALLBACK4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void findPassword() {
        Intent intent = new Intent(this, FindPasswordActivity.class);
        intent.putExtra("key_username", this.mUserNameEditText.getText().toString());
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qqLoginHtml() {
        this.mQQAuthHandler.showPopup(this.mQQAuthCallback);
    }

    public void loginFinished(CommonResult commonResult) {
        if (status() == 2) {
            PopupsUtils.performAction();
        }
        if (commonResult.getErrCode() == ErrCode.ErrNone) {
            finish();
        } else if (commonResult.getErrCode() == ErrCode.ErrNotFound) {
            PopupsUtils.updateContent((int) R.string.login_username_not_exist);
        } else if (commonResult.getErrCode() == ErrCode.ErrPathNotFound) {
            PopupsUtils.showPopup2(commonResult.getMessage());
        } else if (((UserResult) commonResult.getResultObj()).getCode() == 30301) {
            PopupsUtils.updateContent((int) R.string.auth_failure_tip);
        } else {
            PopupsUtils.updateContent((int) R.string.login_failure_tip_text);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (this.mQQAuthHandler != null) {
            this.mQQAuthHandler.updateContent(i, i2, intent);
        }
        if (this.mSinaAuthHandler != null) {
            this.mSinaAuthHandler.updateContent(i, i2, intent);
        }
    }
}
