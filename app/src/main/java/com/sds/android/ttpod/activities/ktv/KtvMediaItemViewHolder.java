package com.sds.android.ttpod.activities.ktv;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.component.p085b.MediaItemViewHolder;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import java.util.ArrayList;

/* renamed from: com.sds.android.ttpod.activities.ktv.d */
/* loaded from: classes.dex */
public class KtvMediaItemViewHolder extends MediaItemViewHolder implements View.OnClickListener {

    /* renamed from: a */
    private Button buttonKtv;

    /* renamed from: b */
    private Context context2;

    /* renamed from: c */
    private MediaItem mediaItem;

    /* renamed from: d */
    private View menuView3;

    public KtvMediaItemViewHolder(View view) {
        super(view);
        this.context2 = view.getContext();
        this.menuView3 = view.findViewById(R.id.menu_view);
        this.buttonKtv = (Button) view.findViewById(R.id.button_ktv);
        this.buttonKtv.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void updateContent3(boolean z) {
        if (z) {
            this.buttonKtv.setVisibility(View.VISIBLE);
            this.menuView3.setVisibility(View.GONE);
            return;
        }
        this.buttonKtv.setVisibility(View.GONE);
        this.menuView3.setVisibility(View.VISIBLE);
    }

    @Override // com.sds.android.ttpod.component.p085b.MediaItemViewHolder
    /* renamed from: a */
    public void updateFlagQuality(MediaItem mediaItem) {
        super.updateFlagQuality(mediaItem);
        this.mediaItem = mediaItem;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.mediaItem != null && this.context2 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new KtvSongInfo(this.mediaItem.getTitle(), this.mediaItem.getArtist()));
            KtvSongControl.getKtvSongControl().savePreferenceValue3(this.context2, arrayList);
        }
    }
}
