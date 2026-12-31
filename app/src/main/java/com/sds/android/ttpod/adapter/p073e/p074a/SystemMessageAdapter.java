package com.sds.android.ttpod.adapter.p073e.p074a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.sds.android.cloudapi.ttpod.data.SystemNotice;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.adapter.BaseListAdapter;
import com.sds.android.ttpod.framework.p106a.ImageCacheUtils;
import com.sds.android.ttpod.utils.TimeUtils;
import java.util.List;

/* renamed from: com.sds.android.ttpod.adapter.e.a.f */
/* loaded from: classes.dex */
public class SystemMessageAdapter extends BaseListAdapter<SystemNotice> {
    public SystemMessageAdapter(Context context, List<SystemNotice> list) {
        super(context, list);
    }

    @Override // com.sds.android.ttpod.adapter.BaseListAdapter
    /* renamed from: a */
    protected View getConvertView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View inflate = layoutInflater.inflate(R.layout.musiccircle_system_message_item, (ViewGroup) null, false);
        inflate.setTag(new ViewHolder4(inflate));
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.adapter.BaseListAdapter
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void buildDataUI(View view, SystemNotice systemNotice, int i) {
        ViewHolder4 c0985a = (ViewHolder4) view.getTag();
        c0985a.messageTime.setText(TimeUtils.formatDateWithWeekday(systemNotice.getTimeStamp()));
        c0985a.messageTitle.setText(systemNotice.getTitle());
        c0985a.messageContent.setText(systemNotice.getMessage());
        ImageCacheUtils.displayImage(c0985a.messagePic, systemNotice.getPicture(), c0985a.messagePic.getWidth(), c0985a.messagePic.getHeight(), (int) R.drawable.img_avatar_default);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SystemMessageAdapter.java */
    /* renamed from: com.sds.android.ttpod.adapter.e.a.f$a */
    /* loaded from: classes.dex */
    public class ViewHolder4 {

        /* renamed from: b */
        private TextView messageTime;

        /* renamed from: c */
        private TextView messageTitle;

        /* renamed from: d */
        private TextView messageContent;

        /* renamed from: e */
        private ImageView messagePic;

        public ViewHolder4(View view) {
            this.messageTime = (TextView) view.findViewById(R.id.message_time);
            this.messageTitle = (TextView) view.findViewById(R.id.message_title);
            this.messageContent = (TextView) view.findViewById(R.id.message_content);
            this.messagePic = (ImageView) view.findViewById(R.id.message_pic);
        }
    }
}
