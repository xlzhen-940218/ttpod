package com.sds.android.ttpod.component.p087d.p088a;

import android.content.Context;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.sds.android.sdk.lib.p059a.HttpRequest;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.component.p085b.ActionItem;
import com.sds.android.ttpod.framework.p106a.ListUtils;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import java.util.List;

/* renamed from: com.sds.android.ttpod.component.d.a.k */
/* loaded from: classes.dex */
public class NoCopyrightDialog extends ListDialog<ActionItem> {

    /* renamed from: a */
    private TextView tvDialogNotification;

    /* renamed from: b */
    private TextView unicomFlowMessage;

    public NoCopyrightDialog(Context context, List<ActionItem> list, MediaItem mediaItem) {
        super(context, (ActionItem[]) list.toArray(new ActionItem[0]), (int) R.string.cancel, (OnClickListener<? extends ListDialog>) null);
        setTitle(mediaItem.getTitle());
        if (!ListUtils.isEmpty(list)) {
            this.tvDialogNotification.setText(R.string.search_notification_no_copyright);
            handleContext(context);
        } else {
            this.tvDialogNotification.setText(R.string.search_notification_no_resource);
        }
        setMiddleButton(R.string.cancel, new OnClickListener() { // from class: com.sds.android.ttpod.component.d.a.k.1
            @Override // com.sds.android.ttpod.common.p082a.BaseDialog.InterfaceC1064a
            /* renamed from: a */
            public void onClick(Object obj) {
                //new SUserEvent("PAGE_CLICK", SAction.ACTION_CLICK_CANCEL_COPYRIGHT_DIALOG.getValue(), SPage.PAGE_DIALOG_COPYRIGHT.getValue()).post();
            }
        });
    }

    @Override // com.sds.android.ttpod.common.p082a.BaseDialog
    /* renamed from: d */
    protected View createNotificationView() {
        View inflate = getLayoutInflater().inflate(R.layout.dialog_copyright_notification_title, (ViewGroup) null);
        this.tvDialogNotification = (TextView) inflate.findViewById(R.id.tv_dialog_notification);
        this.unicomFlowMessage = (TextView) inflate.findViewById(R.id.unicom_flow_message);
        return inflate;
    }

    /* renamed from: b */
    private void handleContext(Context context) {
        if (HttpRequest.isProxy()) {
            String string = context.getString(R.string.unicom_flow_search_prefix);
            String string2 = context.getString(R.string.unicom_flow_search_suffix);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) string);
            spannableStringBuilder.append((CharSequence) Html.fromHtml("<font color=#f20d0d>" + string2 + "</font>"));
            spannableStringBuilder.append((CharSequence) "。");
            this.unicomFlowMessage.setText(spannableStringBuilder);
            this.unicomFlowMessage.setVisibility(View.VISIBLE);
        }
    }
}
