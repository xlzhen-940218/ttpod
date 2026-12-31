package com.sds.android.ttpod.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.sds.android.sdk.lib.request.Extra;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import com.sds.android.ttpod.framework.p106a.ListUtils;
import com.sds.android.ttpod.framework.p106a.Pager;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class SimpleSongView extends FrameLayout implements ThemeManager.OnThemeLoadedListener {

    /* renamed from: l */
    private static final int CONST_VALUE6 = (int) (0.4d * DisplayUtils.getHeight());

    /* renamed from: a */
    protected TextView findSongSectionTitle;

    /* renamed from: b */
    protected SimpleGridView findSongSectionGridView;

    /* renamed from: c */
    protected ColorStateList colorStateList;

    /* renamed from: d */
    protected TextView textChangeData;

    /* renamed from: e */
    protected View layoutTitle;

    /* renamed from: f */
    protected View layoutGridview;

    /* renamed from: g */
    protected Pager pager;

    /* renamed from: h */
    protected Integer integer;

    /* renamed from: i */
    protected View.OnClickListener onClickListener10;

    /* renamed from: j */
    protected ActionCallback19 actionCallback19;

    /* renamed from: k */
    protected ActionCallback21 actionCallback21;

    /* renamed from: m */
    private ActionCallback20 actionCallback20;

    /* renamed from: n */
    private ImageView imageChangeDataAnim;

    /* renamed from: o */
    private Animation animation3;

    /* renamed from: p */
    private View.OnLongClickListener onLongClickListener2;

    /* renamed from: com.sds.android.ttpod.widget.SimpleSongView$a */
    /* loaded from: classes.dex */
    public interface ActionCallback19 {
        /* renamed from: a */
        void updateContent32(int i, int i2);
    }

    /* renamed from: com.sds.android.ttpod.widget.SimpleSongView$b */
    /* loaded from: classes.dex */
    public interface ActionCallback20 {
        /* renamed from: a */
        void updateContent41(Object obj);
    }

    /* renamed from: com.sds.android.ttpod.widget.SimpleSongView$c */
    /* loaded from: classes.dex */
    public interface ActionCallback21 {
        /* renamed from: a */
        void updateContent31(Object obj);
    }

    /* renamed from: a */
    protected abstract int computeValue22();

    /* renamed from: b */
    protected abstract void applyThemeStyle7(View view, Object obj);

    public SimpleSongView(Context context) {
        this(context, null);
    }

    public SimpleSongView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.actionCallback20 = null;
        this.onClickListener10 = new View.OnClickListener() { // from class: com.sds.android.ttpod.widget.SimpleSongView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (SimpleSongView.this.actionCallback20 != null) {
                    SimpleSongView.this.actionCallback20.updateContent41(view.getTag(R.id.view_bind_data));
                }
            }
        };
        this.onLongClickListener2 = new View.OnLongClickListener() { // from class: com.sds.android.ttpod.widget.SimpleSongView.3
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                if (SimpleSongView.this.actionCallback21 != null) {
                    SimpleSongView.this.actionCallback21.updateContent31(view.getTag(R.id.view_bind_data));
                    return true;
                }
                return true;
            }
        };
        initFindSongInnerSectionLayout(context);
    }

    public SimpleSongView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.actionCallback20 = null;
        this.onClickListener10 = new View.OnClickListener() { // from class: com.sds.android.ttpod.widget.SimpleSongView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (SimpleSongView.this.actionCallback20 != null) {
                    SimpleSongView.this.actionCallback20.updateContent41(view.getTag(R.id.view_bind_data));
                }
            }
        };
        this.onLongClickListener2 = new View.OnLongClickListener() { // from class: com.sds.android.ttpod.widget.SimpleSongView.3
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                if (SimpleSongView.this.actionCallback21 != null) {
                    SimpleSongView.this.actionCallback21.updateContent31(view.getTag(R.id.view_bind_data));
                    return true;
                }
                return true;
            }
        };
        initFindSongInnerSectionLayout(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void initFindSongInnerSectionLayout(Context context) {
        LayoutInflater.from(context).inflate(R.layout.find_song_inner_section_layout, (ViewGroup) this, true);
        this.findSongSectionTitle = (TextView) findViewById(R.id.find_song_section_title);
        this.layoutTitle = findViewById(R.id.layout_title);
        this.pager = new Pager();
        this.textChangeData = (TextView) findViewById(R.id.text_change_data);
        this.textChangeData.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.widget.SimpleSongView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (SimpleSongView.this.actionCallback19 != null) {
                    SimpleSongView.this.performAction39();
                    SimpleSongView.this.actionCallback19.updateContent32(SimpleSongView.this.pager.getCurrentPage(), SimpleSongView.this.integer.intValue());
                }
            }
        });
        this.imageChangeDataAnim = (ImageView) findViewById(R.id.image_change_data_anim);
        this.animation3 = AnimationUtils.loadAnimation(context, R.anim.unlimited_rotate);
        this.animation3.setRepeatCount(-1);
        this.layoutGridview = findViewById(R.id.layout_gridview);
        this.findSongSectionGridView = (SimpleGridView) findViewById(R.id.find_song_section_grid_view);
        this.findSongSectionTitle.setText(computeValue22());
        onThemeLoaded();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void performAction39() {
        this.textChangeData.setVisibility(View.GONE);
        this.imageChangeDataAnim.setVisibility(View.VISIBLE);
        this.imageChangeDataAnim.startAnimation(this.animation3);
    }

    public void onThemeLoaded() {
        ThemeManager.applyTheme(this.findSongSectionTitle, ThemeElement.TILE_TEXT);
        ThemeManager.applyTheme(this.textChangeData, ThemeElement.TILE_TEXT);
        ThemeManager.applyTheme(this.layoutTitle, ThemeElement.TILE_MASK);
        ThemeManager.applyTheme(this.layoutGridview, ThemeElement.TILE_BACKGROUND);
    }

    /* renamed from: a */
    public void handleArrayList(ArrayList arrayList, int i) {
        if (!ListUtils.isEmpty(arrayList)) {
            int size = arrayList.size();
            if (size > i) {
                size = i - 1;
            }
            this.findSongSectionGridView.removeAllViews();
            this.findSongSectionGridView.setVisibility(View.VISIBLE);
            for (int i2 = 0; i2 < size; i2++) {
                Object obj = arrayList.get(i2);
                View getViewValue7 = getViewValue7();
                getViewValue7.setTag(R.id.view_tag_index, Integer.valueOf(i2));
                applyThemeStyle7(getViewValue7, obj);
                this.findSongSectionGridView.addView(getViewValue7);
                bindViews6(getViewValue7, obj);
            }
        }
    }

    public void setOnSectionViewItemClickListener(ActionCallback20 interfaceC2231b) {
        this.actionCallback20 = interfaceC2231b;
    }

    public int getSectionItemCount() {
        return this.findSongSectionGridView.getChildCount();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setSectionItemTextColor(ColorStateList colorStateList) {
        if (this.findSongSectionGridView != null && this.findSongSectionGridView.getChildCount() != 0) {
            handleViewGroup((ViewGroup) this.findSongSectionGridView, colorStateList);
        }
    }

    /* renamed from: a */
    private void handleViewGroup(ViewGroup viewGroup, ColorStateList colorStateList) {
        if (viewGroup != null && viewGroup.getChildCount() != 0) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof ViewGroup) {
                    handleViewGroup((ViewGroup) childAt, colorStateList);
                } else if (childAt instanceof TextView) {
                    ((TextView) childAt).setTextColor(colorStateList);
                }
            }
        }
    }

    /* renamed from: b */
    protected View getViewValue7() {
        View inflate = View.inflate(getContext(), R.layout.picture_with_bottom_text, null);
        TextView textView = (TextView) inflate.findViewById(R.id.item_name);
        if (this.colorStateList != null) {
            textView.setTextColor(this.colorStateList);
        }
        return inflate;
    }

    /* renamed from: a */
    protected void bindViews6(View view, Object obj) {
        View findViewById = view.findViewById(R.id.item_click_view);
        findViewById.setTag(R.id.view_bind_data, obj);
        findViewById.setOnClickListener(this.onClickListener10);
        findViewById.setOnLongClickListener(this.onLongClickListener2);
    }

    public void setOnChangeDataClickListener(ActionCallback19 interfaceC2230a) {
        this.actionCallback19 = interfaceC2230a;
    }

    public void setOnSectionViewItemLongClickListener(ActionCallback21 interfaceC2232c) {
        this.actionCallback21 = interfaceC2232c;
    }

    public void setTitle(String str) {
        this.findSongSectionTitle.setText(str);
    }

    /* renamed from: a */
    public void updateContent33(boolean z) {
        this.layoutTitle.setVisibility(z ? View.VISIBLE : View.GONE);
    }

    public TextView getChangeDataTextView() {
        return this.textChangeData;
    }

    public String getTitle() {
        return this.findSongSectionTitle == null ? "" : this.findSongSectionTitle.getText().toString();
    }

    public void setPager(Extra extra) {
        int getAllPage = extra.getAllPage();
        if (this.pager.getCurrentPage() == 1) {
            if (getAllPage == 0) {
                getAllPage = 1;
            }
            this.pager.setTotalPages(getAllPage);
        }
        this.pager.setCurrentPage(this.pager.getCurrentPage() >= this.pager.getLastPage() ? 1 : this.pager.getNextPage());
        this.textChangeData.setVisibility(getAllPage > 1 ? View.VISIBLE : View.INVISIBLE);
    }

    public void setPageSize(Integer num) {
        this.integer = num;
    }
}
