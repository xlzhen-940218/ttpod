package com.sds.android.ttpod.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.util.AttributeSet;
import com.sds.android.ttpod.R;

/* loaded from: classes.dex */
public class UserAvatarView extends RoundedImageView {

    /* renamed from: b */
    private Bitmap bitmap;

    /* renamed from: c */
    private boolean isEnabled;

    public UserAvatarView(Context context) {
        super(context);
        this.isEnabled = false;
    }

    public UserAvatarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public UserAvatarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isEnabled = false;
        this.bitmap = BitmapFactory.decodeResource(getResources(), R.drawable.img_user_v);
    }

    public void setVFlagVisible(boolean z) {
        this.isEnabled = z;
        invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RoundedDrawable roundedDrawable = (RoundedDrawable) getDrawable();
        if (this.isEnabled) {
            canvas.drawBitmap(this.bitmap, (getWidth() * 0.84f) - (this.bitmap.getWidth() * 0.6f), (getHeight() * 0.84f) - (this.bitmap.getHeight() * 0.6f), roundedDrawable.getPaint());
        }
    }
}
