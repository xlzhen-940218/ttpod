package com.sds.android.ttpod.common.p082a;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.sds.android.ttpod.R;

public class ShareWaitingDialog extends BaseDialog {

    private View contentView;

    private ImageView progressImageView;

    private TextView messageTextView;

    private Animation rotateAnimation;

    public ShareWaitingDialog(Context context) {
        super(context, R.style.Share_Theme_Dialog_Waiting);
        setHeaderVisible(false);
        setFooterVisible(false);
        setBackgroundResource(R.drawable.xml_share_background_dialog_waiting);
        setOnDismissListener(new DialogInterface.OnDismissListener() {
            @Override
            public void onDismiss(DialogInterface dialogInterface) {
                ShareWaitingDialog.this.messageTextView.clearAnimation();
            }
        });
    }

    @Override
    protected View inflate(Context context) {
        this.contentView = View.inflate(context, R.layout.share_dialog_body_waiting, null);
        this.progressImageView = (ImageView) this.contentView.findViewById(R.id.waiting_progress);
        this.messageTextView = (TextView) this.contentView.findViewById(R.id.waiting_message);
        this.rotateAnimation = AnimationUtils.loadAnimation(context, R.anim.rotate);
        return this.contentView;
    }

    @Override
    public ShareWaitingDialog getDialog() {
        return this;
    }

    public void setMessage(CharSequence message) {
        this.messageTextView.setText(message);
    }

    @Override
    public void show() {
        super.show();
        this.progressImageView.startAnimation(this.rotateAnimation);
    }
}
