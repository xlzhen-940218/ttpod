package com.sds.android.sdk.lib.openudid;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.provider.Settings;
import com.sds.android.sdk.lib.util.LogUtils;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;

public class OpenUDIDManager implements ServiceConnection {

    private static String uuid = null;

    private static boolean initialized = false;

    private final Context context;

    private List<ResolveInfo> resolveInfos;

    private final SharedPreferences sharedPreferences;

    private final Random random = new Random();

    private Map<String, Integer> receivedOpenUDIDs = new HashMap<>();

    private OpenUDIDManager(Context context) {
        this.sharedPreferences = context.getSharedPreferences("openudid_prefs", 0);
        this.context = context;
    }

    @Override
    public void onServiceConnected(ComponentName componentName, IBinder binder) {
        String openUDID;
        try {
            Parcel data = Parcel.obtain();
            data.writeInt(this.random.nextInt());
            Parcel reply = Parcel.obtain();
            binder.transact(1, Parcel.obtain(), reply, 0);
            if (data.readInt() == reply.readInt() && (openUDID = reply.readString()) != null) {
                LogUtils.debug("OpenUDID", "Received " + openUDID);
                if (this.receivedOpenUDIDs.containsKey(openUDID)) {
                    this.receivedOpenUDIDs.put(openUDID, Integer.valueOf(this.receivedOpenUDIDs.get(openUDID).intValue() + 1));
                } else {
                    this.receivedOpenUDIDs.put(openUDID, 1);
                }
            }
        } catch (RemoteException e) {
            LogUtils.error("OpenUDID", "RemoteException: " + e.getMessage());
        }
        this.context.unbindService(this);
        startService();
    }

    @Override
    public void onServiceDisconnected(ComponentName componentName) {
    }

    private void storeOpenUDID() {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        edit.putString("openudid", uuid);
        edit.commit();
    }

    private void generateOpenUDID() {
        LogUtils.debug("OpenUDID", "Generating openUDID");
        uuid = Settings.Secure.getString(this.context.getContentResolver(), "android_id");
        if (uuid == null || uuid.equals("9774d56d682e549c") || uuid.length() < 15) {
            uuid = new BigInteger(64, new SecureRandom()).toString(16);
        }
    }

    private void startService() {
        if (this.resolveInfos.size() > 0) {
            LogUtils.debug("OpenUDID", "Trying service " + ((Object) this.resolveInfos.get(0).loadLabel(this.context.getPackageManager())));
            ServiceInfo serviceInfo = this.resolveInfos.get(0).serviceInfo;
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(serviceInfo.applicationInfo.packageName, serviceInfo.name));
            this.resolveInfos.remove(0);
            try {
                this.context.bindService(intent, this, Context.BIND_AUTO_CREATE);
                return;
            } catch (SecurityException e) {
                startService();
                return;
            }
        }
        getMostFrequentOpenUDID();
        if (uuid == null) {
            generateOpenUDID();
        }
        LogUtils.debug("OpenUDID", "OpenUDID: " + uuid);
        storeOpenUDID();
        initialized = true;
    }

    private void getMostFrequentOpenUDID() {
        if (!this.receivedOpenUDIDs.isEmpty()) {
            TreeMap<String, Integer> sortedUDIDs = new TreeMap<>(new ValueComparator());
            sortedUDIDs.putAll(this.receivedOpenUDIDs);
            uuid = sortedUDIDs.firstKey();
        }
    }

    public static String getOpenUDID() {
        if (!initialized) {
            LogUtils.error("OpenUDID", "Initialisation isn't done");
        }
        return uuid;
    }

    public static void sync(Context context) {
        OpenUDIDManager openUDIDManager = new OpenUDIDManager(context);
        uuid = openUDIDManager.sharedPreferences.getString("openudid", null);
        if (uuid == null) {
            openUDIDManager.resolveInfos = context.getPackageManager().queryIntentServices(new Intent("org.OpenUDID.GETUDID"), 0);
            LogUtils.debug("OpenUDID", openUDIDManager.resolveInfos.size() + " services matches OpenUDID");
            if (openUDIDManager.resolveInfos != null) {
                openUDIDManager.startService();
                return;
            }
            return;
        }
        LogUtils.debug("OpenUDID", "OpenUDID: " + uuid);
        initialized = true;
    }

    private class ValueComparator implements Comparator<String> {
        private ValueComparator() {
        }

        @Override
        public int compare(String key1, String key2) {
            if (OpenUDIDManager.this.receivedOpenUDIDs.get(key1).intValue() >= OpenUDIDManager.this.receivedOpenUDIDs.get(key2).intValue()) {
                if (OpenUDIDManager.this.receivedOpenUDIDs.get(key1) == OpenUDIDManager.this.receivedOpenUDIDs.get(key2)) {
                    return 0;
                }
                return -1;
            }
            return 1;
        }
    }
}
