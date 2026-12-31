package com.sds.android.ttpod.fragment.main.findsong.base;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.TextView;
import com.sds.android.cloudapi.ttpod.data.MVOnlineData;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.adapter.BaseListAdapter;
import com.sds.android.ttpod.common.widget.IconTextView;
import com.sds.android.ttpod.component.p085b.ActionItem;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.framework.TTPodConfig;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.skin.view.ModifyFitCenterImageView;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import com.sds.android.ttpod.framework.p106a.ImageCacheUtils;
import com.sds.android.ttpod.utils.ThemeUtils;
import java.io.File;

/* loaded from: classes.dex */
public abstract class MVListFragment extends ListLoadingFragment<MVOnlineData> {
    private static final String SINGER_NAME_SEPARATOR = " - ";

    protected abstract void playMv(MVOnlineData mVOnlineData);

    public MVListFragment(CommandID commandID, CommandID commandID2, BaseListAdapter<MVOnlineData> baseListAdapter) {
        super(commandID, commandID2, baseListAdapter);
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long j) {
        ((AbstractView$OnClickListenerC1592a) this.mListAdapter).showActionPopup14((MVOnlineData) view.getTag(R.id.view_bind_data), getActivity());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static String generateLocalMvFilePath(String str, MVOnlineData mVOnlineData) {
        return TTPodConfig.getMvPath() + File.separator + (mVOnlineData.getSinger() + SINGER_NAME_SEPARATOR + mVOnlineData.getName()) + ("." + FileUtils.getSuffix(FileUtils.getFilename(str)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static String generateMvThumbnailPath(MVOnlineData mVOnlineData, String str) {
        return TTPodConfig.getMvCachePath() + File.separator + (mVOnlineData.getSinger() + SINGER_NAME_SEPARATOR + mVOnlineData.getName()) + str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static MVOnlineData parseMvDataFromFile(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String str2 = SINGER_NAME_SEPARATOR;
        int indexOf = str.indexOf(SINGER_NAME_SEPARATOR);
        if (indexOf < 0) {
            str2 = SINGER_NAME_SEPARATOR.trim();
            indexOf = str.indexOf(str2);
        }
        if (indexOf <= 0) {
            return null;
        }
        MVOnlineData mVOnlineData = new MVOnlineData();
        String substring = str.substring(0, indexOf);
        mVOnlineData.setName(str.substring(indexOf + str2.length()));
        mVOnlineData.setSinger(substring);
        return mVOnlineData;
    }

    /* renamed from: com.sds.android.ttpod.fragment.main.findsong.base.MVListFragment$a */
    /* loaded from: classes.dex */
    protected static abstract class AbstractView$OnClickListenerC1592a extends BaseListAdapter<MVOnlineData> implements View.OnClickListener {

        /* renamed from: e */
        protected Activity activity3;

        /* renamed from: a */
        protected abstract void handleActionItem2(ActionItem actionItem, int i, MVOnlineData mVOnlineData);

        /* renamed from: a */
        protected abstract ActionItem[] getActionItemArray3(MVOnlineData mVOnlineData);

        /* renamed from: a */
        public void setActivity3(Activity activity) {
            this.activity3 = activity;
        }

        @Override // com.sds.android.ttpod.adapter.BaseListAdapter
        /* renamed from: a */
        protected View getConvertView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            View inflate = this.layoutInflater.inflate(R.layout.mv_list_item, viewGroup, false);
            inflate.setTag(new ViewHolder19(inflate));
            return inflate;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.sds.android.ttpod.adapter.BaseListAdapter
        /* renamed from: a */
        public void buildDataUI(View view, MVOnlineData mVOnlineData, int i) {
            if (this.dataList != null) {
                MVOnlineData mVOnlineData2 = (MVOnlineData) this.dataList.get(i);
                view.setTag(R.id.view_bind_data, mVOnlineData2);
                ViewHolder19 c1594a = (ViewHolder19) view.getTag();
                c1594a.mvName.setText(mVOnlineData2.getName());
                c1594a.mvDescription.setText(mVOnlineData2.getSinger());
                c1594a.menuView.setTag(R.id.view_bind_data, mVOnlineData2);
                c1594a.menuView.setOnClickListener(this);
                ImageCacheUtils.displayImage(c1594a.mvImg, mVOnlineData2.getPicUrl(), this.activity3.getResources().getDimensionPixelSize(R.dimen.mv_thumbnail_width), this.activity3.getResources().getDimensionPixelSize(R.dimen.mv_thumbnail_height), (int) R.drawable.img_mv_default_image);
                ThemeManager.applyTheme(c1594a.mvName, ThemeElement.SONG_LIST_ITEM_TEXT);
                ThemeManager.applyTheme(c1594a.mvDescription, ThemeElement.SONG_LIST_ITEM_SUB_TEXT);
                ThemeManager.applyTheme(c1594a.menuIconImage, ThemeElement.SONG_LIST_ITEM_MENU_IMAGE);
                ThemeUtils.applyIconText(c1594a.menuIconImage, (int) R.string.icon_arrow_down, ThemeElement.SONG_LIST_ITEM_SUB_TEXT);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MVOnlineData mVOnlineData = (MVOnlineData) view.getTag(R.id.view_bind_data);
            if (mVOnlineData != null) {
                showActionPopup14(mVOnlineData, this.activity3);
                //MVStatistic.m5070d();
            }
        }

        /* renamed from: a */
        public void showActionPopup14(final MVOnlineData mVOnlineData, Context context) {
            PopupsUtils.getListDialog(context, getActionItemArray3(mVOnlineData), context.getString(R.string.mv_download) + " : " + mVOnlineData.getName(), new ActionItem.ActionCallback() { // from class: com.sds.android.ttpod.fragment.main.findsong.base.MVListFragment.a.1
                @Override // com.sds.android.ttpod.component.p085b.ActionItem.InterfaceC1135b
                /* renamed from: a */
                public void savePreferenceValue5(ActionItem actionItem, int i) {
                    AbstractView$OnClickListenerC1592a.this.handleActionItem2(actionItem, i, mVOnlineData);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: com.sds.android.ttpod.fragment.main.findsong.base.MVListFragment$a$a */
        /* loaded from: classes.dex */
        public static class ViewHolder19 {

            /* renamed from: a */
            private View menuView;

            /* renamed from: b */
            private IconTextView menuIconImage;

            /* renamed from: c */
            private TextView mvName;

            /* renamed from: d */
            private TextView mvDescription;

            /* renamed from: e */
            private ModifyFitCenterImageView mvImg;

            public ViewHolder19(View view) {
                this.mvName = (TextView) view.findViewById(R.id.mv_name);
                this.mvImg = (ModifyFitCenterImageView) view.findViewById(R.id.mv_img);
                this.mvDescription = (TextView) view.findViewById(R.id.mv_description);
                this.menuView = view.findViewById(R.id.menu_view);
                this.menuIconImage = (IconTextView) view.findViewById(R.id.menu_icon_image);
                this.menuIconImage.setText(R.string.icon_arrow_down);
            }

            /* renamed from: a */
            public View getMenuView() {
                return this.menuView;
            }

            /* renamed from: b */
            public IconTextView getMenuIconImage() {
                return this.menuIconImage;
            }

            /* renamed from: c */
            public TextView getMvName() {
                return this.mvName;
            }

            /* renamed from: d */
            public TextView getMvDescription() {
                return this.mvDescription;
            }

            /* renamed from: e */
            public ImageView getMvImg() {
                return this.mvImg;
            }
        }
    }
}
