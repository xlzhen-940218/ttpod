package com.sds.android.ttpod.framework.base;

import android.view.View;

import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.sds.android.ttpod.framework.base.f */
/* loaded from: classes.dex */
public class FragmentBackStackManager implements IFragmentHandler {

    /* renamed from: a */
    private int containerId;

    /* renamed from: b */
    private int enterAnim;

    /* renamed from: c */
    private int exitAnim;

    /* renamed from: d */
    private FragmentManager fragmentManager;

    /* renamed from: e */
    private BaseFragment rootFragment;

    /* renamed from: f */
    private List<BaseFragment> backStack = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    public FragmentBackStackManager(FragmentManager fragmentManager) {
        this.fragmentManager = fragmentManager;
    }

    /* renamed from: f */
    private void pushFragment(BaseFragment baseFragment) {
        this.backStack.add(baseFragment);
    }

    /* renamed from: i */
    private BaseFragment popFragment() {
        BaseFragment baseFragment = this.backStack.get(this.backStack.size() - 1);
        this.backStack.remove(baseFragment);
        return baseFragment;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean isBackStackEmpty() {
        return this.backStack.isEmpty();
    }

    /* renamed from: g */
    private boolean isRootFragment(BaseFragment baseFragment) {
        return this.rootFragment == baseFragment;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void clearRootFragment() {
        this.rootFragment = null;
        this.backStack.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public BaseFragment getTopFragment() {
        return isBackStackEmpty() ? this.rootFragment : this.backStack.get(this.backStack.size() - 1);
    }

    /* renamed from: d */
    public List<BaseFragment> getBackStackFragments() {
        return this.backStack;
    }

    /* renamed from: j */
    private BaseFragment peekPreviousFragment() {
        int size = this.backStack.size();
        if (size > 1) {
            return this.backStack.get(size - 2);
        }
        if (size == 1) {
            return this.rootFragment;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void initContainer(int i, int i2, int i3) {
        this.containerId = i;
        this.enterAnim = i2;
        this.exitAnim = i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void setRootFragment(BaseFragment baseFragment) {
        if (this.containerId == 0) {
            throw new IllegalArgumentException("you must call setLaunchFragmentAttr(int containerViewRes, int enterAnimRes, int popExitAnimRes) first");
        }
        baseFragment.markAsPage();
        this.rootFragment = baseFragment;
        this.fragmentManager.beginTransaction().add(this.containerId, baseFragment).commitAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public final BaseFragment getRootFragment() {
        return this.rootFragment;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final void assignRootFragment(BaseFragment baseFragment) {
        this.rootFragment = baseFragment;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public FragmentManager getFragmentManager() {
        return this.fragmentManager;
    }

    @Override // com.sds.android.ttpod.framework.base.IFragmentHandler
    /* renamed from: c */
    public final void launchFragment(BaseFragment baseFragment) {
        baseFragment.markAsPage();
        pushFragment(baseFragment);
        this.fragmentManager.beginTransaction().setCustomAnimations(this.enterAnim, 0, 0, this.exitAnim).add(this.containerId, baseFragment).addToBackStack(null).commitAllowingStateLoss();
    }

    @Override // com.sds.android.ttpod.framework.base.IFragmentHandler
    /* renamed from: d */
    public final void finishFragment(BaseFragment baseFragment) {
        BaseFragment peekPreviousFragment;
        if (getTopFragment() == baseFragment && (peekPreviousFragment = peekPreviousFragment()) != null && peekPreviousFragment.getView() != null) {
            peekPreviousFragment.getView().setVisibility(View.GONE);
        }
    }

    @Override // com.sds.android.ttpod.framework.base.IFragmentHandler
    /* renamed from: e */
    public void removeFragment(BaseFragment baseFragment) {
        if (isRootFragment(baseFragment)) {
            throw new IllegalArgumentException("Primary fragment must not be finish");
        }
        try {
            if (this.backStack.size() > 0 && this.backStack.get(this.backStack.size() - 1) == baseFragment) {
                this.fragmentManager.popBackStack();
                popFragment();
                BaseFragment getTopFragment = getTopFragment();
                if (getTopFragment != null) {
                    getTopFragment.pageBack();
                    getTopFragment.getView().setVisibility(View.VISIBLE);
                }
            }
        } catch (IllegalStateException e) {
            e.printStackTrace();
        }
    }

    @Override // com.sds.android.ttpod.framework.base.IFragmentHandler
    /* renamed from: g */
    public final void popBackStack() {
        BaseFragment peekPreviousFragment = peekPreviousFragment();
        if (peekPreviousFragment != null && peekPreviousFragment.getView() != null) {
            peekPreviousFragment.getView().setVisibility(View.VISIBLE);
        }
    }

    @Override // com.sds.android.ttpod.framework.base.IFragmentHandler
    /* renamed from: h */
    public final void popToRoot() {
        BaseFragment peekPreviousFragment = peekPreviousFragment();
        if (peekPreviousFragment != null && peekPreviousFragment.getView() != null) {
            peekPreviousFragment.getView().setVisibility(View.GONE);
        }
    }
}
