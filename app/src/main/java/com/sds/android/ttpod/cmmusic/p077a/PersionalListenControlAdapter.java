package com.sds.android.ttpod.cmmusic.p077a;

import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.sds.android.sdk.lib.p065e.TaskScheduler;

import com.sds.android.ttpod.R;
import com.sds.android.ttpod.cmmusic.p079c.SettingUserListenDefaultAndDelete;
import com.sds.android.ttpod.cmmusic.p080d.CmmusicStatistic;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: com.sds.android.ttpod.cmmusic.a.c */
/* loaded from: classes.dex */
public class PersionalListenControlAdapter extends BaseAdapter implements View.OnClickListener {

    /* renamed from: a */
    private ArrayList<HashMap<String, String>> stringList;

    /* renamed from: b */
    private Context context;

    /* renamed from: c */
    private LayoutInflater layoutInflater;

    /* renamed from: e */
    private String text;

    /* renamed from: f */
    private Dialog dialog;

    /* renamed from: g */
    private String text2;

    /* renamed from: d */
    private int stateValue = -1;

    /* renamed from: h */
    private Handler handler = new Handler() { // from class: com.sds.android.ttpod.cmmusic.a.c.3
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    String str = (String) message.obj;
                    if (str != null) {
                        Toast.makeText(PersionalListenControlAdapter.this.context, str, Toast.LENGTH_SHORT).show();
                        return;
                    } else {
                        Toast.makeText(PersionalListenControlAdapter.this.context, PersionalListenControlAdapter.this.context.getString(R.string.networkinstable), Toast.LENGTH_SHORT).show();
                        return;
                    }
                default:
                    return;
            }
        }
    };

    public PersionalListenControlAdapter(Context context, ArrayList<HashMap<String, String>> arrayList) {
        this.layoutInflater = null;
        this.context = context;
        this.stringList = arrayList;
        this.layoutInflater = (LayoutInflater) this.context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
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
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.layoutInflater.inflate(R.layout.cmmusic_persional_list_row, (ViewGroup) null);
        }
        ImageView imageView = (ImageView) view.findViewById(R.id.img_persionlistdefault);
        final HashMap<String, String> hashMap = this.stringList.get(i);
        ((TextView) view.findViewById(R.id.text_persionlistsongname)).setText(hashMap.get("resource_name"));
        ((TextView) view.findViewById(R.id.text_persionlistsonger)).setText(hashMap.get("resource_songer"));
        ((TextView) view.findViewById(R.id.text_timeout)).setText(this.context.getString(R.string.timeout) + ((Object) hashMap.get("time_out").subSequence(0, 10)));
        ((Button) view.findViewById(R.id.btn_set_default)).setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.cmmusic.a.c.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                PersionalListenControlAdapter.this.dialog = new Dialog(PersionalListenControlAdapter.this.context, R.style.DialogStyle);
                PersionalListenControlAdapter.this.dialog.setContentView(PersionalListenControlAdapter.this.bindViews(hashMap));
                PersionalListenControlAdapter.this.dialog.show();
            }
        });
        if (this.stateValue == i) {
            view.setBackgroundColor(this.context.getResources().getColor(R.color.listitem_touch_down));
            imageView.setImageResource(R.drawable.cmmusic_default_true);
        } else {
            view.setBackgroundColor(0);
            imageView.setImageResource(R.drawable.cmmusic_default_false);
        }
        return view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public View bindViews(HashMap<String, String> hashMap) {
        View inflate = View.inflate(this.context, R.layout.cmmusic_set_default_or_delete_listen_activity, null);
        inflate.findViewById(R.id.btn_setdefault_cancel).setOnClickListener(this);
        inflate.findViewById(R.id.btn_setdefault_submit).setOnClickListener(this);
        this.text2 = hashMap.get("resource_name");
        this.text = hashMap.get("cailing_id");
        String string = this.context.getResources().getString(R.string.setdefaultconfirm);
        ((TextView) inflate.findViewById(R.id.text_prompt_setdefaultpage)).setText(string + this.text2 + this.context.getResources().getString(R.string.setdefaultorder));
        return inflate;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (R.id.btn_setdefault_cancel == id) {
            this.dialog.dismiss();
        } else if (R.id.btn_setdefault_submit == id) {
            CmmusicStatistic.updateContent4(this.text2);
            TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.cmmusic.a.c.2
                @Override // java.lang.Runnable
                public void run() {
                    String buildText = SettingUserListenDefaultAndDelete.buildText(PersionalListenControlAdapter.this.text);
                    if (PersionalListenControlAdapter.this.handler != null) {
                        Message message = new Message();
                        message.what = 1;
                        message.obj = buildText;
                        PersionalListenControlAdapter.this.handler.sendMessage(message);
                    }
                }
            });
            this.dialog.dismiss();
        }
    }
}
