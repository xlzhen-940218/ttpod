package com.sds.android.ttpod.activities.user;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.framework.p106a.WindowCompatUtils;
import com.sds.android.ttpod.widget.CropImageView;
import java.io.File;

/* loaded from: classes.dex */
public class CropImageActivity extends Activity {

    /* renamed from: a */
    private CropImageView cropview;

    /* renamed from: b */
    private String text;

    /* renamed from: c */
    private View linearylayoutCropCancel;

    /* renamed from: d */
    private View linearylayoutCropSave;

    /* renamed from: e */
    private View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.sds.android.ttpod.activities.user.CropImageActivity.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            view.setEnabled(false);
            int id = view.getId();
            if (id == R.id.linearylayout_crop_cancel) {
                CropImageActivity.this.setResult(0);
                CropImageActivity.this.finish();
            } else if (id == R.id.linearylayout_crop_save) {
                if (CropImageActivity.this.cropview.checkCondition2(CropImageActivity.this.text)) {
                    CropImageActivity.this.setResult(-1);
                } else {
                    PopupsUtils.updateContent((int) R.string.userinfo_save_croped_image_error);
                    CropImageActivity.this.setResult(0);
                }
                CropImageActivity.this.finish();
            }
        }
    };

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.activity_crop_image);
        WindowCompatUtils.setFullScreen(this, true);
        this.linearylayoutCropCancel = findViewById(R.id.linearylayout_crop_cancel);
        this.linearylayoutCropCancel.setOnClickListener(this.onClickListener);
        this.linearylayoutCropSave = findViewById(R.id.linearylayout_crop_save);
        this.linearylayoutCropSave.setOnClickListener(this.onClickListener);
        Intent intent = getIntent();
        Uri uri = (Uri) intent.getParcelableExtra("input");
        this.text = intent.getStringExtra("output");
        if (TextUtils.isEmpty(this.text)) {
            PopupsUtils.showPopup2("没有正确的文件路径，无法启动切图程序");
            return;
        }
        new File(this.text).getParentFile().mkdirs();
        this.cropview = (CropImageView) findViewById(R.id.cropView);
        this.cropview.updateContent(intent.getIntExtra("width", 0), intent.getIntExtra("height", 0));
        this.cropview.setImageURI(uri);
    }
}
