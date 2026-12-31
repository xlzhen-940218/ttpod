package com.sds.android.ttpod.activities.local;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.adapter.p072d.BaseSearchAdapter;
import com.sds.android.ttpod.adapter.p072d.MediaGroupListAdapter;
import com.sds.android.ttpod.fragment.main.list.AbsMediaListFragment;
import com.sds.android.ttpod.fragment.main.list.GroupListFragment;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.media.mediastore.GroupItem;
import com.sds.android.ttpod.media.mediastore.GroupType;
import com.sds.android.ttpod.media.mediastore.PinyinUtils;
import com.sds.android.ttpod.utils.ThemeUtils;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class MediaGroupSearchActivity extends BaseSearchActivity {
    private static final String TAG = "MediaGroupSearchActivity";
    private ListItemAdapter2 mAdapter;
    private GroupType mGroupType;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.activities.local.BaseSearchActivity, com.sds.android.ttpod.activities.base.SlidingClosableActivity, com.sds.android.ttpod.activities.base.ActionBarActivity, com.sds.android.ttpod.framework.base.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        onNewIntent(getIntent());
        CommandCenter.getInstance().execute(new Command(CommandID.QUERY_GROUP_ITEM_LIST, this.mGroupType));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.activities.local.BaseSearchActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent != null) {
            String stringExtra = intent.getStringExtra(GroupListFragment.KEY_GROUP_TYPE);
            if (TextUtils.isEmpty(stringExtra)) {
                throw new IllegalArgumentException("group type is invalid");
            }
            this.mGroupType = GroupType.valueOf(stringExtra);
        }
    }

    @Override // com.sds.android.ttpod.activities.local.BaseSearchActivity
    protected BaseSearchAdapter onCreateAdapter() {
        this.mAdapter = new ListItemAdapter2(this);
        return this.mAdapter;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.activities.base.ThemeActivity, com.sds.android.ttpod.framework.base.BaseActivity
    public void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        super.onLoadCommandMap(map);
        map.put(CommandID.UPDATE_GROUP_LIST, ReflectUtils.loadMethod(getClass(), "updateGroupList", GroupType.class, List.class));
    }

    public void updateGroupList(GroupType groupType, List<GroupItem> list) {
        Object[] objArr = new Object[2];
        objArr[0] = groupType.name();
        objArr[1] = Integer.valueOf(list != null ? list.size() : -1);
        LogUtils.debug(TAG, "updateGroupList groupType=%s, size=%d", objArr);
        if (this.mGroupType.equals(groupType)) {
            this.mAdapter.refreshListData34(list);
            onLoadDataFinished();
        }
    }

    @Override // com.sds.android.ttpod.activities.local.BaseSearchActivity, android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
    }

    @Override // com.sds.android.ttpod.activities.local.BaseSearchActivity
    public void onItemClicked(AdapterView<?> adapterView, View view, int i, long j) {
        GroupItem getGroupItem = this.mAdapter.getItem(i).getGroupItem();
        setResult(-1, new Intent().putExtra(AbsMediaListFragment.KEY_GROUP_ID, getGroupItem.getGroupID()).putExtra("title", getGroupItem.getName()));
        finish();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sds.android.ttpod.activities.local.MediaGroupSearchActivity$a */
    /* loaded from: classes.dex */
    public class ListItemAdapter2 extends BaseSearchAdapter {
        public ListItemAdapter2(Activity activity) {
            super(activity);
        }

        /* renamed from: a */
        public void refreshListData34(List<GroupItem> list) {
            if (list == null) {
                throw new IllegalArgumentException("datas must not be null");
            }
            for (GroupItem groupItem : list) {
                this.interfaceC0967aList.add(new ItemHolder5(groupItem));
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
        public ItemHolder5 getItem(int i) {
            return (ItemHolder5) this.interfaceC0967aList3.get(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = View.inflate(this.activity, R.layout.media_group_item, null);
                view.setTag(new MediaGroupListAdapter.CustomThemeObserver(view));
            }
            handleCustomThemeObserver((MediaGroupListAdapter.CustomThemeObserver) view.getTag(), getItem(i));
            return view;
        }

        /* renamed from: a */
        private void handleCustomThemeObserver(MediaGroupListAdapter.CustomThemeObserver c0969a, ItemHolder5 c0735a) {
            c0969a.getMenuView2().setVisibility(View.GONE);
            c0969a.getTitleView2().setText(c0735a.resolveResult6());
            c0969a.getSubtitleView().setText(this.activity.getString(R.string.count_of_media, new Object[]{c0735a.getGroupItem().getCount()}));
            c0969a.notifyThemeChanged(ThemeUtils.getSkinProtocolPath());
        }

        /* renamed from: com.sds.android.ttpod.activities.local.MediaGroupSearchActivity$a$a */
        /* loaded from: classes.dex */
        public class ItemHolder5 implements BaseSearchAdapter.ActionCallback {

            /* renamed from: b */
            private GroupItem groupItem;

            /* renamed from: c */
            private PinyinUtils.Pinyin pinyin;

            /* renamed from: d */
            private PinyinUtils.Pinyin pinyin2;

            /* renamed from: a */
            public GroupItem getGroupItem() {
                return this.groupItem;
            }

            /* renamed from: b */
            public CharSequence resolveResult6() {
                if (TextUtils.isEmpty(ListItemAdapter2.text2) || this.pinyin2 == null) {
                    return this.groupItem.getName();
                }
                int[] iArr = {0, 0, 0};
                if (!ListItemAdapter2.this.checkCondition3(this.pinyin, iArr) && !ListItemAdapter2.this.checkCondition3(this.pinyin2, iArr)) {
                    ListItemAdapter2.this.checkCondition2(this.groupItem.getName(), iArr);
                }
                if (iArr[2] > 0) {
                    SpannableString spannableString = new SpannableString(this.groupItem.getName());
                    spannableString.setSpan(ListItemAdapter2.foregroundColorSpan, iArr[1], iArr[2] + iArr[1], 33);
                    return spannableString;
                }
                return this.groupItem.getName();
            }

            public ItemHolder5(GroupItem groupItem) {
                this.groupItem = groupItem;
                PinyinUtils.Pinyin[] twoKindOfPinyin = PinyinUtils.getTwoKindOfPinyin(this.groupItem.getName());
                if (twoKindOfPinyin != null) {
                    this.pinyin = twoKindOfPinyin[0];
                    this.pinyin2 = twoKindOfPinyin[1];
                }
            }

            @Override // com.sds.android.ttpod.adapter.p072d.BaseSearchAdapter.InterfaceC0967a
            /* renamed from: c */
            public int[] getIntArray2() {
                int[] iArr = {0, 0, 0};
                boolean a = ListItemAdapter2.this.checkCondition3(this.pinyin, iArr);
                if (!a && !(a = ListItemAdapter2.this.checkCondition3(this.pinyin2, iArr))) {
                    a = ListItemAdapter2.this.checkCondition2(this.groupItem.getName(), iArr);
                }
                if (a) {
                    return iArr;
                }
                return null;
            }
        }
    }
}
