package com.sds.android.ttpod.framework.p106a;

import com.sds.android.cloudapi.ttpod.data.OnlineMediaItem;
import com.sds.android.sdk.lib.util.DebugUtils;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.media.mediastore.AudioQuality;

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* renamed from: com.sds.android.ttpod.framework.a.l */
/* loaded from: classes.dex */
public class OnlineMediaItemUtils {
    /* renamed from: a */
    public static String findLocalDownloadedFile(OnlineMediaItem onlineMediaItem) {
        return findExistingFile(buildCandidateFilenames(onlineMediaItem, collectAudioFormats(onlineMediaItem)));
    }

    /* renamed from: a */
    private static String findExistingFile(Set<String> set) {
        StringBuilder append = new StringBuilder(Preferences.getAudioDownloadFolderPath()).append(File.separator);
        int length = append.length();
        for (String str : set) {
            append.append(str);
            if (FileUtils.isFile(append.toString())) {
                return append.toString();
            }
            append.setLength(length);
        }
        return null;
    }

    /* renamed from: a */
    private static Set<String> buildCandidateFilenames(OnlineMediaItem onlineMediaItem, Set<String> set) {
        String title = onlineMediaItem.getTitle();
        String artist = onlineMediaItem.getArtist();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str : set) {
            linkedHashSet.add(artist + "-" + title + "." + str);
            linkedHashSet.add(artist + " - " + title + "." + str);
            linkedHashSet.add(title + "-" + artist + "." + str);
            linkedHashSet.add(title + " - " + artist + "." + str);
        }
        return linkedHashSet;
    }

    /* renamed from: b */
    private static Set<String> collectAudioFormats(OnlineMediaItem onlineMediaItem) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (OnlineMediaItem.Url url : onlineMediaItem.getDownloadUrls()) {
            linkedHashSet.add(url.getFormat());
        }
        for (OnlineMediaItem.Url url2 : onlineMediaItem.getLLUrls()) {
            linkedHashSet.add(url2.getFormat());
        }
        return linkedHashSet;
    }

    /* renamed from: a */
    public static String buildDownloadSavePath(OnlineMediaItem onlineMediaItem, OnlineMediaItem.Url url) {
        DebugUtils.assertNotNull(onlineMediaItem, "onlineMediaItem");
        DebugUtils.assertNotNull(url, "url");
        return Preferences.getAudioDownloadFolderPath() + File.separator + FileUtils.removeWrongCharacter(onlineMediaItem.getArtist() + " - " + onlineMediaItem.getTitle() + "." + url.getFormat());
    }

    /* renamed from: a */
    public static OnlineMediaItem.Url getAuditionUrlByNetwork(OnlineMediaItem onlineMediaItem, int i) {
        return getAuditionUrl(onlineMediaItem, getQualityByNetworkType(i));
    }

    /* renamed from: a */
    public static OnlineMediaItem.Url getAuditionUrl(OnlineMediaItem onlineMediaItem, AudioQuality audioQuality) {
        if (onlineMediaItem == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(onlineMediaItem.getAuditionUrls());
        if (arrayList.size() == 0) {
            arrayList.addAll(onlineMediaItem.getDownloadUrls());
        }
        OnlineMediaItem.Url findFirstUrlByQuality = findFirstUrlByQuality(arrayList, audioQuality);
        if (audioQuality.ordinal() == 0) {
            audioQuality = AudioQuality.values()[AudioQuality.values().length - 1];
        }
        OnlineMediaItem.Url url = findFirstUrlByQuality;
        int ordinal = audioQuality.ordinal() - 1;
        while (ordinal >= 0 && url == null) {
            OnlineMediaItem.Url findLastUrlByQuality = findLastUrlByQuality(arrayList, AudioQuality.values()[ordinal]);
            ordinal--;
            url = findLastUrlByQuality;
        }
        return url;
    }

    /* renamed from: a */
    private static AudioQuality getQualityByNetworkType(int i) {
        if (i == 0) {
            return Preferences.getAuditionQuality2g();
        }
        if (3 == i) {
            return Preferences.getAuditionQuality3g();
        }
        if (2 == i) {
            return Preferences.getAuditionQualityWifi();
        }
        return AudioQuality.STANDARD;
    }

    /* renamed from: b */
    public static OnlineMediaItem.Url getDownloadUrl(OnlineMediaItem onlineMediaItem, AudioQuality audioQuality) {
        OnlineMediaItem.Url url = null;
        if (onlineMediaItem != null) {
            ArrayList arrayList = new ArrayList(onlineMediaItem.getDownloadUrls());
            if (AudioQuality.LOSSLESS == audioQuality) {
                arrayList.addAll(onlineMediaItem.getLLUrls());
            }
            int ordinal = audioQuality.ordinal();
            while (ordinal >= 0 && url == null) {
                OnlineMediaItem.Url findLastUrlByQuality = findLastUrlByQuality(arrayList, AudioQuality.values()[ordinal]);
                ordinal--;
                url = findLastUrlByQuality;
            }
        }
        return url;
    }

    /* renamed from: a */
    private static OnlineMediaItem.Url findFirstUrlByQuality(List<OnlineMediaItem.Url> list, AudioQuality audioQuality) {
        DebugUtils.assertNotNull((Object) list, "Urls of OnlineMediaItem");
        int[] bitrateRange = AudioQuality.bitrateRange(audioQuality);
        for (OnlineMediaItem.Url url : list) {
            if (url.getBitrate() >= bitrateRange[0] && url.getBitrate() <= bitrateRange[1]) {
                return url;
            }
        }
        return null;
    }

    /* renamed from: b */
    private static OnlineMediaItem.Url findLastUrlByQuality(List<OnlineMediaItem.Url> list, AudioQuality audioQuality) {
        DebugUtils.assertNotNull((Object) list, "Urls of OnlineMediaItem");
        int[] bitrateRange = AudioQuality.bitrateRange(audioQuality);
        for (int size = list.size() - 1; size >= 0; size--) {
            OnlineMediaItem.Url url = list.get(size);
            if (url.getBitrate() >= bitrateRange[0] && url.getBitrate() <= bitrateRange[1]) {
                return url;
            }
        }
        return null;
    }

    /* renamed from: c */
    public static Integer getDownloadFileSize(OnlineMediaItem onlineMediaItem, AudioQuality audioQuality) {
        OnlineMediaItem.Url getDownloadUrl = getDownloadUrl(onlineMediaItem, audioQuality);
        return Integer.valueOf(getDownloadUrl == null ? 0 : (int) getDownloadUrl.getSizeInByte());
    }
}
