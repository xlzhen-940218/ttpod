package com.sds.android.ttpod.activities.musiccircle.p068a;

import android.os.Handler;
import com.sds.android.sdk.lib.request.BaseResult;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* renamed from: com.sds.android.ttpod.activities.musiccircle.a.c */
/* loaded from: classes.dex */
public final class CheckerManager implements Checker.ActionCallback, Runnable {

    /* renamed from: a */
    private static CheckerManager checkerManager;

    /* renamed from: c */
    private static final Object[] CONST_OBJECT_ARRAY = new Object[0];

    /* renamed from: b */
    private Handler handler = new Handler();

    /* renamed from: d */
    private ArrayList<Checker> checkerList = new ArrayList<>();

    /* renamed from: e */
    private ArrayList<CheckObserver> checkObserverList = new ArrayList<>();

    /* renamed from: f */
    private int stateValue = -1;

    /* renamed from: g */
    private long timeMs;

    /* renamed from: a */
    public static CheckerManager getCheckerManager() {
        if (checkerManager == null) {
            synchronized (CONST_OBJECT_ARRAY) {
                if (checkerManager == null) {
                    checkerManager = new CheckerManager();
                }
            }
        }
        return checkerManager;
    }

    private CheckerManager() {
        performAction();
        performAction3();
    }

    /* renamed from: b */
    public void performAction5() {
        performAction2();
        LogUtils.debug("CheckerManager", "pauseCheckMessage");
    }

    /* renamed from: c */
    public void performAction4() {
        performAction2();
        long max = Math.max(1000L, (300000 - TimeUnit.NANOSECONDS.toMillis(System.nanoTime())) + this.timeMs);
        LogUtils.debug("CheckerManager", "resumeCheckMessage " + max);
        updateContent(max);
    }

    /* renamed from: f */
    private void performAction() {
        this.checkerList.add(new MessageChecker(this));
        this.checkerList.add(new MusicCircleChecker(this));
    }

    /* renamed from: d */
    public void performAction3() {
        performAction2();
        updateContent(1000L);
    }

    /* renamed from: e */
    public void performAction2() {
        this.handler.removeCallbacks(this);
    }

    /* renamed from: a */
    private void updateContent(long j) {
        this.handler.postDelayed(this, j);
    }

    @Override // com.sds.android.ttpod.activities.musiccircle.p068a.Checker.InterfaceC0796a
    /* renamed from: a */
    public void handleChecker2(Checker checker, boolean z, BaseResult baseResult) {
        if (z) {
            handleChecker(checker, baseResult);
        }
        run();
    }

    /* renamed from: a */
    public void handleClass(Class cls) {
        Iterator<Checker> it = this.checkerList.iterator();
        while (it.hasNext()) {
            Checker next = it.next();
            if (next.getClass() == cls) {
                next.performAction7();
                return;
            }
        }
    }

    /* renamed from: a */
    public void handleCheckObserver3(CheckObserver checkObserver) {
        if (!this.checkObserverList.contains(checkObserver)) {
            this.checkObserverList.add(checkObserver);
            handleCheckObserver(checkObserver);
        }
    }

    /* renamed from: b */
    public void handleCheckObserver2(CheckObserver checkObserver) {
        this.checkObserverList.remove(checkObserver);
    }

    /* renamed from: a */
    private void handleChecker(Checker checker, BaseResult baseResult) {
        Iterator<CheckObserver> it = this.checkObserverList.iterator();
        while (it.hasNext()) {
            it.next().onCheckFinished(checker, baseResult);
        }
    }

    /* renamed from: c */
    private void handleCheckObserver(CheckObserver checkObserver) {
        Iterator<Checker> it = this.checkerList.iterator();
        while (it.hasNext()) {
            Checker next = it.next();
            if (next.isEnabledState()) {
                checkObserver.onCheckFinished(next, next.getBaseResult());
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (Preferences.getUserInfo() != null) {
            int i = this.stateValue + 1;
            this.stateValue = i;
            if (i < this.checkerList.size()) {
                Checker checker = this.checkerList.get(this.stateValue);
                LogUtils.debug("CheckerManager", "will check %d task %s", Integer.valueOf(this.stateValue), checker.getClass().getSimpleName());
                checker.performAction6();
                this.timeMs = TimeUnit.NANOSECONDS.toMillis(System.nanoTime());
            }
        }
        this.stateValue = -1;
        LogUtils.debug("CheckerManager", "check complete, wait for next check.");
        updateContent(300000L);
        this.timeMs = TimeUnit.NANOSECONDS.toMillis(System.nanoTime());
    }
}
