package com.sds.android.ttpod.cmmusic.p077a;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.viewpager.widget.PagerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.sds.android.sdk.lib.util.StringUtils;

import com.sds.android.ttpod.R;
import com.sds.android.ttpod.cmmusic.p080d.CmmusicStatistic;
import com.sds.android.ttpod.cmmusic.p081e.AsyncImageLoader;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.sds.android.ttpod.cmmusic.a.b */
/* loaded from: classes.dex */
public class ImageAdapter extends PagerAdapter {

    /* renamed from: a */
    private ArrayList<HashMap<String, String>> stringList;

    /* renamed from: b */
    private List<View> viewList;

    /* renamed from: c */
    private Context context;

    /* renamed from: d */
    private AsyncImageLoader asyncImageLoader = new AsyncImageLoader();

    public ImageAdapter(ArrayList<HashMap<String, String>> arrayList, List<View> list, Context context) {
        this.viewList = list;
        this.stringList = arrayList;
        this.context = context;
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getCount() {
        return this.viewList.size();
    }

    @Override // android.support.v4.view.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    @Override // android.support.v4.view.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, final int i) {
        final ImageView imageView = (ImageView) this.viewList.get(i).findViewById(R.id.image);
        this.asyncImageLoader.getDrawableValue(this.stringList.get(i).get("img"), new AsyncImageLoader.ActionCallback() { // from class: com.sds.android.ttpod.cmmusic.a.b.1
            @Override // com.sds.android.ttpod.cmmusic.p081e.AsyncImageLoader.InterfaceC1029a
            /* renamed from: a */
            public void setupClickListeners(Drawable drawable, String str) {
                imageView.setBackground(drawable);
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.cmmusic.a.b.1.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        Intent intent = new Intent();
                        Bundle bundle = new Bundle();
                        bundle.putString("pagename", "AdSeatContent");
                        String str2 = (String) ((HashMap) ImageAdapter.this.stringList.get(i)).get("href");
                        if (StringUtils.equals(str2, "ttlink:a1")) {
                            CmmusicStatistic.updateContent10("tag_6");
                            intent.setAction("com.sds.android.ttpod.cmmusic.listen_control");
                            bundle.putString("href", "tag_6");
                        } else if (StringUtils.equals(str2, "ttlink:a2")) {
                            CmmusicStatistic.updateContent10("tag_7");
                            intent.setAction("com.sds.android.ttpod.cmmusic.listen_control");
                            bundle.putString("href", "tag_7");
                        } else if (StringUtils.equals(str2, "ttlink:a3")) {
                            CmmusicStatistic.updateContent10("tag_8");
                            intent.setAction("com.sds.android.ttpod.cmmusic.listen_control");
                            bundle.putString("href", "tag_8");
                        } else if (StringUtils.equals(str2, "ttlink:a4")) {
                            CmmusicStatistic.updateContent10("tag_9");
                            intent.setAction("com.sds.android.ttpod.cmmusic.listen_control");
                            bundle.putString("href", "tag_9");
                        } else if (StringUtils.equals(str2, "ttlink:a5")) {
                            CmmusicStatistic.updateContent10("tag_10");
                            intent.setAction("com.sds.android.ttpod.cmmusic.listen_control");
                            bundle.putString("href", "tag_10");
                        } else if (str2 != null && !str2.equals("")) {
                            intent.setAction("com.sds.android.ttpod.cmmusic.webview");
                            bundle.putString("href", str2);
                        }
                        intent.putExtras(bundle);
                        ImageAdapter.this.context.startActivity(intent);
                    }
                });
            }
        });
        viewGroup.removeView(this.viewList.get(i));
        viewGroup.addView(this.viewList.get(i));
        return this.viewList.get(i);
    }

    @Override // android.support.v4.view.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView(this.viewList.get(i));
    }
}
