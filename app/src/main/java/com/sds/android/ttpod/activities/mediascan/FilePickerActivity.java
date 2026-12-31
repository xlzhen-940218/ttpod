package com.sds.android.ttpod.activities.mediascan;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.sds.android.sdk.lib.p065e.TaskScheduler;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.activities.base.SlidingClosableActivity;
import com.sds.android.ttpod.common.p082a.BaseDialog;
import com.sds.android.ttpod.common.widget.IconTextView;
import com.sds.android.ttpod.component.ActionBarController;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.component.p087d.p088a.EditTextDialog;
import com.sds.android.ttpod.framework.p106a.p107a.SPage;
import com.sds.android.ttpod.utils.ListViewUtils;

import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Stack;

/* loaded from: classes.dex */
public class FilePickerActivity extends SlidingClosableActivity {
    public static final int CHOICE_MODE_MULTI = 2;
    public static final int CHOICE_MODE_SINGLE = 1;
    public static final int CONFIRMYPE_ADD = 1;
    public static final int CONFIRMYPE_CONFIRM = 0;
    public static final int CONFIRMYPE_SCAN = 2;
    public static final int CONFIRMYPE_UNKNOWN = 3;
    public static final String DEFAULT_MEDIA_FILE_EXTENSIONS = "mp3|wma|aac|m4a|amr|ape|flac|awb|imy|mid|midi|oga|ogg|ota|rtttl|rtx|smf|wav|xmf|cue|";
    public static final int FILE_TYPE_ALL = 0;
    public static final int FILE_TYPE_DIRECTORY = 2;
    public static final int FILE_TYPE_FILE = 1;
    public static final String KEY_EXTRA_CHOICE_MODE = "key_choice_mode";
    public static final String KEY_EXTRA_CONFIRMYPE = "confirm_text";
    public static final String KEY_EXTRA_EXCLUDED_EXTENSIONS = "key_extensions";
    public static final String KEY_EXTRA_INCLUDE_EXTENSIONS = "";
    public static final String KEY_EXTRA_ISSELECT_MEDIA = "isselect_media";
    public static final String KEY_EXTRA_NEW_FOLDER = "key_create_new_folder";
    public static final String KEY_EXTRA_PATH = "key_path";
    public static final String KEY_EXTRA_SELECTED_FILES = "selected_files";
    public static final String KEY_EXTRA_SHOW_FILE_TYPE = "key_file_or_directory";
    private static final String TAG = "FilePickerActivity";
    private ListItemAdapter4 mAdapter;
    private int mConfirmButtonTextId;
    private String mEntryPath;
    private boolean mIsNewFolderEnable;
    private ListView mListView;
    private ActionBarController.ViewHolder mSelectAction;
    private TextView mTextViewHeader;
    private TextView mTextViewHeaderIcon;
    private int mToastId;
    private static final File EXTERNAL_STORAGE_DIRECTORY = new File(EnvironmentUtils.StorageConfig.getSdcardPath());
    private static final List<String> EMPTY_STRING_LIST = new ArrayList();
    private String mExcludedExtensions = "";
    private String mIncludeExtensions = "";
    private int mShowFileType = 0;
    private int mChoiceMode = 2;
    private Stack<Integer> mPositionsStack = new Stack<>();
    private View.OnClickListener mOnClickListener = new View.OnClickListener() { // from class: com.sds.android.ttpod.activities.mediascan.FilePickerActivity.4
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id = view.getId();
            if (id == R.id.button_filepicker_confirm) {
                FilePickerActivity.this.saveSelectAndFinish();
            } else if (id == R.id.textview_mediascan_filepicker_item_folder || id == R.id.textview_mediascan_filepicker_item_title) {
                FilePickerActivity.this.doUpperPath();
            }
        }
    };

    @Override // com.sds.android.ttpod.activities.base.SlidingClosableActivity, com.sds.android.ttpod.activities.base.ActionBarActivity, com.sds.android.ttpod.framework.base.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_mediascan_filepicker);
        setPage(SPage.PAGE_SCAN_MUSIC_CUSTOM);
        onNewIntent(getIntent());
        initActionBar();
        this.mListView = (ListView) findViewById(R.id.listview_mediascan_filepicker);
        this.mListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.sds.android.ttpod.activities.mediascan.FilePickerActivity.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                int getDataPosition = ListViewUtils.getDataPosition(FilePickerActivity.this.mListView.getHeaderViewsCount(), i, FilePickerActivity.this.mAdapter.getCount());
                if (getDataPosition <= -1) {
                    return;
                }
                if (FileUtils.isDir(FilePickerActivity.this.mAdapter.getItem(getDataPosition).text14)) {
                    FilePickerActivity.this.mAdapter.updateContent61(FilePickerActivity.this.mAdapter.getItem(getDataPosition).text14, false, getDataPosition, FilePickerActivity.EMPTY_STRING_LIST);
                } else {
                    FilePickerActivity.this.mAdapter.refreshListData32(FilePickerActivity.this.mAdapter.getItem(getDataPosition).text14);
                }
            }
        });
        View inflate = getLayoutInflater().inflate(R.layout.mediascan_filepicker_header, (ViewGroup) this.mListView, false);
        this.mListView.addHeaderView(inflate);
        this.mTextViewHeaderIcon = (TextView) inflate.findViewById(R.id.textview_mediascan_filepicker_item_folder);
        this.mTextViewHeaderIcon.setOnClickListener(this.mOnClickListener);
        this.mTextViewHeader = (TextView) inflate.findViewById(R.id.textview_mediascan_filepicker_item_title);
        this.mTextViewHeader.setOnClickListener(this.mOnClickListener);
        Button button = (Button) findViewById(R.id.button_filepicker_confirm);
        button.setOnClickListener(this.mOnClickListener);
        button.setText(this.mConfirmButtonTextId);
        this.mAdapter = new ListItemAdapter4(this.mEntryPath);
        this.mListView.setAdapter((ListAdapter) this.mAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSelectAllAction() {
        this.mSelectAction.setDataValue((Object) this.mSelectAction);
        this.mSelectAction.setImageText(R.string.icon_checked);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSelectNoneAction() {
        this.mSelectAction.setDataValue((Object) null);
        this.mSelectAction.setImageText(R.string.icon_unchecked);
    }

    private void initActionBar() {
        ActionBarController actionBarController = getActionBarController();
        if (isMultiMode()) {
            this.mSelectAction = actionBarController.getViewHolder3((Drawable) null, "selectAction");
            this.mSelectAction.setTextColor(getResources().getColorStateList(R.color.default_action_bar_color));
            setSelectNoneAction();
            this.mSelectAction.setActionCallback(new ActionBarController.ActionCallback() { // from class: com.sds.android.ttpod.activities.mediascan.FilePickerActivity.2
                @Override // com.sds.android.ttpod.component.ActionBarController.InterfaceC1072b
                /* renamed from: a */
                public void showActionPopup(ActionBarController.ViewHolder c1070a) {
                    if (c1070a.getDataValue() == null) {
                        FilePickerActivity.this.mAdapter.refreshListData31(true);
                        FilePickerActivity.this.setSelectAllAction();
                        return;
                    }
                    FilePickerActivity.this.mAdapter.refreshListData31(false);
                    FilePickerActivity.this.setSelectNoneAction();
                }
            });
        } else {
            actionBarController.getViewHolder2(R.drawable.img_mediascan_filepicker_new_folder).setActionCallback(new ActionBarController.ActionCallback() { // from class: com.sds.android.ttpod.activities.mediascan.FilePickerActivity.3
                @Override // com.sds.android.ttpod.component.ActionBarController.InterfaceC1072b
                /* renamed from: a */
                public void showActionPopup(ActionBarController.ViewHolder c1070a) {
                    EditTextDialog editTextDialog = new EditTextDialog(FilePickerActivity.this, new EditTextDialog.ItemHolder[]{new EditTextDialog.ItemHolder(1, FilePickerActivity.this.getString(R.string.folder), "", FilePickerActivity.this.getString(R.string.new_folder_hint))}, R.string.create, new BaseDialog.OnClickListener<EditTextDialog>() { // from class: com.sds.android.ttpod.activities.mediascan.FilePickerActivity.3.1
                        @Override // com.sds.android.ttpod.common.p082a.BaseDialog.InterfaceC1064a
                        /* renamed from: a  reason: avoid collision after fix types in other method */
                        public void onClick(EditTextDialog editTextDialog2) {
                            String obj = editTextDialog2.getItemHolder2(1).getText2().toString();
                            String obj2 = FilePickerActivity.this.mTextViewHeader.getText().toString();
                            PopupsUtils.showPopup2(new File(obj2.endsWith("/") ? new StringBuilder().append(obj2).append(obj).toString() : new StringBuilder().append(obj2).append("/").append(obj).toString()).mkdir() ? FilePickerActivity.this.getString(R.string.new_folder_success) : FilePickerActivity.this.getString(R.string.new_folder_fail));
                            FilePickerActivity.this.mAdapter.updateContent61(obj2, false, 0, FilePickerActivity.EMPTY_STRING_LIST);
                        }
                    }, null);
                    editTextDialog.setTitle(FilePickerActivity.this.getString(R.string.new_folder_title));
                    editTextDialog.show();
                }
            });
        }
        actionBarController.performAction12();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        int i;
        int i2;
        boolean z = false;
        super.onNewIntent(intent);
        if (intent != null) {
            String stringExtra = intent.getStringExtra(KEY_EXTRA_EXCLUDED_EXTENSIONS);
            if (TextUtils.isEmpty(stringExtra)) {
                stringExtra = "";
            }
            this.mExcludedExtensions = stringExtra;
            String stringExtra2 = intent.getStringExtra("");
            if (TextUtils.isEmpty(stringExtra2)) {
                stringExtra2 = DEFAULT_MEDIA_FILE_EXTENSIONS;
            }
            this.mIncludeExtensions = stringExtra2;
            this.mShowFileType = intent.getIntExtra(KEY_EXTRA_SHOW_FILE_TYPE, 0);
            this.mEntryPath = intent.getStringExtra(KEY_EXTRA_PATH);
            if (!FileUtils.isDir(this.mEntryPath)) {
                this.mEntryPath = EnvironmentUtils.StorageConfig.getSdcardPath();
            }
            this.mChoiceMode = intent.getIntExtra(KEY_EXTRA_CHOICE_MODE, 2);
            this.mIsNewFolderEnable = intent.getBooleanExtra(KEY_EXTRA_NEW_FOLDER, false);
            boolean booleanExtra = intent.getBooleanExtra(KEY_EXTRA_ISSELECT_MEDIA, true);
            i = intent.getIntExtra(KEY_EXTRA_CONFIRMYPE, 0);
            z = booleanExtra;
        } else {
            i = 0;
        }
        switch (this.mShowFileType) {
            case 1:
                this.mToastId = z ? R.string.filepicker_notify_select_media : R.string.filepicker_notify_select_file;
                if (!z) {
                    i2 = R.string.filepicker_select_file;
                    break;
                } else {
                    i2 = R.string.filepicker_select_media;
                    break;
                }
            case 2:
                this.mToastId = R.string.filepicker_notify_select_folder;
                i2 = R.string.filepicker_select_folder;
                break;
            default:
                this.mToastId = z ? R.string.filepicker_notify_select_folder_or_media : R.string.filepicker_notify_select_folder_or_file;
                if (!z) {
                    i2 = R.string.filepicker_select_file_or_folder;
                    break;
                } else {
                    i2 = R.string.filepicker_select_media_or_folder;
                    break;
                }
        }
        setTitle(getString(i2));
        switch (i) {
            case 1:
                this.mConfirmButtonTextId = R.string.filepicker_confirm_add;
                return;
            case 2:
                this.mConfirmButtonTextId = R.string.filepicker_confirm_sacan;
                return;
            case 3:
                this.mConfirmButtonTextId = R.string.unknown;
                return;
            default:
                this.mConfirmButtonTextId = R.string.filepicker_confirm_confirm;
                return;
        }
    }

    @Override // com.sds.android.ttpod.framework.base.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (!doUpperPath()) {
            setResult(0);
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.activities.base.ActionBarActivity
    public void onActionBarBackPressed() {
        setResult(0);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveSelectAndFinish() {
        Intent intent = new Intent();
        String[] getStringArray = this.mAdapter.getStringArray();
        if (getStringArray == null || getStringArray.length == 0) {
            PopupsUtils.updateContent(this.mToastId);
            return;
        }
        if (isMultiMode()) {
            intent.putExtra(KEY_EXTRA_SELECTED_FILES, getStringArray);
        } else {
            intent.putExtra(KEY_EXTRA_SELECTED_FILES, getStringArray[0]);
        }
        setResult(-1, intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean doUpperPath() {
        File parentFile;
        if (StringUtils.isEmpty(this.mAdapter.text13) || (parentFile = new File(this.mAdapter.text13).getParentFile()) == null) {
            return false;
        }
        this.mAdapter.updateContent61(parentFile.getAbsolutePath(), true, 0, EMPTY_STRING_LIST);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isMultiMode() {
        return this.mChoiceMode == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.sds.android.ttpod.activities.mediascan.FilePickerActivity$b */
    /* loaded from: classes.dex */
    public final class ListItemAdapter4 extends BaseAdapter {

        /* renamed from: d */
        private String text13;

        /* renamed from: b */
        private ItemHolder7[] c0749aArray = new ItemHolder7[0];

        /* renamed from: c */
        private int stateValue37 = 0;

        /* renamed from: e */
        private FileFilter fileFilter = new FileFilter() { // from class: com.sds.android.ttpod.activities.mediascan.FilePickerActivity.b.2
            @Override // java.io.FileFilter
            public boolean accept(File file) {
                if (file.isDirectory()) {
                    return FilePickerActivity.this.mShowFileType != 1;
                } else if (!file.isFile() || FilePickerActivity.this.mShowFileType == 2) {
                    return false;
                } else {
                    String m8399m = FileUtils.getSuffix(file.getName());
                    return m8399m.length() > 0 && FilePickerActivity.this.mIncludeExtensions.contains(new StringBuilder().append(m8399m.toLowerCase(Locale.US)).append("|").toString());
                }
            }
        };

        /* renamed from: f */
        private final Comparator<File> comparator = new Comparator<File>() { // from class: com.sds.android.ttpod.activities.mediascan.FilePickerActivity.b.3
            @Override // java.util.Comparator
            /* renamed from: a */
            public int compare(File file, File file2) {
                if (file.isDirectory()) {
                    if (!file2.isDirectory()) {
                        return -1;
                    }
                } else if (file2.isDirectory()) {
                    return 1;
                }
                return file.getName().compareToIgnoreCase(file2.getName());
            }
        };

        public ListItemAdapter4(String str) {
            this.text13 = "";
            this.text13 = str;
            if (FilePickerActivity.this.isMultiMode()) {
                updateContent61(str, false, 0, FilePickerActivity.EMPTY_STRING_LIST);
                return;
            }
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(str);
            updateContent61(FileUtils.getParentPath(str), false, 0, arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void refreshListData30(ItemHolder7[] c0749aArr) {
            this.c0749aArray = c0749aArr;
            this.stateValue37 = 0;
            notifyDataSetChanged();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void refreshListData31(boolean z) {
            int count = getCount();
            this.stateValue37 = z ? count : 0;
            if (count > 0) {
                for (int i = 0; i < count; i++) {
                    getItem(i).isEnabled40 = z;
                }
                updateContent60(z);
                FilePickerActivity.this.mAdapter.notifyDataSetChanged();
            }
        }

        /* renamed from: b */
        private void updateContent60(boolean z) {
            if (FilePickerActivity.this.isMultiMode()) {
                if (z) {
                    FilePickerActivity.this.setSelectAllAction();
                } else {
                    FilePickerActivity.this.setSelectNoneAction();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public String[] getStringArray() {
            int count = getCount();
            if (count <= 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < count; i++) {
                if (getItem(i).isEnabled40) {
                    arrayList.add(getItem(i).text14);
                }
            }
            return (String[]) arrayList.toArray(new String[arrayList.size()]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void refreshListData32(String str) {
            ItemHolder7[] c0749aArr;
            for (ItemHolder7 c0749a : this.c0749aArray) {
                if (FilePickerActivity.this.isMultiMode()) {
                    if (str.equals(c0749a.text14)) {
                        if (c0749a.isEnabled40) {
                            this.stateValue37--;
                            c0749a.isEnabled40 = false;
                        } else {
                            this.stateValue37++;
                            c0749a.isEnabled40 = true;
                        }
                    }
                } else {
                    c0749a.isEnabled40 = str.equals(c0749a.text14);
                }
            }
            if (FilePickerActivity.this.isMultiMode()) {
                updateContent60(this.stateValue37 == getCount());
            }
            FilePickerActivity.this.mAdapter.notifyDataSetChanged();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void updateContent61(String str, final boolean z, final int i, final List<String> list) {
            File file;
            if (TextUtils.isEmpty(str)) {
                file = FilePickerActivity.EXTERNAL_STORAGE_DIRECTORY;
            } else {
                file = new File(str);
            }
            if (!file.exists() && !file.mkdirs()) {
                LogUtils.debug(FilePickerActivity.TAG, "create " + file + " failed.");
            } else if (file.isDirectory()) {
                if (FilePickerActivity.this.isMultiMode() && FilePickerActivity.this.mSelectAction.getDataValue() != null) {
                    FilePickerActivity.this.setSelectNoneAction();
                }
                final File file2 = file;
                TaskScheduler.execute(new TaskScheduler.SchedulerAsyncTask<File, ItemHolder7[]>(file) { // from class: com.sds.android.ttpod.activities.mediascan.FilePickerActivity.b.1
                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // com.sds.android.sdk.lib.p065e.TaskScheduler.AbstractAsyncTaskC0595a
                    /* renamed from: a  reason: avoid collision after fix types in other method */
                    public ItemHolder7[] inBackground(File file3) {
                        if (file3 == null || !file3.isDirectory()) {
                            return null;
                        }
                        File[] listFiles = file3.listFiles(ListItemAdapter4.this.fileFilter);
                        if (listFiles != null && listFiles.length > 0) {
                            Arrays.sort(listFiles, ListItemAdapter4.this.comparator);
                        }
                        return ItemHolder7.getC0749aArray(listFiles);
                    }

                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // com.sds.android.sdk.lib.p065e.TaskScheduler.AbstractAsyncTaskC0595a
                    /* renamed from: a */
                    public void postExecute(ItemHolder7[] c0749aArr) {
                        if (c0749aArr == null || c0749aArr.length == 0) {
                            FilePickerActivity.this.mTextViewHeader.setText(ListItemAdapter4.this.text13);
                            ListItemAdapter4.this.refreshListData32(file2.getAbsolutePath());
                            return;
                        }
                        for (ItemHolder7 c0749a : c0749aArr) {
                            c0749a.isEnabled40 = list.contains(c0749a.text14);
                        }
                        ListItemAdapter4.this.text13 = file2.getAbsolutePath();
                        FilePickerActivity.this.mTextViewHeader.setText(ListItemAdapter4.this.text13);
                        FilePickerActivity.this.mTextViewHeaderIcon.setVisibility(file2.getParentFile() == null ? View.INVISIBLE : View.VISIBLE);
                        FilePickerActivity.this.mAdapter.refreshListData30(c0749aArr);
                        if (z) {
                            if (!FilePickerActivity.this.mPositionsStack.isEmpty()) {
                                FilePickerActivity.this.mListView.setSelection(((Integer) FilePickerActivity.this.mPositionsStack.pop()).intValue());
                                return;
                            }
                            return;
                        }
                        FilePickerActivity.this.mPositionsStack.push(Integer.valueOf(i));
                        FilePickerActivity.this.mListView.setSelection(0);
                    }
                });
            }
        }

        @Override // android.widget.Adapter
        public int getCount() {
            if (this.c0749aArray == null) {
                return 0;
            }
            return this.c0749aArray.length;
        }

        @Override // android.widget.Adapter
        /* renamed from: a */
        public ItemHolder7 getItem(int i) {
            return this.c0749aArray[i];
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(final int i, View view, ViewGroup viewGroup) {
            ItemViewHolder3 c0755c;
            if (view == null) {
                view = LayoutInflater.from(FilePickerActivity.this).inflate(R.layout.mediascan_filepicker_item, viewGroup, false);
                ItemViewHolder3 c0755c2 = new ItemViewHolder3((TextView) view.findViewById(R.id.textview_mediascan_filepicker_item_folder), (TextView) view.findViewById(R.id.textview_mediascan_filepicker_item_title), (IconTextView) view.findViewById(R.id.itv_mediascan_filepicker_item));
                view.setTag(c0755c2);
                c0755c = c0755c2;
            } else {
                c0755c = (ItemViewHolder3) view.getTag();
            }
            ItemHolder7 item = getItem(i);
            c0755c.iconTextView.setOnCheckedChangeListener(null);
            c0755c.iconTextView.setChecked(item.isEnabled40);
            c0755c.iconTextView.setContentDescription("" + i);
            c0755c.iconTextView.setOnCheckedChangeListener(new IconTextView.OnCheckedChangeListener() { // from class: com.sds.android.ttpod.activities.mediascan.FilePickerActivity.b.4
                @Override // com.sds.android.ttpod.common.widget.IconTextView.OnCheckedChangeListener
                /* renamed from: a */
                public void onCheckedChanged(IconTextView iconTextView, boolean z, boolean z2) {
                    if (i < ListItemAdapter4.this.c0749aArray.length && i >= 0) {
                        ListItemAdapter4.this.refreshListData32(ListItemAdapter4.this.getItem(i).text14);
                    }
                }
            });
            c0755c.textView3.setText(FileUtils.getFilename(item.text14));
            if (new File(item.text14).isDirectory()) {
                c0755c.textView2.setBackgroundResource(R.drawable.img_mediascan_item_folder);
                c0755c.textView2.setText("");
            } else {
                c0755c.textView2.setBackgroundResource(R.drawable.img_mediascan_item_file);
                c0755c.textView2.setText(FileUtils.getSuffix(item.text14.toUpperCase(Locale.US)));
            }
            return view;
        }
    }

    /* renamed from: com.sds.android.ttpod.activities.mediascan.FilePickerActivity$c */
    /* loaded from: classes.dex */
    private static final class ItemViewHolder3 {

        /* renamed from: a */
        private TextView textView2;

        /* renamed from: b */
        private TextView textView3;

        /* renamed from: c */
        private IconTextView iconTextView;

        private ItemViewHolder3(TextView textView, TextView textView2, IconTextView iconTextView) {
            this.textView2 = textView;
            this.textView3 = textView2;
            this.iconTextView = iconTextView;
            this.iconTextView.setText(R.string.icon_unchecked, R.string.icon_checked);
            this.iconTextView.setCheckable(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.sds.android.ttpod.activities.mediascan.FilePickerActivity$a */
    /* loaded from: classes.dex */
    public static final class ItemHolder7 {

        /* renamed from: a */
        private String text14;

        /* renamed from: b */
        private boolean isEnabled40;

        private ItemHolder7(String str) {
            this(str, false);
        }

        private ItemHolder7(String str, boolean z) {
            this.text14 = str;
            this.isEnabled40 = z;
        }

        /* renamed from: a */
        public static ItemHolder7[] getC0749aArray(File[] fileArr) {
            if (fileArr == null || fileArr.length == 0) {
                return null;
            }
            int length = fileArr.length;
            ItemHolder7[] c0749aArr = new ItemHolder7[length];
            for (int i = 0; i < length; i++) {
                c0749aArr[i] = new ItemHolder7(fileArr[i].getAbsolutePath());
            }
            return c0749aArr;
        }
    }
}
