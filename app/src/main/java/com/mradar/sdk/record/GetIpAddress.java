package com.mradar.sdk.record;

import android.content.Context;
import android.os.AsyncTask;
import java.net.InetAddress;
import java.net.UnknownHostException;

/* renamed from: com.mradar.sdk.record.d */
/* loaded from: classes.dex */
public class GetIpAddress extends AsyncTask<Void, Void, Void> {

    /* renamed from: a */
    private Context context;

    /* renamed from: b */
    private String text = "";

    public GetIpAddress(Context context) {
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a */
    public Void doInBackground(Void... voidArr) {
        try {
            this.text = InetAddress.getByName(MRadarSdk.host).getHostAddress();
            return null;
        } catch (UnknownHostException e) {
            e.printStackTrace();
            this.text = "";
            return null;
        } catch (Exception e2) {
            this.text = "";
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a */
    public void onPostExecute(Void r3) {
        super.onPostExecute(r3);
        DoresoUtils.loadPreferenceValue(this.context, this.text);
    }
}