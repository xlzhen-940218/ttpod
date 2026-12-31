package com.sds.android.ttpod.fragment.skinmanager;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.activities.ThemeManagementActivity;
import com.sds.android.ttpod.common.p082a.BaseDialog;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.component.p087d.p088a.MessageDialog;
import com.sds.android.ttpod.component.soundsearch.IThemeEditable;
import com.sds.android.ttpod.fragment.skinmanager.base.BaseThemeFragment;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.skin.SkinItem;
import com.sds.android.ttpod.framework.p106a.ImageCacheUtils;
import com.sds.android.ttpod.framework.storage.p133a.Cache;
import com.sds.android.ttpod.utils.ThemeUtils;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

/* loaded from: classes.dex */
public class MyThemeFragment extends BaseThemeFragment implements IThemeEditable, IThemeEditable.ActionCallback2 {
    private IThemeEditable.ActionCallback2 mEditRequestListener;
    private IThemeEditable.ActionCallback2 mParentEditRequestListener;
    private Map<Integer, SkinItem> mSelectItemHashMap = new LinkedHashMap();
    private Queue<SkinItem> mReadOnlyItems = new LinkedList();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.fragment.skinmanager.base.BaseThemeFragment, com.sds.android.ttpod.framework.base.BaseFragment
    public void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        super.onLoadCommandMap(map);
        Class<?> cls = getClass();
        map.put(CommandID.LOAD_SKIN_ERROR, ReflectUtils.loadMethod(cls, "onLoadSkinError", new Class[0]));
        map.put(CommandID.DECODE_SKIN_THUMBNAIL_FINISHED, ReflectUtils.loadMethod(cls, "onSkinThumbnailCreated", SkinItem.class));
        map.put(CommandID.UPDATE_ALL_LOCAL_SKIN_LIST, ReflectUtils.loadMethod(cls, "updateDataListForAdapter", ArrayList.class));
    }

    @Override // com.sds.android.ttpod.fragment.skinmanager.base.BaseThemeFragment, com.sds.android.ttpod.framework.base.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setForLocal();
        this.mSubClassTag = MyThemeFragment.class.getSimpleName();
    }

    @Override // com.sds.android.ttpod.fragment.skinmanager.base.BaseThemeFragment, com.sds.android.ttpod.framework.base.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mEditRequestListener = this;
        FragmentActivity activity = getActivity();
        if (activity instanceof ThemeManagementActivity) {
            this.mParentEditRequestListener = (IThemeEditable.ActionCallback2) activity;
        }
    }

    @Override // com.sds.android.ttpod.framework.base.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        Cache.getInstance().setLocalSkinItems(getThemeDataList());
    }

    @Override // android.support.v4.app.Fragment
    public void onStop() {
        if (isInEditMode()) {
            toggleEditMode();
        }
        super.onStop();
    }

    @Override // com.sds.android.ttpod.fragment.skinmanager.base.BaseThemeFragment
    protected ArrayList<SkinItem> loadDataFromCache() {
        return Cache.getInstance().getLocalSkinItems();
    }

    @Override // com.sds.android.ttpod.fragment.skinmanager.base.BaseThemeFragment
    protected CommandID getLoadDataCommandID() {
        return CommandID.LOAD_ALL_LOCAL_SKIN_LIST;
    }

    @Override // com.sds.android.ttpod.fragment.skinmanager.base.BaseThemeFragment
    protected String getStatisticOrigin() {
        return "my";
    }

    public void onLoadSkinError() {
        PopupsUtils.updateContent((int) R.string.load_theme_error_tip);
        BaseThemeFragment.ListItemAdapter34 adapter = getAdapter();
        if (adapter != null) {
            adapter.checkCondition27();
            adapter.notifyDataSetChanged();
        }
    }

    public void updateDataListForAdapter(ArrayList<SkinItem> arrayList) {
        this.mCacheMode = false;
        if (checkIfReloadData(arrayList)) {
            setAdapterDataSource(arrayList);
            refreshEditButton();
        }
    }

    public void onSkinThumbnailCreated(SkinItem skinItem) {
        if (skinItem != null) {
            this.mThemeAdapter.notifyDataSetChanged();
        }
    }

    @Override // com.sds.android.ttpod.fragment.skinmanager.base.BaseThemeFragment
    protected void onThemeItemSelected(SkinItem skinItem) {
        if (this.mInEditMode) {
            if (isLocalUnSelectedSkinItem(skinItem)) {
                int hashCode = skinItem.hashCode();
                if (this.mSelectItemHashMap.containsKey(Integer.valueOf(hashCode))) {
                    this.mSelectItemHashMap.remove(Integer.valueOf(hashCode));
                } else {
                    this.mSelectItemHashMap.put(Integer.valueOf(hashCode), skinItem);
                }
                notifyDataSetChanged();
                tryNotifySelectedCountChanged();
                return;
            }
            PopupsUtils.updateContent((int) R.string.in_edit_mode);
            return;
        }
        checkSkinItem(skinItem);
    }

    private void showConfirmDeleteDialog() {
        @SuppressLint("StringFormatMatches") MessageDialog messageDialog = new MessageDialog(getActivity(), getString(R.string.confirm_delete_skin, this.mSelectItemHashMap.size()), new BaseDialog.OnClickListener<MessageDialog>() { // from class: com.sds.android.ttpod.fragment.skinmanager.MyThemeFragment.1
            @Override // com.sds.android.ttpod.common.p082a.BaseDialog.InterfaceC1064a
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void onClick(MessageDialog messageDialog2) {
                int selectedCount = MyThemeFragment.this.selectedCount();
                if (selectedCount > 0) {
                    Iterator it = MyThemeFragment.this.mSelectItemHashMap.keySet().iterator();
                    while (it.hasNext()) {
                        MyThemeFragment.this.deleteItem((SkinItem) MyThemeFragment.this.mSelectItemHashMap.get(it.next()));
                        it.remove();
                    }
                    //ThemeStatistic.m4900a(selectedCount);
                }
                MyThemeFragment.this.tryNotifyStopEditRequested();
            }
        }, (BaseDialog.OnClickListener<MessageDialog>) null);
        messageDialog.setTitle(R.string.delete_theme);
        messageDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteItem(SkinItem skinItem) {
        if (deleteSkin(skinItem.getPath(), skinItem.getType()).booleanValue()) {
            this.mThemeAdapter.refreshListData14(skinItem);
            performSkinItemStateChange(skinItem.getTitle(), 4);
        }
        performSkinDeleted(skinItem);
    }

    private Boolean deleteSkin(String str, int i) {
        return (Boolean) CommandCenter.getInstance().syncExecute(new Command(CommandID.DELETE_SKIN, str, Integer.valueOf(i)), Boolean.class);
    }

    @Override // com.sds.android.ttpod.fragment.skinmanager.base.BaseThemeFragment
    protected void initThemeAdapter() {
        this.mThemeAdapter = new ItemViewHolder7();
    }

    @Override // com.sds.android.ttpod.component.soundsearch.IThemeEditable
    public void selectAll() {
        ArrayList<SkinItem> getSkinItemList = this.mThemeAdapter.getSkinItemList();
        this.mSelectItemHashMap.clear();
        Iterator<SkinItem> it = getSkinItemList.iterator();
        while (it.hasNext()) {
            SkinItem next = it.next();
            if (isLocalUnSelectedSkinItem(next)) {
                this.mSelectItemHashMap.put(Integer.valueOf(next.hashCode()), next);
            }
        }
        tryNotifySelectedCountChanged();
        notifyDataSetChanged();
    }

    @Override // com.sds.android.ttpod.component.soundsearch.IThemeEditable
    public void selectNone() {
        this.mSelectItemHashMap.clear();
        tryNotifySelectedCountChanged();
        notifyDataSetChanged();
    }

    public void startEdit() {
        PopupsUtils.bindViews2(getActivity(), getView(), this.mEditRequestListener);
        ((ViewGroup.MarginLayoutParams) this.mThemeListView.getLayoutParams()).bottomMargin = getResources().getDimensionPixelSize(R.dimen.playcontrol_bar_height);
        notifyDataSetChanged();
    }

    public void stopEdit() {
        if (isViewAccessAble()) {
            PopupsUtils.dismissPopup();
            ((ViewGroup.MarginLayoutParams) this.mThemeListView.getLayoutParams()).bottomMargin = 0;
            this.mSelectItemHashMap.clear();
            notifyDataSetChanged();
        }
    }

    @Override // com.sds.android.ttpod.component.soundsearch.IThemeEditable
    public int selectedCount() {
        return this.mSelectItemHashMap.size();
    }

    @Override // com.sds.android.ttpod.component.soundsearch.IThemeEditable
    public int totalCount() {
        if (this.mThemeAdapter == null) {
            return 0;
        }
        return getLocalItemCount();
    }

    private int getLocalItemCount() {
        int i = 0;
        Iterator<SkinItem> it = this.mThemeAdapter.getSkinItemList().iterator();
        while (true) {
            int i2 = i;
            if (it.hasNext()) {
                i = isLocalUnSelectedSkinItem(it.next()) ? i2 + 1 : i2;
            } else {
                return i2;
            }
        }
    }

    public void remove() {
        if (selectedCount() > 0) {
            showConfirmDeleteDialog();
        }
    }

    private void tryNotifySelectedCountChanged() {
        if (this.mParentEditRequestListener != null) {
            this.mParentEditRequestListener.onSelectedCountChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryNotifyStopEditRequested() {
        if (this.mParentEditRequestListener != null) {
            this.mParentEditRequestListener.onStopEditRequested();
        }
    }

    @Override // com.sds.android.ttpod.component.soundsearch.IThemeEditable.InterfaceC1333a
    public void onRemoveRequested() {
        if (selectedCount() > 0) {
            remove();
        }
    }

    @Override // com.sds.android.ttpod.component.soundsearch.IThemeEditable.InterfaceC1333a
    public void onSelectedCountChanged() {
    }

    @Override // com.sds.android.ttpod.component.soundsearch.IThemeEditable.InterfaceC1333a
    public void onStopEditRequested() {
        toggleEditMode();
    }

    /* renamed from: com.sds.android.ttpod.fragment.skinmanager.MyThemeFragment$a */
    /* loaded from: classes.dex */
    private class ItemViewHolder7 extends BaseThemeFragment.ListItemAdapter34 {
        private ItemViewHolder7() {
            super();
        }

        @Override // com.sds.android.ttpod.fragment.skinmanager.base.BaseThemeFragment.C1761a
        /* renamed from: a */
        protected void handleSkinItem6(SkinItem skinItem, ImageView imageView) {
            Bitmap getCachedBitmap = ImageCacheUtils.getCachedBitmap(skinItem.getPath(), this.stateValue48, this.stateValue49);
            if (getCachedBitmap != null) {
                imageView.setImageBitmap(getCachedBitmap);
                return;
            }
            imageView.setImageResource(R.drawable.img_skin_default_thumbnail);
            executeDecodeSkinThumbnail(skinItem);
        }

        /* renamed from: d */
        private void executeDecodeSkinThumbnail(SkinItem skinItem) {
            CommandCenter.getInstance().postInvokeResult(new Command(CommandID.DECODE_SKIN_THUMBNAIL, skinItem));
        }

        @SuppressLint("WrongConstant")
        @Override // com.sds.android.ttpod.fragment.skinmanager.base.BaseThemeFragment.C1761a
        /* renamed from: b */
        protected void handleSkinItem7(SkinItem skinItem, ImageView imageView) {
            int i = 0;
            if (imageView != null && skinItem != null) {
                if (!this.text17.equals(skinItem.getPath())) {
                    if (!MyThemeFragment.this.mInEditMode) {
                        i = 4;
                    } else if (MyThemeFragment.this.mSelectItemHashMap.get(Integer.valueOf(skinItem.hashCode())) == null) {
                        i = 4;
                    }
                } else {
                    this.skinItem = skinItem;
                }
                imageView.setVisibility(i);
            }
        }
    }

    @Override // com.sds.android.ttpod.fragment.skinmanager.base.BaseThemeFragment, com.sds.android.ttpod.component.soundsearch.EditModeToggle
    public void toggleEditMode() {
        super.toggleEditMode();
        this.mInEditMode = !this.mInEditMode;
        if (this.mInEditMode) {
            removeReadOnlyItem();
            startEdit();
            return;
        }
        restoreReadOnlyItem();
        stopEdit();
    }

    @Override // com.sds.android.ttpod.fragment.skinmanager.base.BaseThemeFragment, com.sds.android.ttpod.component.soundsearch.EditModeToggle
    public boolean hasEditableContent() {
        if (this.mThemeData == null) {
            return false;
        }
        if (this.mThemeAdapter.computeValue26() > this.mInternalThemeCount + 1) {
            return true;
        }
        Iterator<SkinItem> it = this.mThemeData.iterator();
        while (it.hasNext()) {
            SkinItem next = it.next();
            if (next.getType() != 1 && !this.mThemeAdapter.checkCondition26(next)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.sds.android.ttpod.fragment.skinmanager.base.BaseThemeFragment
    protected void refreshEditButton() {
        this.mInternalThemeCount = ThemeUtils.getCachedBuiltInSkinCount();
        FragmentActivity activity = getActivity();
        if (activity instanceof ThemeManagementActivity) {
            ((ThemeManagementActivity) activity).refreshEditButton();
        }
    }

    private void removeReadOnlyItem() {
        for (int i = 0; i < this.mInternalThemeCount; i++) {
            this.mReadOnlyItems.offer(this.mThemeData.remove(0));
        }
        SkinItem getSkinItem = this.mThemeAdapter.getSkinItem();
        if (!this.mReadOnlyItems.contains(getSkinItem)) {
            this.mThemeData.remove(getSkinItem);
            this.mReadOnlyItems.offer(getSkinItem);
        }
    }

    private void restoreReadOnlyItem() {
        int i = 0;
        while (true) {
            SkinItem poll = this.mReadOnlyItems.poll();
            if (poll != null) {
                this.mThemeData.add(i, poll);
                i++;
            } else {
                return;
            }
        }
    }

    @Override // com.sds.android.ttpod.fragment.skinmanager.base.BaseThemeFragment
    protected void updateSkinInfoForThemeName(String str, int i) {
        ArrayList<SkinItem> themeDataList = getThemeDataList();
        if (themeDataList != null && str != null && i != 4) {
            SkinItem skinItemForSkinFileName = getSkinItemForSkinFileName(str);
            if (skinItemForSkinFileName == null && i == 0) {
                themeDataList.add(new SkinItem(sOnlineSkinInfoMap.get(str)));
            } else if (skinItemForSkinFileName != null) {
                skinItemForSkinFileName.setType(i);
            }
        }
    }

    private SkinItem getSkinItemForSkinFileName(String str) {
        ArrayList<SkinItem> themeDataList = getThemeDataList();
        if (themeDataList == null) {
            return null;
        }
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= themeDataList.size()) {
                return null;
            }
            SkinItem skinItem = themeDataList.get(i2);
            if (!skinItem.getFileName().equals(str)) {
                i = i2 + 1;
            } else {
                return skinItem;
            }
        }
    }
}
