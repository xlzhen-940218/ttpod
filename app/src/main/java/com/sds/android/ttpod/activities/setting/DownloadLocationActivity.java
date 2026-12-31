package com.sds.android.ttpod.activities.setting;

import android.content.Intent;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.SDKVersionUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.activities.base.SlidingClosableActivity;
import com.sds.android.ttpod.activities.mediascan.FilePickerActivity;
import com.sds.android.ttpod.common.p082a.BaseDialog;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.component.p087d.p088a.MessageDialog;
import com.sds.android.ttpod.component.p087d.p088a.OptionalDialog;
import com.sds.android.ttpod.framework.TTPodConfig;
import com.sds.android.ttpod.framework.p106a.p107a.SPage;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.widget.CheckImageView;
import java.io.File;

/* loaded from: classes.dex */
public class DownloadLocationActivity extends SlidingClosableActivity {
    private static final int REQUEST_CODE_AUTO_DOWNLOAD_DIR = 0;
    private TextView mDownloadPathInfoTextView;
    private String mExtensionCardPath;
    private CheckImageView mExtensionSDCardCheckView;
    private String mStandardCardPath;
    private CheckImageView mStandardSDCardCheckView;
    private View mStoreOtherDirView;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.activities.base.SlidingClosableActivity, com.sds.android.ttpod.activities.base.ActionBarActivity, com.sds.android.ttpod.framework.base.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setPage(SPage.PAGE_DOWNLOAD_LOCATION);
        setContentView(R.layout.activity_download_location_layout);
        this.mStoreOtherDirView = findViewById(R.id.store_other_dir);
        this.mStoreOtherDirView.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.activities.setting.DownloadLocationActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String getAudioDownloadFolderPath = Preferences.getAudioDownloadFolderPath();
                if (SDKVersionUtils.sdkThan19()) {
                    getAudioDownloadFolderPath = TTPodConfig.getSongPath();
                }
                DownloadLocationActivity.this.startActivityForResult(new Intent(DownloadLocationActivity.this, FilePickerActivity.class).putExtra(FilePickerActivity.KEY_EXTRA_PATH, getAudioDownloadFolderPath).putExtra(FilePickerActivity.KEY_EXTRA_CHOICE_MODE, 1).putExtra(FilePickerActivity.KEY_EXTRA_NEW_FOLDER, true).putExtra(FilePickerActivity.KEY_EXTRA_SHOW_FILE_TYPE, 2), 0);
            }
        });
        SettingUtils.handleActionBarActivity(this);
        initSDCardPath();
        if (!StringUtils.isEmpty(this.mExtensionCardPath)) {
            findViewById(R.id.extension_sdcard).setVisibility(View.VISIBLE);
            initStandardSDCard(this.mStandardCardPath);
            initExtensionSDCard(this.mExtensionCardPath);
        } else {
            initStandardSDCard(this.mStandardCardPath);
        }
        this.mDownloadPathInfoTextView = (TextView) findViewById(R.id.download_path_info);
        this.mDownloadPathInfoTextView.setText(String.format(getResources().getString(R.string.download_path_info), Preferences.getAudioDownloadFolderPath()));
    }

    private void initSDCardPath() {
        String m8467b = EnvironmentUtils.StorageConfig.getSdcardPath();
        String m8460d = EnvironmentUtils.StorageConfig.getSecondarySdcardPath(this);
        this.mStandardCardPath = m8467b;
        this.mExtensionCardPath = m8460d;
        try {
            if (StringUtils.isEmpty(m8460d) || m8467b.equals(m8460d) || !checkSDCardPath(m8467b) || !checkSDCardPath(m8460d)) {
                this.mExtensionCardPath = "";
            } else if (SDKVersionUtils.sdkThan9() && Environment.isExternalStorageRemovable() && FileUtils.testDirPermissions(EnvironmentUtils.StorageConfig.getSdcardPath(), Environment.getExternalStorageDirectory().getCanonicalPath())) {
                this.mStandardCardPath = EnvironmentUtils.StorageConfig.getSecondarySdcardPath(this);
                this.mExtensionCardPath = EnvironmentUtils.StorageConfig.getSdcardPath();
            }
        } catch (Exception e) {
            this.mStandardCardPath = EnvironmentUtils.StorageConfig.getSdcardPath();
            this.mExtensionCardPath = "";
            e.printStackTrace();
        }
    }

    private void initStandardSDCard(String str) {
        TextView textView = (TextView) findViewById(R.id.standard_sdcard_storage_status);
        float totalSizeInGB = getTotalSizeInGB(str);
        float availableSizeInGB = getAvailableSizeInGB(str);
        textView.setText(String.format(textView.getText().toString(), Float.valueOf(totalSizeInGB), Float.valueOf(availableSizeInGB)));
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.standard_sdcard_progressbar);
        progressBar.setMax((int) totalSizeInGB);
        progressBar.setProgress((int) (totalSizeInGB - availableSizeInGB));
        final String str2 = getWritableBasePath(str) + File.separator + "song";
        if (!FileUtils.isDir(str2)) {
            FileUtils.createFolder(str2);
        }
        this.mStandardSDCardCheckView = (CheckImageView) findViewById(R.id.standard_sdcard_checkView);
        this.mStandardSDCardCheckView.updateContent(R.drawable.img_checkbox_multiselect_unchecked, R.drawable.img_checkbox_multiselect_checked);
        this.mStandardSDCardCheckView.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.activities.setting.DownloadLocationActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (!DownloadLocationActivity.this.mStandardSDCardCheckView.isChecked()) {
                    DownloadLocationActivity.this.setCheckViewById(R.id.standard_sdcard_checkView);
                    Preferences.setAudioDownloadFolderPath(str2);
                    DownloadLocationActivity.this.mDownloadPathInfoTextView.setText(String.format(DownloadLocationActivity.this.getResources().getString(R.string.download_path_info), str2));
                    //SUserUtils.m4956a(SAction.ACTION_SETTING_MUSIC_SAVE_STANDARD_SD, SPage.PAGE_NONE);
                }
            }
        });
        if (Preferences.getAudioDownloadFolderPath().equals(str2)) {
            setCheckViewById(R.id.standard_sdcard_checkView);
        }
    }

    private void initExtensionSDCard(String str) {
        TextView textView = (TextView) findViewById(R.id.extension_sdcard_storage_status);
        float totalSizeInGB = getTotalSizeInGB(str);
        float availableSizeInGB = getAvailableSizeInGB(str);
        textView.setText(String.format(textView.getText().toString(), Float.valueOf(totalSizeInGB), Float.valueOf(availableSizeInGB)));
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.extension_sdcard_progressbar);
        progressBar.setMax((int) totalSizeInGB);
        progressBar.setProgress((int) (totalSizeInGB - availableSizeInGB));
        this.mExtensionSDCardCheckView = (CheckImageView) findViewById(R.id.extension_sdcard_checkView);
        this.mExtensionSDCardCheckView.updateContent(R.drawable.img_checkbox_multiselect_unchecked, R.drawable.img_checkbox_multiselect_checked);
        final String str2 = getWritableBasePath(str) + File.separator + "song";
        if (!FileUtils.isDir(str2)) {
            FileUtils.createFolder(str2);
        }
        this.mExtensionSDCardCheckView.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.activities.setting.DownloadLocationActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (!DownloadLocationActivity.this.mExtensionSDCardCheckView.isChecked()) {
                    DownloadLocationActivity.this.setCheckViewById(R.id.extension_sdcard_checkView);
                    try {
                        Preferences.setAudioDownloadFolderPath(str2);
                        DownloadLocationActivity.this.mDownloadPathInfoTextView.setText(String.format(DownloadLocationActivity.this.getResources().getString(R.string.download_path_info), str2));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    if (SDKVersionUtils.sdkThan19() && Preferences.isDownloadChoseDialogEnable()) {
                        PopupsUtils.getOptionalDialog2(DownloadLocationActivity.this, (int) R.string.never_show_again, "通知", DownloadLocationActivity.this.getString(R.string.download_chose_tip_info), (BaseDialog.OnClickListener<OptionalDialog>) null).setMiddleButton(R.string.i_known, new BaseDialog.OnClickListener<OptionalDialog>() { // from class: com.sds.android.ttpod.activities.setting.DownloadLocationActivity.3.1
                            @Override // com.sds.android.ttpod.common.p082a.BaseDialog.InterfaceC1064a
                            /* renamed from: a  reason: avoid collision after fix types in other method */
                            public void onClick(OptionalDialog optionalDialog) {
                                Preferences.setDownloadChoseDialogEnable(!optionalDialog.checkCondition());
                            }
                        });
                    }
                    //SUserUtils.m4956a(SAction.ACTION_SETTING_MUSIC_SAVE_EXTERN_SD, SPage.PAGE_NONE);
                }
            }
        });
        if (Preferences.getAudioDownloadFolderPath().equals(str2)) {
            setCheckViewById(R.id.extension_sdcard_checkView);
        }
    }

    private String getWritableBasePath(String str) {
        String str2 = str + File.separator + "ttpod";
        if (SDKVersionUtils.sdkThan19() && this.mExtensionCardPath.equals(str) && !this.mExtensionCardPath.equals(EnvironmentUtils.StorageConfig.getSdcardPath())) {
            str2 = EnvironmentUtils.StorageConfig.getDataPath(this, EnvironmentUtils.StorageConfig.SdcardType.SECOND_SD_CARD);
        }
        if (!FileUtils.isDir(str2)) {
            FileUtils.createFolder(str2);
        }
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCheckViewById(int i) {
        if (i == R.id.standard_sdcard_checkView) {
            trySetCheckView(this.mStandardSDCardCheckView, true);
            trySetCheckView(this.mExtensionSDCardCheckView, false);
        } else if (i == R.id.extension_sdcard_checkView) {
            trySetCheckView(this.mStandardSDCardCheckView, false);
            trySetCheckView(this.mExtensionSDCardCheckView, true);
        } else {
            trySetCheckView(this.mStandardSDCardCheckView, false);
            trySetCheckView(this.mExtensionSDCardCheckView, false);
        }
    }

    void trySetCheckView(CheckImageView checkImageView, boolean z) {
        if (checkImageView != null) {
            checkImageView.setChecked(z);
        }
    }

    private float getTotalSizeInGB(String str) {
        StatFs statFs = new StatFs(new File(str).getPath());
        return (statFs.getBlockCount() * statFs.getBlockSize()) / 1.0737418E9f;
    }

    private float getAvailableSizeInGB(String str) {
        StatFs statFs = new StatFs(new File(str).getPath());
        return (statFs.getAvailableBlocks() * statFs.getBlockSize()) / 1.0737418E9f;
    }

    private boolean checkSDCardPath(String str) {
        Long valueOf = Long.valueOf(System.currentTimeMillis());
        String str2 = getWritableBasePath(str) + File.separator + valueOf.toString();
        FileUtils.createFile(str2);
        if (FileUtils.exists(str2)) {
            FileUtils.exists(str2);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 0 && i2 == -1) {
            String stringExtra = intent.getStringExtra(FilePickerActivity.KEY_EXTRA_SELECTED_FILES);
            if (!EnvironmentUtils.StorageConfig.isPathWritable(stringExtra)) {
                final File file = new File(EnvironmentUtils.StorageConfig.getMediaStoreAuthorityPath(this), "song");
                MessageDialog messageDialog = new MessageDialog(this, getString(R.string.change_to_valid_path, new Object[]{file.getAbsolutePath()}), new BaseDialog.OnClickListener<MessageDialog>() { // from class: com.sds.android.ttpod.activities.setting.DownloadLocationActivity.4
                    @Override // com.sds.android.ttpod.common.p082a.BaseDialog.InterfaceC1064a
                    /* renamed from: a  reason: avoid collision after fix types in other method */
                    public void onClick(MessageDialog messageDialog2) {
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        DownloadLocationActivity.this.updateDownloadPath(file.getAbsolutePath());
                    }
                }, (BaseDialog.OnClickListener<MessageDialog>) null);
                messageDialog.setTitle(R.string.invalid_download_path);
                messageDialog.show();
                return;
            }
            updateDownloadPath(stringExtra);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDownloadPath(String str) {
        String str2 = getWritableBasePath(this.mStandardCardPath) + File.separator + "song";
        String str3 = getWritableBasePath(this.mExtensionCardPath) + File.separator + "song";
        FileUtils.createFolder(str);
        if (!StringUtils.isEmpty(str) && str.equals(str2)) {
            setCheckViewById(R.id.standard_sdcard_checkView);
        } else if (!StringUtils.isEmpty(str) && str.equals(str3)) {
            setCheckViewById(R.id.extension_sdcard_checkView);
        } else {
            setCheckViewById(-1);
        }
        Preferences.setAudioDownloadFolderPath(str);
        this.mDownloadPathInfoTextView.setText(String.format(getResources().getString(R.string.download_path_info), str));
    }
}
