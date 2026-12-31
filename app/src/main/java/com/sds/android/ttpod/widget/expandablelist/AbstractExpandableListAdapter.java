package com.sds.android.ttpod.widget.expandablelist;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.sds.android.sdk.lib.util.SDKVersionUtils;
import com.sds.android.ttpod.common.widget.CustomClickIconTextView;
import com.sds.android.ttpod.common.widget.IconTextView;
import java.util.BitSet;

/* loaded from: classes.dex */
public abstract class AbstractExpandableListAdapter extends WrapperListAdapterImpl {

    /* renamed from: a */
    private View view10;

    /* renamed from: c */
    private int stateValue32;

    /* renamed from: d */
    private int stateValue33;

    /* renamed from: e */
    private BitSet bitSet;

    /* renamed from: f */
    private final SparseIntArray sparseIntArray;

    /* renamed from: g */
    private ViewGroup viewGroup3;

    /* renamed from: h */
    private ActionCallback25 actionCallback252;

    /* renamed from: com.sds.android.ttpod.widget.expandablelist.AbstractExpandableListAdapter$a */
    /* loaded from: classes.dex */
    public interface ActionCallback25 {
        void onCollapse(View view, int i);

        void onExpand(View view, int i);
    }

    /* renamed from: a */
    public abstract View getViewValue6(View view);

    /* renamed from: b */
    public abstract View getViewValue5(View view);

    public AbstractExpandableListAdapter(ListAdapter listAdapter) {
        super(listAdapter);
        this.view10 = null;
        this.stateValue32 = -1;
        this.stateValue33 = 200;
        this.bitSet = new BitSet();
        this.sparseIntArray = new SparseIntArray(10);
    }

    /* renamed from: a */
    public void setActionCallback252(ActionCallback25 interfaceC2279a) {
        this.actionCallback252 = interfaceC2279a;
    }

    /* renamed from: a */
    public int getStateValue32() {
        return this.stateValue32;
    }

    /* renamed from: a */
    private void updateContent28(int i, View view, int i2) {
        if (this.actionCallback252 != null) {
            if (i == 0) {
                this.actionCallback252.onExpand(view, i2);
            } else if (i == 1) {
                this.actionCallback252.onCollapse(view, i2);
            }
        }
    }

    @Override // com.sds.android.ttpod.widget.expandablelist.WrapperListAdapterImpl, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        this.viewGroup3 = viewGroup;
        View view2 = this.listAdapter.getView(i, view, viewGroup);
        handleView13(view2, i);
        return view2;
    }

    /* renamed from: b */
    public int getStateValue33() {
        return this.stateValue33;
    }

    /* renamed from: c */
    public boolean checkCondition15() {
        return this.stateValue32 != -1;
    }

    /* renamed from: a */
    private void handleView13(View view, int i) {
        View getViewValue6 = getViewValue6(view);
        View getViewValue5 = getViewValue5(view);
        if (getViewValue6 != null && getViewValue5 != null) {
            getViewValue5.measure(view.getWidth(), view.getHeight());
            setupClickListeners2(getViewValue6, getViewValue5, i);
            getViewValue5.requestLayout();
        }
    }

    /* renamed from: a */
    private void handleView12(final View view, View view2, int i) {
        Animation animation = view2.getAnimation();
        if (animation != null && animation.hasStarted() && !animation.hasEnded()) {
            animation.setAnimationListener(new Animation.AnimationListener() { // from class: com.sds.android.ttpod.widget.expandablelist.AbstractExpandableListAdapter.1
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation2) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation2) {
                    view.performClick();
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation2) {
                }
            });
            return;
        }
        view2.setAnimation(null);
        int i2 = view2.getVisibility() == View.VISIBLE ? 1 : 0;
        if (i2 == 0) {
            this.bitSet.set(i, true);
        } else {
            this.bitSet.set(i, false);
        }
        if (i2 == 0) {
            if (this.stateValue32 != -1 && this.stateValue32 != i) {
                if (this.view10 != null) {
                    handleView10(this.view10, 1);
                    updateContent28(1, this.view10, this.stateValue32);
                }
                this.bitSet.set(this.stateValue32, false);
            }
            this.view10 = view2;
            this.stateValue32 = i;
        } else if (this.stateValue32 == i) {
            this.stateValue32 = -1;
        }
        handleView10(view2, i2);
        updateContent28(i2, view2, i);
    }

    /* renamed from: b */
    private void handleView10(final View view, final int i) {
        ExpandCollapseAnimation expandCollapseAnimation = new ExpandCollapseAnimation(view, i);
        expandCollapseAnimation.setDuration(getStateValue33());
        expandCollapseAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.sds.android.ttpod.widget.expandablelist.AbstractExpandableListAdapter.2
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                if (i == 0 && (AbstractExpandableListAdapter.this.viewGroup3 instanceof ListView)) {
                    ListView listView = (ListView) AbstractExpandableListAdapter.this.viewGroup3;
                    int bottom = view.getBottom();
                    Rect rect = new Rect();
                    boolean globalVisibleRect = view.getGlobalVisibleRect(rect);
                    Rect rect2 = new Rect();
                    listView.getGlobalVisibleRect(rect2);
                    if (!globalVisibleRect) {
                        listView.smoothScrollBy(bottom, AbstractExpandableListAdapter.this.getStateValue33());
                    } else if (rect2.bottom == rect.bottom) {
                        listView.smoothScrollBy(bottom, AbstractExpandableListAdapter.this.getStateValue33());
                    }
                }
            }
        });
        view.startAnimation(expandCollapseAnimation);
    }

    /* renamed from: c */
    private void handleView9(View view, int i) {
        int i2 = view.getVisibility() == View.VISIBLE ? 1 : 0;
        if (i2 == 0) {
            this.bitSet.set(i, true);
        } else {
            this.bitSet.set(i, false);
        }
        if (i2 == 0) {
            if (this.stateValue32 != -1 && this.stateValue32 != i) {
                if (this.view10 != null) {
                    handleView7(this.view10, 1);
                    updateContent28(1, this.view10, this.stateValue32);
                }
                this.bitSet.set(this.stateValue32, false);
            }
            this.view10 = view;
            this.stateValue32 = i;
        } else if (this.stateValue32 == i) {
            this.stateValue32 = -1;
        }
        handleView7(view, i2);
        updateContent28(i2, view, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void handleView11(View view, View view2, int i, boolean z) {
        if (z) {
            handleView12(view, view2, i);
        } else {
            handleView9(view2, i);
        }
    }

    /* renamed from: b */
    private void setupClickListeners2(View view, final View view2, final int i) {
        if (view2 == this.view10 && i != this.stateValue32) {
            this.view10 = null;
        }
        if (i == this.stateValue32) {
            this.view10 = view2;
        }
        if (this.sparseIntArray.get(i, -1) == -1) {
            this.sparseIntArray.put(i, view2.getMeasuredHeight());
            handleView8(view2, i);
        } else {
            handleView8(view2, i);
        }
        if (!(view instanceof IconTextView) || !((CustomClickIconTextView) view).isOnClickEventCustomized()) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.widget.expandablelist.AbstractExpandableListAdapter.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view3) {
                    AbstractExpandableListAdapter.this.handleView11(view3, view2, i, false);
                }
            });
        }
    }

    /* renamed from: d */
    private void handleView8(View view, int i) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        if (this.bitSet.get(i)) {
            view.setVisibility(View.VISIBLE);
            layoutParams.bottomMargin = 0;
            return;
        }
        view.setVisibility(View.GONE);
        layoutParams.bottomMargin = 0 - this.sparseIntArray.get(i);
    }

    /* renamed from: e */
    private void handleView7(View view, int i) {
        int measuredHeight = view.getMeasuredHeight();
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        if (i == 0) {
            view.setVisibility(View.VISIBLE);
            layoutParams.bottomMargin = 0;
        } else {
            view.setVisibility(View.GONE);
            layoutParams.bottomMargin = -measuredHeight;
        }
        if (i == 0 && (this.viewGroup3 instanceof ListView)) {
            ListView listView = (ListView) this.viewGroup3;
            Rect rect = new Rect();
            ((View) view.getParent()).getGlobalVisibleRect(rect);
            Rect rect2 = new Rect();
            listView.getGlobalVisibleRect(rect2);
            int measuredHeight2 = ((View) view.getParent()).getMeasuredHeight();
            if (!((rect.top + measuredHeight) + measuredHeight2 < rect2.bottom) && SDKVersionUtils.sdkThan8()) {
                listView.smoothScrollBy(((rect.top + measuredHeight) + measuredHeight2) - rect2.bottom, 0);
            }
        }
    }

    /* renamed from: a */
    public boolean checkCondition16(boolean z) {
        if (checkCondition15()) {
            if (this.view10 != null) {
                if (z) {
                    handleView10(this.view10, 1);
                } else {
                    handleView7(this.view10, 1);
                }
            }
            this.bitSet.set(this.stateValue32, false);
            updateContent28(1, this.view10, this.stateValue32);
            this.stateValue32 = -1;
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public Parcelable getParcelable(Parcelable parcelable) {
        SavedState savedState = new SavedState(parcelable);
        savedState.stateValue34 = this.stateValue32;
        savedState.bitSet2 = this.bitSet;
        return savedState;
    }

    /* renamed from: a */
    public void handleSavedState(SavedState savedState) {
        if (savedState == null) {
            return;
        }
        this.stateValue32 = savedState.stateValue34;
        this.bitSet = savedState.bitSet2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static BitSet getBitSet(Parcel parcel) {
        BitSet bitSet = new BitSet();
        if (parcel != null) {
            int readInt = parcel.readInt();
            for (int i = 0; i < readInt; i++) {
                bitSet.set(parcel.readInt());
            }
        }
        return bitSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void handleParcel(Parcel parcel, BitSet bitSet) {
        if (parcel != null && bitSet != null) {
            parcel.writeInt(bitSet.cardinality());
            int i = -1;
            while (true) {
                i = bitSet.nextSetBit(i + 1);
                if (i != -1) {
                    parcel.writeInt(i);
                } else {
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.sds.android.ttpod.widget.expandablelist.AbstractExpandableListAdapter.SavedState.1
            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        private BitSet bitSet2;

        /* renamed from: b */
        private int stateValue34;

        SavedState(Parcelable parcelable) {
            super(parcelable);
            this.bitSet2 = null;
            this.stateValue34 = -1;
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.bitSet2 = null;
            this.stateValue34 = -1;
            this.stateValue34 = parcel.readInt();
            this.bitSet2 = AbstractExpandableListAdapter.getBitSet(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.stateValue34);
            AbstractExpandableListAdapter.handleParcel(parcel, this.bitSet2);
        }
    }
}
