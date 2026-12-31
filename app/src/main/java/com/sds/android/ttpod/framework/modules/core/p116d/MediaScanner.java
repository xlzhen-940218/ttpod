package com.sds.android.ttpod.framework.modules.core.p116d;

import android.database.Cursor;
import android.os.AsyncTask;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.SDKVersionUtils;
import com.sds.android.sdk.lib.util.SecurityUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.ModuleID;
import com.sds.android.ttpod.framework.modules.core.p116d.p117a.CDRWinSheetEntry;
import com.sds.android.ttpod.framework.modules.core.p116d.p117a.CDRWinSheetParser;
import com.sds.android.ttpod.framework.p106a.MediaItemUtils;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.media.FileMatcher;
import com.sds.android.ttpod.media.MediaTag;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.mediastore.MediaStorage;
import com.sds.android.ttpod.media.mediastore.old.MediaStoreOld;


import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.sds.android.ttpod.framework.modules.core.d.b */
/* loaded from: classes.dex */
public final class MediaScanner {

    /* renamed from: a */
    private int count;

    /* renamed from: b */
    private volatile MediaScanTask f5983b;

    /* renamed from: c */
    private ScanCallback scanCallback;

    /* renamed from: d */
    private boolean f5985d;

    /* renamed from: e */
    private String f5986e;

    /* renamed from: f */
    private String f5987f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MediaScanner.java */
    /* renamed from: com.sds.android.ttpod.framework.modules.core.d.b$a */
    /* loaded from: classes.dex */
    public interface ScanCallback {
        void onScanFinished();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MediaScanner() {
        this.count = 0;
        if (this.count == 0) {
            int count = getCount();
            this.count = count == 0 ? 1 : count;
            LogUtils.info("MediaScanner", "MediaScanner mSystemMediaFileCount=%d", Integer.valueOf(this.count));
        }
        initExcludeDirs();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void setScanCallback(ScanCallback scanCallback) {
        this.scanCallback = scanCallback;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void startScan(Collection<String> collection, String str) {
        if (collection == null || collection.size() == 0) {
            collection = Arrays.asList(getDefaultExcludeDirs());
            this.f5985d = true;
        }
        if (this.f5983b != null) {
            cancelScan();
            LogUtils.warning("MediaScanner", "is scanning, canceled!");
        }
        this.f5983b = new MediaScanTask(collection, str);
        this.f5983b.execute(new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void cancelScan() {
        if (this.f5983b != null) {
            this.f5983b.m4199d();
            this.f5983b = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public Integer getScanProgress() {
        return Integer.valueOf(this.f5983b != null ? this.f5983b.getProgress().intValue() : 100);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public String getCurrentScanPath() {
        if (this.f5983b != null) {
            return this.f5983b.m4219a();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public Integer getScannedFileCount() {
        return Integer.valueOf(this.f5983b != null ? this.f5983b.getScannedCount().intValue() : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int getCount() {
        int count;
        Cursor query = null;
        Exception e;
        int i2 = 0;
        try {
            query = BaseApplication.getApplication().getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI
                    , new String[]{"_data"}, null, null, null);
        } catch (Exception e1) {
            e = e1;
        }
        if (query != null) {
            count = query.getCount();
            try {
                query.close();
            } catch (Exception e2) {
                i2 = count;
                e = e2;
                e.printStackTrace();
                count = i2;
                if (count == 0) {
                }
            }
            if (count == 0) {
                return 1;
            }
            return count;
        }
        count = i2;
        if (count == 0) {
        }
        return count;
    }

    /* renamed from: f */
    private String[] getDefaultExcludeDirs() {
        String m8467b = EnvironmentUtils.StorageConfig.getSdcardPath();
        String m8460d = EnvironmentUtils.StorageConfig.getSecondarySdcardPath(BaseApplication.getApplication());
        ArrayList arrayList = new ArrayList();
        if (StringUtils.isEmpty(m8460d) || StringUtils.isEmpty(this.f5987f) || StringUtils.equals(this.f5987f, this.f5986e)) {
            return new String[]{m8467b};
        }
        arrayList.add(m8467b);
        arrayList.add(m8460d);
        if (SDKVersionUtils.sdkThan19()) {
            arrayList.add(getOldMediaStorePath(this.f5987f));
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* renamed from: g */
    private void initExcludeDirs() {
        String sdcardPath = EnvironmentUtils.StorageConfig.getSdcardPath();
        String m8460d = EnvironmentUtils.StorageConfig.getSecondarySdcardPath(BaseApplication.getApplication());
        this.f5986e = sdcardPath;
        this.f5987f = m8460d;
        try {
            if (StringUtils.isEmpty(m8460d) || sdcardPath.equals(m8460d) || !isDirectoryWritable(sdcardPath) || !isDirectoryWritable(m8460d)) {
                this.f5987f = "";
            } else if (SDKVersionUtils.sdkThan9() && Environment.isExternalStorageRemovable() && FileUtils.testDirPermissions(EnvironmentUtils.StorageConfig.getSdcardPath(), Environment.getExternalStorageDirectory().getCanonicalPath())) {
                this.f5986e = EnvironmentUtils.StorageConfig.getSecondarySdcardPath(BaseApplication.getApplication());
                this.f5987f = EnvironmentUtils.StorageConfig.getSdcardPath();
            }
        } catch (Exception e) {
            this.f5986e = EnvironmentUtils.StorageConfig.getSdcardPath();
            this.f5987f = "";
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    private boolean isDirectoryWritable(String str) {
        Long valueOf = Long.valueOf(System.currentTimeMillis());
        String str2 = getOldMediaStorePath(str) + File.separator + valueOf.toString();
        FileUtils.createFile(str2);
        if (FileUtils.exists(str2)) {
            FileUtils.exists(str2);
            return true;
        }
        return false;
    }

    /* renamed from: b */
    private String getOldMediaStorePath(String str) {
        String str2 = str + File.separator + MediaStoreOld.AUTHORITY;
        if (SDKVersionUtils.sdkThan19() && this.f5987f.equals(str) && !this.f5987f.equals(EnvironmentUtils.StorageConfig.getSdcardPath())) {
            str2 = EnvironmentUtils.StorageConfig.getDataPath(BaseApplication.getApplication(), EnvironmentUtils.StorageConfig.SdcardType.SECOND_SD_CARD);
        }
        if (!FileUtils.isDir(str2)) {
            FileUtils.createFolder(str2);
        }
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MediaScanner.java */
    /* renamed from: com.sds.android.ttpod.framework.modules.core.d.b$b */
    /* loaded from: classes.dex */
    public class MediaScanTask extends AsyncTask<Object, Object, Void> {

        /* renamed from: d */
        private final String f5991d;

        /* renamed from: e */
        private boolean f5992e;

        /* renamed from: h */
        private volatile String filePath;

        /* renamed from: m */
        private List<String> f6000m;

        /* renamed from: n */
        private boolean f6001n;

        /* renamed from: b */
        private MediaTag mediaTag = new MediaTag();

        /* renamed from: c */
        private final Collection<String> f5990c = new HashSet();

        /* renamed from: f */
        private List<MediaItem> f5993f = new ArrayList();

        /* renamed from: g */
        private List<MediaItem> f5994g = new ArrayList();

        /* renamed from: i */
        private AtomicInteger f5996i = new AtomicInteger(0);

        /* renamed from: j */
        private AtomicInteger f5997j = new AtomicInteger(0);

        /* renamed from: k */
        private List<String> f5998k = new LinkedList();

        /* renamed from: l */
        private List<String> f5999l = new LinkedList();

        /* renamed from: o */
        private FileMatcher fileMatcher = new FileMatcher(new FileMatcher.CallBack() { // from class: com.sds.android.ttpod.framework.modules.core.d.b.b.1
            @Override // com.sds.android.ttpod.media.FileMatcher.CallBack
            public void onFileMatched(String filePath) {
                MediaScanTask.this.setCurrentFilePath(filePath);
            }

            @Override // com.sds.android.ttpod.media.FileMatcher.CallBack
            public void onFolderMatched(String folderPath) {
                MediaScanTask.this.filePath = folderPath;
            }
        });

        MediaScanTask(Collection<String> collection, String str) {
            for (String str2 : collection) {
                try {
                    this.f5990c.add(new File(str2).getCanonicalPath());
                } catch (IOException e) {
                    this.f5990c.add(str2);
                }
            }
            this.f5991d = str;
            this.f6001n = str.equals(MediaStorage.GROUP_ID_ALL_LOCAL);
        }

        /* renamed from: a */
        String m4219a() {
            return this.filePath;
        }

        /* renamed from: b */
        Integer getProgress() {
            int intValue = ((getScannedCount().intValue() + this.f5997j.get()) * 100) / MediaScanner.this.count;
            if (intValue >= 95) {
                intValue = 100;
            }
            return Integer.valueOf(intValue);
        }

        /* renamed from: c */
        Integer getScannedCount() {
            return Integer.valueOf(this.f5996i.get());
        }

        /* renamed from: d */
        void m4199d() {
            cancel(true);
            this.fileMatcher.stop();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: a */
        public Void doInBackground(Object... objArr) {
            LogUtils.error("mediaScan", "doInBackground");
            for (String str : this.f5990c) {
                LogUtils.error("scan_path", str);
            }
            Collection<String> filterScanPaths = filterScanPaths(this.f5990c);
            for (String str2 : filterScanPaths) {
                LogUtils.error("merged_scan_path", str2);
            }
            for (String str3 : filterScanPaths) {
                if (FileUtils.isDir(str3)) {
                    this.f5998k.addAll(MediaStorage.queryMediaIDsUnderFolder(BaseApplication.getApplication(), str3, Preferences.getSortOrderPrefix(this.f5991d)));
                }
            }
            this.f6000m = MediaStorage.queryMediaIDs(BaseApplication.getApplication(), this.f5991d, Preferences.getSortOrderPrefix(this.f5991d));
            StringBuilder sb = new StringBuilder("|");
            Iterator<String> it = Preferences.getMediaScanExcludeFolderSet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (!FileUtils.isDir(next)) {
                    it.remove();
                } else {
                    sb.append(next + "|");
                }
            }
            this.f5992e = Preferences.durationLessThan60();
            String str4 = !Preferences.excludeAmrMid() ? "|mp3|wma|aac|m4a|ape|flac|ogg|wma|cue|wav|amr|mid|midi|" : "|mp3|wma|aac|m4a|ape|flac|ogg|wma|cue|wav|";
            for (String str5 : this.f5990c) {
                LogUtils.error("scaning", str5);
                scanDirectory(str5, sb, str4);
            }
            flushScannedItems();
            if (MediaScanner.this.f5985d && this.f6001n && !this.f5990c.contains(EnvironmentUtils.StorageConfig.getSdcardPath()) && this.f5996i.get() == 0) {
                scanDirectory(EnvironmentUtils.StorageConfig.getSdcardPath(), sb, str4);
                flushScannedItems();
            }
            if (this.f5998k.size() > 0) {
                MediaStorage.deleteMediaItemList(BaseApplication.getApplication(), MediaStorage.GROUP_ID_ALL_LOCAL, this.f5998k);
                this.f5998k.clear();
            }
            if (this.f5999l.size() > 0) {
                MediaStorage.deleteMediaItemList(BaseApplication.getApplication(), MediaStorage.GROUP_ID_ALL_LOCAL, this.f5999l);
                this.f5999l.clear();
            }
            this.f6000m = null;
            MediaScanner.this.f5983b = null;
            CommandCenter.getInstance().executeOnModule(new Command(CommandID.SCAN_FINISHED, getScannedCount()), ModuleID.MEDIA_SCAN);
            return null;
        }

        /* renamed from: a */
        private Collection<String> filterScanPaths(Collection<String> collection) {
            ArrayList<String> arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            boolean z = false;
            ArrayList arrayList3 = arrayList2;
            for (String str : collection) {
                boolean z2 = z;
                for (String str2 : arrayList) {
                    if (!str2.contains(str) && !str.contains(str2)) {
                        arrayList3.add(str2);
                        z2 = false;
                    } else if (str.contains(str2)) {
                        arrayList3.add(str2);
                        z2 = true;
                    } else if (str2.contains(str)) {
                        arrayList3.add(str);
                        z2 = true;
                    }
                }
                if (!z2) {
                    arrayList3.add(str);
                }
                arrayList.clear();
                z = z2;
                ArrayList arrayList4 = arrayList;
                arrayList = arrayList3;
                arrayList3 = arrayList4;
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: a */
        public void onPostExecute(Void r5) {
            super.onPostExecute(r5);
            this.fileMatcher.release();
            if (!isCancelled() && MediaScanner.this.scanCallback != null && (MediaScanner.this.f5983b == null || MediaScanner.this.f5983b == this)) {
                MediaScanner.this.scanCallback.onScanFinished();
            }
            if (StringUtils.equals(Preferences.getLocalGroupId(), this.f5991d)) {
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.SYNC_PLAYING_GROUP, new Object[0]));
            }
        }

        /* renamed from: a */
        private void scanDirectory(String str, StringBuilder sb, String str2) {
            if (!isCancelled()) {
                if (FileUtils.isDir(str)) {
                    if (str.endsWith("/")) {
                        str = str.substring(0, str.length() - 1);
                    }
                    this.fileMatcher.start(sb.toString(), str2, Preferences.excludeHiddenFolder(), str);
                } else if (FileUtils.isFile(str)) {
                    setCurrentFilePath(str);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void setCurrentFilePath(String filePath) {
            this.filePath = filePath;
            String suffix = FileUtils.getSuffix(filePath);
            if (!StringUtils.isEmpty(suffix)) {
                if (suffix.equalsIgnoreCase("cue")) {
                    parseCueSheet(filePath);
                } else if (suffix.equalsIgnoreCase("mid") || suffix.equalsIgnoreCase("midi") || suffix.equalsIgnoreCase("amr")) {
                    addScannedPath(filePath);
                } else {
                    scanFile(filePath);
                }
            }
        }

        /* renamed from: b */
        private void scanFile(String str) {
            this.filePath = str;
            if (this.mediaTag.openFile(str, true)) {
                if (isDurationAccepted(this.mediaTag.duration())) {
                    long currentTimeMillis = System.currentTimeMillis();
                    addMediaItem(new MediaItem(null, null, str, FileUtils.getParentPath(str), this.mediaTag.getTitle(), this.mediaTag.getArtist(), this.mediaTag.getAlbum(), this.mediaTag.getGenre(), null, FileUtils.getSuffix(str), 0, Integer.valueOf(this.mediaTag.duration()), Integer.valueOf(this.mediaTag.track()), Integer.valueOf(this.mediaTag.year()), null, Integer.valueOf(this.mediaTag.bitRate()), Integer.valueOf(this.mediaTag.sampleRate()), Integer.valueOf(this.mediaTag.channels()), this.mediaTag.getComment(), 0, 0, Long.valueOf(currentTimeMillis), Long.valueOf(currentTimeMillis), 0L, false, null, null));
                    incrementScannedCount();
                } else {
                    this.f5997j.set(this.f5997j.get() + 1);
                }
            } else {
                long currentTimeMillis2 = System.currentTimeMillis();
                addMediaItem(new MediaItem(null, null, str, FileUtils.getParentPath(str), FileUtils.getFilenameWithoutExtension(str), "", "", "", null, FileUtils.getSuffix(str), 0, 0, 0, 0, null, 0, 0, 0, "", 0, 0, Long.valueOf(currentTimeMillis2), Long.valueOf(currentTimeMillis2), 0L, false, null, null));
                incrementScannedCount();
            }
            this.mediaTag.close();
        }

        /* renamed from: c */
        private void parseCueSheet(String str) {
            CDRWinSheetParser cDRWinSheetParser;
            String getAlbumPerformer;
            MediaItem fromLocalFile;
            CDRWinSheetEntry cDRWinSheetEntry;
            int i;
            try {
                cDRWinSheetParser = new CDRWinSheetParser(str);
            } catch (IOException e) {
                e.printStackTrace();
                cDRWinSheetParser = null;
            }
            if (cDRWinSheetParser != null) {
                if (cDRWinSheetParser.hasNext() && (fromLocalFile = MediaItemUtils.fromLocalFile((getAlbumPerformer = cDRWinSheetParser.getAlbumPerformer()))) != null) {
                    this.f5999l.add(fromLocalFile.getID());
                    int intValue = fromLocalFile.getBitRate().intValue();
                    int intValue2 = fromLocalFile.getSampleRate().intValue();
                    int intValue3 = fromLocalFile.getChannels().intValue();
                    String artist = TextUtils.isEmpty(cDRWinSheetParser.getAudioFileName()) ? fromLocalFile.getArtist() : cDRWinSheetParser.getAudioFileName();
                    String album = TextUtils.isEmpty(cDRWinSheetParser.getAlbumTitle()) ? fromLocalFile.getAlbum() : cDRWinSheetParser.getAlbumTitle();
                    String comment = fromLocalFile.getComment();
                    String genre = fromLocalFile.getGenre();
                    int intValue4 = fromLocalFile.getYear().intValue();
                    String title = fromLocalFile.getTitle();
                    int seconds = (int) TimeUnit.MILLISECONDS.toSeconds(fromLocalFile.getDuration().intValue());
                    CDRWinSheetEntry next = cDRWinSheetParser.next();
                    while (true) {
                        int getStartTimeValue = next.getStartTimeValue();
                        if (cDRWinSheetParser.hasNext()) {
                            cDRWinSheetEntry = cDRWinSheetParser.next();
                            i = cDRWinSheetEntry.getIndex00() - getStartTimeValue;
                        } else {
                            cDRWinSheetEntry = null;
                            i = seconds - getStartTimeValue;
                        }
                        int i2 = i * 1000;
                        if (isDurationAccepted(i2)) {
                            addMediaItem(new MediaItem(null, null, FileUtils.getCanonicalPath(getAlbumPerformer), FileUtils.getParentPath(getAlbumPerformer), TextUtils.isEmpty(next.getTitle()) ? title : next.getTitle(), TextUtils.isEmpty(next.getPerformer()) ? artist : next.getPerformer(), album, genre, null, FileUtils.getSuffix(getAlbumPerformer), Integer.valueOf(getStartTimeValue == 0 ? 1 : getStartTimeValue * 1000), Integer.valueOf(i2), Integer.valueOf(next.getTrackNumber()), Integer.valueOf(intValue4), 0, Integer.valueOf(intValue), Integer.valueOf(intValue2), Integer.valueOf(intValue3), comment, 0, 0, Long.valueOf(System.currentTimeMillis()), Long.valueOf(System.currentTimeMillis()), 0L, false, null, null));
                            if (cDRWinSheetEntry != null) {
                                incrementScannedCount();
                            }
                        }
                        if (cDRWinSheetEntry == null) {
                            break;
                        }
                        next = cDRWinSheetEntry;
                    }
                }
                cDRWinSheetParser.close();
            }
        }

        /* renamed from: d */
        private void addScannedPath(String str) {
            String m8396p = FileUtils.getCanonicalPath(str);
            addMediaItem(new MediaItem(null, null, m8396p, FileUtils.getParentPath(m8396p), FileUtils.getFilenameWithoutExtension(m8396p), "", "", "", null, FileUtils.getSuffix(m8396p), 0, 0, 0, 0, 0, 0, 0, 0, null, 0, 0, Long.valueOf(System.currentTimeMillis()), Long.valueOf(System.currentTimeMillis()), 0L, false, null, null));
            incrementScannedCount();
        }

        /* renamed from: e */
        private void incrementScannedCount() {
            this.f5996i.set(this.f5996i.get() + 1);
        }

        /* renamed from: a */
        private boolean isDurationAccepted(long j) {
            return !this.f5992e || j > 60000;
        }

        /* renamed from: a */
        private void addMediaItem(MediaItem mediaItem) {
            SecurityUtils.MD5Hex.stringToMD5Hex("xxx_yyy");
            SecurityUtils.MD5Hex.stringToMD5Hex("xxx/yyy");
            if (!this.f5998k.contains(mediaItem.getID())) {
                this.f5993f.add(mediaItem);
            } else {
                this.f5998k.remove(mediaItem.getID());
            }
            if (!this.f6001n && !this.f6000m.contains(mediaItem.getID())) {
                this.f5994g.add(mediaItem);
            }
            if (this.f5993f.size() > 40 || this.f5994g.size() > 40) {
                flushScannedItems();
            }
        }

        /* renamed from: f */
        private void flushScannedItems() {
            if (!this.f5993f.isEmpty()) {
                MediaStorage.insertMediaItems(BaseApplication.getApplication(), MediaStorage.GROUP_ID_ALL_LOCAL, this.f5993f);
                MediaStorage.insertMediaItems(BaseApplication.getApplication(), MediaStorage.GROUP_ID_RECENTLY_ADD, this.f5993f);
                this.f5993f.clear();
            }
            if (!this.f5994g.isEmpty()) {
                MediaStorage.insertMediaItems(BaseApplication.getApplication(), this.f5991d, this.f5994g);
                this.f5994g.clear();
            }
        }
    }
}
