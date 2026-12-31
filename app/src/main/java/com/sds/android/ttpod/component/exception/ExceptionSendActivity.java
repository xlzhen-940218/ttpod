package com.sds.android.ttpod.component.exception;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import com.sds.android.sdk.core.p058b.ExceptionReporter;

import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.p082a.BaseDialog;
import com.sds.android.ttpod.component.p087d.p088a.MessageDialog;
import com.sds.android.ttpod.framework.base.BaseActivity;
import com.sds.android.ttpod.framework.storage.environment.Preferences;


/* loaded from: classes.dex */
public class ExceptionSendActivity extends BaseActivity {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.framework.base.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        requestWindowFeature(1);
        super.onCreate(bundle);
        CharSequence subjectCs = getIntent() != null ? getIntent().getCharSequenceExtra("android.intent.extra.SUBJECT") : null;
        CharSequence textCs = getIntent() != null ? getIntent().getCharSequenceExtra("android.intent.extra.TEXT") : null;
        if (subjectCs == null && textCs == null) {
            finish();
            return;
        }
        String obj = subjectCs != null ? subjectCs.toString() : "";
        String obj2 = textCs != null ? textCs.toString() : "";
        String m8478c = StringUtils.isEmpty(EnvironmentUtils.DeviceConfig.getDeviceId()) ? EnvironmentUtils.DeviceConfig.getMacAddress() : EnvironmentUtils.DeviceConfig.getDeviceId();
        StringBuilder sb = new StringBuilder();
        sb.append("clientId:").append(Preferences.getPushClientId()).append("\r\n").append("imei:")
                .append(m8478c).append("\r\n").append(obj2);
        ExceptionReporter.reportException(obj, sb.toString(), new ExceptionReporter.ReportCallback() {
            @Override
            public void onReportFinished(boolean success) {
            }
        });
        try {
            MessageDialog messageDialog = new MessageDialog(this, (int) R.string.exception_content, (BaseDialog.OnClickListener<MessageDialog>) null, (BaseDialog.OnClickListener<MessageDialog>) null);
            messageDialog.setTitle(R.string.exception);
            messageDialog.setOKCancelButton(R.string.send, new BaseDialog.OnClickListener<MessageDialog>() { // from class: com.sds.android.ttpod.component.exception.ExceptionSendActivity.2
                @Override // com.sds.android.ttpod.common.p082a.BaseDialog.InterfaceC1064a
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void onClick(MessageDialog messageDialog2) {
                    ExceptionSendActivity.this.finish();
                }
            }, R.string.cancel, new BaseDialog.OnClickListener() { // from class: com.sds.android.ttpod.component.exception.ExceptionSendActivity.3
                @Override // com.sds.android.ttpod.common.p082a.BaseDialog.InterfaceC1064a
                /* renamed from: a */
                public void onClick(Object obj3) {
                    ExceptionSendActivity.this.finish();
                }
            });
            messageDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.sds.android.ttpod.component.exception.ExceptionSendActivity.4
                @Override // android.content.DialogInterface.OnKeyListener
                public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    if (i == 4) {
                        ExceptionSendActivity.this.finish();
                        return false;
                    }
                    return false;
                }
            });
            messageDialog.show();
            //ErrorStatistic.m5245a();
            //new //SSystemEvent("SYS_EXCEPTION", "crash").append("origin", "error").post();
        } catch (Exception e) {
            e.printStackTrace();
            finish();
        }
    }
}
