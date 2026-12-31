package com.sds.android.ttpod.fragment.skinmanager;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.sds.android.ttpod.R;

/* renamed from: com.sds.android.ttpod.fragment.skinmanager.b */
/* loaded from: classes.dex */
public class ThemeViewHolder {

    /* renamed from: a */
    private ImageView imageviewCheck;

    /* renamed from: b */
    private ImageView imageviewThumb;

    /* renamed from: c */
    private ImageView imageNewSkin;

    /* renamed from: d */
    private ProgressBar progressbarSkinDownload;

    /* renamed from: e */
    private TextView skinName;

    /* renamed from: f */
    private TextView downloadHint;

    /* renamed from: g */
    private View viewDownloadStartIcon;

    /* renamed from: h */
    private View downloadArea;

    /* renamed from: i */
    private View view;

    /* renamed from: j */
    private View updateClickArea;

    public ThemeViewHolder(View view) {
        this.view = view;
        this.imageviewCheck = (ImageView) view.findViewById(R.id.imageview_check);
        this.imageviewThumb = (ImageView) view.findViewById(R.id.imageview_thumb);
        try {
            this.imageviewThumb.setImageResource(R.drawable.img_skin_default_thumbnail);
        } catch (OutOfMemoryError e) {
            e.printStackTrace();
        }
        this.imageNewSkin = (ImageView) view.findViewById(R.id.image_new_skin);
        this.updateClickArea = view.findViewById(R.id.update_click_area);
        this.progressbarSkinDownload = (ProgressBar) view.findViewById(R.id.progressbar_skin_download);
        this.skinName = (TextView) view.findViewById(R.id.skin_name);
        this.downloadHint = (TextView) view.findViewById(R.id.download_hint);
        this.viewDownloadStartIcon = view.findViewById(R.id.view_download_start_icon);
        this.downloadArea = view.findViewById(R.id.download_area);
    }

    /* renamed from: a */
    public ImageView getImageviewCheck() {
        return this.imageviewCheck;
    }

    /* renamed from: b */
    public ImageView getImageviewThumb() {
        return this.imageviewThumb;
    }

    /* renamed from: c */
    public ProgressBar getProgressbarSkinDownload() {
        return this.progressbarSkinDownload;
    }

    /* renamed from: d */
    public TextView getSkinName() {
        return this.skinName;
    }

    /* renamed from: e */
    public TextView getDownloadHint() {
        return this.downloadHint;
    }

    /* renamed from: f */
    public View getViewDownloadStartIcon() {
        return this.viewDownloadStartIcon;
    }

    /* renamed from: g */
    public View getDownloadArea() {
        return this.downloadArea;
    }

    /* renamed from: h */
    public View getViewValue() {
        return this.view;
    }

    /* renamed from: i */
    public ImageView getImageNewSkin() {
        return this.imageNewSkin;
    }

    /* renamed from: j */
    public View getUpdateClickArea() {
        return this.updateClickArea;
    }
}
