package com.sds.android.ttpod.activities.local;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import com.sds.android.sdk.lib.util.DebugUtils;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.adapter.p072d.BaseSearchAdapter;
import com.sds.android.ttpod.common.p082a.BaseDialog;
import com.sds.android.ttpod.component.p085b.MediaItemMenuHolder;
import com.sds.android.ttpod.component.p085b.MediaItemViewHolder;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.component.p087d.p088a.MoreOptionalDialog;
import com.sds.android.ttpod.fragment.main.list.AbsMediaListFragment;
import com.sds.android.ttpod.fragment.main.list.MediaItemMenuClickStub;
import com.sds.android.ttpod.fragment.main.list.MediaListFragment;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.mediastore.PinyinUtils;
import com.sds.android.ttpod.media.text.TTTextUtils;
import com.sds.android.ttpod.utils.ThemeUtils;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class MediaItemSearchActivity extends BaseSearchActivity {
    private String mGroupID;
    private ListItemAdapter3 mMediaItemSearchAdapter;
    private ListItemAdapter3.ItemHolder6 mSelectedMatchableMediaItem;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.activities.local.BaseSearchActivity, com.sds.android.ttpod.activities.base.SlidingClosableActivity, com.sds.android.ttpod.activities.base.ActionBarActivity, com.sds.android.ttpod.framework.base.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        onNewIntent(getIntent());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.activities.local.BaseSearchActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.mGroupID = intent.getStringExtra(AbsMediaListFragment.KEY_GROUP_ID);
        DebugUtils.assertNotNull(this.mGroupID, "mGroupID");
        CommandCenter.getInstance().execute(new Command(CommandID.QUERY_MEDIA_ITEM_LIST, this.mGroupID, Preferences.getSortOrderPrefix(this.mGroupID)));
    }

    @Override // com.sds.android.ttpod.activities.local.BaseSearchActivity
    protected BaseSearchAdapter onCreateAdapter() {
        this.mMediaItemSearchAdapter = new ListItemAdapter3(this);
        return this.mMediaItemSearchAdapter;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.activities.base.ThemeActivity, com.sds.android.ttpod.framework.base.BaseActivity
    public void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        super.onLoadCommandMap(map);
        map.put(CommandID.UPDATE_MEDIA_LIST, ReflectUtils.loadMethod(getClass(), "updateMediaList", String.class, List.class));
    }

    public void updateMediaList(String str, List<MediaItem> list) {
        if (this.mGroupID.equals(str)) {
            this.mMediaItemSearchAdapter.refreshListData33(list);
            onLoadDataFinished();
        }
    }

    @Override // com.sds.android.ttpod.activities.local.BaseSearchActivity, android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
    }

    @Override // com.sds.android.ttpod.activities.local.BaseSearchActivity
    public void onItemClicked(AdapterView<?> adapterView, View view, int i, long j) {
        int headerViewsCount = i - getListView().getHeaderViewsCount();
        if (headerViewsCount >= 0 && headerViewsCount < this.mMediaItemSearchAdapter.getCount()) {
            CommandCenter.getInstance().execute(new Command(CommandID.PLAY_GROUP, this.mGroupID, this.mMediaItemSearchAdapter.getItem(headerViewsCount).getMediaItem2()));
        }
        finish();
    }

    @Override // com.sds.android.ttpod.activities.local.BaseSearchActivity
    public void onMediaItemLongClicked(AdapterView<?> adapterView, View view, int i, long j) {
        showRightContextMenu(this.mMediaItemSearchAdapter.getItem(i));
    }

    protected void showRightContextMenu(ListItemAdapter3.ItemHolder6 c0740a) {
        this.mSelectedMatchableMediaItem = c0740a;
        MediaListFragment.showMediaRightContextMenu(this, this.mSelectedMatchableMediaItem.getMediaItem2(), this.mGroupID, new BaseDialog.OnClickListener<MoreOptionalDialog>() { // from class: com.sds.android.ttpod.activities.local.MediaItemSearchActivity.1
            @Override // com.sds.android.ttpod.common.p082a.BaseDialog.InterfaceC1064a
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void onClick(MoreOptionalDialog moreOptionalDialog) {
                MediaItemSearchActivity.this.mMediaItemSearchAdapter.refreshListData2(MediaItemSearchActivity.this.mSelectedMatchableMediaItem);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDeleteMediaItem(final MediaItem mediaItem) {
        PopupsUtils.executeDeleteFavoriteMediaItem(this, mediaItem, this.mGroupID, new BaseDialog.OnClickListener<MoreOptionalDialog>() { // from class: com.sds.android.ttpod.activities.local.MediaItemSearchActivity.2
            @Override // com.sds.android.ttpod.common.p082a.BaseDialog.InterfaceC1064a
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void onClick(MoreOptionalDialog moreOptionalDialog) {
                CommandCenter.getInstance().execute(new Command(CommandID.DELETE_MEDIA_ITEM, MediaItemSearchActivity.this.mGroupID, mediaItem, Boolean.valueOf(moreOptionalDialog.checkCondition5())));
                MediaItemSearchActivity.this.mMediaItemSearchAdapter.refreshListData12(mediaItem);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sds.android.ttpod.activities.local.MediaItemSearchActivity$a */
    /* loaded from: classes.dex */
    public class ListItemAdapter3 extends BaseSearchAdapter {
        public ListItemAdapter3(Activity activity) {
            super(activity);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public ItemHolder6 getItemHolder6(MediaItem mediaItem) {
            for (BaseSearchAdapter.ActionCallback interfaceC0967a : this.interfaceC0967aList) {
                if (((ItemHolder6) interfaceC0967a).getMediaItem2().equals(mediaItem)) {
                    return (ItemHolder6) interfaceC0967a;
                }
            }
            return null;
        }

        @Override // com.sds.android.ttpod.adapter.p072d.BaseSearchAdapter
        /* renamed from: a */
        public void refreshListData12(MediaItem mediaItem) {
            ItemHolder6 getItemHolder6 = getItemHolder6(mediaItem);
            this.interfaceC0967aList.remove(getItemHolder6);
            this.interfaceC0967aList3.remove(getItemHolder6);
            notifyDataSetChanged();
        }

        /* renamed from: a */
        public void refreshListData33(List<MediaItem> list) {
            if (list == null) {
                throw new IllegalArgumentException("mediaItems must not be null");
            }
            HashMap hashMap = new HashMap();
            for (MediaItem mediaItem : list) {
                this.interfaceC0967aList.add(new ItemHolder6(mediaItem, hashMap));
            }
            text = "";
            text2 = "";
            this.interfaceC0967aList3 = this.interfaceC0967aList;
            notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.interfaceC0967aList3.size();
        }

        @Override // android.widget.Adapter
        /* renamed from: a */
        public ItemHolder6 getItem(int i) {
            return (ItemHolder6) this.interfaceC0967aList3.get(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        /* renamed from: a */
        private void handleMediaItemMenuHolder(final MediaItemMenuHolder mediaItemMenuHolder, final int i) {
            final MediaItem getMediaItem2 = getItem(i).getMediaItem2();
            mediaItemMenuHolder.handleOnClickListener(new MediaItemMenuClickStub(this.activity, MediaItemSearchActivity.this.mSearchResultListView, getMediaItem2, i) { // from class: com.sds.android.ttpod.activities.local.MediaItemSearchActivity.a.1
                @Override // com.sds.android.ttpod.fragment.main.list.MediaItemMenuClickStub
                /* renamed from: a */
                protected void handleMediaItem7(MediaItem mediaItem) {
                    MediaItemSearchActivity.this.showRightContextMenu(ListItemAdapter3.this.getItemHolder6(mediaItem));
                }

                @Override // com.sds.android.ttpod.fragment.main.list.MediaItemMenuClickStub
                /* renamed from: b */
                protected void handleMediaItem6(MediaItem mediaItem) {
                    MediaItemSearchActivity.this.onDeleteMediaItem(mediaItem);
                }

                @Override // com.sds.android.ttpod.fragment.main.list.MediaItemMenuClickStub
                /* renamed from: a */
                protected void performAction73() {
                    mediaItemMenuHolder.favority(getMediaItem2, i);
                }
            });
        }

        /* renamed from: a */
        protected void handleView16(View view) {
            view.setTag(new MediaItemViewHolder(view));
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            MediaItem getMediaItem2 = MediaItemSearchActivity.this.mMediaItemSearchAdapter.getItem(i).getMediaItem2();
            if (view == null) {
                view = View.inflate(this.activity, R.layout.media_list_item, null);
                handleView16(view);
            }
            MediaItemViewHolder mediaItemViewHolder = (MediaItemViewHolder) view.getTag();
            mediaItemViewHolder.updateExpandable(getMediaItem2);
            handleMediaItemMenuHolder((MediaItemMenuHolder) mediaItemViewHolder.getExpandable().getTag(), i);
            mediaItemViewHolder.handleActionExpandableListView(MediaItemSearchActivity.this.mSearchResultListView, getMediaItem2, i, true);
            mediaItemViewHolder.getCheckView().setVisibility(View.INVISIBLE);
            mediaItemViewHolder.notifyThemeChanged(ThemeUtils.getSkinProtocolPath());
            mediaItemViewHolder.applyThemeStyle6(getMediaItem2);
            mediaItemViewHolder.getTitleView().setText(getItem(i).resolveResult5());
            mediaItemViewHolder.updateContent2(getItem(i).resolveResult4(), 0, false);
            return view;
        }

        /* renamed from: com.sds.android.ttpod.activities.local.MediaItemSearchActivity$a$a */
        /* loaded from: classes.dex */
        public final class ItemHolder6 implements BaseSearchAdapter.ActionCallback {

            /* renamed from: b */
            private MediaItem mediaItem2;

            /* renamed from: c */
            private PinyinUtils.Pinyin pinyin3;

            /* renamed from: d */
            private PinyinUtils.Pinyin pinyin4;

            /* renamed from: e */
            private PinyinUtils.Pinyin pinyin5;

            /* renamed from: f */
            private PinyinUtils.Pinyin pinyin6;

            /* renamed from: g */
            private String text11;

            /* renamed from: h */
            private String text12;

            private ItemHolder6(MediaItem mediaItem, Map<String, PinyinUtils.Pinyin[]> map) {
                PinyinUtils.Pinyin[] pinyinArr;
                this.mediaItem2 = mediaItem;
                String str = (String) TTTextUtils.validateString(ListItemAdapter3.this.activity, this.mediaItem2.getArtist());
                String title = this.mediaItem2.getTitle();
                if (!TextUtils.isEmpty(str)) {
                    this.text12 = str.toUpperCase();
                }
                if (!TextUtils.isEmpty(title)) {
                    this.text11 = title.toUpperCase();
                }
                PinyinUtils.Pinyin[] twoKindOfPinyin = PinyinUtils.getTwoKindOfPinyin(title);
                if (twoKindOfPinyin != null) {
                    this.pinyin3 = twoKindOfPinyin[0];
                    this.pinyin5 = twoKindOfPinyin[1];
                }
                if (str != null && map.containsKey(str)) {
                    pinyinArr = map.get(str);
                } else {
                    PinyinUtils.Pinyin[] twoKindOfPinyin2 = PinyinUtils.getTwoKindOfPinyin(str);
                    if (twoKindOfPinyin2 != null) {
                        map.put(str, twoKindOfPinyin2);
                    }
                    pinyinArr = twoKindOfPinyin2;
                }
                if (pinyinArr != null) {
                    this.pinyin4 = pinyinArr[0];
                    this.pinyin6 = pinyinArr[1];
                }
            }

            /* renamed from: a */
            public MediaItem getMediaItem2() {
                return this.mediaItem2;
            }

            /* renamed from: b */
            public CharSequence resolveResult5() {
                if (TextUtils.isEmpty(ListItemAdapter3.text2) || this.pinyin3 == null) {
                    return this.mediaItem2.getTitle();
                }
                int[] iArr = {0, 0, 0};
                if (!ListItemAdapter3.this.checkCondition3(this.pinyin3, iArr) && !ListItemAdapter3.this.checkCondition3(this.pinyin5, iArr)) {
                    ListItemAdapter3.this.checkCondition2(this.text11, iArr);
                }
                if (iArr[2] > 0) {
                    SpannableString spannableString = new SpannableString(this.mediaItem2.getTitle());
                    spannableString.setSpan(ListItemAdapter3.foregroundColorSpan, iArr[1], iArr[2] + iArr[1], 33);
                    return spannableString;
                }
                return this.mediaItem2.getTitle();
            }

            /* renamed from: d */
            public CharSequence resolveResult4() {
                String str = (String) TTTextUtils.validateString(ListItemAdapter3.this.activity, this.mediaItem2.getArtist());
                if (!TextUtils.isEmpty(ListItemAdapter3.text2) && this.pinyin4 != null) {
                    int[] iArr = {0, 0, 0};
                    if (!ListItemAdapter3.this.checkCondition3(this.pinyin4, iArr) && !ListItemAdapter3.this.checkCondition3(this.pinyin6, iArr)) {
                        ListItemAdapter3.this.checkCondition2(this.text12, iArr);
                    }
                    if (iArr[2] > 0) {
                        SpannableString spannableString = new SpannableString(str);
                        spannableString.setSpan(ListItemAdapter3.foregroundColorSpan, iArr[1], iArr[2] + iArr[1], 33);
                        return spannableString;
                    }
                    return str;
                }
                return str;
            }

            @Override // com.sds.android.ttpod.adapter.p072d.BaseSearchAdapter.InterfaceC0967a
            /* renamed from: c */
            public int[] getIntArray2() {
                int[] iArr = {0, 0, 0};
                boolean a = ListItemAdapter3.this.checkCondition3(this.pinyin3, iArr);
                iArr[0] = 0;
                if (!a) {
                    a = ListItemAdapter3.this.checkCondition3(this.pinyin4, iArr);
                    if (!a) {
                        a = ListItemAdapter3.this.checkCondition3(this.pinyin5, iArr);
                        if (!a) {
                            a = ListItemAdapter3.this.checkCondition3(this.pinyin6, iArr);
                            if (!a) {
                                a = ListItemAdapter3.this.checkCondition2(this.text11, iArr);
                                if (!a) {
                                    a = ListItemAdapter3.this.checkCondition2(this.text12, iArr);
                                    if (a) {
                                        iArr[0] = 5;
                                    }
                                } else {
                                    iArr[0] = 4;
                                }
                            } else {
                                iArr[0] = 3;
                            }
                        } else {
                            iArr[0] = 2;
                        }
                    } else {
                        iArr[0] = 1;
                    }
                }
                if (a) {
                    return iArr;
                }
                return null;
            }
        }
    }
}
