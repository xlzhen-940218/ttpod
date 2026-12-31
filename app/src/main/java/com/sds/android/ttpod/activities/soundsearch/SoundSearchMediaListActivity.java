package com.sds.android.ttpod.activities.soundsearch;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.activities.base.SlidingClosableActivity;
import com.sds.android.ttpod.component.p086c.DownloadMenuHandler;
import com.sds.android.ttpod.component.soundsearch.SoundSearchInfo;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.storage.p133a.Cache;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.mediastore.MediaStorage;
import com.sds.android.ttpod.media.text.TTTextUtils;
import com.sds.android.ttpod.utils.EntryUtils;
import com.sds.android.ttpod.utils.FavoriteUtils;
import com.sds.android.ttpod.utils.ListViewUtils;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class SoundSearchMediaListActivity extends SlidingClosableActivity {
    private static final int MAX_RATING = 100;
    private ListItemAdapter12 mAdapter;
    private AdapterView.OnItemClickListener mOnItemClickListener = new AdapterView.OnItemClickListener() { // from class: com.sds.android.ttpod.activities.soundsearch.SoundSearchMediaListActivity.1
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            int getDataPosition = ListViewUtils.getDataPosition(SoundSearchMediaListActivity.this.mRecognizeResultListView.getHeaderViewsCount(), i, SoundSearchMediaListActivity.this.mAdapter.getCount());
            if (getDataPosition >= 0) {
                ArrayList arrayList = new ArrayList();
                for (SoundSearchInfo soundSearchInfo : SoundSearchMediaListActivity.this.mAdapter.soundSearchInfoArray) {
                    arrayList.add(soundSearchInfo.getMediaItem());
                }
                Preferences.setNeedResumePlayStatusFromSoundSeach(false);
                CommandCenter.getInstance().execute(new Command(CommandID.SYNC_NET_TEMPORARY_GROUP, arrayList));
                CommandCenter.getInstance().execute(new Command(CommandID.PLAY_GROUP, MediaStorage.GROUP_ID_ONLINE_TEMPORARY, arrayList.get(getDataPosition)));
            }
        }
    };
    private AdapterView.OnItemLongClickListener mOnItemLongClickListener = new AdapterView.OnItemLongClickListener() { // from class: com.sds.android.ttpod.activities.soundsearch.SoundSearchMediaListActivity.2
        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long j) {
            SoundSearchMediaListActivity.this.showContextMenu(SoundSearchMediaListActivity.this.mAdapter.getItem(i).getMediaItem());
            return true;
        }
    };
    private long mPlayedSongId;
    private ListView mRecognizeResultListView;

    protected abstract void onAddHeaderView(ListView listView);

    protected abstract void onBindData(ListItemAdapter12 c0896a);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.activities.base.SlidingClosableActivity, com.sds.android.ttpod.activities.base.ActionBarActivity, com.sds.android.ttpod.framework.base.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_soundsearch_media_list);
        MediaItem m3225N = Cache.getInstance().getCurrentPlayMediaItem();
        if (!m3225N.isNull()) {
            this.mPlayedSongId = m3225N.getSongID().longValue();
        }
        this.mRecognizeResultListView = (ListView) findViewById(R.id.soundsearch_list);
        this.mRecognizeResultListView.setOnItemClickListener(this.mOnItemClickListener);
        this.mRecognizeResultListView.setOnItemLongClickListener(this.mOnItemLongClickListener);
        onAddHeaderView(this.mRecognizeResultListView);
        this.mAdapter = new ListItemAdapter12();
        this.mRecognizeResultListView.setAdapter((ListAdapter) this.mAdapter);
        onBindData(this.mAdapter);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.framework.base.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.mAdapter.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.activities.base.ThemeActivity, com.sds.android.ttpod.framework.base.BaseActivity
    public void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        super.onLoadCommandMap(map);
        map.put(CommandID.UPDATE_PLAYING_MEDIA_INFO, ReflectUtils.loadMethod(getClass(), "updatePlayMediaInfo", new Class[0]));
    }

    public void updatePlayMediaInfo() {
        if (!Cache.getInstance().getCurrentPlayMediaItem().isNull()) {
            this.mPlayedSongId = Cache.getInstance().getCurrentPlayMediaItem().getSongID().longValue();
            this.mAdapter.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sds.android.ttpod.activities.soundsearch.SoundSearchMediaListActivity$a */
    /* loaded from: classes.dex */
    public class ListItemAdapter12 extends BaseAdapter {

        /* renamed from: b */
        private SoundSearchInfo[] soundSearchInfoArray;

        ListItemAdapter12() {
        }

        /* renamed from: a */
        public void refreshListData28(SoundSearchInfo[] soundSearchInfoArr) {
            this.soundSearchInfoArray = soundSearchInfoArr;
            notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            if (this.soundSearchInfoArray != null) {
                return this.soundSearchInfoArray.length;
            }
            return 0;
        }

        @Override // android.widget.Adapter
        /* renamed from: a */
        public SoundSearchInfo getItem(int i) {
            return (this.soundSearchInfoArray == null || i < 0 || i >= this.soundSearchInfoArray.length) ? SoundSearchInfo.soundSearchInfo : this.soundSearchInfoArray[i];
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = View.inflate(SoundSearchMediaListActivity.this, R.layout.soundsearch_listview_item, null);
                view.setTag(new ViewHolder10(view));
            }
            updateContent55(i, view);
            return view;
        }

        /* renamed from: a */
        private void updateContent55(int i, View view) {
            ((ViewHolder10) view.getTag()).setupClickListeners6(this.soundSearchInfoArray[i]);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.sds.android.ttpod.activities.soundsearch.SoundSearchMediaListActivity$a$a */
        /* loaded from: classes.dex */
        public class ViewHolder10 {

            /* renamed from: b */
            private View recognizerItem;

            /* renamed from: c */
            private View activeFlag;

            /* renamed from: d */
            private ImageView toggleFavoriteImageview;

            /* renamed from: e */
            private View contextMenu;

            /* renamed from: f */
            private TextView textviewSoundsearchTitle;

            /* renamed from: g */
            private TextView textviewSoundsearchAlbum;

            /* renamed from: h */
            private TextView textviewSoundsearchFavoriteCount;

            /* renamed from: i */
            private TextView mediaSimilarity;

            public ViewHolder10(View view) {
                this.recognizerItem = view.findViewById(R.id.recognizer_item);
                this.activeFlag = view.findViewById(R.id.active_flag);
                this.toggleFavoriteImageview = (ImageView) view.findViewById(R.id.toggle_favorite_imageview);
                this.contextMenu = view.findViewById(R.id.context_menu);
                this.textviewSoundsearchTitle = (TextView) view.findViewById(R.id.textview_soundsearch_title);
                this.textviewSoundsearchAlbum = (TextView) view.findViewById(R.id.textview_soundsearch_album);
                this.textviewSoundsearchFavoriteCount = (TextView) view.findViewById(R.id.textview_soundsearch_favorite_count);
                this.mediaSimilarity = (TextView) view.findViewById(R.id.media_similarity);
            }

            /* renamed from: a */
            public void setupClickListeners6(SoundSearchInfo soundSearchInfo) {
                String album = null;
                final MediaItem getMediaItem = soundSearchInfo.getMediaItem();
                this.textviewSoundsearchTitle.setText(getMediaItem.getTitle());
                if (getMediaItem.getSongID().longValue() == SoundSearchMediaListActivity.this.mPlayedSongId) {
                    this.activeFlag.setVisibility(View.VISIBLE);
                    this.recognizerItem.setEnabled(false);
                    this.textviewSoundsearchTitle.setEnabled(false);
                } else {
                    this.activeFlag.setVisibility(View.INVISIBLE);
                    this.recognizerItem.setEnabled(true);
                    this.textviewSoundsearchTitle.setEnabled(true);
                }
                String artist = getMediaItem.getArtist();
                if (!TTTextUtils.isValidateMediaString(artist)) {
                    artist = "";
                }
                if (TTTextUtils.isValidateMediaString(getMediaItem.getAlbum())) {
                    artist = artist + (artist.length() > 0 ? "-" + album : album);
                }
                this.textviewSoundsearchAlbum.setText(artist);
                double getRating = soundSearchInfo.getRating();
                if (getRating < 0.0d) {
                    getRating = 100.0d;
                }
                this.textviewSoundsearchFavoriteCount.setVisibility(View.GONE);
                this.mediaSimilarity.setText(SoundSearchMediaListActivity.this.getString(R.string.soundsearch_similarity) + " " + getRating + "%");
                this.toggleFavoriteImageview.setTag(Boolean.valueOf(getMediaItem.getFav()));
                this.toggleFavoriteImageview.setImageResource(getMediaItem.getFav() ? R.drawable.img_favourite_selected : R.drawable.img_favourite_normal);
                this.toggleFavoriteImageview.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.activities.soundsearch.SoundSearchMediaListActivity.a.a.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        Boolean valueOf = Boolean.valueOf(!((Boolean) ViewHolder10.this.toggleFavoriteImageview.getTag()).booleanValue());
                        if (Preferences.getUserInfo() == null) {
                            ViewHolder10.this.toggleFavoriteImageview.setTag(false);
                            EntryUtils.launchLogin(true);
                            return;
                        }
                        getMediaItem.setFav(valueOf.booleanValue());
                        ViewHolder10.this.toggleFavoriteImageview.setTag(valueOf);
                        ViewHolder10.this.toggleFavoriteImageview.setImageResource(valueOf.booleanValue() ? R.drawable.img_favourite_selected : R.drawable.img_favourite_normal);
                        if (valueOf.booleanValue()) {
                            FavoriteUtils.addFavorite(getMediaItem, true);
                        } else {
                            FavoriteUtils.removeFavorite(getMediaItem, false);
                        }
                    }
                });
                this.contextMenu.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.activities.soundsearch.SoundSearchMediaListActivity.a.a.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        SoundSearchMediaListActivity.this.showContextMenu(getMediaItem);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showContextMenu(MediaItem mediaItem) {
        new DownloadMenuHandler(this).savePreferenceValue(mediaItem, "search");
    }
}
