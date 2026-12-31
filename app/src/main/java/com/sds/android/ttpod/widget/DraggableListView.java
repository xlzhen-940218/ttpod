package com.sds.android.ttpod.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.widget.p140a.DragSortController;
import com.sds.android.ttpod.widget.p140a.DragSortItemView;
import com.sds.android.ttpod.widget.p140a.FloatViewController;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class DraggableListView extends ListView {

    /* renamed from: A */
    private int stateValue;

    /* renamed from: B */
    private int stateValue2;

    /* renamed from: C */
    private float ratio;

    /* renamed from: D */
    private float ratio2;

    /* renamed from: E */
    private float ratio3;

    /* renamed from: F */
    private float ratio4;

    /* renamed from: G */
    private float ratio5;

    /* renamed from: H */
    private ActionCallback actionCallback;

    /* renamed from: I */
    private int stateValue3;

    /* renamed from: J */
    private int stateValue4;

    /* renamed from: K */
    private int stateValue5;

    /* renamed from: L */
    private int stateValue6;

    /* renamed from: M */
    private boolean isEnabled2;

    /* renamed from: N */
    private boolean isEnabled3;

    /* renamed from: O */
    private FloatViewController floatViewController;

    /* renamed from: P */
    private MotionEvent motionEvent;

    /* renamed from: Q */
    private int stateValue7;

    /* renamed from: R */
    private float ratio6;

    /* renamed from: S */
    private float ratio7;

    /* renamed from: T */
    private ListItemAdapter listItemAdapter;

    /* renamed from: U */
    private boolean isEnabled4;

    /* renamed from: V */
    private boolean isEnabled5;

    /* renamed from: W */
    private ItemHolder2 itemHolder2;

    /* renamed from: Z */
    private ItemHolder itemHolder;

    /* renamed from: a */
    private View view;

    /* renamed from: aa */
    private boolean isEnabled6;

    /* renamed from: b */
    private Point point;

    /* renamed from: c */
    private Point point2;

    /* renamed from: d */
    private int stateValue8;

    /* renamed from: e */
    private boolean isEnabled7;

    /* renamed from: f */
    private DataSetObserver dataSetObserver;

    /* renamed from: g */
    private float ratio8;

    /* renamed from: h */
    private int stateValue9;

    /* renamed from: i */
    private int stateValue10;

    /* renamed from: j */
    private int stateValue11;

    /* renamed from: k */
    private boolean isEnabled8;

    /* renamed from: l */
    private int stateValue12;

    /* renamed from: m */
    private int stateValue13;

    /* renamed from: n */
    private int stateValue14;

    /* renamed from: o */
    private DragListener dragListener;

    /* renamed from: p */
    private DropListener dropListener;

    /* renamed from: q */
    private boolean isEnabled9;

    /* renamed from: r */
    private int stateValue15;

    /* renamed from: s */
    private int stateValue16;

    /* renamed from: t */
    private int height;

    /* renamed from: u */
    private int stateValue17;

    /* renamed from: v */
    private int stateValue18;

    /* renamed from: w */
    private View[] viewArray;

    /* renamed from: x */
    private ActionRunnable actionRunnable;

    /* renamed from: y */
    private float ratio9;

    /* renamed from: z */
    private float ratio10;

    /* renamed from: com.sds.android.ttpod.widget.DraggableListView$b */
    /* loaded from: classes.dex */
    public interface DragListener {
        /* renamed from: a */
        void executeAddGroupItemExchangeOrderEvent(int i, int i2);
    }

    /* renamed from: com.sds.android.ttpod.widget.DraggableListView$c */
    /* loaded from: classes.dex */
    public interface ActionCallback {
        /* renamed from: a */
        float computeValue13(float f, long j);
    }

    /* renamed from: com.sds.android.ttpod.widget.DraggableListView$f */
    /* loaded from: classes.dex */
    public interface DropListener {
        /* renamed from: a */
        void executeCommitExchangeOrder(int i, int i2);
    }

    public DraggableListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.point = new Point();
        this.point2 = new Point();
        this.isEnabled7 = false;
        this.ratio8 = 0.8f;
        this.isEnabled8 = true;
        this.isEnabled9 = true;
        this.stateValue15 = 0;
        this.stateValue16 = 2;
        this.stateValue18 = 0;
        this.viewArray = new View[1];
        this.ratio9 = 0.33333334f;
        this.ratio10 = 0.33333334f;
        this.ratio5 = 1.0f;
        this.actionCallback = new ActionCallback() { // from class: com.sds.android.ttpod.widget.DraggableListView.1
            @Override // com.sds.android.ttpod.widget.DraggableListView.InterfaceC2178c
            /* renamed from: a */
            public float computeValue13(float f, long j) {
                return DraggableListView.this.ratio5 * f;
            }
        };
        this.stateValue6 = 0;
        this.isEnabled2 = false;
        this.isEnabled3 = false;
        this.floatViewController = null;
        this.stateValue7 = 0;
        this.ratio6 = 0.7f;
        this.ratio7 = 0.0f;
        this.isEnabled4 = false;
        this.isEnabled5 = false;
        this.itemHolder2 = new ItemHolder2(3);
        this.isEnabled6 = false;
        setDragScrollStart(0.5f);
        DragSortController dragSortController = new DragSortController(this, 16908292, 0);
        dragSortController.setIsEnabled5(true);
        dragSortController.setStateValue7(1325400064);
        this.floatViewController = dragSortController;
        setOnTouchListener(dragSortController);
        this.actionRunnable = new ActionRunnable();
        this.itemHolder = new ItemHolder(0.5f, 150);
        this.motionEvent = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        this.dataSetObserver = new DataSetObserver() { // from class: com.sds.android.ttpod.widget.DraggableListView.2
            /* renamed from: a */
            private void performAction4() {
                if (DraggableListView.this.stateValue15 == 3) {
                    DraggableListView.this.performAction14();
                }
            }

            @Override // android.database.DataSetObserver
            public void onChanged() {
                performAction4();
            }

            @Override // android.database.DataSetObserver
            public void onInvalidated() {
                performAction4();
            }
        };
    }

    @Override // android.widget.AdapterView
    public void setAdapter(ListAdapter listAdapter) {
        if (this.listItemAdapter != null && this.listItemAdapter.getListAdapter() != null) {
            this.listItemAdapter.getListAdapter().unregisterDataSetObserver(this.dataSetObserver);
        }
        if (listAdapter != null) {
            this.listItemAdapter = new ListItemAdapter(listAdapter);
            this.listItemAdapter.getListAdapter().registerDataSetObserver(this.dataSetObserver);
            if (listAdapter instanceof DropListener) {
                setDropListener((DropListener) listAdapter);
            }
            if (listAdapter instanceof DragListener) {
                setDragListener((DragListener) listAdapter);
            }
        } else {
            this.listItemAdapter = null;
        }
        super.setAdapter((ListAdapter) this.listItemAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.sds.android.ttpod.widget.DraggableListView$a */
    /* loaded from: classes.dex */
    public class ListItemAdapter extends BaseAdapter {

        /* renamed from: b */
        private ListAdapter listAdapter;

        public ListItemAdapter(ListAdapter listAdapter) {
            this.listAdapter = listAdapter;
            this.listAdapter.registerDataSetObserver(new DataSetObserver() { // from class: com.sds.android.ttpod.widget.DraggableListView.a.1
                @Override // android.database.DataSetObserver
                public void onChanged() {
                    ListItemAdapter.this.notifyDataSetChanged();
                }

                @Override // android.database.DataSetObserver
                public void onInvalidated() {
                    ListItemAdapter.this.notifyDataSetInvalidated();
                }
            });
        }

        /* renamed from: a */
        public ListAdapter getListAdapter() {
            return this.listAdapter;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return this.listAdapter.getItemId(i);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return this.listAdapter.getItem(i);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.listAdapter.getCount();
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            return this.listAdapter.areAllItemsEnabled();
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int i) {
            return this.listAdapter.isEnabled(i);
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int i) {
            return this.listAdapter.getItemViewType(i);
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return this.listAdapter.getViewTypeCount();
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return this.listAdapter.hasStableIds();
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean isEmpty() {
            return this.listAdapter.isEmpty();
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            DragSortItemView dragSortItemView;
            if (view != null) {
                dragSortItemView = (DragSortItemView) view;
                View childAt = dragSortItemView.getChildAt(0);
                View view2 = this.listAdapter.getView(i, childAt, DraggableListView.this);
                if (view2 != childAt) {
                    if (childAt != null) {
                        dragSortItemView.removeViewAt(0);
                    }
                    dragSortItemView.addView(view2);
                }
            } else {
                View view3 = this.listAdapter.getView(i, null, DraggableListView.this);
                dragSortItemView = new DragSortItemView(DraggableListView.this.getContext());
                dragSortItemView.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
                dragSortItemView.addView(view3);
            }
            DraggableListView.this.updateContent7(DraggableListView.this.getHeaderViewsCount() + i, dragSortItemView, true);
            return dragSortItemView;
        }
    }

    /* renamed from: a */
    private void updateContent8(int i, Canvas canvas) {
        ViewGroup viewGroup;
        int bottom;
        int i2;
        Drawable divider = getDivider();
        int dividerHeight = getDividerHeight();
        if (divider != null && dividerHeight != 0 && (viewGroup = (ViewGroup) getChildAt(i - getFirstVisiblePosition())) != null) {
            int paddingLeft = getPaddingLeft();
            int width = getWidth() - getPaddingRight();
            int height = viewGroup.getChildAt(0).getHeight();
            if (i > this.stateValue12) {
                i2 = height + viewGroup.getTop();
                bottom = i2 + dividerHeight;
            } else {
                bottom = viewGroup.getBottom() - height;
                i2 = bottom - dividerHeight;
            }
            canvas.save();
            canvas.clipRect(paddingLeft, i2, width, bottom);
            divider.setBounds(paddingLeft, i2, width, bottom);
            divider.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        float f;
        super.dispatchDraw(canvas);
        if (this.stateValue15 != 0) {
            if (this.stateValue10 != this.stateValue12) {
                updateContent8(this.stateValue10, canvas);
            }
            if (this.stateValue11 != this.stateValue10 && this.stateValue11 != this.stateValue12) {
                updateContent8(this.stateValue11, canvas);
            }
        }
        if (this.view != null) {
            int width = this.view.getWidth();
            int height = this.view.getHeight();
            int i = this.point.x;
            int width2 = getWidth();
            if (i < 0) {
                i = -i;
            }
            if (i < width2) {
                float f2 = (width2 - i) / width2;
                f = f2 * f2;
            } else {
                f = 0.0f;
            }
            int i2 = (int) (f * 255.0f * this.ratio8);
            canvas.save();
            canvas.translate(this.point.x, this.point.y);
            canvas.clipRect(0, 0, width, height);
            canvas.saveLayerAlpha(0.0f, 0.0f, width, height, i2, Canvas.ALL_SAVE_FLAG);
            this.view.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
    }

    /* renamed from: a */
    private int computeValue11(int i) {
        View childAt = getChildAt(i - getFirstVisiblePosition());
        return childAt != null ? childAt.getHeight() : computeValue6(i, computeValue8(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.sds.android.ttpod.widget.DraggableListView$g */
    /* loaded from: classes.dex */
    public class ItemHolder2 {

        /* renamed from: b */
        private SparseIntArray sparseIntArray;

        /* renamed from: c */
        private ArrayList<Integer> integerList;

        /* renamed from: d */
        private int stateValue19;

        public ItemHolder2(int i) {
            this.sparseIntArray = new SparseIntArray(i);
            this.integerList = new ArrayList<>(i);
            this.stateValue19 = i;
        }

        /* renamed from: a */
        public void updateContent(int i, int i2) {
            int i3 = this.sparseIntArray.get(i, -1);
            if (i3 != i2) {
                if (i3 == -1) {
                    if (this.sparseIntArray.size() == this.stateValue19) {
                        this.sparseIntArray.delete(this.integerList.remove(0).intValue());
                    }
                } else {
                    this.integerList.remove(Integer.valueOf(i));
                }
                this.sparseIntArray.put(i, i2);
                this.integerList.add(Integer.valueOf(i));
            }
        }

        /* renamed from: a */
        public int computeValue2(int i) {
            return this.sparseIntArray.get(i, -1);
        }

        /* renamed from: a */
        public void performAction3() {
            this.sparseIntArray.clear();
            this.integerList.clear();
        }
    }

    /* renamed from: a */
    private int computeValue10(int i, int i2) {
        int headerViewsCount = getHeaderViewsCount();
        int footerViewsCount = getFooterViewsCount();
        if (i <= headerViewsCount || i >= getCount() - footerViewsCount) {
            return i2;
        }
        int dividerHeight = getDividerHeight();
        LogUtils.verbose("testitemheight", "item: " + this.stateValue16);
        int i3 = this.height - this.stateValue16;
        int computeValue8 = computeValue8(i);
        int computeValue11 = computeValue11(i);
        if (this.stateValue11 <= this.stateValue12) {
            if (i == this.stateValue11 && this.stateValue10 != this.stateValue11) {
                if (i == this.stateValue12) {
                    i2 = (i2 + computeValue11) - this.height;
                } else {
                    i2 = ((computeValue11 - computeValue8) + i2) - i3;
                }
            } else if (i > this.stateValue11 && i <= this.stateValue12) {
                i2 -= i3;
            }
        } else if (i > this.stateValue12 && i <= this.stateValue10) {
            i2 += i3;
        } else if (i == this.stateValue11 && this.stateValue10 != this.stateValue11) {
            i2 += computeValue11 - computeValue8;
        }
        if (i <= this.stateValue12) {
            return (((this.height - dividerHeight) - computeValue8(i - 1)) / 2) + i2;
        }
        return (((computeValue8 - dividerHeight) - this.height) / 2) + i2;
    }

    /* renamed from: e */
    private boolean checkCondition() {
        int i;
        int i2;
        int i3;
        int firstVisiblePosition = getFirstVisiblePosition();
        int i4 = this.stateValue10;
        View childAt = getChildAt(i4 - firstVisiblePosition);
        if (childAt == null) {
            i4 = firstVisiblePosition + (getChildCount() / 2);
            childAt = getChildAt(i4 - firstVisiblePosition);
        }
        int top = childAt.getTop();
        int height = childAt.getHeight();
        int computeValue10 = computeValue10(i4, top);
        int dividerHeight = getDividerHeight();
        if (this.stateValue8 >= computeValue10) {
            int count = getCount();
            int i5 = height;
            int i6 = top;
            i = computeValue10;
            i2 = i4;
            i3 = computeValue10;
            while (true) {
                if (i2 < count) {
                    if (i2 == count - 1) {
                        i = i6 + dividerHeight + i5;
                        break;
                    }
                    i6 += dividerHeight + i5;
                    i5 = computeValue11(i2 + 1);
                    i = computeValue10(i2 + 1, i6);
                    if (this.stateValue8 < i) {
                        break;
                    }
                    i2++;
                    i3 = i;
                } else {
                    break;
                }
            }
        } else {
            int i7 = top;
            i = computeValue10;
            i2 = i4;
            i3 = computeValue10;
            while (true) {
                if (i2 < 0) {
                    break;
                }
                i2--;
                int computeValue11 = computeValue11(i2);
                if (i2 == 0) {
                    i = (i7 - dividerHeight) - computeValue11;
                    break;
                }
                i7 -= computeValue11 + dividerHeight;
                i = computeValue10(i2, i7);
                if (this.stateValue8 >= i) {
                    break;
                }
                i3 = i;
            }
        }
        int headerViewsCount = getHeaderViewsCount();
        int footerViewsCount = getFooterViewsCount();
        int i8 = this.stateValue10;
        int i9 = this.stateValue11;
        float f = this.ratio7;
        if (this.isEnabled8) {
            int abs = Math.abs(i - i3);
            if (this.stateValue8 >= i) {
                int i10 = i3;
                i3 = i;
                i = i10;
            }
            int i11 = (int) (abs * this.ratio6 * 0.5f);
            float f2 = i11;
            int i12 = i3 + i11;
            int i13 = i - i11;
            if (this.stateValue8 < i12) {
                this.stateValue10 = i2 - 1;
                this.stateValue11 = i2;
                this.ratio7 = ((i12 - this.stateValue8) * 0.5f) / f2;
            } else if (this.stateValue8 < i13) {
                this.stateValue10 = i2;
                this.stateValue11 = i2;
            } else {
                this.stateValue10 = i2;
                this.stateValue11 = i2 + 1;
                this.ratio7 = (1.0f + ((i - this.stateValue8) / f2)) * 0.5f;
            }
        } else {
            this.stateValue10 = i2;
            this.stateValue11 = i2;
        }
        if (this.stateValue10 < headerViewsCount) {
            this.stateValue10 = headerViewsCount;
            this.stateValue11 = headerViewsCount;
            i2 = headerViewsCount;
        } else if (this.stateValue11 >= getCount() - footerViewsCount) {
            i2 = (getCount() - footerViewsCount) - 1;
            this.stateValue10 = i2;
            this.stateValue11 = i2;
        }
        boolean z = (this.stateValue10 == i8 && this.stateValue11 == i9 && this.ratio7 == f) ? false : true;
        if (i2 != this.stateValue9) {
            if (this.dragListener != null) {
                this.dragListener.executeAddGroupItemExchangeOrderEvent(this.stateValue9 - headerViewsCount, i2 - headerViewsCount);
            }
            this.stateValue9 = i2;
            return true;
        }
        return z;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.sds.android.ttpod.widget.DraggableListView$h */
    /* loaded from: classes.dex */
    public class ActionRunnable2 implements Runnable {

        /* renamed from: a */
        private float ratio11;

        /* renamed from: b */
        protected long timeMs;

        /* renamed from: d */
        private float ratio12;

        /* renamed from: e */
        private float ratio13;

        /* renamed from: f */
        private float ratio14;

        /* renamed from: g */
        private float ratio15;

        /* renamed from: h */
        private float ratio16;

        /* renamed from: i */
        private boolean isEnabled10;

        public ActionRunnable2(float f, int i) {
            this.ratio12 = f;
            this.ratio11 = i;
            this.ratio13 = 1.0f / ((this.ratio12 * 2.0f) * (1.0f - this.ratio12));
            this.ratio14 = this.ratio12 / ((this.ratio12 - 1.0f) * 2.0f);
            this.ratio15 = 1.0f / (1.0f - this.ratio12);
            this.ratio16 = this.ratio13;
        }

        /* renamed from: a */
        public float computeValue(float f) {
            if (f < this.ratio12) {
                return this.ratio13 * f * f;
            }
            if (f < 1.0f - this.ratio12) {
                return this.ratio14 + (this.ratio15 * f);
            }
            return 1.0f - ((this.ratio16 * (f - 1.0f)) * (f - 1.0f));
        }

        /* renamed from: c */
        public void performAction2() {
            this.timeMs = SystemClock.uptimeMillis();
            this.isEnabled10 = false;
            performAction16();
            DraggableListView.this.post(this);
        }

        /* renamed from: d */
        public void performAction() {
            this.isEnabled10 = true;
        }

        /* renamed from: a */
        public void performAction16() {
        }

        /* renamed from: a */
        public void handleRatio2(float f, float f2) {
        }

        /* renamed from: b */
        public void performAction15() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.isEnabled10) {
                float uptimeMillis = ((float) (SystemClock.uptimeMillis() - this.timeMs)) / this.ratio11;
                if (uptimeMillis >= 1.0f) {
                    handleRatio2(1.0f, 1.0f);
                    performAction15();
                    return;
                }
                handleRatio2(uptimeMillis, computeValue(uptimeMillis));
                DraggableListView.this.post(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.sds.android.ttpod.widget.DraggableListView$e */
    /* loaded from: classes.dex */
    public class ItemHolder extends ActionRunnable2 {

        /* renamed from: d */
        private int stateValue20;

        /* renamed from: e */
        private int stateValue21;

        /* renamed from: f */
        private float ratio17;

        /* renamed from: g */
        private float ratio18;

        public ItemHolder(float f, int i) {
            super(f, i);
        }

        @Override // com.sds.android.ttpod.widget.DraggableListView.RunnableC2183h
        /* renamed from: a */
        public void performAction16() {
            this.stateValue20 = DraggableListView.this.stateValue9;
            this.stateValue21 = DraggableListView.this.stateValue12;
            DraggableListView.this.stateValue15 = 1;
            this.ratio17 = DraggableListView.this.point.y - computeValue3();
            this.ratio18 = DraggableListView.this.point.x - DraggableListView.this.getPaddingLeft();
        }

        /* renamed from: e */
        private int computeValue3() {
            int firstVisiblePosition = DraggableListView.this.getFirstVisiblePosition();
            int dividerHeight = (DraggableListView.this.stateValue16 + DraggableListView.this.getDividerHeight()) / 2;
            View childAt = DraggableListView.this.getChildAt(this.stateValue20 - firstVisiblePosition);
            if (childAt != null) {
                if (this.stateValue20 == this.stateValue21) {
                    return childAt.getTop();
                }
                if (this.stateValue20 >= this.stateValue21) {
                    return (childAt.getBottom() + dividerHeight) - DraggableListView.this.height;
                }
                return childAt.getTop() - dividerHeight;
            }
            performAction();
            return -1;
        }

        @Override // com.sds.android.ttpod.widget.DraggableListView.RunnableC2183h
        /* renamed from: a */
        public void handleRatio2(float f, float f2) {
            int computeValue3 = computeValue3();
            float paddingLeft = DraggableListView.this.point.x - DraggableListView.this.getPaddingLeft();
            float f3 = 1.0f - f2;
            if (f3 < Math.abs((DraggableListView.this.point.y - computeValue3) / this.ratio17) || f3 < Math.abs(paddingLeft / this.ratio18)) {
                DraggableListView.this.point.y = computeValue3 + ((int) (this.ratio17 * f3));
                DraggableListView.this.point.x = DraggableListView.this.getPaddingLeft() + ((int) (this.ratio18 * f3));
                DraggableListView.this.updateContent6(true);
            }
        }

        @Override // com.sds.android.ttpod.widget.DraggableListView.RunnableC2183h
        /* renamed from: b */
        public void performAction15() {
            DraggableListView.this.performAction12();
        }
    }

    /* renamed from: a */
    public void performAction14() {
        if (this.stateValue15 == 3) {
            this.actionRunnable.updateContent2(true);
            performAction5();
            performAction13();
            performAction8();
            if (this.isEnabled3) {
                this.stateValue15 = 2;
            } else {
                this.stateValue15 = 0;
            }
        }
    }

    /* renamed from: f */
    private void performAction13() {
        this.stateValue12 = -1;
        this.stateValue10 = -1;
        this.stateValue11 = -1;
        this.stateValue9 = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void performAction12() {
        this.stateValue15 = 1;
        if (this.dropListener != null && this.stateValue9 >= 0 && this.stateValue9 < getCount()) {
            int headerViewsCount = getHeaderViewsCount();
            this.dropListener.executeCommitExchangeOrder(this.stateValue12 - headerViewsCount, this.stateValue9 - headerViewsCount);
        }
        performAction5();
        performAction11();
        performAction13();
        performAction8();
        if (this.isEnabled3) {
            this.stateValue15 = 2;
        } else {
            this.stateValue15 = 0;
        }
    }

    /* renamed from: h */
    private void performAction11() {
        int firstVisiblePosition = getFirstVisiblePosition();
        if (this.stateValue12 < firstVisiblePosition) {
            View childAt = getChildAt(0);
            setSelectionFromTop(firstVisiblePosition - 1, (childAt != null ? childAt.getTop() : 0) - getPaddingTop());
        }
    }

    /* renamed from: b */
    public boolean checkCondition2() {
        if (this.view != null) {
            this.actionRunnable.updateContent2(true);
            if (this.itemHolder != null) {
                this.itemHolder.performAction2();
                return true;
            }
            performAction12();
            return true;
        }
        return false;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (this.isEnabled5) {
            this.isEnabled5 = false;
            return false;
        }
        try {
            if (!this.isEnabled9) {
                return super.onTouchEvent(motionEvent);
            }
            boolean z2 = this.isEnabled2;
            this.isEnabled2 = false;
            if (!z2) {
                handleMotionEvent(motionEvent);
            }
            if (this.stateValue15 == 3) {
                checkCondition3(motionEvent);
                return true;
            }
            if (this.stateValue15 == 0) {
                try {
                    if (super.onTouchEvent(motionEvent)) {
                        z = true;
                    }
                } catch (Exception e) {
                    return false;
                }
            }
            switch (motionEvent.getAction() & 255) {
                case 1:
                case 3:
                    performAction10();
                    return z;
                case 2:
                default:
                    if (z) {
                        this.stateValue7 = 1;
                        return z;
                    }
                    return z;
            }
        } catch (Exception e2) {
            return false;
        }
    }

    /* renamed from: i */
    private void performAction10() {
        this.stateValue7 = 0;
        this.isEnabled3 = false;
        if (this.stateValue15 == 2) {
            this.stateValue15 = 0;
        }
        this.isEnabled6 = false;
        this.itemHolder2.performAction3();
    }

    /* renamed from: b */
    private void handleMotionEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            this.stateValue5 = this.stateValue4;
        }
        this.stateValue3 = (int) motionEvent.getX();
        this.stateValue4 = (int) motionEvent.getY();
        if (action == 0) {
            this.stateValue5 = this.stateValue4;
        }
    }

    /* renamed from: c */
    public boolean isEnabled6() {
        return this.isEnabled6;
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (!this.isEnabled9) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        handleMotionEvent(motionEvent);
        this.isEnabled2 = true;
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            if (this.stateValue15 != 0) {
                this.isEnabled5 = true;
                return true;
            }
            this.isEnabled3 = true;
        }
        if (this.view == null) {
            if (super.onInterceptTouchEvent(motionEvent)) {
                this.isEnabled6 = true;
                z = true;
            } else {
                z = false;
            }
            switch (action) {
                case 1:
                case 3:
                    performAction10();
                    break;
                case 2:
                default:
                    if (z) {
                        this.stateValue7 = 1;
                        break;
                    } else {
                        this.stateValue7 = 2;
                        break;
                    }
            }
        } else {
            z = true;
        }
        if (action == 1 || action == 3) {
            this.isEnabled3 = false;
        }
        return z;
    }

    public void setDragScrollStart(float f) {
        handleRatio(f, f);
    }

    /* renamed from: a */
    public void handleRatio(float f, float f2) {
        if (f2 > 0.2f) {
            this.ratio10 = 0.2f;
        } else {
            this.ratio10 = f2;
        }
        if (f > 0.2f) {
            this.ratio9 = 0.2f;
        } else {
            this.ratio9 = f;
        }
        if (getHeight() != 0) {
            performAction9();
        }
    }

    /* renamed from: b */
    private void updateContent5(int i, int i2) {
        this.point.x = i - this.stateValue13;
        this.point.y = i2 - this.stateValue14;
        updateContent6(true);
        int min = Math.min(i2, this.stateValue8 + this.stateValue17);
        int max = Math.max(i2, this.stateValue8 - this.stateValue17);
        int computeValue4 = this.actionRunnable.computeValue4();
        if (min > this.stateValue5 && min > this.stateValue2 && computeValue4 != 1) {
            if (computeValue4 != -1) {
                this.actionRunnable.updateContent2(true);
            }
            this.actionRunnable.updateContent3(1);
        } else if (max < this.stateValue5 && max < this.stateValue && computeValue4 != 0) {
            if (computeValue4 != -1) {
                this.actionRunnable.updateContent2(true);
            }
            this.actionRunnable.updateContent3(0);
        } else if (max >= this.stateValue && min <= this.stateValue2 && this.actionRunnable.isEnabled12()) {
            this.actionRunnable.updateContent2(true);
        }
    }

    /* renamed from: j */
    private void performAction9() {

        int paddingTop = getPaddingTop();
        float height2 = (getHeight() - paddingTop) - getPaddingBottom();
        this.ratio2 = paddingTop + (this.ratio9 * height2);
        this.ratio = (height2 * (1.0f - this.ratio10)) + paddingTop;
        this.stateValue = (int) this.ratio2;
        this.stateValue2 = (int) this.ratio;
        this.ratio3 = this.ratio2 - paddingTop;
        this.ratio4 = (paddingTop + height2) - this.ratio;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        performAction9();
    }

    /* renamed from: k */
    private void performAction8() {
        int firstVisiblePosition = getFirstVisiblePosition();
        int lastVisiblePosition = getLastVisiblePosition();
        int min = Math.min(lastVisiblePosition - firstVisiblePosition, ((getCount() - 1) - getFooterViewsCount()) - firstVisiblePosition);
        for (int max = Math.max(0, getHeaderViewsCount() - firstVisiblePosition); max <= min; max++) {
            View childAt = getChildAt(max);
            if (childAt != null) {
                updateContent7(firstVisiblePosition + max, childAt, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    @SuppressLint("WrongConstant")
    public void updateContent7(int i, View view, boolean z) {
        int computeValue5;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (i != this.stateValue12 && i != this.stateValue10 && i != this.stateValue11) {
            computeValue5 = -2;
        } else {
            computeValue5 = computeValue5(i, view, z);
        }
        if (computeValue5 != layoutParams.height) {
            layoutParams.height = computeValue5;
            view.setLayoutParams(layoutParams);
        }
        if (i == this.stateValue10 || i == this.stateValue11) {
            if (i < this.stateValue12) {
                ((DragSortItemView) view).setGravity(80);
            } else if (i > this.stateValue12) {
                ((DragSortItemView) view).setGravity(48);
            }
        }
        int visibility = view.getVisibility();
        int i2 = 0;
        if (i == this.stateValue12 && this.view != null) {
            i2 = 4;
        }
        if (i2 != visibility) {
            view.setVisibility(i2);
        }
    }

    /* renamed from: b */
    private int computeValue8(int i) {
        View view;
        if (i == this.stateValue12) {
            return 0;
        }
        View childAt = getChildAt(i - getFirstVisiblePosition());
        if (childAt != null) {
            return computeValue7(i, childAt, false);
        }
        int computeValue2 = this.itemHolder2.computeValue2(i);
        if (computeValue2 == -1) {
            ListAdapter adapter = getAdapter();
            int itemViewType = adapter.getItemViewType(i);
            int viewTypeCount = adapter.getViewTypeCount();
            if (viewTypeCount != this.viewArray.length) {
                this.viewArray = new View[viewTypeCount];
            }
            if (itemViewType >= 0) {
                if (this.viewArray[itemViewType] == null) {
                    view = adapter.getView(i, null, this);
                    this.viewArray[itemViewType] = view;
                } else {
                    view = adapter.getView(i, this.viewArray[itemViewType], this);
                }
            } else {
                view = adapter.getView(i, null, this);
            }
            int computeValue7 = computeValue7(i, view, true);
            this.itemHolder2.updateContent(i, computeValue7);
            return computeValue7;
        }
        return computeValue2;
    }

    /* renamed from: b */
    private int computeValue7(int i, View view, boolean z) {
        if (i == this.stateValue12) {
            return 0;
        }
        if (i >= getHeaderViewsCount() && i < getCount() - getFooterViewsCount()) {
            view = ((ViewGroup) view).getChildAt(0);
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null && layoutParams.height > 0) {
            return layoutParams.height;
        }
        int height = view.getHeight();
        if (height == 0 || z) {
            handleView2(view);
            return view.getMeasuredHeight();
        }
        return height;
    }

    /* renamed from: c */
    private int computeValue5(int i, View view, boolean z) {
        return computeValue6(i, computeValue7(i, view, z));
    }

    /* renamed from: c */
    private int computeValue6(int i, int i2) {
        boolean z = this.isEnabled8 && this.stateValue10 != this.stateValue11;
        int i3 = this.height - this.stateValue16;
        int i4 = (int) (this.ratio7 * i3);
        if (i == this.stateValue12) {
            if (this.stateValue12 == this.stateValue10) {
                if (z) {
                    return i4 + this.stateValue16;
                }
                return this.height;
            } else if (this.stateValue12 == this.stateValue11) {
                return this.height - i4;
            } else {
                return this.stateValue16;
            }
        } else if (i == this.stateValue10) {
            if (z) {
                return i2 + i4;
            }
            return i2 + i3;
        } else if (i == this.stateValue11) {
            return (i2 + i3) - i4;
        } else {
            return i2;
        }
    }

    @Override // android.widget.AbsListView, android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.isEnabled4) {
            super.requestLayout();
        }
    }

    /* renamed from: a */
    private int computeValue9(int i, View view, int i2, int i3) {
        int i4;
        int i5;
        int computeValue8 = computeValue8(i);
        int height = view.getHeight();
        int computeValue6 = computeValue6(i, computeValue8);
        if (i != this.stateValue12) {
            i5 = height - computeValue8;
            i4 = computeValue6 - computeValue8;
        } else {
            i4 = computeValue6;
            i5 = height;
        }
        int i6 = this.height;
        if (this.stateValue12 != this.stateValue10 && this.stateValue12 != this.stateValue11) {
            i6 -= this.stateValue16;
        }
        if (i <= i2) {
            if (i > this.stateValue10) {
                return (i6 - i4) + 0;
            }
        } else if (i == i3) {
            if (i <= this.stateValue10) {
                return (i5 - i6) + 0;
            }
            if (i == this.stateValue11) {
                return (height - computeValue6) + 0;
            }
            return 0 + i5;
        } else if (i <= this.stateValue10) {
            return 0 - i6;
        } else {
            if (i == this.stateValue11) {
                return 0 - i4;
            }
        }
        return 0;
    }

    /* renamed from: a */
    private void handleView2(View view) {
        int makeMeasureSpec;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new AbsListView.LayoutParams(-1, -2);
            view.setLayoutParams(layoutParams);
        }
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(this.stateValue18, getListPaddingLeft() + getListPaddingRight(), layoutParams.width);
        if (layoutParams.height > 0) {
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(layoutParams.height, MeasureSpec.EXACTLY);
        } else {
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED);
        }
        view.measure(childMeasureSpec, makeMeasureSpec);
    }

    /* renamed from: l */
    private void performAction7() {
        if (this.view != null) {
            handleView2(this.view);
            this.height = this.view.getMeasuredHeight();
            this.stateValue17 = this.height / 2;
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.view != null) {
            if (this.view.isLayoutRequested()) {
                performAction7();
            }
            this.isEnabled7 = true;
        }
        this.stateValue18 = i;
    }

    @Override // android.widget.ListView, android.widget.AbsListView
    protected void layoutChildren() {
        super.layoutChildren();
        if (this.view != null) {
            if (this.view.isLayoutRequested() && !this.isEnabled7) {
                performAction7();
            }
            this.view.layout(0, 0, this.view.getMeasuredWidth(), this.view.getMeasuredHeight());
            this.isEnabled7 = false;
        }
    }

    /* renamed from: a */
    protected boolean checkCondition3(MotionEvent motionEvent) {
        switch (motionEvent.getAction() & 255) {
            case 1:
                if (this.stateValue15 == 3) {
                    checkCondition2();
                }
                performAction10();
                return true;
            case 2:
                updateContent5((int) motionEvent.getX(), (int) motionEvent.getY());
                return true;
            case 3:
                if (this.stateValue15 == 3) {
                    performAction14();
                }
                performAction10();
                return true;
            default:
                return true;
        }
    }

    /* renamed from: a */
    public boolean checkCondition5(int i, int i2, int i3, int i4) {
        View getViewValue;
        if (!this.isEnabled3 || this.floatViewController == null || (getViewValue = this.floatViewController.getViewValue(i)) == null) {
            return false;
        }
        return checkCondition4(i, getViewValue, i2, i3, i4);
    }

    /* renamed from: a */
    public boolean checkCondition4(int i, View view, int i2, int i3, int i4) {
        if (this.stateValue15 == 0 && this.isEnabled3 && this.view == null && view != null && this.isEnabled9) {
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            int headerViewsCount = getHeaderViewsCount() + i;
            this.stateValue10 = headerViewsCount;
            this.stateValue11 = headerViewsCount;
            this.stateValue12 = headerViewsCount;
            this.stateValue9 = headerViewsCount;
            this.stateValue15 = 3;
            this.stateValue6 = 0;
            this.stateValue6 |= i2;
            this.view = view;
            performAction7();
            this.stateValue13 = i3;
            this.stateValue14 = i4;
            this.point.x = this.stateValue3 - this.stateValue13;
            this.point.y = this.stateValue4 - this.stateValue14;
            View childAt = getChildAt(this.stateValue12 - getFirstVisiblePosition());
            if (childAt != null) {
                childAt.setVisibility(View.INVISIBLE);
            }
            switch (this.stateValue7) {
                case 1:
                    super.onTouchEvent(this.motionEvent);
                    break;
                case 2:
                    super.onInterceptTouchEvent(this.motionEvent);
                    break;
            }
            requestLayout();
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void updateContent6(boolean z) {
        int firstVisiblePosition = getFirstVisiblePosition() + (getChildCount() / 2);
        View childAt = getChildAt(getChildCount() / 2);
        if (childAt != null) {
            updateContent4(firstVisiblePosition, childAt, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void updateContent4(int i, View view, boolean z) {
        this.isEnabled4 = true;
        performAction6();
        int i2 = this.stateValue10;
        int i3 = this.stateValue11;
        boolean checkCondition = checkCondition();
        if (checkCondition) {
            performAction8();
            setSelectionFromTop(i, (computeValue9(i, view, i2, i3) + view.getTop()) - getPaddingTop());
            layoutChildren();
        }
        if (checkCondition || z) {
            invalidate();
        }
        this.isEnabled4 = false;
    }

    /* renamed from: m */
    private void performAction6() {
        if (this.floatViewController != null) {
            this.point2.set(this.stateValue3, this.stateValue4);
            this.floatViewController.handleView(this.view, this.point, this.point2);
        }
        int i = this.point.x;
        int i2 = this.point.y;
        int paddingLeft = getPaddingLeft();
        if ((this.stateValue6 & 1) == 0 && i > paddingLeft) {
            this.point.x = paddingLeft;
        } else if ((this.stateValue6 & 2) == 0 && i < paddingLeft) {
            this.point.x = paddingLeft;
        }
        int headerViewsCount = getHeaderViewsCount();
        int footerViewsCount = getFooterViewsCount();
        int firstVisiblePosition = getFirstVisiblePosition();
        int lastVisiblePosition = getLastVisiblePosition();
        int paddingTop = getPaddingTop();
        if (firstVisiblePosition < headerViewsCount) {
            paddingTop = getChildAt((headerViewsCount - firstVisiblePosition) - 1).getBottom();
        }
        if ((this.stateValue6 & 8) == 0 && firstVisiblePosition <= this.stateValue12) {
            paddingTop = Math.max(getChildAt(this.stateValue12 - firstVisiblePosition).getTop(), paddingTop);
        }
        int height = getHeight() - getPaddingBottom();
        if (lastVisiblePosition >= (getCount() - footerViewsCount) - 1) {
            height = getChildAt(((getCount() - footerViewsCount) - 1) - firstVisiblePosition).getBottom();
        }
        if ((this.stateValue6 & 4) == 0 && lastVisiblePosition >= this.stateValue12) {
            height = Math.min(getChildAt(this.stateValue12 - firstVisiblePosition).getBottom(), height);
        }
        if (i2 < paddingTop) {
            this.point.y = paddingTop;
        } else if (this.height + i2 > height) {
            this.point.y = height - this.height;
        }
        this.stateValue8 = this.point.y + this.stateValue17;
    }

    /* renamed from: n */
    private void performAction5() {
        if (this.view != null) {
            this.view.setVisibility(View.GONE);
            if (this.floatViewController != null) {
                this.floatViewController.handleView2(this.view);
            }
            this.view = null;
            invalidate();
        }
    }

    public void setDragListener(DragListener dragListener) {
        this.dragListener = dragListener;
    }

    /* renamed from: d */
    public boolean isEnabled9() {
        return this.isEnabled9;
    }

    public void setDropListener(DropListener dropListener) {
        this.dropListener = dropListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.sds.android.ttpod.widget.DraggableListView$d */
    /* loaded from: classes.dex */
    public class ActionRunnable implements Runnable {

        /* renamed from: b */
        private boolean isEnabled11;

        /* renamed from: c */
        private long timeMs2;

        /* renamed from: d */
        private long timeMs3;

        /* renamed from: e */
        private int stateValue22;

        /* renamed from: f */
        private float ratio19;

        /* renamed from: g */
        private long timeMs4;

        /* renamed from: h */
        private int stateValue23;

        /* renamed from: i */
        private float ratio20;

        /* renamed from: j */
        private boolean isEnabled12 = false;

        /* renamed from: a */
        public boolean isEnabled12() {
            return this.isEnabled12;
        }

        /* renamed from: b */
        public int computeValue4() {
            if (this.isEnabled12) {
                return this.stateValue23;
            }
            return -1;
        }

        public ActionRunnable() {
        }

        /* renamed from: a */
        public void updateContent3(int i) {
            if (!this.isEnabled12) {
                this.isEnabled11 = false;
                this.isEnabled12 = true;
                this.timeMs4 = SystemClock.uptimeMillis();
                this.timeMs2 = this.timeMs4;
                this.stateValue23 = i;
                DraggableListView.this.post(this);
            }
        }

        /* renamed from: a */
        public void updateContent2(boolean z) {
            if (z) {
                DraggableListView.this.removeCallbacks(this);
                this.isEnabled12 = false;
                return;
            }
            this.isEnabled11 = true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.isEnabled11) {
                this.isEnabled12 = false;
                return;
            }
            int firstVisiblePosition = DraggableListView.this.getFirstVisiblePosition();
            int lastVisiblePosition = DraggableListView.this.getLastVisiblePosition();
            int count = DraggableListView.this.getCount();
            int paddingTop = DraggableListView.this.getPaddingTop();
            int height = (DraggableListView.this.getHeight() - paddingTop) - DraggableListView.this.getPaddingBottom();
            int min = Math.min(DraggableListView.this.stateValue4, DraggableListView.this.stateValue8 + DraggableListView.this.stateValue17);
            int max = Math.max(DraggableListView.this.stateValue4, DraggableListView.this.stateValue8 - DraggableListView.this.stateValue17);
            if (this.stateValue23 == 0) {
                View childAt = DraggableListView.this.getChildAt(0);
                if (childAt == null) {
                    this.isEnabled12 = false;
                    return;
                } else if (firstVisiblePosition != 0 || childAt.getTop() != paddingTop) {
                    this.ratio20 = DraggableListView.this.actionCallback.computeValue13((DraggableListView.this.ratio2 - max) / DraggableListView.this.ratio3, this.timeMs2);
                } else {
                    this.isEnabled12 = false;
                    return;
                }
            } else {
                View childAt2 = DraggableListView.this.getChildAt(lastVisiblePosition - firstVisiblePosition);
                if (childAt2 == null) {
                    this.isEnabled12 = false;
                    return;
                } else if (lastVisiblePosition != count - 1 || childAt2.getBottom() > height + paddingTop) {
                    this.ratio20 = -DraggableListView.this.actionCallback.computeValue13((min - DraggableListView.this.ratio) / DraggableListView.this.ratio4, this.timeMs2);
                } else {
                    this.isEnabled12 = false;
                    return;
                }
            }
            this.timeMs3 = SystemClock.uptimeMillis();
            this.ratio19 = (float) (this.timeMs3 - this.timeMs2);
            this.stateValue22 = Math.round(this.ratio20 * this.ratio19);
            if (this.stateValue22 >= 0) {
                this.stateValue22 = Math.min(height, this.stateValue22);
                lastVisiblePosition = firstVisiblePosition;
            } else {
                this.stateValue22 = Math.max(-height, this.stateValue22);
            }
            View childAt3 = DraggableListView.this.getChildAt(lastVisiblePosition - firstVisiblePosition);
            int top = childAt3.getTop() + this.stateValue22;
            if (lastVisiblePosition == 0 && top > paddingTop) {
                top = paddingTop;
            }
            DraggableListView.this.isEnabled4 = true;
            DraggableListView.this.setSelectionFromTop(lastVisiblePosition, top - paddingTop);
            DraggableListView.this.layoutChildren();
            DraggableListView.this.invalidate();
            DraggableListView.this.isEnabled4 = false;
            DraggableListView.this.updateContent4(lastVisiblePosition, childAt3, false);
            this.timeMs2 = this.timeMs3;
            DraggableListView.this.post(this);
        }
    }

    public void setDragStartViewId(int i) {
        if (this.floatViewController instanceof DragSortController) {
            ((DragSortController) this.floatViewController).setStateValue6(i);
        }
    }
}
