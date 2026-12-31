package com.sds.android.ttpod.activities.musiccircle.shake;

import android.content.Context;

import com.baidu.location.BDLocation;
import com.baidu.location.BDLocationListener;
import com.baidu.location.LocationClient;
import com.baidu.location.LocationClientOption;
import com.sds.android.sdk.lib.util.LogUtils;

/* renamed from: com.sds.android.ttpod.activities.musiccircle.shake.a */
/* loaded from: classes.dex */
public final class BDLBSManager {

    /* renamed from: a */
    private LocationClient locationClient;

    /* renamed from: b */
    private BDLocationListener bdLocationListener = new ItemHolder();

    /* renamed from: c */
    private BDLocation bdLocation;

    public BDLBSManager(Context context) throws Exception {
        this.locationClient = new LocationClient(context.getApplicationContext());
        LocationClientOption locationClientOption = new LocationClientOption();
        locationClientOption.setOpenGps(true);
        locationClientOption.setCoorType("gcj02");
        locationClientOption.setScanSpan(2000);
        this.locationClient.setLocOption(locationClientOption);
    }

    /* compiled from: BDLBSManager.java */
    /* renamed from: com.sds.android.ttpod.activities.musiccircle.shake.a$a */
    /* loaded from: classes.dex */
    class ItemHolder implements BDLocationListener {
        ItemHolder() {
        }

        @Override // com.baidu.location.BDLocationListener
        public void onReceiveLocation(BDLocation bDLocation) {
            if (bDLocation != null) {
                BDLBSManager.this.bdLocation = bDLocation;
                LogUtils.info("BDLBSManager", "onReceiveLocation=>longitude:" + bDLocation.getLongitude() + ":latitude:" + bDLocation.getLatitude());
                return;
            }
            LogUtils.error("BDLBSManager", "onReceiveLocation error...");
        }


    }

    /* renamed from: a */
    public BDLocation getBdLocation() {
        return this.bdLocation;
    }

    /* renamed from: b */
    public void performAction3() {
        this.locationClient.registerLocationListener(this.bdLocationListener);
        if (!this.locationClient.isStarted()) {
            this.locationClient.start();
        }
    }

    /* renamed from: c */
    public int computeValue() {
        return this.locationClient.requestLocation();
    }

    /* renamed from: d */
    public void performAction2() {
        this.locationClient.stop();
    }

    /* renamed from: e */
    public void performAction() {
        this.locationClient.unRegisterLocationListener(this.bdLocationListener);
    }
}
