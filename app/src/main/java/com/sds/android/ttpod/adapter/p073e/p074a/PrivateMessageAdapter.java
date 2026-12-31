package com.sds.android.ttpod.adapter.p073e.p074a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.sds.android.cloudapi.ttpod.data.PrivateMessageContent;
import com.sds.android.cloudapi.ttpod.data.TTPodUser;
import com.sds.android.cloudapi.ttpod.api.PrivateMessageAPI;
import com.sds.android.sdk.lib.request.BaseResult;
import com.sds.android.sdk.lib.request.Request;
import com.sds.android.sdk.lib.request.RequestCallback;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.component.emoticons.EmoticonConversionUtil;
import com.sds.android.ttpod.component.p085b.ActionItem;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.fragment.musiccircle.WrapUserPostListFragment;
import com.sds.android.ttpod.framework.p106a.ImageCacheUtils;
import com.sds.android.ttpod.utils.TimeUtils;
import com.sds.android.ttpod.widget.UserAvatarView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.sds.android.ttpod.adapter.e.a.d */
/* loaded from: classes.dex */
public class PrivateMessageAdapter extends BaseAdapter {

    /* renamed from: a */
    private Context context;

    /* renamed from: b */
    private TTPodUser ttPodUser;

    /* renamed from: c */
    private TTPodUser ttPodUser2;

    /* renamed from: d */
    private int stateValue;

    /* renamed from: e */
    private String text;

    /* renamed from: f */
    private List<PrivateMessageContent> privateMessageContentList = new ArrayList();

    /* renamed from: g */
    private List<PrivateMessageItem> privateMessageItemList = new ArrayList();

    /* renamed from: h */
    private WrapUserPostListFragment.ActionCallback43 interfaceC1704a;

    /* renamed from: a */
    public void setInterfaceC1704a(WrapUserPostListFragment.ActionCallback43 interfaceC1704a) {
        this.interfaceC1704a = interfaceC1704a;
    }

    public PrivateMessageAdapter(Context context, List<PrivateMessageContent> list, TTPodUser tTPodUser, TTPodUser tTPodUser2) {
        if (context == null || list == null || tTPodUser == null || tTPodUser2 == null) {
            throw new IllegalArgumentException("context,privateMessageContents,userCurrent,userReplyTo should not be null");
        }
        this.context = context;
        this.ttPodUser = tTPodUser2;
        this.ttPodUser2 = tTPodUser;
        refreshListData(list);
    }

    /* renamed from: a */
    public List<PrivateMessageItem> getPrivateMessageItemList(List<PrivateMessageContent> list) {
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        long j = -1;
        this.stateValue = -1;
        for (PrivateMessageContent privateMessageContent : list) {
            long computeValue = computeValue(privateMessageContent.getTimestamp());
            if (computeValue != j) {
                arrayList.add(new PrivateMessageItem(null, null, privateMessageContent.getTimestamp(), null, 0));
            } else {
                computeValue = j;
            }
            if (privateMessageContent.getSenderId() == this.ttPodUser2.getUserId()) {
                arrayList.add(new PrivateMessageItem(this.ttPodUser2, privateMessageContent.getPmId(), privateMessageContent.getTimestamp(), privateMessageContent.getMessage(), 2));
            } else if (privateMessageContent.getSenderId() == this.ttPodUser.getUserId()) {
                arrayList.add(new PrivateMessageItem(this.ttPodUser, privateMessageContent.getPmId(), privateMessageContent.getTimestamp(), privateMessageContent.getMessage(), 1));
            }
            if (this.stateValue < 0 && !StringUtils.isEmpty(privateMessageContent.getPmId()) && privateMessageContent.getPmId().equals(this.text)) {
                this.stateValue = arrayList.size();
            }
            j = computeValue;
        }
        if (this.stateValue < 0) {
            this.stateValue = arrayList.size();
        }
        return arrayList;
    }

    /* renamed from: b */
    public void refreshListData(List<PrivateMessageContent> list) {
        if (!list.isEmpty()) {
            this.privateMessageContentList.clear();
            this.privateMessageContentList.addAll(list);
            Collections.reverse(this.privateMessageContentList);
            this.text = this.privateMessageContentList.get(this.privateMessageContentList.size() - 1).getPmId();
            this.privateMessageItemList.clear();
            this.privateMessageItemList = getPrivateMessageItemList(this.privateMessageContentList);
            notifyDataSetChanged();
        }
    }

    /* renamed from: a */
    private static long computeValue(long j) {
        return (long) Math.ceil(j / 86400.0d);
    }

    /* renamed from: a */
    private void handleC0984c(ItemHolder c0984c, boolean z, boolean z2, boolean z3) {
        c0984c.viewHolder.view.setVisibility(z ? View.VISIBLE : View.GONE);
        c0984c.viewHolder2.view.setVisibility(z2 ? View.VISIBLE : View.GONE);
        c0984c.viewHolder22.view2.setVisibility(z3 ? View.VISIBLE : View.GONE);
    }

    /* renamed from: a */
    private void handleTextView2(TextView textView, long j) {
        textView.setText(TimeUtils.formatDateWithWeekday(j));
    }

    /* renamed from: b */
    private void handleTextView(TextView textView, long j) {
        textView.setText(TimeUtils.formatHourMinute(j));
    }

    /* renamed from: a */
    private void setupClickListeners2(TextView textView, PrivateMessageItem privateMessageItem) {
        CharSequence getSpannableString = EmoticonConversionUtil.getEmoticonConversionUtil().getSpannableString(this.context, privateMessageItem.getTextValue());
        if (getSpannableString == null) {
            getSpannableString = "";
        }
        textView.setText(getSpannableString);
        textView.setOnClickListener(new View$OnClickListenerC09781(privateMessageItem));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PrivateMessageAdapter.java */
    /* renamed from: com.sds.android.ttpod.adapter.e.a.d$1 */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC09781 implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ PrivateMessageItem privateMessageItem;

        View$OnClickListenerC09781(PrivateMessageItem privateMessageItem) {
            this.privateMessageItem = privateMessageItem;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PopupsUtils.getListDialog(PrivateMessageAdapter.this.context, new ActionItem[]{new ActionItem(1, 0, "删除")}, "私信", new ActionItem.ActionCallback() { // from class: com.sds.android.ttpod.adapter.e.a.d.1.1
                @Override // com.sds.android.ttpod.component.p085b.ActionItem.InterfaceC1135b
                /* renamed from: a */
                public void savePreferenceValue5(ActionItem actionItem, int i) {
                    if (actionItem.getStateValue() == 1) {
                        final Request<BaseResult> deletePrivateMessage = PrivateMessageAPI.deletePrivateMessage(PrivateMessageAdapter.this.ttPodUser2.getAccessToken(), View$OnClickListenerC09781.this.privateMessageItem.getText2());
                        deletePrivateMessage.executeAsync(new RequestCallback<BaseResult>() { // from class: com.sds.android.ttpod.adapter.e.a.d.1.1.1
                            @Override // com.sds.android.sdk.lib.request.RequestCallback
                            public void onRequestSuccess(BaseResult baseResult) {
                                int size = PrivateMessageAdapter.this.privateMessageItemList.size() - 1;
                                while (true) {
                                    if (size < 0) {
                                        break;
                                    } else if (((PrivateMessageItem) PrivateMessageAdapter.this.privateMessageItemList.get(size)).getText2().equals(View$OnClickListenerC09781.this.privateMessageItem.getText2())) {
                                        PrivateMessageAdapter.this.privateMessageItemList.remove(size);
                                        break;
                                    } else {
                                        size--;
                                    }
                                }
                                PrivateMessageAdapter.this.notifyDataSetChanged();
                            }

                            @Override // com.sds.android.sdk.lib.request.RequestCallback
                            public void onRequestFailure(BaseResult baseResult) {
                                PopupsUtils.showPopup2("删除失败");
                                //ErrorStatistic.m5232g(deletePrivateMessage.getFinalUri());
                            }
                        });
                    }
                }
            });
        }
    }

    /* renamed from: a */
    private void setupClickListeners(UserAvatarView userAvatarView, final TTPodUser tTPodUser) {
        userAvatarView.setVFlagVisible(tTPodUser.isVerified());
        ImageCacheUtils.displayImage(userAvatarView, tTPodUser.getAvatarUrl(), userAvatarView.getWidth(), userAvatarView.getHeight(), (int) R.drawable.img_avatar_default);
        userAvatarView.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.adapter.e.a.d.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PrivateMessageAdapter.this.interfaceC1704a.openTargetFragment2(tTPodUser);
            }
        });
    }

    /* renamed from: a */
    private void handleView(View view, PrivateMessageItem privateMessageItem, int i) {
        ItemHolder c0984c = (ItemHolder) view.getTag();
        if (privateMessageItem.getStateValue() == 0) {
            handleC0984c(c0984c, false, false, true);
            handleTextView2(c0984c.viewHolder22.textDate, privateMessageItem.getTimeMs());
        } else if (1 == privateMessageItem.getStateValue()) {
            handleC0984c(c0984c, true, false, false);
            handleTextView(c0984c.viewHolder.textTime, privateMessageItem.getTimeMs());
            setupClickListeners2(c0984c.viewHolder.textContent, privateMessageItem);
            setupClickListeners(c0984c.viewHolder.imageUserhead, privateMessageItem.getTtPodUser());
        } else if (2 == privateMessageItem.getStateValue()) {
            handleC0984c(c0984c, false, true, false);
            handleTextView(c0984c.viewHolder2.textTime, privateMessageItem.getTimeMs());
            setupClickListeners2(c0984c.viewHolder2.textContent, privateMessageItem);
            setupClickListeners(c0984c.viewHolder2.imageUserhead, privateMessageItem.getTtPodUser());
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.privateMessageItemList.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.privateMessageItemList.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = View.inflate(this.context, R.layout.musiccircle_chatting_item, null);
            view.setTag(new ItemHolder(view));
        }
        handleView(view, this.privateMessageItemList.get(i), i);
        return view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PrivateMessageAdapter.java */
    /* renamed from: com.sds.android.ttpod.adapter.e.a.d$c */
    /* loaded from: classes.dex */
    public class ItemHolder {

        /* renamed from: b */
        private ViewHolder viewHolder;

        /* renamed from: c */
        private ViewHolder viewHolder2;

        /* renamed from: d */
        private ViewHolder2 viewHolder22;

        public ItemHolder(View view) {
            this.viewHolder = new ViewHolder(view.findViewById(R.id.chatting_left));
            this.viewHolder2 = new ViewHolder(view.findViewById(R.id.chatting_right));
            this.viewHolder22 = new ViewHolder2(view.findViewById(R.id.chatting_middle));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PrivateMessageAdapter.java */
    /* renamed from: com.sds.android.ttpod.adapter.e.a.d$a */
    /* loaded from: classes.dex */
    public class ViewHolder {

        /* renamed from: b */
        private View view;

        /* renamed from: c */
        private UserAvatarView imageUserhead;

        /* renamed from: d */
        private TextView textContent;

        /* renamed from: e */
        private TextView textTime;

        public ViewHolder(View view) {
            this.view = view;
            this.imageUserhead = (UserAvatarView) view.findViewById(R.id.image_userhead);
            this.textContent = (TextView) view.findViewById(R.id.text_content);
            this.textTime = (TextView) view.findViewById(R.id.text_time);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PrivateMessageAdapter.java */
    /* renamed from: com.sds.android.ttpod.adapter.e.a.d$b */
    /* loaded from: classes.dex */
    public class ViewHolder2 {

        /* renamed from: b */
        private View view2;

        /* renamed from: c */
        private TextView textDate;

        public ViewHolder2(View view) {
            this.view2 = view;
            this.textDate = (TextView) view.findViewById(R.id.text_date);
        }
    }
}
