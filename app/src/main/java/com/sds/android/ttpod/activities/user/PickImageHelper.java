package com.sds.android.ttpod.activities.user;

import android.Manifest;
import android.app.Activity;
import android.content.ClipData;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Toast;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;

import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.p082a.BaseDialog;
import com.sds.android.ttpod.component.p085b.ActionItem;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.component.p087d.p088a.ListDialog;
import com.sds.android.ttpod.framework.TTPodConfig;
import java.io.File;

/* renamed from: com.sds.android.ttpod.activities.user.c */
/* loaded from: classes.dex */
public class PickImageHelper {

    /* renamed from: a */
    private static final String CONST_TEXT = TTPodConfig.getCachePath() + File.separator + ".temp.jpg";

    /* renamed from: b */
    private Activity activity;

    /* renamed from: c */
    private int stateValue;

    /* renamed from: d */
    private int stateValue2;

    /* renamed from: e */
    private String text;

    /* renamed from: f */
    private int stateValue3 = 3;

    public PickImageHelper(Activity activity) {
        this.activity = activity;
    }

    /* renamed from: a */
    public void updateContent(final int i, final CharSequence charSequence, final int i2, final int i3) {
        final ListDialog listDialog = new ListDialog(this.activity, new ActionItem[]{new ActionItem(0, 0, (int) R.string.userinfo_from_photo_galley), new ActionItem(1, 0, (int) R.string.userinfo_from_photo_camera)}, (BaseDialog.OnClickListener<? extends ListDialog>) null, (BaseDialog.OnClickListener<? extends ListDialog>) null);
        listDialog.setMiddleButton(R.string.cancel, null);
        listDialog.setTitle(charSequence);
        listDialog.setActionCallback2(new ActionItem.ActionCallback() { // from class: com.sds.android.ttpod.activities.user.c.1
            @Override // com.sds.android.ttpod.component.p085b.ActionItem.InterfaceC1135b
            /* renamed from: a */
            public void savePreferenceValue5(ActionItem actionItem, int i4) {
                listDialog.dismiss();
                switch (actionItem.getStateValue()) {
                    case 0:
                        PickImageHelper.this.checkCondition3(charSequence, i, i2, i3);
                        return;
                    case 1:
                        PickImageHelper.this.checkCondition(charSequence, i, i2, i3);
                        return;
                    default:
                        return;
                }
            }
        });
        listDialog.show();
    }

    /* renamed from: a */
    public boolean checkCondition3(CharSequence charSequence, int i, int i2, int i3) {
        try {
            handleIntent(new Intent("android.intent.action.PICK").setDataAndType(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "image/*"), charSequence, i, i2, i3);
            this.stateValue3 = 1;
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /* renamed from: a */
    public boolean checkCondition4(Fragment fragment, CharSequence charSequence, int i, int i2, int i3) {
        try {
            handleFragment2(fragment, new Intent("android.intent.action.PICK").setDataAndType(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "image/*"), charSequence, i, i2, i3);
            this.stateValue3 = 1;
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private Uri mCameraOutputUri;
    private File mCameraOutputFile;

    private Intent buildCameraIntent(Activity act) {
        File dir = new File(act.getCacheDir(), "camera");
        if (!dir.exists()) {
            dir.mkdirs();
        }
        this.mCameraOutputFile = new File(dir, "ttpod_cam_" + System.currentTimeMillis() + ".jpg");
        this.mCameraOutputUri = FileProvider.getUriForFile(act, act.getPackageName() + ".fileprovider", this.mCameraOutputFile);
        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        intent.putExtra(MediaStore.EXTRA_OUTPUT, this.mCameraOutputUri);
        intent.setClipData(ClipData.newRawUri("", this.mCameraOutputUri));
        intent.addFlags(Intent.FLAG_GRANT_WRITE_URI_PERMISSION | Intent.FLAG_GRANT_READ_URI_PERMISSION);
        return intent;
    }

    /* renamed from: b */
    public boolean checkCondition(CharSequence charSequence, int i, int i2, int i3) {
        try {
            if (ContextCompat.checkSelfPermission(this.activity, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this.activity, new String[]{Manifest.permission.CAMERA}, 10086);
                Toast.makeText(this.activity, "请授予相机权限后重试", Toast.LENGTH_SHORT).show();
                return false;
            }
            Intent intent = buildCameraIntent(this.activity);
            if (intent.resolveActivity(this.activity.getPackageManager()) == null) {
                Toast.makeText(this.activity, "未找到可用的相机应用", Toast.LENGTH_SHORT).show();
                return false;
            }
            this.activity.startActivityForResult(intent, i);
            this.stateValue = i2;
            this.stateValue2 = i3;
            this.stateValue3 = 2;
            return true;
        } catch (Throwable e) {
            LogUtils.error("PickImageHelper", "camera launch failed", e);
            Toast.makeText(this.activity, "无法打开相机: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            return false;
        }
    }

    /* renamed from: b */
    public boolean checkCondition2(Fragment fragment, CharSequence charSequence, int i, int i2, int i3) {
        try {
            Activity act = fragment.getActivity();
            if (act == null) {
                return false;
            }
            if (ContextCompat.checkSelfPermission(act, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(act, new String[]{Manifest.permission.CAMERA}, 10086);
                Toast.makeText(act, "请授予相机权限后重试", Toast.LENGTH_SHORT).show();
                return false;
            }
            Intent intent = buildCameraIntent(act);
            if (intent.resolveActivity(act.getPackageManager()) == null) {
                Toast.makeText(act, "未找到可用的相机应用", Toast.LENGTH_SHORT).show();
                return false;
            }
            fragment.startActivityForResult(intent, i);
            this.stateValue = i2;
            this.stateValue2 = i3;
            this.stateValue3 = 2;
            return true;
        } catch (Throwable e) {
            LogUtils.error("PickImageHelper", "fragment camera launch failed", e);
            return false;
        }
    }

    /* renamed from: a */
    private void handleIntent(Intent intent, CharSequence charSequence, int i, int i2, int i3) {
        this.activity.startActivityForResult(Intent.createChooser(intent.putExtra("return-data", false), charSequence), i);
        this.stateValue = i2;
        this.stateValue2 = i3;
    }

    /* renamed from: a */
    private void handleFragment2(Fragment fragment, Intent intent, CharSequence charSequence, int i, int i2, int i3) {
        fragment.startActivityForResult(Intent.createChooser(intent.putExtra("return-data", false), charSequence), i);
        this.stateValue = i2;
        this.stateValue2 = i3;
    }

    /* renamed from: a */
    public void handleUri(Uri uri, String str) {
        showActionPopup2(uri, str, this.stateValue, this.stateValue2);
    }

    /* renamed from: a */
    public void handleFragment(Fragment fragment, Uri uri, String str) {
        showActionPopup(fragment, uri, str, this.stateValue, this.stateValue2);
    }

    /* renamed from: a */
    public void showActionPopup2(Uri uri, String str, int i, int i2) {
        Uri uri2;
        this.text = str;
        if (this.stateValue3 == 2) {
            if (this.mCameraOutputFile != null && this.mCameraOutputFile.exists() && this.mCameraOutputFile.length() > 0) {
                uri2 = Uri.fromFile(this.mCameraOutputFile);
            } else if (this.mCameraOutputUri != null) {
                uri2 = copyContentUriToCache(this.activity, this.mCameraOutputUri);
            } else {
                File file = new File(CONST_TEXT);
                uri2 = file.exists() ? Uri.fromFile(file) : uri;
            }
        } else {
            uri2 = copyContentUriToCache(this.activity, uri);
        }
        if (uri2 == null) {
            PopupsUtils.updateContent((int) R.string.userinfo_can_not_open_image);
            return;
        }
        try {
            Intent cropIntent = new Intent(this.activity, CropImageActivity.class)
                    .putExtra("input", uri2)
                    .putExtra("output", str)
                    .putExtra("width", i)
                    .putExtra("height", i2)
                    .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            this.activity.startActivityForResult(cropIntent, 3);
        } catch (Exception e) {
            LogUtils.error("PickImageHelper", "无法启动剪切程序。", e);
        }
    }

    /* renamed from: a */
    public void showActionPopup(Fragment fragment, Uri uri, String str, int i, int i2) {
        Uri uri2;
        this.text = str;
        if (this.stateValue3 == 2) {
            if (this.mCameraOutputFile != null && this.mCameraOutputFile.exists() && this.mCameraOutputFile.length() > 0) {
                uri2 = Uri.fromFile(this.mCameraOutputFile);
            } else if (this.mCameraOutputUri != null) {
                uri2 = copyContentUriToCache(fragment.getActivity(), this.mCameraOutputUri);
            } else {
                File file = new File(CONST_TEXT);
                uri2 = file.exists() ? Uri.fromFile(file) : null;
            }
        } else {
            uri2 = copyContentUriToCache(fragment.getActivity(), uri);
        }
        if (uri2 == null) {
            PopupsUtils.updateContent((int) R.string.userinfo_can_not_open_image);
            return;
        }
        try {
            Intent cropIntent = new Intent(fragment.getActivity(), CropImageActivity.class)
                    .putExtra("input", uri2)
                    .putExtra("output", str)
                    .putExtra("width", i)
                    .putExtra("height", i2)
                    .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            fragment.startActivityForResult(cropIntent, 3);
        } catch (Exception e) {
            LogUtils.error("PickImageHelper", "无法启动剪切程序。", e);
        }
    }

    private static Uri copyContentUriToCache(Activity activity, Uri uri) {
        if (uri == null || activity == null) {
            return null;
        }
        if (!"content".equals(uri.getScheme())) {
            return uri;
        }
        File outFile = new File(activity.getCacheDir(), "pick_temp_" + System.currentTimeMillis() + ".jpg");
        try (java.io.InputStream is = activity.getContentResolver().openInputStream(uri);
             java.io.FileOutputStream fos = new java.io.FileOutputStream(outFile)) {
            if (is == null) {
                return uri;
            }
            byte[] buf = new byte[8192];
            int n;
            while ((n = is.read(buf)) > 0) {
                fos.write(buf, 0, n);
            }
            fos.flush();
            return Uri.fromFile(outFile);
        } catch (Exception e) {
            LogUtils.error("PickImageHelper", "copyContentUriToCache failed", e);
            return uri;
        }
    }

    /* renamed from: a */
    public void handleBundle2(Bundle bundle) {
        if (bundle != null) {
            bundle.putInt("width", this.stateValue);
            bundle.putInt("height", this.stateValue2);
            bundle.putString("path", this.text);
            bundle.putInt("pick_id", this.stateValue3);
        }
    }

    /* renamed from: b */
    public void handleBundle(Bundle bundle) {
        if (bundle != null) {
            this.stateValue = bundle.getInt("width", this.stateValue);
            this.stateValue2 = bundle.getInt("height", this.stateValue2);
            this.stateValue3 = bundle.getInt("pick_id", this.stateValue3);
            this.text = bundle.getString("path");
        }
    }
}
