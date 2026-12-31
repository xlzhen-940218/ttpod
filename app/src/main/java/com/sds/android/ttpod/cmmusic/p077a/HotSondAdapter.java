package com.sds.android.ttpod.cmmusic.p077a;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.sds.android.sdk.lib.p065e.TaskScheduler;
import com.sds.android.sdk.lib.util.StringUtils;

import com.sds.android.ttpod.R;
import com.sds.android.ttpod.cmmusic.p079c.CaiLingFuctionOpenAndCancel;
import com.sds.android.ttpod.cmmusic.p079c.GetPreListen;
import com.sds.android.ttpod.cmmusic.p079c.ListenOrderInfo;
import com.sds.android.ttpod.cmmusic.p080d.CmmusicStatistic;
import com.sds.android.ttpod.cmmusic.p081e.BaseDeviceGetInfo;
import com.sds.android.ttpod.cmmusic.p081e.CustomProgressDialog;
import com.sds.android.ttpod.cmmusic.p081e.GetDeviceInfo;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.p106a.MediaItemUtils;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.mediastore.MediaStorage;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.sds.android.ttpod.cmmusic.a.a */
/* loaded from: classes.dex */
public class HotSondAdapter extends BaseAdapter implements View.OnClickListener {

    /* renamed from: g */
    private static WeakReference<HotSondAdapter> hotSondAdapterRef;

    /* renamed from: h */
    private static LayoutInflater layoutInflater = null;

    /* renamed from: c */
    private Context context;

    /* renamed from: d */
    private ArrayList<HashMap<String, String>> stringList;

    /* renamed from: j */
    private String text;

    /* renamed from: l */
    private Dialog dialog;

    /* renamed from: m */
    private String text2;

    /* renamed from: a */
    private BackgroundTask backgroundTask = null;

    /* renamed from: b */
    private CustomProgressDialog customProgressDialog = null;

    /* renamed from: e */
    private HashMap<String, String> stringMap = new HashMap<>();

    /* renamed from: f */
    private BaseDeviceGetInfo baseDeviceGetInfo = GetDeviceInfo.getBaseDeviceGetInfo();

    /* renamed from: i */
    private int stateValue = -1;

    /* renamed from: k */
    private Handler handler = new Handler(Looper.getMainLooper());

    /* renamed from: n */
    private Handler handler2 = new Handler() { // from class: com.sds.android.ttpod.cmmusic.a.a.5
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                switch (message.what) {
                    case 1:
                        HotSondAdapter.this.baseDeviceGetInfo = (BaseDeviceGetInfo) message.obj;
                        HotSondAdapter.this.dialog = new Dialog(HotSondAdapter.this.context, R.style.DialogStyle);
                        HotSondAdapter.this.dialog.setContentView(HotSondAdapter.this.bindViews2());
                        HotSondAdapter.this.dialog.show();
                        break;
                    case 6:
                        HashMap hashMap = (HashMap) message.obj;
                        HotSondAdapter.this.updateContent((String) hashMap.get("cailing_id"), (String) hashMap.get("resource_name"), (String) hashMap.get("resource_songer"));
                        break;
                    case 7:
                        Toast.makeText(HotSondAdapter.this.context, HotSondAdapter.this.context.getString(R.string.notcmcccard), Toast.LENGTH_SHORT).show();
                        break;
                    case 8:
                        Toast.makeText(HotSondAdapter.this.context, ((BaseDeviceGetInfo) message.obj).getText9(), Toast.LENGTH_SHORT).show();
                        break;
                    case 9:
                        HotSondAdapter.this.dialog = new Dialog(HotSondAdapter.this.context, R.style.DialogStyle);
                        HotSondAdapter.this.dialog.setContentView(HotSondAdapter.this.bindViews((BaseDeviceGetInfo) message.obj));
                        HotSondAdapter.this.dialog.show();
                        break;
                    case 12:
                        Toast.makeText(HotSondAdapter.this.context, HotSondAdapter.this.context.getString(R.string.networkinstable), Toast.LENGTH_SHORT).show();
                        break;
                    case 13:
                        BaseDeviceGetInfo baseDeviceGetInfo = (BaseDeviceGetInfo) message.obj;
                        if (baseDeviceGetInfo != null) {
                            if (baseDeviceGetInfo.getText9() != null) {
                                Toast.makeText(HotSondAdapter.this.context, baseDeviceGetInfo.getText9(), Toast.LENGTH_SHORT).show();
                                break;
                            } else {
                                Toast.makeText(HotSondAdapter.this.context, HotSondAdapter.this.context.getString(R.string.openfuctionfailure), Toast.LENGTH_SHORT).show();
                                break;
                            }
                        }
                        break;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };

    public HotSondAdapter(Context context, ArrayList<HashMap<String, String>> arrayList, String str) {
        this.context = context;
        this.stringList = arrayList;
        this.text = str;
        layoutInflater = (LayoutInflater) this.context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (this.stringList == null) {
            return 0;
        }
        return this.stringList.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        if (this.stringList == null) {
            return null;
        }
        return this.stringList.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(final int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = layoutInflater.inflate(R.layout.cmmusic_list_row, (ViewGroup) null);
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.list_item_play);
        Button button = (Button) view.findViewById(R.id.btn_soundplay);
        ImageView imageView = (ImageView) view.findViewById(R.id.image_paying);
        HashMap<String, String> hashMap = this.stringList.get(i);
        ((TextView) view.findViewById(R.id.text_resource_name)).setText(hashMap.get("resource_name"));
        ((TextView) view.findViewById(R.id.text_resource_songer)).setText(hashMap.get("resource_songer"));
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.cmmusic.a.a.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                HotSondAdapter.handleHotSondAdapter(HotSondAdapter.this);
                HotSondAdapter.this.stateValue = i;
                HotSondAdapter.this.handleFinal((HashMap) HotSondAdapter.this.stringList.get(i));
            }
        });
        ((Button) view.findViewById(R.id.btn_soundbuy)).setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.cmmusic.a.a.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                HotSondAdapter.this.updateContent3(i);
            }
        });
        if (this.stateValue == i) {
            view.setBackgroundColor(Color.parseColor("#EAF4F6"));
            imageView.setVisibility(View.VISIBLE);
            button.setBackgroundResource(R.drawable.cmmusic_shiting_ing);
            linearLayout.setTag(this.text);
        } else {
            view.setBackgroundColor(-1);
            imageView.setVisibility(View.INVISIBLE);
            button.setBackgroundResource(R.drawable.cmmusic_shiting);
        }
        return view;
    }

    /* renamed from: a */
    public void refreshListData(boolean z) {
        if (!z) {
            this.stateValue = -1;
        }
        notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void handleFinal(final HashMap<String, String> hashMap) {
        CmmusicStatistic.updateContent9(this.text, hashMap.get("resource_name"));
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.cmmusic.a.a.3
            @Override // java.lang.Runnable
            public void run() {
                BaseDeviceGetInfo getBaseDeviceGetInfo = GetPreListen.getBaseDeviceGetInfo((String) hashMap.get("cailing_id"));
                if (HotSondAdapter.this.handler2 != null && HotSondAdapter.this.handler != null) {
                    if (getBaseDeviceGetInfo.getText11() != null) {
                        HotSondAdapter.this.updateContent2(getBaseDeviceGetInfo.getText11(), (String) hashMap.get("resource_name"), (String) hashMap.get("resource_songer"));
                    } else if (StringUtils.equals(getBaseDeviceGetInfo.getText8(), "999011")) {
                        Message message = new Message();
                        message.what = 7;
                        HotSondAdapter.this.handler2.sendMessage(message);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void updateContent2(final String str, final String str2, final String str3) {
        this.handler.post(new Runnable() { // from class: com.sds.android.ttpod.cmmusic.a.a.4
            @Override // java.lang.Runnable
            public void run() {
                ArrayList arrayList = new ArrayList();
                if (!StringUtils.isEmpty(str)) {
                    arrayList.add(MediaItemUtils.createStreamMediaItem(str, str2, str3, 0));
                    HotSondAdapter.this.requestSyncNetTemporaryGroup(arrayList, 0);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean requestSyncNetTemporaryGroup(List<MediaItem> list, int i) {
        if (list == null || list.size() <= 0) {
            return false;
        }
        if (i >= list.size()) {
            i = 0;
        }
        CommandCenter.getInstance().execute(new Command(CommandID.SYNC_NET_TEMPORARY_GROUP, list));
        CommandCenter.getInstance().execute(new Command(CommandID.PLAY_GROUP, MediaStorage.GROUP_ID_ONLINE_TEMPORARY, list.get(i)));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void updateContent3(int i) {
        this.stringMap = this.stringList.get(i);
        CmmusicStatistic.updateContent6(this.text, this.stringMap.get("resource_name"));
        try {
            this.backgroundTask = new BackgroundTask();
            this.backgroundTask.execute(new Integer[0]);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public View bindViews2() {
        View inflate = View.inflate(this.context, R.layout.cmmusic_open_cailing_fuction_activity, null);
        inflate.findViewById(R.id.btn_cancel_opencailing).setOnClickListener(this);
        inflate.findViewById(R.id.btn_confirm_opencailing).setOnClickListener(this);
        ((TextView) inflate.findViewById(R.id.text_coloropenprice)).setText(this.context.getString(R.string.cailingopenorder) + "5" + this.context.getString(R.string.opencailingprice));
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public View bindViews(BaseDeviceGetInfo baseDeviceGetInfo) {
        View inflate = View.inflate(this.context, R.layout.cmmusic_listen_order_check_activity, null);
        TextView textView = (TextView) inflate.findViewById(R.id.text_songname_orderpage);
        TextView textView2 = (TextView) inflate.findViewById(R.id.text_singername_orderpage);
        TextView textView3 = (TextView) inflate.findViewById(R.id.text_price_orderpage);
        TextView textView4 = (TextView) inflate.findViewById(R.id.text_invaliddate_orderpage);
        textView.setText(((Object) textView.getText()) + baseDeviceGetInfo.getText14());
        textView2.setText(((Object) textView2.getText()) + baseDeviceGetInfo.getText15());
        textView3.setText(((Object) textView3.getText()) + String.valueOf(Integer.valueOf(baseDeviceGetInfo.getText13()).intValue() / 100) + this.context.getString(R.string.price));
        textView4.setText(((Object) textView4.getText()) + baseDeviceGetInfo.getText12());
        inflate.findViewById(R.id.btn_cancel_orderpage).setOnClickListener(this);
        inflate.findViewById(R.id.btn_submit_orderpage).setOnClickListener(this);
        this.text2 = baseDeviceGetInfo.getText10();
        return inflate;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (R.id.btn_cancel_opencailing == id) {
            this.dialog.dismiss();
        } else if (R.id.btn_confirm_opencailing == id) {
            TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.cmmusic.a.a.6
                @Override // java.lang.Runnable
                public void run() {
                    BaseDeviceGetInfo getBaseDeviceGetInfo3 = CaiLingFuctionOpenAndCancel.getBaseDeviceGetInfo3();
                    if (HotSondAdapter.this.handler2 != null) {
                        Message message = new Message();
                        message.obj = getBaseDeviceGetInfo3;
                        message.what = 13;
                        HotSondAdapter.this.handler2.sendMessage(message);
                    }
                }
            });
            this.dialog.dismiss();
        } else if (R.id.btn_cancel_orderpage == id) {
            this.dialog.dismiss();
        } else if (R.id.btn_submit_orderpage == id) {
            TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.cmmusic.a.a.7
                @Override // java.lang.Runnable
                public void run() {
                    BaseDeviceGetInfo getBaseDeviceGetInfo = GetDeviceInfo.getBaseDeviceGetInfo();
                    getBaseDeviceGetInfo.setText10(HotSondAdapter.this.text2);
                    BaseDeviceGetInfo getBaseDeviceGetInfo2 = ListenOrderInfo.getBaseDeviceGetInfo2(getBaseDeviceGetInfo);
                    if (HotSondAdapter.this.handler2 != null) {
                        Message message = new Message();
                        message.what = 13;
                        message.obj = getBaseDeviceGetInfo2;
                        HotSondAdapter.this.handler2.sendMessage(message);
                    }
                }
            });
            this.dialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void performAction() {
        if (this.customProgressDialog == null) {
            this.customProgressDialog = CustomProgressDialog.getCustomProgressDialog2(this.context);
            this.customProgressDialog.getCustomProgressDialog(this.context.getResources().getString(R.string.loding));
        }
        this.customProgressDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void dismissPopup() {
        if (this.customProgressDialog != null) {
            this.customProgressDialog.dismiss();
            this.customProgressDialog = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void updateContent(final String str, final String str2, final String str3) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.cmmusic.a.a.8
            @Override // java.lang.Runnable
            public void run() {
                BaseDeviceGetInfo getBaseDeviceGetInfo = ListenOrderInfo.getBaseDeviceGetInfo(str, str2, str3);
                if (HotSondAdapter.this.handler2 != null) {
                    Message message = new Message();
                    message.obj = getBaseDeviceGetInfo;
                    message.what = 9;
                    HotSondAdapter.this.handler2.sendMessage(message);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public static void handleHotSondAdapter(HotSondAdapter hotSondAdapter) {
        if (hotSondAdapterRef != null && hotSondAdapterRef.get() != null) {
            hotSondAdapterRef.get().refreshListData(false);
        }
        hotSondAdapter.refreshListData(true);
        hotSondAdapterRef = new WeakReference<>(hotSondAdapter);
    }

    /* compiled from: HotSondAdapter.java */
    /* renamed from: com.sds.android.ttpod.cmmusic.a.a$a */
    /* loaded from: classes.dex */
    public class BackgroundTask extends AsyncTask<Integer, String, Integer> {
        public BackgroundTask() {
        }

        @Override // android.os.AsyncTask
        protected void onCancelled() {
            HotSondAdapter.this.dismissPopup();
            super.onCancelled();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: a */
        public Integer doInBackground(Integer... numArr) {
            try {
                BaseDeviceGetInfo getBaseDeviceGetInfo = CaiLingFuctionOpenAndCancel.getBaseDeviceGetInfo();
                if (getBaseDeviceGetInfo.getText8() == null) {
                    Message message = new Message();
                    message.what = 12;
                    HotSondAdapter.this.handler2.sendMessage(message);
                } else {
                    Message message2 = new Message();
                    if (getBaseDeviceGetInfo.getText8().equals("100100") || getBaseDeviceGetInfo.getText8().equals("999011")) {
                        message2.obj = getBaseDeviceGetInfo;
                        message2.what = 1;
                    } else if (getBaseDeviceGetInfo.getText8().equals("000000")) {
                        message2.obj = HotSondAdapter.this.stringMap;
                        message2.what = 6;
                    } else if (getBaseDeviceGetInfo.getText8().equals("999011")) {
                        message2.what = 7;
                    } else if (getBaseDeviceGetInfo.getText8().equals("999003")) {
                        message2.what = 7;
                    } else {
                        message2.obj = getBaseDeviceGetInfo;
                        message2.what = 8;
                    }
                    HotSondAdapter.this.handler2.sendMessage(message2);
                }
            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(HotSondAdapter.this.context, HotSondAdapter.this.context.getResources().getString(R.string.networkinstable), Toast.LENGTH_SHORT).show();
            }
            return null;
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            HotSondAdapter.this.performAction();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: a */
        public void onPostExecute(Integer num) {
            HotSondAdapter.this.dismissPopup();
        }
    }
}
