package com.sds.android.ttpod.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AbsListView;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.sds.android.sdk.lib.util.SDKVersionUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;

/* loaded from: classes.dex */
public class HeaderFooterGridView extends LinearLayout implements ThemeManager.OnThemeLoadedListener {

    /* renamed from: a */
    private ImageView imgRightMenuArrowUp;

    /* renamed from: b */
    private ImageView imgRightMenuArrowDown;

    /* renamed from: c */
    private GridView gridview;

    /* renamed from: d */
    private boolean isEnabled32;

    /* renamed from: e */
    private View.OnClickListener onClickListener6;

    /* renamed from: f */
    private View.OnClickListener onClickListener7;

    public HeaderFooterGridView(Context context) {
        super(context);
        this.isEnabled32 = false;
        this.onClickListener6 = new View.OnClickListener() { // from class: com.sds.android.ttpod.widget.HeaderFooterGridView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (view != null) {
                    HeaderFooterGridView.this.gridview.smoothScrollToPosition(HeaderFooterGridView.this.gridview.getTop());
                }
            }
        };
        this.onClickListener7 = new View.OnClickListener() { // from class: com.sds.android.ttpod.widget.HeaderFooterGridView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (view != null) {
                    HeaderFooterGridView.this.gridview.smoothScrollToPosition(HeaderFooterGridView.this.gridview.getBottom());
                }
            }
        };
    }

    public HeaderFooterGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isEnabled32 = false;
        this.onClickListener6 = new View.OnClickListener() { // from class: com.sds.android.ttpod.widget.HeaderFooterGridView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (view != null) {
                    HeaderFooterGridView.this.gridview.smoothScrollToPosition(HeaderFooterGridView.this.gridview.getTop());
                }
            }
        };
        this.onClickListener7 = new View.OnClickListener() { // from class: com.sds.android.ttpod.widget.HeaderFooterGridView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (view != null) {
                    HeaderFooterGridView.this.gridview.smoothScrollToPosition(HeaderFooterGridView.this.gridview.getBottom());
                }
            }
        };
        setOrientation(1);
        LayoutInflater.from(context).inflate(R.layout.header_footer_gridview, this);
        this.imgRightMenuArrowUp = (ImageView) findViewById(R.id.img_right_menu_arrow_up);
        this.imgRightMenuArrowDown = (ImageView) findViewById(R.id.img_right_menu_arrow_down);
        this.gridview = (GridView) findViewById(R.id.gridview);
        if (SDKVersionUtils.sdkThan8()) {
            this.imgRightMenuArrowUp.setOnClickListener(this.onClickListener6);
            this.imgRightMenuArrowDown.setOnClickListener(this.onClickListener7);
            this.gridview.setOnScrollListener(new AbsListView.OnScrollListener() { // from class: com.sds.android.ttpod.widget.HeaderFooterGridView.3
                @Override // android.widget.AbsListView.OnScrollListener
                public void onScrollStateChanged(AbsListView absListView, int i) {
                    int firstVisiblePosition = absListView.getFirstVisiblePosition();
                    int childCount = absListView.getChildCount();
                    int count = HeaderFooterGridView.this.gridview.getCount();
                    if (childCount != 0) {
                        if (HeaderFooterGridView.this.gridview.getBottom() - HeaderFooterGridView.this.gridview.getTop() >= absListView.getChildAt(childCount - 1).getBottom() - absListView.getChildAt(0).getTop()) {
                            HeaderFooterGridView.this.imgRightMenuArrowUp.setVisibility(View.INVISIBLE);
                            HeaderFooterGridView.this.imgRightMenuArrowDown.setVisibility(View.INVISIBLE);
                            return;
                        }
                        if (firstVisiblePosition == 0 && HeaderFooterGridView.this.isEnabled32 && absListView.getChildAt(0).getTop() >= 0) {
                            HeaderFooterGridView.this.isEnabled32 = false;
                        }
                        if (firstVisiblePosition + childCount == count && !HeaderFooterGridView.this.isEnabled32 && absListView.getChildAt(childCount - 1).getBottom() <= HeaderFooterGridView.this.gridview.getBottom() - HeaderFooterGridView.this.gridview.getTop()) {
                            HeaderFooterGridView.this.isEnabled32 = true;
                        }
                        if (HeaderFooterGridView.this.isEnabled32) {
                            HeaderFooterGridView.this.imgRightMenuArrowUp.setVisibility(View.VISIBLE);
                            HeaderFooterGridView.this.imgRightMenuArrowDown.setVisibility(View.INVISIBLE);
                            return;
                        }
                        HeaderFooterGridView.this.imgRightMenuArrowUp.setVisibility(View.INVISIBLE);
                        HeaderFooterGridView.this.imgRightMenuArrowDown.setVisibility(View.VISIBLE);
                    }
                }

                @Override // android.widget.AbsListView.OnScrollListener
                public void onScroll(AbsListView absListView, int i, int i2, int i3) {
                    onScrollStateChanged(absListView, 2);
                }
            });
            return;
        }
        this.imgRightMenuArrowUp.setVisibility(View.GONE);
        this.imgRightMenuArrowDown.setVisibility(View.GONE);
    }

    public GridView getGridView() {
        return this.gridview;
    }

    @Override // com.sds.android.ttpod.framework.modules.theme.ThemeManager.OnThemeLoadedListener
    public void onThemeLoaded() {
        ThemeManager.applyTheme(this.imgRightMenuArrowUp, ThemeElement.SETTING_ARROW_UP_IMAGE);
        ThemeManager.applyTheme(this.imgRightMenuArrowDown, ThemeElement.SETTING_ARROW_DOWN_IMAGE);
    }
}
