package com.sds.android.ttpod.common.p082a;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.sds.android.sdk.lib.util.SDKVersionUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.p083b.AutoDelloc;

/* renamed from: com.sds.android.ttpod.common.a.a */
/* loaded from: classes.dex */
public abstract class BaseDialog extends Dialog {

    /* renamed from: a */
    private View mainDialog;

    /* renamed from: b */
    private ViewGroup headerView;

    /* renamed from: c */
    private ViewGroup notificationView;

    /* renamed from: d */
    private ViewGroup bodyView;

    /* renamed from: e */
    private ViewGroup footerView;

    /* renamed from: f */
    private TextView titleTextView;

    /* renamed from: g */
    private Button headerButton;

    /* renamed from: h */
    private View dividerButton;

    /* renamed from: i */
    private Button okButton;

    /* renamed from: j */
    private Button middleButton;

    /* renamed from: k */
    private Button cancelButton;

    /* renamed from: l */
    private OnClickListener headerOnClickListener;

    /* renamed from: m */
    private OnClickListener okOnClickListener;

    /* renamed from: n */
    private OnClickListener cancelOnClickListener;

    /* renamed from: o */
    private OnClickListener middleOnClickListener;

    private boolean autoDismiss;

    /* renamed from: q */
    private DialogInterface.OnCancelListener onCancelListener;

    /* renamed from: r */
    private DialogInterface.OnDismissListener onDismissListener;

    /* renamed from: s */
    private final DialogInterface.OnDismissListener selfOnDismissListener;

    /* compiled from: BaseDialog.java */
    /* renamed from: com.sds.android.ttpod.common.a.a$a */
    /* loaded from: classes.dex */
    public interface OnClickListener<T> {
        /* renamed from: a */
        void onClick(T t);
    }

    /* renamed from: a */
    protected abstract View inflate(Context context);

    /* renamed from: a */
    protected abstract <T> T getDialog();

    public BaseDialog(Context context, int themeResId) {
        super(context, themeResId);
        this.autoDismiss = true;
        this.onCancelListener = new DialogInterface.OnCancelListener() {
            @Override
            public void onCancel(DialogInterface dialogInterface) {
                if (BaseDialog.this.cancelOnClickListener != null) {
                    BaseDialog.this.cancelOnClickListener.onClick(BaseDialog.this.getDialog());
                }
            }
        };
        this.selfOnDismissListener = new DialogInterface.OnDismissListener() {
            @Override
            public void onDismiss(DialogInterface dialogInterface) {
                if (BaseDialog.this.onDismissListener != null) {
                    BaseDialog.this.onDismissListener.onDismiss(dialogInterface);
                }
                AutoDelloc.dealloc((BaseDialog) dialogInterface);
            }
        };
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        this.mainDialog = View.inflate(getContext(), R.layout.dialog_main, null);
        this.headerView = (ViewGroup) this.mainDialog.findViewById(R.id.dialog_header);
        this.notificationView = (ViewGroup) this.mainDialog.findViewById(R.id.dialog_notification);
        this.bodyView = (ViewGroup) this.mainDialog.findViewById(R.id.dialog_body);
        this.footerView = (ViewGroup) this.mainDialog.findViewById(R.id.dialog_footer);
        this.titleTextView = (TextView) this.headerView.findViewById(R.id.title);
        this.headerButton = (Button) this.headerView.findViewById(R.id.header_button);
        this.dividerButton = this.headerView.findViewById(R.id.header_button_divider);
        Button leftButton = (Button) this.footerView.findViewById(R.id.button_left);
        Button rightButton = (Button) this.footerView.findViewById(R.id.button_right);
        this.middleButton = (Button) this.footerView.findViewById(R.id.button_middle);
        if (newAndroidVersion()) {
            this.okButton = leftButton;
            this.cancelButton = rightButton;
        } else {
            this.okButton = rightButton;
            this.cancelButton = leftButton;
        }
        setListener();
        View notificationContent = createNotificationView();
        if (notificationContent != null) {
            this.notificationView.addView(notificationContent);
        }
        this.bodyView.addView(inflate(getContext()));
        setContentView(this.mainDialog);
        setOnCancelListener(this.onCancelListener);
        super.setOnDismissListener(this.selfOnDismissListener);
    }

    public BaseDialog(Context context) {
        this(context, R.style.Theme_Dialog);
    }

    /* renamed from: b */
    private boolean newAndroidVersion() {
        return !SDKVersionUtils.sdkThan14();
    }

    /* renamed from: c */
    private void setListener() {
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.sds.android.ttpod.common.a.a.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (view != BaseDialog.this.headerButton || BaseDialog.this.headerOnClickListener == null) {
                    if (view != BaseDialog.this.okButton || BaseDialog.this.okOnClickListener == null) {
                        if (view != BaseDialog.this.cancelButton || BaseDialog.this.cancelOnClickListener == null) {
                            if (view == BaseDialog.this.middleButton && BaseDialog.this.middleOnClickListener != null) {
                                BaseDialog.this.middleOnClickListener.onClick(BaseDialog.this.getDialog());
                            }
                        } else {
                            BaseDialog.this.cancelOnClickListener.onClick(BaseDialog.this.getDialog());
                        }
                    } else {
                        BaseDialog.this.okOnClickListener.onClick(BaseDialog.this.getDialog());
                    }
                } else {
                    BaseDialog.this.headerOnClickListener.onClick(BaseDialog.this.getDialog());
                }
                if (view == BaseDialog.this.cancelButton || BaseDialog.this.autoDismiss) {
                    BaseDialog.this.dismiss();
                }
            }
        };
        this.headerButton.setOnClickListener(onClickListener);
        this.okButton.setOnClickListener(onClickListener);
        this.cancelButton.setOnClickListener(onClickListener);
        this.middleButton.setOnClickListener(onClickListener);
        this.okButton.setText(R.string.ok);
        this.cancelButton.setText(R.string.cancel);
    }

    protected View createNotificationView() {
        return null;
    }

    public void setHeaderVisible(boolean visible) {
        this.headerView.setVisibility(visible ? View.VISIBLE : View.GONE);
    }

    public void setFooterVisible(boolean visible) {
        this.footerView.setVisibility(visible ? View.VISIBLE : View.GONE);
    }

    public void setBackgroundResource(int resId) {
        this.mainDialog.setBackgroundResource(resId);
        this.headerView.setBackgroundResource(resId);
        this.footerView.setBackgroundResource(resId);
        this.bodyView.setBackgroundResource(resId);
    }

    public void setHeaderButton(int resId, OnClickListener onClickListener) {
        this.dividerButton.setVisibility(View.VISIBLE);
        setButton(3, 0, resId, onClickListener);
    }

    public void setMiddleButton(int resId, OnClickListener onClickListener) {
        this.okButton.setVisibility(View.GONE);
        this.cancelButton.setVisibility(View.GONE);
        setButton(2, 0, resId, onClickListener);
    }

    public void setOKCancelButton(int okResId, OnClickListener okListener, int cancelResId, OnClickListener cancelListener) {
        this.middleButton.setVisibility(View.GONE);
        setButton(0, 0, okResId, okListener);
        setButton(1, 0, cancelResId, cancelListener);
    }

    /* renamed from: a */
    public void setButton(int buttonIndex, int visibility, int resId, OnClickListener onClickListener) {
        Button button;
        switch (buttonIndex) {
            case 0:
                this.okOnClickListener = onClickListener;
                button = this.okButton;
                break;
            case 1:
                this.cancelOnClickListener = onClickListener;
                button = this.cancelButton;
                break;
            case 2:
            default:
                this.middleOnClickListener = onClickListener;
                button = this.middleButton;
                break;
            case 3:
                this.headerOnClickListener = onClickListener;
                button = this.headerButton;
                break;
        }
        button.setVisibility(visibility);
        if (resId != 0) {
            button.setText(resId);
        }
    }

    /* renamed from: b */
    public void setOKButtonText(int i) {
        this.okButton.setText(i);
    }

    /* renamed from: a */
    public void setOKButtonText(String str) {
        this.okButton.setText(str);
    }

    /* renamed from: b */
    public void setCancelButtonText(String text) {
        this.cancelButton.setText(text);
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        setTitle(getContext().getString(i));
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.titleTextView.setText(charSequence);
    }

    public void setOKButtonHighlight(boolean highlight) {
        setButtonHighlight(this.okButton, highlight);
    }

    public void setCancelButtonHighlight(boolean highlight) {
        setButtonHighlight(this.cancelButton, highlight);
    }

    public void setMiddleButtonHighlight(boolean highlight) {
        setButtonHighlight(this.middleButton, highlight);
    }

    public void setAutoDismiss(boolean autoDismiss) {
        this.autoDismiss = autoDismiss;
    }

    @Override
    public void show() {
        setOKButtonHighlight(true);
        super.show();
    }

    @Override
    public void dismiss() {
        try {
            super.dismiss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void setButtonHighlight(Button button, boolean selected) {
        button.setBackgroundResource(selected ? R.drawable.xml_dialog_footer_button_background_highlight : R.drawable.xml_dialog_footer_button_background);
        button.setTextColor(getContext().getResources().getColor(selected ? R.color.dialog_footer_button_text_highlight : R.color.dialog_footer_button_text));
    }

    @Override // android.app.Dialog
    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.onDismissListener = onDismissListener;
    }
}
