package com.sds.android.ttpod.adapter.p073e.p074a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.sds.android.cloudapi.ttpod.data.PrivateMessageOverView;
import com.sds.android.cloudapi.ttpod.data.TTPodUser;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.adapter.BaseListAdapter;
import com.sds.android.ttpod.component.emoticons.EmoticonConversionUtil;
import com.sds.android.ttpod.framework.p106a.ImageCacheUtils;
import com.sds.android.ttpod.utils.TimeUtils;
import com.sds.android.ttpod.widget.UserAvatarView;
import java.util.List;

/* renamed from: com.sds.android.ttpod.adapter.e.a.b */
/* loaded from: classes.dex */
public class MessageEntryAdapter extends BaseListAdapter<PrivateMessageOverView> {
    public MessageEntryAdapter(Context context, List<PrivateMessageOverView> list) {
        super(context, list);
    }

    @Override // com.sds.android.ttpod.adapter.BaseListAdapter
    /* renamed from: a */
    protected View getConvertView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View inflate = layoutInflater.inflate(R.layout.musiccircle_private_message_item, (ViewGroup) null, false);
        inflate.setTag(new ViewHolder2(inflate));
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.adapter.BaseListAdapter
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void buildDataUI(View view, PrivateMessageOverView privateMessageOverView, int i) {
        ViewHolder2 c0974a = (ViewHolder2) view.getTag();
        TTPodUser user = privateMessageOverView.getUser();
        if (user == null) {
            return;
        }
        ImageCacheUtils.displayImage(c0974a.imageAvatar2, user.getAvatarUrl(), c0974a.imageAvatar2.getWidth(), c0974a.imageAvatar2.getHeight(), (int) R.drawable.img_avatar_default);
        c0974a.imageAvatar2.setVFlagVisible(user.isVerified());
        c0974a.artistName.setText(user.getNickName());
        c0974a.textDatetime.setText(TimeUtils.formatDateWithWeekday(privateMessageOverView.getLastModified()));
        CharSequence getSpannableString = EmoticonConversionUtil.getEmoticonConversionUtil().getSpannableString(getContext(), privateMessageOverView.getLastMsg());
        if (getSpannableString == null) {
            getSpannableString = "";
        }
        c0974a.textMessage.setText(getSpannableString);
        int unreadCount = privateMessageOverView.getUnreadCount();
        if (unreadCount > 0) {
            c0974a.textCount.setVisibility(View.VISIBLE);
            c0974a.textCount.setText(Integer.toString(unreadCount));
        } else {
            c0974a.textCount.setVisibility(View.GONE);
        }
        c0974a.imageAvatar2.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.adapter.e.a.b.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessageEntryAdapter.java */
    /* renamed from: com.sds.android.ttpod.adapter.e.a.b$a */
    /* loaded from: classes.dex */
    public class ViewHolder2 {

        /* renamed from: b */
        private UserAvatarView imageAvatar2;

        /* renamed from: c */
        private TextView textCount;

        /* renamed from: d */
        private TextView artistName;

        /* renamed from: e */
        private TextView textDatetime;

        /* renamed from: f */
        private TextView textMessage;

        public ViewHolder2(View view) {
            this.imageAvatar2 = (UserAvatarView) view.findViewById(R.id.image_avatar);
            this.textCount = (TextView) view.findViewById(R.id.text_count);
            this.artistName = (TextView) view.findViewById(R.id.artist_name);
            this.textDatetime = (TextView) view.findViewById(R.id.text_datetime);
            this.textMessage = (TextView) view.findViewById(R.id.text_message);
        }
    }
}
