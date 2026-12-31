package com.sds.android.ttpod.component.emoticons;

import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.widget.IconTextView;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.utils.SensitiveWordUtils;
import com.sds.android.ttpod.utils.ThemeUtils;
import com.sds.android.ttpod.widget.SlidingClosableRelativeLayout;

/* loaded from: classes.dex */
public class EmoticonsWithInputLayout extends LinearLayout {

    /* renamed from: a */
    private InputMethodManager inputMethodManager;

    /* renamed from: b */
    private EmoticonsLayout layoutEmoticons;

    /* renamed from: c */
    private IconTextView btnEmoctions;

    /* renamed from: d */
    private View view;

    /* renamed from: e */
    private EditText etComment;

    /* renamed from: f */
    private View layoutSend;

    /* renamed from: g */
    private IconTextView tvSend;

    /* renamed from: h */
    private View ivCircle;

    /* renamed from: i */
    private View layoutBottom;

    /* renamed from: j */
    private SlidingClosableRelativeLayout slidingClosableRelativeLayout;

    /* renamed from: k */
    private boolean isEnabled4;

    /* renamed from: l */
    private boolean isEnabled5;

    /* renamed from: m */
    private String text;

    /* renamed from: n */
    private TextWatcher textWatcher;

    /* renamed from: com.sds.android.ttpod.component.emoticons.EmoticonsWithInputLayout$a */
    /* loaded from: classes.dex */
    public interface ActionCallback2 {
        void onSend(String str);
    }

    public EmoticonsWithInputLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.textWatcher = new TextWatcher() { // from class: com.sds.android.ttpod.component.emoticons.EmoticonsWithInputLayout.5

            /* renamed from: b */
            private int stateValue;

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (!StringUtils.isEmpty(EmoticonsWithInputLayout.this.text) && charSequence.toString().contains(EmoticonsWithInputLayout.this.text) && i < EmoticonsWithInputLayout.this.text.length()) {
                    if (i + i2 < EmoticonsWithInputLayout.this.text.length()) {
                        this.stateValue = (EmoticonsWithInputLayout.this.text.length() - i2) + i3;
                    } else {
                        this.stateValue = i;
                    }
                    EmoticonsWithInputLayout.this.text = null;
                    return;
                }
                this.stateValue = 0;
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                try {
                    if (this.stateValue > 0) {
                        editable.delete(0, this.stateValue);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        };
    }

    public void setLayoutBottomBackgroundColor(int i) {
        this.layoutBottom.setBackgroundColor(i);
    }

    /* renamed from: a */
    public void bindViews(SlidingClosableRelativeLayout slidingClosableRelativeLayout, View view, final ActionCallback2 interfaceC1207a) {
        this.isEnabled4 = true;
        this.inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        this.layoutSend = findViewById(R.id.layout_send);
        this.tvSend = (IconTextView) findViewById(R.id.tv_send);
        this.ivCircle = findViewById(R.id.iv_circle);
        this.layoutBottom = findViewById(R.id.layout_bottom);
        setSendEnable(true);
        this.slidingClosableRelativeLayout = slidingClosableRelativeLayout;
        this.etComment = (EditText) findViewById(R.id.et_comment);
        this.btnEmoctions = (IconTextView) findViewById(R.id.btn_emoctions);
        this.layoutEmoticons = (EmoticonsLayout) findViewById(R.id.layout_emoticons);
        this.layoutEmoticons.setInputEditText(this.etComment);
        this.layoutEmoticons.handleSlidingClosableRelativeLayout(this.slidingClosableRelativeLayout);
        this.layoutSend.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.component.emoticons.EmoticonsWithInputLayout.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                String trim = EmoticonsWithInputLayout.this.etComment.getText().toString().trim();
                if (Preferences.getUserInfo() == null) {
                    EmoticonsWithInputLayout.this.performAction6();
                }
                String substring = (StringUtils.isEmpty(EmoticonsWithInputLayout.this.getReplyTo()) || StringUtils.isEmpty(trim)) ? trim : trim.substring(EmoticonsWithInputLayout.this.getReplyTo().length());
                int length = substring != null ? substring.length() : 0;
                if (length == 0) {
                    PopupsUtils.showPopup2("请输入有效评论");
                } else if (length > 200) {
                    PopupsUtils.showPopup2(String.format("评论最多%d字", 200));
                } else if (SensitiveWordUtils.getInstance(EmoticonsWithInputLayout.this.getContext()).containsSensitiveWord(substring)) {
                    PopupsUtils.showPopup2("内容含有敏感词，提交失败");
                } else {
                    EmoticonsWithInputLayout.this.setSendEnable(false);
                    interfaceC1207a.onSend(substring);
                }
            }
        });
        this.btnEmoctions.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.component.emoticons.EmoticonsWithInputLayout.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                EmoticonsWithInputLayout.this.isEnabled4 = false;
                if (EmoticonsWithInputLayout.this.layoutEmoticons.getVisibility() == 8) {
                    EmoticonsWithInputLayout.this.btnEmoctions.setText(R.string.icon_keyboard);
                    EmoticonsWithInputLayout.this.layoutEmoticons.setVisibility(View.VISIBLE);
                    EmoticonsWithInputLayout.this.inputMethodManager.hideSoftInputFromWindow(EmoticonsWithInputLayout.this.etComment.getWindowToken(), 0);
                    if (!EmoticonsWithInputLayout.this.isEnabled5) {
                        EmoticonsWithInputLayout.this.isEnabled5 = true;
                        EmoticonsWithInputLayout.this.slidingClosableRelativeLayout.handleRect(EmoticonsWithInputLayout.this.layoutEmoticons.getRectEmoticons());
                    }
                } else {
                    EmoticonsWithInputLayout.this.btnEmoctions.setText(R.string.icon_emoji);
                    EmoticonsWithInputLayout.this.layoutEmoticons.setVisibility(View.GONE);
                    EmoticonsWithInputLayout.this.isEnabled5 = false;
                    EmoticonsWithInputLayout.this.slidingClosableRelativeLayout.checkCondition14(EmoticonsWithInputLayout.this.layoutEmoticons.getRectEmoticons());
                    EmoticonsWithInputLayout.this.etComment.requestFocus();
                    EmoticonsWithInputLayout.this.inputMethodManager.showSoftInput(EmoticonsWithInputLayout.this.etComment, 2);
                }
                if (EmoticonsWithInputLayout.this.view != null) {
                    EmoticonsWithInputLayout.this.view.setVisibility(View.VISIBLE);
                }
            }
        });
        this.etComment.addTextChangedListener(this.textWatcher);
        this.etComment.setOnTouchListener(new View.OnTouchListener() { // from class: com.sds.android.ttpod.component.emoticons.EmoticonsWithInputLayout.3
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                EmoticonsWithInputLayout.this.isEnabled4 = false;
                EmoticonsWithInputLayout.this.layoutEmoticons.setVisibility(View.GONE);
                if (EmoticonsWithInputLayout.this.view != null) {
                    EmoticonsWithInputLayout.this.view.setVisibility(View.VISIBLE);
                }
                return false;
            }
        });
        if (view != null) {
            this.view = view;
            this.view.setVisibility(View.GONE);
            this.view.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.component.emoticons.EmoticonsWithInputLayout.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    EmoticonsWithInputLayout.this.view.setVisibility(View.GONE);
                    EmoticonsWithInputLayout.this.performAction6();
                }
            });
        }
        ThemeManager.applyTheme(this.layoutBottom, ThemeElement.COMMON_BOTTOM_BAR);
        this.btnEmoctions.setText(R.string.icon_emoji);
    }

    public void setSoftInputReplyTo(SpannableString spannableString) {
        this.etComment.setText(spannableString);
        Selection.setSelection(this.etComment.getText(), this.etComment.getText().length());
        this.etComment.requestFocus();
        this.inputMethodManager.toggleSoftInput(2, 0);
    }

    public void setIsShowCommentAvatarAnimation(boolean z) {
        this.isEnabled4 = z;
    }

    /* renamed from: a */
    public void performAction7() {
        this.etComment.setText("");
        setSendEnable(true);
        performAction6();
        this.text = null;
    }

    /* renamed from: b */
    public void performAction6() {
        this.inputMethodManager.hideSoftInputFromWindow(this.etComment.getWindowToken(), 0);
        this.layoutEmoticons.setVisibility(View.GONE);
        this.btnEmoctions.setText(R.string.icon_emoji);
    }

    public void setSendEnable(boolean z) {
        this.layoutSend.setEnabled(z);
        this.ivCircle.setVisibility(z ? View.GONE : View.VISIBLE);
        this.tvSend.setVisibility(z ? View.VISIBLE : View.INVISIBLE);
        if (z) {
            this.ivCircle.clearAnimation();
            return;
        }
        Animation loadAnimation = AnimationUtils.loadAnimation(this.ivCircle.getContext(), R.anim.unlimited_rotate);
        this.ivCircle.setAnimation(loadAnimation);
        loadAnimation.startNow();
    }

    /* renamed from: c */
    public void performAction5() {
        if (this.layoutEmoticons.getVisibility() == View.VISIBLE) {
            this.etComment.clearFocus();
        }
        if (((Activity) this.etComment.getContext()).getWindow().getAttributes().softInputMode == 0 && this.view != null) {
            this.view.setVisibility(View.VISIBLE);
        }
    }

    public void setmEmoticonsLayoutVisibility(int i) {
        this.layoutEmoticons.setVisibility(i);
        if (this.view != null) {
            this.view.setVisibility(i);
        }
    }

    /* renamed from: d */
    public boolean checkCondition6() {
        this.isEnabled4 = false;
        this.inputMethodManager.hideSoftInputFromWindow(this.etComment.getWindowToken(), 0);
        if (this.layoutEmoticons.getVisibility() == View.VISIBLE) {
            this.isEnabled5 = false;
            this.slidingClosableRelativeLayout.checkCondition14(this.layoutEmoticons.getRectEmoticons());
            this.layoutEmoticons.setVisibility(View.GONE);
            return true;
        }
        return false;
    }

    public String getReplyTo() {
        return this.text;
    }

    public void setReplyTo(String str) {
        this.text = str;
    }

    /* renamed from: e */
    public void applyThemeStyle() {
        ThemeManager.applyTheme(this, ThemeElement.COMMON_BOTTOM_BAR);
        ThemeUtils.applyIconTextColor(this.btnEmoctions, ThemeElement.PLAY_BAR_TEXT);
        ThemeUtils.applyIconTextColor(this.tvSend, ThemeElement.PLAY_BAR_TEXT);
    }
}
