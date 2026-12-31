package com.sds.android.ttpod.framework.support.p134a;

import android.content.Context;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.storage.environment.PreferencesID;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.mediastore.MediaStorage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/* renamed from: com.sds.android.ttpod.framework.support.a.c */
/* loaded from: classes.dex */
public class MediaSelector {

    /* renamed from: a */
    private List<String> mediaIdList;

    /* renamed from: c */
    private MediaItem mediaItem;

    /* renamed from: f */
    private Context context;

    /* renamed from: b */
    private String localGroupId = Preferences.getLocalGroupId();

    /* renamed from: d */
    private ArrayList<String> playedHistory = new ArrayList<>();

    /* renamed from: e */
    private Preferences.OnPreferenceChangeListener onPreferenceChangeListener = new Preferences.OnPreferenceChangeListener() { // from class: com.sds.android.ttpod.framework.support.a.c.1
        @Override // com.sds.android.ttpod.framework.storage.environment.Preferences.OnPreferenceChangeListener
        /* renamed from: a */
        public void onPreferenceChanged(PreferencesID preferencesID) {
            MediaSelector.this.playedHistory.clear();
        }
    };

    public MediaSelector(Context context) {
        this.context = null;
        this.context = context;
        ensureValidGroup();
    }

    /* renamed from: f */
    private void ensureValidGroup() {
        if (!isCurrentGroupValid()) {
            this.localGroupId = MediaStorage.GROUP_ID_ALL_LOCAL;
            Preferences.setPlayingGroupid(MediaStorage.GROUP_ID_ALL_LOCAL);
            Preferences.getMediaId("");
        }
        this.mediaIdList = MediaStorage.queryMediaIDs(this.context, this.localGroupId, Preferences.getSortOrderPrefix(this.localGroupId));
        String m2854n = Preferences.getMediaId();
        if (!StringUtils.isEmpty(m2854n)) {
            this.mediaItem = MediaStorage.queryMediaItem(this.context, this.localGroupId, m2854n);
        }
        Preferences.registerPreferenceChangeListener(PreferencesID.PLAY_MODE, this.onPreferenceChangeListener);
    }

    /* renamed from: g */
    private boolean isCurrentGroupValid() {
        return MediaStorage.isGroupExisted(this.context, this.localGroupId) && !MediaStorage.queryMediaIDs(this.context, this.localGroupId, Preferences.getSortOrderPrefix(this.localGroupId)).isEmpty();
    }

    /* renamed from: a */
    public void selectMedia(String str, String str2) {
        if (!StringUtils.equals(this.localGroupId, str)) {
            this.playedHistory.clear();
        }
        this.mediaItem = MediaStorage.queryMediaItem(this.context, str, Preferences.getMediaId());
        this.mediaIdList = MediaStorage.queryMediaIDs(this.context, isGuestLocalFavoriteGroup(str) ? MediaStorage.GROUP_ID_FAV_LOCAL : str, Preferences.getSortOrderPrefix(str));
        if (isGuestLocalFavoriteGroup(str) && !this.mediaIdList.isEmpty() && !this.mediaIdList.contains(str2)) {
            str2 = this.mediaIdList.get(0);
        }
        this.mediaIdList = MediaStorage.queryMediaIDs(this.context, isGuestLocalFavoriteGroup(str) ? MediaStorage.GROUP_ID_FAV_LOCAL : str, Preferences.getSortOrderPrefix(str));
        if (isGuestLocalFavoriteGroup(str) && !this.mediaIdList.isEmpty() && !this.mediaIdList.contains(str2)) {
            str2 = this.mediaIdList.get(0);
        }
        this.localGroupId = str;
        Preferences.setPlayingGroupid(str);
        Preferences.getMediaId(str2);
        if (Preferences.getPlayMode() == PlayMode.SHUFFLE) {
            if (this.playedHistory.size() > 0) {
                Iterator<String> it = this.playedHistory.iterator();
                while (it.hasNext()) {
                    if (!this.mediaIdList.contains(it.next())) {
                        it.remove();
                    }
                }
            }
            this.playedHistory.add(str2);
        }
    }

    /* renamed from: a */
    private boolean isGuestLocalFavoriteGroup(String str) {
        return Preferences.getUserInfo() == null && StringUtils.equals(MediaStorage.GROUP_ID_FAV, str);
    }

    /* renamed from: a */
    public int getCurrentIndex() {
        if (this.mediaItem != null) {
            return this.mediaIdList.indexOf(this.mediaItem.getID());
        }
        return 0;
    }

    /* renamed from: b */
    public MediaItem getMediaItem() {
        String mediaId = Preferences.getMediaId();
        this.localGroupId = Preferences.getLocalGroupId();
        if (this.mediaItem != null && (!StringUtils.equals(this.mediaItem.getID(), mediaId) || !StringUtils.equals(this.mediaItem.getGroupID(), this.localGroupId))) {
            this.mediaItem = MediaStorage.queryMediaItem(this.context, this.localGroupId, mediaId);
        }
        return this.mediaItem;
    }

    /* renamed from: a */
    public void setCurrentMediaItem(MediaItem mediaItem) {
        this.mediaItem = mediaItem;
    }

    /* renamed from: c */
    public void selectPrevious() {
        selectAdjacent(false, true);
    }

    /* renamed from: d */
    public void selectNext() {
        selectAdjacent(true, true);
    }

    /* renamed from: e */
    public void selectAutoNext() {
        selectAdjacent(true, false);
    }

    /* renamed from: a */
    private void selectAdjacent(boolean z, boolean z2) {
        String id = this.mediaItem == null ? "" : this.mediaItem.getID();
        if (this.mediaIdList == null || this.mediaIdList.size() <= 0) {
            id = null;
        } else {
            int size = this.mediaIdList.size();
            int indexOf = this.mediaIdList.indexOf(id);
            switch (Preferences.getPlayMode()) {
                case SEQUENCE:
                    int i = indexOf + (z ? 1 : -1);
                    if (z2) {
                        i = (i + size) % size;
                    }
                    if (i >= 0 && i < size) {
                        id = this.mediaIdList.get(i);
                        break;
                    } else {
                        id = null;
                        break;
                    }
                case SHUFFLE:
                    if (size != 1) {
                        if (z) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.addAll(this.mediaIdList);
                            int nextRandomIndex = nextRandomIndex(size);
                            int size2 = this.playedHistory.size();
                            if (size2 > nextRandomIndex) {
                                arrayList.removeAll(this.playedHistory.subList(size2 - nextRandomIndex, size2));
                            } else {
                                arrayList.removeAll(this.playedHistory);
                            }
                            if (arrayList.size() > 0) {
                                id = (String) arrayList.get(new Random().nextInt(arrayList.size()));
                                this.playedHistory.add(id);
                            }
                        } else if (this.playedHistory.size() > 0) {
                            this.playedHistory.add(0, id);
                            this.playedHistory.remove(this.playedHistory.size() - 1);
                            id = this.playedHistory.get(this.playedHistory.size() - 1);
                        } else {
                            id = this.mediaIdList.get(new Random().nextInt(this.mediaIdList.size()));
                            this.playedHistory.add(id);
                        }
                        if (this.playedHistory.size() > this.mediaIdList.size()) {
                            this.playedHistory.remove(0);
                            break;
                        }
                    }
                    break;
                case REPEAT:
                    id = this.mediaIdList.get((((z ? 1 : -1) + indexOf) + size) % size);
                    break;
                case REPEAT_ONE:
                    if (z2) {
                        id = this.mediaIdList.get(((indexOf + (z ? 1 : -1)) + size) % size);
                        break;
                    }
                    break;
                default:
                    throw new IllegalArgumentException("illegal play mode!");
            }
        }
        Preferences.getMediaId(id);
        this.mediaItem = MediaStorage.queryMediaItem(this.context, this.localGroupId, id);
    }

    /* renamed from: a */
    private int nextRandomIndex(int i) {
        if (i <= 4) {
            return i - 1;
        }
        if (i <= 10) {
            return i - 2;
        }
        if (i <= 20) {
            return i - 4;
        }
        return i - (i / 3);
    }
}
