package com.sds.android.ttpod.activities.musiccircle.shake;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

import com.baidu.location.BDLocation;
import com.sds.android.cloudapi.ttpod.data.AroundTTPodUser;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import java.util.List;

/* renamed from: com.sds.android.ttpod.activities.musiccircle.shake.b */
/* loaded from: classes.dex */
public class ShakeController implements Animation.AnimationListener {

    /* renamed from: a */
    private ImageView shakeIcon;

    /* renamed from: b */
    private ImageView shakeWave;

    /* renamed from: c */
    private Animation animation9;

    /* renamed from: d */
    private Animation animation10;

    /* renamed from: e */
    private Context context6;

    /* renamed from: f */
    private ActionCallback32 actionCallback322;

    /* renamed from: g */
    private List<AroundTTPodUser> aroundTTPodUserList;

    /* renamed from: h */
    private boolean isEnabled41 = false;

    /* renamed from: i */
    private BDLocation bdLocation;

    /* compiled from: ShakeController.java */
    /* renamed from: com.sds.android.ttpod.activities.musiccircle.shake.b$a */
    /* loaded from: classes.dex */
    public interface ActionCallback32 {
        void onEndSearchAnimationFinished(List<AroundTTPodUser> list);

        void onEndSearchAnimationStart(List<AroundTTPodUser> list);

        void onSearchFail();

        void onSearchSuccess(List<AroundTTPodUser> list);

        void onStartSearchAnimationFinished(List<AroundTTPodUser> list);

        void onStartSearchAnimationStart(List<AroundTTPodUser> list);
    }

    public ShakeController(Context context, View view, ActionCallback32 interfaceC0848a) {
        this.context6 = context;
        this.actionCallback322 = interfaceC0848a;
        this.shakeIcon = (ImageView) view.findViewById(R.id.shake_icon);
        this.shakeWave = (ImageView) view.findViewById(R.id.shake_wave);
        this.animation9 = AnimationUtils.loadAnimation(this.context6, R.anim.musiccircle_shake_clockwise_60);
        this.animation10 = AnimationUtils.loadAnimation(this.context6, R.anim.musiccircle_shake_clockwise_360);
        this.animation9.setAnimationListener(this);
        this.animation10.setAnimationListener(this);
    }

    /* renamed from: a */
    public void handleBdLocation(BDLocation bDLocation) {
        this.shakeWave.setVisibility(View.VISIBLE);
        this.shakeIcon.setVisibility(View.VISIBLE);
        this.shakeWave.setImageResource(R.drawable.img_musiccircle_shake_wave);
        this.shakeIcon.startAnimation(this.animation9);
        this.shakeIcon.setVisibility(View.VISIBLE);
        this.aroundTTPodUserList = null;
        this.isEnabled41 = true;
        this.bdLocation = bDLocation;
    }

    /* renamed from: a */
    public void performAction71() {
        this.shakeIcon.setVisibility(View.VISIBLE);
        this.shakeWave.setVisibility(View.VISIBLE);
        this.shakeIcon.setImageResource(R.drawable.img_musiccircle_shake_animation_phone);
        this.shakeWave.setImageResource(R.drawable.img_musiccircle_shake_wave);
    }

    /* renamed from: d */
    private void executeRequestShackUsers() {
        float f;
        float f2;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.context6);
        if (this.bdLocation != null) {
            f2 = (float) this.bdLocation.getLongitude();
            f = (float) this.bdLocation.getLatitude();
            if (f2 != 0.0f) {
                defaultSharedPreferences.edit().putFloat("location_longitude", (float) this.bdLocation.getLongitude()).commit();
            }
            if (f != 0.0f) {
                defaultSharedPreferences.edit().putFloat("location_latitude", (float) this.bdLocation.getLatitude()).commit();
            }
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        if (f2 == 0.0f) {
            f2 = defaultSharedPreferences.getFloat("location_longitude", 0.0f);
        }
        if (f == 0.0f) {
            f = defaultSharedPreferences.getFloat("location_latitude", 0.0f);
        }
        CommandCenter.getInstance().execute(new Command(CommandID.REQUEST_SHACK_USERS, Float.valueOf(f2), Float.valueOf(f), "shake"));
    }

    /* renamed from: a */
    public void handleAroundTTPodUserList(List<AroundTTPodUser> list) {
        this.shakeWave.setVisibility(View.INVISIBLE);
        this.shakeWave.clearAnimation();
        this.shakeWave.setImageResource(R.drawable.img_musiccircle_shake_wave);
        this.isEnabled41 = false;
        if (list != null) {
            if (this.actionCallback322 != null) {
                this.actionCallback322.onSearchSuccess(list);
                this.aroundTTPodUserList = list;
                return;
            }
            return;
        }
        performAction70();
        if (this.actionCallback322 != null) {
            this.aroundTTPodUserList = null;
            this.actionCallback322.onSearchFail();
        }
    }

    /* renamed from: b */
    public boolean isEnabled41() {
        return this.isEnabled41;
    }

    /* renamed from: c */
    public void performAction70() {
        this.shakeIcon.setVisibility(View.INVISIBLE);
        this.shakeWave.setVisibility(View.VISIBLE);
        this.shakeWave.setImageResource(R.drawable.img_musiccircle_shake_fail);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        if (animation == this.animation9) {
            if (this.actionCallback322 != null) {
                this.actionCallback322.onStartSearchAnimationStart(this.aroundTTPodUserList);
            }
        } else if (animation == this.animation10 && this.actionCallback322 != null) {
            this.actionCallback322.onEndSearchAnimationStart(this.aroundTTPodUserList);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        if (animation == this.animation9) {
            executeRequestShackUsers();
            this.shakeWave.startAnimation(this.animation10);
            if (this.actionCallback322 != null) {
                this.actionCallback322.onStartSearchAnimationFinished(this.aroundTTPodUserList);
            }
        } else if (animation == this.animation10 && this.actionCallback322 != null) {
            this.actionCallback322.onEndSearchAnimationFinished(this.aroundTTPodUserList);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }
}
