package com.sds.android.ttpod.component.p085b;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.sds.android.ttpod.R;

/* renamed from: com.sds.android.ttpod.component.b.c */
/* loaded from: classes.dex */
public abstract class Card {

    /* renamed from: a */
    private Context context;

    /* renamed from: b */
    private TextView cardTitle;

    /* renamed from: c */
    private ViewGroup cardContent;

    /* renamed from: d */
    private View view;

    /* renamed from: b */
    protected abstract void performAction();

    public Card(Context context, int i) {
        this.context = context;
        this.view = View.inflate(context, R.layout.activity_setting_card, null);
        this.cardContent = (ViewGroup) this.view.findViewById(R.id.card_content);
        this.cardTitle = (TextView) this.view.findViewById(R.id.card_title);
        this.cardTitle.setText(i);
    }

    /* renamed from: d */
    public Context getContextValue() {
        return this.context;
    }

    /* renamed from: a */
    public void updateContent(boolean z) {
        this.cardTitle.setVisibility(z ? View.VISIBLE : View.GONE);
    }

    /* renamed from: e */
    public View getViewValue() {
        return this.view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public ViewGroup getCardContent() {
        return this.cardContent;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void handleView(View view) {
        this.cardContent.addView(view);
    }
}
