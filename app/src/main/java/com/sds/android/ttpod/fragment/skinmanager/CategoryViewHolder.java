package com.sds.android.ttpod.fragment.skinmanager;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.sds.android.ttpod.R;

/* renamed from: com.sds.android.ttpod.fragment.skinmanager.a */
/* loaded from: classes.dex */
public class CategoryViewHolder {

    /* renamed from: a */
    private ImageView imageviewThumb;

    /* renamed from: b */
    private TextView categoryName;

    public CategoryViewHolder(View view) {
        this.imageviewThumb = (ImageView) view.findViewById(R.id.imageview_thumb);
        this.categoryName = (TextView) view.findViewById(R.id.category_name);
    }

    /* renamed from: a */
    public ImageView getImageviewThumb() {
        return this.imageviewThumb;
    }

    /* renamed from: b */
    public TextView getCategoryName() {
        return this.categoryName;
    }
}
