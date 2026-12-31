package com.sds.android.ttpod.component.p087d;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.sds.android.cloudapi.ttpod.data.Post;

import com.sds.android.sdk.lib.p065e.TaskScheduler;
import com.sds.android.sdk.lib.util.DebugUtils;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.SDKVersionUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.activities.share.ShareAction;
import com.sds.android.ttpod.activities.share.ShareSelectActivity;
import com.sds.android.ttpod.common.p082a.BaseDialog;
import com.sds.android.ttpod.common.widget.IconTextView;
import com.sds.android.ttpod.component.p085b.ActionItem;
import com.sds.android.ttpod.component.p085b.CheckableActionItem;
import com.sds.android.ttpod.component.p086c.DownloadMenuHandler;
import com.sds.android.ttpod.component.p087d.p088a.EditTextDialog;
import com.sds.android.ttpod.component.p087d.p088a.ListDialog;
import com.sds.android.ttpod.component.p087d.p088a.MediaInfoDialog;
import com.sds.android.ttpod.component.p087d.p088a.MediaInfoEditDialog;
import com.sds.android.ttpod.component.p087d.p088a.MessageDialog;
import com.sds.android.ttpod.component.p087d.p088a.MoreOptionalDialog;
import com.sds.android.ttpod.component.p087d.p088a.MultiChoiceListDialog;
import com.sds.android.ttpod.component.p087d.p088a.OptionalDialog;
import com.sds.android.ttpod.component.p087d.p088a.SingleChoiceListDialog;
import com.sds.android.ttpod.component.p087d.p088a.WaitingDialog;
import com.sds.android.ttpod.component.soundsearch.IThemeEditable;
import com.sds.android.ttpod.component.video.VideoPlayManager;
import com.sds.android.ttpod.fragment.main.findsong.MvManager;
import com.sds.android.ttpod.fragment.main.findsong.MvPopupDialogCallBack;
import com.sds.android.ttpod.fragment.main.list.FavoriteSubMediaListFragment;
import com.sds.android.ttpod.fragment.main.list.IEditAble;
import com.sds.android.ttpod.framework.TTPodConfig;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.base.ErrCode;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import com.sds.android.ttpod.framework.p106a.MediaItemUtils;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.storage.p133a.Cache;
import com.sds.android.ttpod.media.mediastore.AudioQuality;
import com.sds.android.ttpod.media.mediastore.GroupItem;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.mediastore.MediaStorage;
import com.sds.android.ttpod.media.text.TTTextUtils;
import com.sds.android.ttpod.utils.BlueToothUtils;
import com.sds.android.ttpod.utils.FavoriteUtils;
import com.sds.android.ttpod.utils.GroupItemUtils;
import com.sds.android.ttpod.utils.RingtoneUtils;
import com.sds.android.ttpod.utils.ShareInfoConvertUtils;
import com.sds.android.ttpod.utils.ThemeUtils;
import com.sds.android.ttpod.share.ShareInfo;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* renamed from: com.sds.android.ttpod.component.d.d */
/* loaded from: classes.dex */
public class PopupsUtils {

    /* renamed from: a */
    private static Toast toast;

    /* renamed from: b */
    private static WaitingDialog waitingDialog;

    /* renamed from: c */
    private static PopupWindow popupWindow;

    /* renamed from: d */
    private static Context context;

    /* renamed from: e */
    private static final SparseIntArray CONST_SPARSE_INT_ARRAY = new SparseIntArray();

    /* renamed from: f */
    private static SparseArray<AudioQuality> audioQualityMap = new SparseArray<>();

    /* renamed from: g */
    private static final int[] CONST_INT_ARRAY;

    static {
        CONST_SPARSE_INT_ARRAY.put("title_key".hashCode(), 7);
        CONST_SPARSE_INT_ARRAY.put("artist_key".hashCode(), 8);
        CONST_SPARSE_INT_ARRAY.put("album_key".hashCode(), 9);
        CONST_SPARSE_INT_ARRAY.put("genre_key".hashCode(), 13);
        CONST_SPARSE_INT_ARRAY.put(MediaStorage.MEDIA_ORDER_BY_ADD_TIME.hashCode(), 10);
        CONST_SPARSE_INT_ARRAY.put(MediaStorage.MEDIA_ORDER_BY_FILE_NAME.hashCode(), 11);
        CONST_SPARSE_INT_ARRAY.put(MediaStorage.MEDIA_ORDER_BY_ADD_CUSTOM_GROUP_TIME.hashCode(), 14);
        CONST_SPARSE_INT_ARRAY.put(MediaStorage.MEDIA_ORDER_BY_TITLE_DESC.hashCode(), 7);
        CONST_SPARSE_INT_ARRAY.put(MediaStorage.MEDIA_ORDER_BY_ARTIST_DESC.hashCode(), 8);
        CONST_SPARSE_INT_ARRAY.put(MediaStorage.MEDIA_ORDER_BY_ALBUM_DESC.hashCode(), 9);
        CONST_SPARSE_INT_ARRAY.put(MediaStorage.MEDIA_ORDER_BY_GENRE_DESC.hashCode(), 13);
        CONST_SPARSE_INT_ARRAY.put(MediaStorage.MEDIA_ORDER_BY_ADD_TIME_DESC.hashCode(), 10);
        CONST_SPARSE_INT_ARRAY.put(MediaStorage.MEDIA_ORDER_BY_FILE_NAME_DESC.hashCode(), 11);
        CONST_SPARSE_INT_ARRAY.put(MediaStorage.MEDIA_ORDER_BY_ADD_CUSTOM_GROUP_TIME_DESC.hashCode(), 14);
        audioQualityMap.put(0, AudioQuality.LOSSLESS);
        audioQualityMap.put(1, AudioQuality.SUPER);
        audioQualityMap.put(2, AudioQuality.STANDARD);
        audioQualityMap.put(3, AudioQuality.COMPRESSED);
        CONST_INT_ARRAY = new int[]{10, 20, 30, 60, 90, 0};
    }

    /* renamed from: a */
    public static void showActionPopup10(Context context) {
        toast = Toast.makeText(context, "", Toast.LENGTH_LONG);
        if (SDKVersionUtils.sdkThan11()) {
            PopupsUtils.context = context;
        }
    }

    /* renamed from: a */
    public static void showPopup2(String str) {
        if (SDKVersionUtils.sdkThan11()) {
            toast.cancel();
            toast = Toast.makeText(context, "", Toast.LENGTH_LONG);
        }
        toast.setText(str);
        toast.show();
    }

    /* renamed from: a */
    public static void updateContent(int i) {
        showPopup2(BaseApplication.getApplication().getString(i));
    }

    /* renamed from: a */
    public static synchronized void showActionPopup9(Context context, int i) {
        synchronized (PopupsUtils.class) {
            if (context != null) {
                showActionPopup5(context, context.getResources().getString(i), true);
            }
        }
    }

    /* renamed from: a */
    public static synchronized void showActionPopup6(Context context, String str) {
        synchronized (PopupsUtils.class) {
            if (context != null) {
                showActionPopup4(context, str, true, true);
            }
        }
    }

    /* renamed from: a */
    public static synchronized void showActionPopup8(Context context, int i, boolean z) {
        synchronized (PopupsUtils.class) {
            if (context != null) {
                showActionPopup4(context, context.getResources().getString(i), z, true);
            }
        }
    }

    /* renamed from: a */
    public static synchronized void showActionPopup5(Context context, String str, boolean z) {
        synchronized (PopupsUtils.class) {
            if (context != null) {
                showActionPopup4(context, str, z, true);
            }
        }
    }

    /* renamed from: a */
    public static synchronized void showActionPopup7(Context context, int i, boolean z, boolean z2) {
        synchronized (PopupsUtils.class) {
            if (context != null) {
                showActionPopup4(context, context.getString(i), z, z2);
            }
        }
    }

    /* renamed from: a */
    public static synchronized void showActionPopup4(Context context, String str, boolean z, boolean z2) {
        synchronized (PopupsUtils.class) {
            if (context != null) {
                if (waitingDialog != null && waitingDialog.isShowing()) {
                    waitingDialog.dismiss();
                    waitingDialog = null;
                }
                waitingDialog = new WaitingDialog(context);
                waitingDialog.setCanceledOnTouchOutside(z);
                waitingDialog.setCancelable(z2);
                waitingDialog.setText((CharSequence) str);
                waitingDialog.show();
            }
        }
    }

    /* renamed from: a */
    public static void performAction() {
        if (waitingDialog != null && waitingDialog.isShowing()) {
            waitingDialog.dismiss();
            waitingDialog = null;
        }
    }

    /* renamed from: a */
    public static SingleChoiceListDialog getSingleChoiceListDialog(Context context, CharSequence charSequence, CheckableActionItem[] checkableActionItemArr, int i, final ActionItem.ActionCallback interfaceC1135b, BaseDialog.OnClickListener<SingleChoiceListDialog> onClickListener) {
        if (context != null) {
            final SingleChoiceListDialog singleChoiceListDialog = new SingleChoiceListDialog(context, checkableActionItemArr, onClickListener);
            singleChoiceListDialog.setTitle(charSequence);
            singleChoiceListDialog.updateContent(i);
            singleChoiceListDialog.show();
            singleChoiceListDialog.setActionCallback2(new ActionItem.ActionCallback() { // from class: com.sds.android.ttpod.component.d.d.1
                @Override // com.sds.android.ttpod.component.p085b.ActionItem.InterfaceC1135b
                /* renamed from: a */
                public void savePreferenceValue5(ActionItem actionItem, int i2) {
                    if (interfaceC1135b != null) {
                        interfaceC1135b.savePreferenceValue5(actionItem, i2);
                    }
                    singleChoiceListDialog.dismiss();
                }
            });
            return singleChoiceListDialog;
        }
        return null;
    }

    /* renamed from: a */
    public static ListDialog getListDialog3(Context context, List<ActionItem> list, String str, ActionItem.ActionCallback interfaceC1135b) {
        return getListDialog2(context, list, str, interfaceC1135b, (View) null);
    }

    /* renamed from: a */
    public static ListDialog getListDialog(Context context, ActionItem[] actionItemArr, String str, ActionItem.ActionCallback interfaceC1135b) {
        return getListDialog3(context, new ArrayList(Arrays.asList(actionItemArr)), str, interfaceC1135b);
    }

    /* renamed from: a */
    public static ListDialog getListDialog2(Context context, List<ActionItem> list, String str, final ActionItem.ActionCallback interfaceC1135b, final View view) {
        if (context != null) {
            final ListDialog listDialog = new ListDialog(context, (ActionItem[]) list.toArray(new ActionItem[0]), R.string.cancel, null) { // from class: com.sds.android.ttpod.component.d.d.12
                @Override // com.sds.android.ttpod.component.p087d.p088a.ListDialog
                /* renamed from: b */
                protected View getViewValue4() {
                    return view;
                }
            };
            listDialog.setActionCallback2(new ActionItem.ActionCallback() { // from class: com.sds.android.ttpod.component.d.d.15
                @Override // com.sds.android.ttpod.component.p085b.ActionItem.InterfaceC1135b
                /* renamed from: a */
                public void savePreferenceValue5(ActionItem actionItem, int i) {
                    listDialog.dismiss();
                    if (interfaceC1135b != null) {
                        interfaceC1135b.savePreferenceValue5(actionItem, i);
                    }
                }
            });
            listDialog.setTitle(str);
            listDialog.show();
            return listDialog;
        }
        return null;
    }

    /* renamed from: a */
    public static ListDialog getListDialog4(final Context context, final MediaItem mediaItem) {
        if (context == null || mediaItem == null) {
            return null;
        }
        if (mediaItem.isOnline() && mediaItem.getLocalDataSource() == null) {
            updateContent((int) R.string.set_ringtone_online_toast);
            mediaItem.getLocalDataSource();
        }
        final ListDialog listDialog = new ListDialog(context, new ActionItem[]{new ActionItem(0, 0, (int) R.string.ringtone_phone), new ActionItem(1, 0, (int) R.string.ringtone_notice), new ActionItem(2, 0, (int) R.string.ringtone_all)}, (BaseDialog.OnClickListener<? extends ListDialog>) null, (BaseDialog.OnClickListener<? extends ListDialog>) null);
        listDialog.setTitle(context.getString(R.string.set_ringtone_title));
        listDialog.setMiddleButton(R.string.cancel, null);
        listDialog.setActionCallback2(new ActionItem.ActionCallback() { // from class: com.sds.android.ttpod.component.d.d.16
            @Override // com.sds.android.ttpod.component.p085b.ActionItem.InterfaceC1135b
            /* renamed from: a */
            public void savePreferenceValue5(final ActionItem actionItem, int i) {
                TaskScheduler.execute(new TaskScheduler.SchedulerAsyncTask<Object, Integer>(null) { // from class: com.sds.android.ttpod.component.d.d.16.1
                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // com.sds.android.sdk.lib.p065e.TaskScheduler.AbstractAsyncTaskC0595a
                    /* renamed from: c */
                    public Integer inBackground(Object obj) {
                        int setRingtone;
                        String localDataSource = mediaItem.getLocalDataSource();
                        if (localDataSource == null) {
                            return 2;
                        }
                        switch (actionItem.getStateValue()) {
                            case 0:
                                //LocalStatistic.m5140aN();
                                setRingtone = RingtoneUtils.setRingtone(context, localDataSource, 1);
                                break;
                            case 1:
                                //LocalStatistic.m5139aO();
                                setRingtone = RingtoneUtils.setRingtone(context, localDataSource, 2);
                                break;
                            default:
                                //LocalStatistic.m5138aP();
                                setRingtone = RingtoneUtils.setRingtone(context, localDataSource, 1);
                                RingtoneUtils.setRingtone(context, localDataSource, 2);
                                RingtoneUtils.setRingtone(context, localDataSource, 4);
                                break;
                        }
                        return Integer.valueOf(setRingtone);
                    }

                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // com.sds.android.sdk.lib.p065e.TaskScheduler.AbstractAsyncTaskC0595a
                    /* renamed from: a */
                    public void postExecute(Integer num) {
                        switch (num.intValue()) {
                            case 1:
                                PopupsUtils.updateContent((int) R.string.set_ringtone_successful);
                                return;
                            case 2:
                                PopupsUtils.updateContent((int) R.string.set_ringtone_fail);
                                return;
                            case 3:
                                PopupsUtils.updateContent((int) R.string.set_ringtone_unsupport);
                                return;
                            default:
                                return;
                        }
                    }
                });
                listDialog.dismiss();
            }
        });
        listDialog.show();
        return listDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */


    /* renamed from: a */
    public static void showPopup3(Context context, MediaItem mediaItem, DialogInterface.OnDismissListener onDismissListener) {
        if (context != null) {
            new MediaInfoDialog(context, mediaItem, onDismissListener).show();
        }
    }

    /* renamed from: b */
    public static void showPopup(Context context, MediaItem mediaItem, DialogInterface.OnDismissListener onDismissListener) {
        if (context != null) {
            new MediaInfoEditDialog(context, mediaItem, onDismissListener).show();
        }
    }

    /* renamed from: a */
    public static void handleContext2(Context context, String str, BaseDialog.OnClickListener<MessageDialog> onClickListener) {
        MessageDialog messageDialog = new MessageDialog(context, context.getString(R.string.media_delete_single, str), (int) R.string.delete, onClickListener, (int) R.string.cancel, (BaseDialog.OnClickListener<MessageDialog>) null);
        messageDialog.setTitle(R.string.delete);
        messageDialog.show();
    }

    /* renamed from: a */
    public static void handleContext3(Context context, BaseDialog.OnClickListener<MessageDialog> onClickListener) {
        MessageDialog messageDialog = new MessageDialog(context, context.getString(R.string.download_remove_all_confirm_hint), (int) R.string.delete, onClickListener, (int) R.string.cancel, (BaseDialog.OnClickListener<MessageDialog>) null);
        messageDialog.setTitle(R.string.delete_all_download);
        messageDialog.show();
    }

    /* renamed from: a */
    public static OptionalDialog getOptionalDialog2(Context context, int i, CharSequence charSequence, CharSequence charSequence2, BaseDialog.OnClickListener<OptionalDialog> onClickListener) {
        return getOptionalDialog(context, i, charSequence, charSequence2, onClickListener, (BaseDialog.OnClickListener<OptionalDialog>) null);
    }

    /* renamed from: a */
    public static OptionalDialog getOptionalDialog(Context context, int i, CharSequence charSequence, final CharSequence charSequence2, BaseDialog.OnClickListener<OptionalDialog> onClickListener, BaseDialog.OnClickListener<OptionalDialog> onClickListener2) {
        if (charSequence2 == null) {
            return null;
        }
        OptionalDialog optionalDialog = new OptionalDialog(context, i, onClickListener, onClickListener2) { // from class: com.sds.android.ttpod.component.d.d.17
            @Override // com.sds.android.ttpod.component.p087d.p088a.OptionalDialog
            /* renamed from: b */
            protected View getViewValue3(Context context2) {
                return PopupsUtils.getViewValue(context2, charSequence2);
            }
        };
        optionalDialog.setTitle(charSequence);
        optionalDialog.show();
        return optionalDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static View getViewValue(Context context, CharSequence charSequence) {
        TextView textView = (TextView) View.inflate(context, R.layout.dialog_body_message, null);
        textView.setText(charSequence);
        return textView;
    }

    /* renamed from: a */
    public static MoreOptionalDialog getMoreOptionalDialog(Context context, CharSequence charSequence, final CharSequence charSequence2, int i, BaseDialog.OnClickListener<MoreOptionalDialog> onClickListener) {
        if (charSequence2 == null) {
            return null;
        }
        MoreOptionalDialog moreOptionalDialog = new MoreOptionalDialog(context, onClickListener, null) { // from class: com.sds.android.ttpod.component.d.d.18
            @Override // com.sds.android.ttpod.component.p087d.p088a.MoreOptionalDialog
            /* renamed from: b */
            protected View getViewValue2(Context context2) {
                return PopupsUtils.getViewValue(context2, charSequence2);
            }
        };
        moreOptionalDialog.setTitle(charSequence);
        moreOptionalDialog.setOKButtonText(i);
        moreOptionalDialog.show();
        return moreOptionalDialog;
    }

    /* renamed from: b */
    public static void showActionPopup(Context context, String str, final BaseDialog.OnClickListener<EditTextDialog> onClickListener) {
        if (context != null) {
            EditTextDialog.ItemHolder[] c1144aArr = new EditTextDialog.ItemHolder[1];
            if (StringUtils.isEmpty(str)) {
                str = GroupItemUtils.generatePlaylistName();
            }
            c1144aArr[0] = new EditTextDialog.ItemHolder(0, "", str, context.getString(R.string.input_playlist_name_hint));
            EditTextDialog editTextDialog = new EditTextDialog(context, c1144aArr, R.string.save, new BaseDialog.OnClickListener<EditTextDialog>() { // from class: com.sds.android.ttpod.component.d.d.19
                @Override // com.sds.android.ttpod.common.p082a.BaseDialog.InterfaceC1064a
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void onClick(EditTextDialog editTextDialog2) {
                    try {
                        if (GroupItemUtils.isPlaylistNameExists(editTextDialog2.getItemHolder2(0).getText2().toString())) {
                            editTextDialog2.setAutoDismiss(false);
                            PopupsUtils.updateContent((int) R.string.playlist_name_existed);
                        } else {
                            editTextDialog2.setAutoDismiss(true);
                           onClickListener.onClick(editTextDialog2);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }, null);
            editTextDialog.setTitle(R.string.create_playlist);
            editTextDialog.show();
        }
    }

    /* renamed from: a */
    public static void showActionPopup3(final Context context, String[] strArr, final boolean z) {
        MultiChoiceListDialog multiChoiceListDialog = new MultiChoiceListDialog(context, new CheckableActionItem[]{(CheckableActionItem) new CheckableActionItem(0, R.string.clean_cache_online, false).getT4((CharSequence) strArr[0]), (CheckableActionItem) new CheckableActionItem(1, R.string.clean_cache_music, false).getT4((CharSequence) strArr[1]), (CheckableActionItem) new CheckableActionItem(2, R.string.clean_cache_pic, false).getT4((CharSequence) strArr[2]), (CheckableActionItem) new CheckableActionItem(3, R.string.clean_cache_lyric, false).getT4((CharSequence) strArr[3])}, new BaseDialog.OnClickListener<MultiChoiceListDialog>() { // from class: com.sds.android.ttpod.component.d.d.20
            @Override // com.sds.android.ttpod.common.p082a.BaseDialog.InterfaceC1064a
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void onClick(MultiChoiceListDialog multiChoiceListDialog2) {
                List<CheckableActionItem> getCheckableActionItemList = multiChoiceListDialog2.getCheckableActionItemList();
                if (getCheckableActionItemList != null && !getCheckableActionItemList.isEmpty()) {
                    //SUserUtils.m4956a(SAction.ACTION_SETTING_CLEAR_CACHE_CLEAR, SPage.PAGE_NONE);
                    //LocalStatistic.m5089q();
                    PopupsUtils.showActionPopup7(context, (int) R.string.cleaning_cache, false, false);
                    TaskScheduler.execute(new TaskScheduler.SchedulerAsyncTask<List<CheckableActionItem>, Boolean>(getCheckableActionItemList) { // from class: com.sds.android.ttpod.component.d.d.20.1
                        /* JADX INFO: Access modifiers changed from: protected */
                        @Override // com.sds.android.sdk.lib.p065e.TaskScheduler.AbstractAsyncTaskC0595a
                        /* renamed from: a  reason: avoid collision after fix types in other method */
                        public Boolean inBackground(List<CheckableActionItem> list) {
                            boolean z2;
                            int size = list.size();
                            int i = 0;
                            boolean z3 = false;
                            while (i < size) {
                                CheckableActionItem checkableActionItem = list.get(i);
                                if (checkableActionItem.getStateValue() == 0) {
                                    FileUtils.deleteFilesRecursive(new File(TTPodConfig.getCacheObjectPath()));
                                    z2 = true;
                                } else if (1 == checkableActionItem.getStateValue()) {
                                    MediaItem mediaItem = Cache.getInstance().getCurrentPlayMediaItem();
                                    FileUtils.limitFolderSize(TTPodConfig.getCacheMediaPath(), 0L, mediaItem != null ? new String[]{TTPodConfig.getAudioTmp(), TTPodConfig.getSongIdPath(mediaItem.getSongID())} : null);
                                    z2 = true;
                                } else if (2 == checkableActionItem.getStateValue()) {
                                    FileUtils.deleteFilesRecursive(new File(TTPodConfig.getArtPath()));
                                    FileUtils.deleteFilesRecursive(new File(TTPodConfig.getArtistPath()));
                                    z2 = true;
                                } else if (3 == checkableActionItem.getStateValue()) {
                                    FileUtils.deleteFilesRecursive(new File(TTPodConfig.getLyricPath()));
                                    z2 = true;
                                } else {
                                    z2 = z3;
                                }
                                i++;
                                z3 = z2;
                            }
                            return Boolean.valueOf(z3);
                        }

                        /* JADX INFO: Access modifiers changed from: protected */
                        @Override // com.sds.android.sdk.lib.p065e.TaskScheduler.AbstractAsyncTaskC0595a
                        /* renamed from: a */
                        public void postExecute(Boolean bool) {
                            if (context != null && z) {
                                PopupsUtils.performAction();
                            }
                            if (bool.booleanValue()) {
                                PopupsUtils.updateContent((int) R.string.cache_has_been_cleaned);
                            }
                        }
                    });
                }
            }
        }, (BaseDialog.OnClickListener<MultiChoiceListDialog>) null);
        multiChoiceListDialog.setOKButtonText(R.string.setting_dialog_button_clean);
        multiChoiceListDialog.setTitle(context.getString(R.string.clean_cache_title));
        multiChoiceListDialog.show();
    }

    /* renamed from: a */
    public static void shareMediaItem(Activity activity, MediaItem mediaItem) {
        if (activity != null) {
            handleActivity2(activity, (Serializable) ShareInfoConvertUtils.fromMediaItem(mediaItem, ""));
        }
    }

    /* renamed from: a */
    public static void handleActivity3(Activity activity, ShareInfo shareInfo) {
        if (activity != null && shareInfo != null) {
            handleActivity2(activity, (Serializable) shareInfo);
        }
    }

    /* renamed from: a */
    private static void handleActivity2(Activity activity, Serializable serializable) {
        openTargetActivity(activity, serializable, "");
    }

    /* renamed from: a */
    private static void openTargetActivity(Activity activity, Serializable serializable, String str) {
        if (activity != null && !activity.isFinishing()) {
            Intent intent = new Intent(activity, ShareSelectActivity.class);
            intent.putExtra(ShareSelectActivity.KEY_EXTRA_DATA, serializable);
            ShareSelectActivity.setShareAction(new ShareAction(activity, str));
            activity.startActivity(intent);
        }
    }

    /* renamed from: a */
    public static void handleActivity4(Activity activity, MediaItem mediaItem, Bitmap bitmap) {
        if (activity != null) {
            handleActivity2(activity, (Serializable) ShareInfoConvertUtils.fromMediaItem(mediaItem, bitmap));
        }
    }

    /* renamed from: a */
    public static void handleActivity8(Activity activity, Post post) {
        handleActivity2(activity, (Serializable) post);
    }

    /* renamed from: a */
    public static void handleActivity7(Activity activity, Post post, String str) {
        openTargetActivity(activity, (Serializable) post, str);
    }

    /* renamed from: b */
    public static void executeStartSleepMode(final Context context, final BaseDialog.OnClickListener<EditTextDialog> onClickListener) {
        if (context != null) {
            EditTextDialog editTextDialog = new EditTextDialog(context, new EditTextDialog.ItemHolder[]{new EditTextDialog.ItemHolder(1, "", "" + Preferences.getSleepDelayTime(), context.getString(R.string.input_wait_sleep_time), 2, 17, 4)}, R.string.start, new BaseDialog.OnClickListener<EditTextDialog>() { // from class: com.sds.android.ttpod.component.d.d.21
                @Override // com.sds.android.ttpod.common.p082a.BaseDialog.InterfaceC1064a
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void onClick(EditTextDialog editTextDialog2) {
                    try {
                        String obj = editTextDialog2.getItemHolder2(1).getText2().toString();
                        Integer valueOf = Integer.valueOf(StringUtils.isEmpty(obj) ? 0 : Integer.parseInt(obj));
                        editTextDialog2.setAutoDismiss(true);
                        if (valueOf.intValue() <= 0) {
                            PopupsUtils.showPopup2(context.getString(R.string.input_invalid_args));
                            editTextDialog2.setAutoDismiss(false);
                        } else if (ErrCode.ErrNone != ((ErrCode) CommandCenter.getInstance().syncExecute(new Command(CommandID.START_SLEEP_MODE, valueOf), ErrCode.class))) {
                            PopupsUtils.showPopup2(context.getString(R.string.input_invalid_args));
                        } else {
                            //LocalStatistic.m5155a(valueOf.intValue());
                            //new SUserEvent("PAGE_CLICK", SAction.ACTION_GLOBAL_MENU_SLEEP.getValue(), SPage.PAGE_GLOBAL_MENU.getValue(), SPage.PAGE_GLOBAL_MENU_DIALOG.getValue()).append("sleep_time", valueOf).post();
                            PopupsUtils.showPopup2(context.getString(R.string.sleep_after_num_minute, valueOf));
                            if (onClickListener != null) {
                                onClickListener.onClick(editTextDialog2);
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }, null);
            editTextDialog.setTitle(context.getString(R.string.input_wait_sleep_time));
            editTextDialog.show();
        }
    }

    /* renamed from: a */
    public static void handleActivity5(final Activity activity, final MediaItem mediaItem, final DialogInterface.OnDismissListener onDismissListener, final ActionItem.ActionCallback interfaceC1135b, final ActionItem.ActionCallback interfaceC1135b2) {
        if (activity != null) {
            if (mediaItem == null) {
                throw new IllegalArgumentException("mediaItem should not be null");
            }
            final ListDialog listDialog = new ListDialog(activity, new ActionItem[]{new ActionItem(0, (int) R.drawable.img_contextmenu_remove, (int) R.string.delete), new ActionItem(1, (int) R.drawable.img_contextmenu_add, (int) R.string.add), new ActionItem(2, (int) R.drawable.img_contextmenu_share, (int) R.string.share), new ActionItem(3, (int) R.drawable.img_contextmenu_send, (int) R.string.send), new ActionItem(4, (int) R.drawable.img_contextmenu_mediainfo, (int) R.string.media_info)}, (BaseDialog.OnClickListener<? extends ListDialog>) null, (BaseDialog.OnClickListener<? extends ListDialog>) null);
            ActionItem.ActionCallback interfaceC1135b3 = new ActionItem.ActionCallback() { // from class: com.sds.android.ttpod.component.d.d.2
                @Override // com.sds.android.ttpod.component.p085b.ActionItem.InterfaceC1135b
                /* renamed from: a */
                public void savePreferenceValue5(ActionItem actionItem, int i) {
                    listDialog.dismiss();
                    switch (actionItem.getStateValue()) {
                        case 0:
                            if (interfaceC1135b != null) {
                                //LocalStatistic.m5145aI();
                                //new SUserEvent("PAGE_CLICK", SAction.ACTION_CLICK_PORTRAIT_MENU_MORE_DELETE.getValue(), SPage.PAGE_PLAYER_MENU_MORE.getValue(), SPage.PAGE_DIALOG_DELETE.getValue()).post();
                                interfaceC1135b.savePreferenceValue5(actionItem, i);
                                return;
                            }
                            return;
                        case 1:
                            if (interfaceC1135b2 != null) {
                                //LocalStatistic.m5144aJ();
                                //new SUserEvent("PAGE_CLICK", SAction.ACTION_CLICK_PORTRAIT_MENU_MORE_ADD.getValue(), SPage.PAGE_PLAYER_MENU_MORE.getValue(), SPage.PAGE_DIALOG_ADD_SONG.getValue()).post();
                                interfaceC1135b2.savePreferenceValue5(actionItem, i);
                                return;
                            }
                            return;
                        case 2:
                            //LocalStatistic.m5146aH();
                            //new SUserEvent("PAGE_CLICK", SAction.ACTION_CLICK_PORTRAIT_MENU_MORE_SHARE.getValue(), SPage.PAGE_PLAYER_MENU_MORE.getValue(), SPage.PAGE_DIALOG_SHARE.getValue()).post();
                            PopupsUtils.shareMediaItem(activity, mediaItem);
                            return;
                        case 3:
                            //LocalStatistic.m5142aL();
                            //new SUserEvent("PAGE_CLICK", SAction.ACTION_CLICK_PORTRAIT_MENU_MORE_SEND.getValue(), SPage.PAGE_PLAYER_MENU_MORE.getValue(), SPage.PAGE_NONE.getValue()).post();
                            BlueToothUtils.sendFiles(activity, new File[]{new File(mediaItem.getLocalDataSource())});
                            return;
                        case 4:
                            //LocalStatistic.m5137aQ();
                            //new SUserEvent("PAGE_CLICK", SAction.ACTION_CLICK_PORTRAIT_MENU_MORE_SONG_INFO.getValue(), SPage.PAGE_PLAYER_MENU_MORE.getValue(), SPage.PAGE_DIALOG_MORE_MUSIC_INFO.getValue()).post();
                            PopupsUtils.showPopup3(activity, mediaItem, onDismissListener);
                            return;
                        default:
                            return;
                    }
                }
            };
            listDialog.setTitle(R.string.more);
            listDialog.setActionCallback2(interfaceC1135b3);
            listDialog.setMiddleButton(R.string.cancel, new BaseDialog.OnClickListener<ListDialog>() { // from class: com.sds.android.ttpod.component.d.d.3
                @Override // com.sds.android.ttpod.common.p082a.BaseDialog.InterfaceC1064a
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void onClick(ListDialog listDialog2) {
                    //new SUserEvent("PAGE_CLICK", SAction.ACTION_CLICK_PORTRAIT_MENU_MORE_CANCEL.getValue(), SPage.PAGE_PLAYER_MENU_MORE.getValue(), SPage.PAGE_PORTRAIT_PLAYER.getValue()).post();
                    listDialog2.dismiss();
                }
            });
            //LocalStatistic.m5147aG();
            listDialog.show();
        }
    }

    /* renamed from: b */
    public static void showActionPopup2(final Activity activity, final MediaItem mediaItem) {
        if (activity != null) {
            if (mediaItem == null) {
                throw new IllegalArgumentException("mediaItem should not be null");
            }
            final ListDialog listDialog = new ListDialog(activity, new ActionItem[]{new ActionItem(0, (int) R.drawable.img_contextmenu_share, (int) R.string.share), new ActionItem(1, (int) R.drawable.img_contextmenu_mv, (int) R.string.media_item_menu_mv)}, (int) R.string.cancel, new BaseDialog.OnClickListener<ListDialog>() { // from class: com.sds.android.ttpod.component.d.d.4
                @Override // com.sds.android.ttpod.common.p082a.BaseDialog.InterfaceC1064a
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void onClick(ListDialog listDialog2) {
                    listDialog2.dismiss();
                }
            });
            ActionItem.ActionCallback interfaceC1135b = new ActionItem.ActionCallback() { // from class: com.sds.android.ttpod.component.d.d.5
                @Override // com.sds.android.ttpod.component.p085b.ActionItem.InterfaceC1135b
                /* renamed from: a */
                public void savePreferenceValue5(ActionItem actionItem, int i) {
                    listDialog.dismiss();
                    switch (actionItem.getStateValue()) {
                        case 0:
                            //LocalStatistic.m5146aH();
                            PopupsUtils.shareMediaItem(activity, mediaItem);
                            return;
                        case 1:
                            MvManager.showMv(activity, new MvPopupDialogCallBack() { // from class: com.sds.android.ttpod.component.d.d.5.1
                                @Override // com.sds.android.ttpod.fragment.main.findsong.MvPopupDialogCallBack
                                /* renamed from: b */
                                public void performAction13() {
                                    MvManager.executeAddDownloadTask(mediaItem);
                                }

                                @Override // com.sds.android.ttpod.fragment.main.findsong.MvPopupDialogCallBack
                                /* renamed from: a */
                                public void onSuccess() {
                                    VideoPlayManager.playVideo(activity, mediaItem);
                                }
                            }, 0);
                            //new SUserEvent("PAGE_CLICK", SAction.ACTION_CLICK_PORTRAIT_MENU_MORE_MV.getValue(), SPage.PAGE_PLAYER_MENU_MORE.getValue(), SPage.PAGE_PLAYER_PLAY_MV.getValue()).post();
                            return;
                        default:
                            return;
                    }
                }
            };
            listDialog.setFooterVisible(true);
            listDialog.setTitle(R.string.more);
            //LocalStatistic.m5147aG();
            listDialog.setActionCallback2(interfaceC1135b);
            listDialog.show();
        }
    }

    /* renamed from: b */
    public static void executeStartSleepMode2(final Context context) {
        int[] iArr;
        String string;
        ArrayList arrayList = new ArrayList(CONST_INT_ARRAY.length);
        for (int i : CONST_INT_ARRAY) {
            if (i > 0) {
                string = context.getString(R.string.timing_some_minute, Integer.valueOf(i));
            } else {
                string = context.getString(R.string.timing_custom);
            }
            arrayList.add(new ActionItem(0, 0, string).getT3(Integer.valueOf(i)));
        }
        final ListDialog listDialog = new ListDialog(context, arrayList, (BaseDialog.OnClickListener<? extends ListDialog>) null, (BaseDialog.OnClickListener<? extends ListDialog>) null);
        listDialog.setTitle(R.string.set_auto_sleep_time);
        listDialog.setActionCallback2(new ActionItem.ActionCallback() { // from class: com.sds.android.ttpod.component.d.d.6
            @Override // com.sds.android.ttpod.component.p085b.ActionItem.InterfaceC1135b
            /* renamed from: a */
            public void savePreferenceValue5(ActionItem actionItem, int i2) {
                listDialog.dismiss();
                int intValue = ((Number) actionItem.getDataValue()).intValue();
                if (intValue <= 0) {
                    PopupsUtils.executeStartSleepMode(context, (BaseDialog.OnClickListener<EditTextDialog>) null);
                } else if (ErrCode.ErrNone != ((ErrCode) CommandCenter.getInstance().syncExecute(new Command(CommandID.START_SLEEP_MODE, Integer.valueOf(intValue)), ErrCode.class))) {
                    PopupsUtils.showPopup2(context.getString(R.string.input_invalid_args));
                } else {
                    //LocalStatistic.m5155a(intValue);
                    //new SUserEvent("PAGE_CLICK", SAction.ACTION_GLOBAL_MENU_SLEEP.getValue(), SPage.PAGE_GLOBAL_MENU.getValue(), SPage.PAGE_GLOBAL_MENU_DIALOG.getValue()).append("sleep_time", Integer.valueOf(intValue)).post();
                    PopupsUtils.showPopup2(context.getString(R.string.sleep_after_num_minute, Integer.valueOf(intValue)));
                }
            }
        });
        listDialog.setMiddleButton(R.string.cancel, null);
        listDialog.show();
    }

    /* renamed from: c */
    public static void handleActivity(Activity activity, MediaItem mediaItem) {
        if (activity != null && mediaItem != null) {
            ListDialog listDialog = new ListDialog(activity, new ActionItem[]{new ActionItem(0, (int) R.drawable.img_contextmenu_share, (int) R.string.share), new ActionItem(1, (int) R.drawable.img_contextmenu_send, (int) R.string.send), new ActionItem(2, (int) R.drawable.img_contextmenu_mediainfo, (int) R.string.media_info)}, (int) R.string.cancel, (BaseDialog.OnClickListener<? extends ListDialog>) null);
            listDialog.setTitle(R.string.more);
            listDialog.setActionCallback2(new ItemHolder2(activity, mediaItem, listDialog, null));
            //LocalStatistic.m5147aG();
            listDialog.show();
        }
    }

    /* renamed from: d */
    private static ActionItem[] getActionItemArray() {
        return new ActionItem[]{new ActionItem(0, (int) R.drawable.img_contextmenu_share, (int) R.string.share), new ActionItem(1, (int) R.drawable.img_contextmenu_send, (int) R.string.send), new ActionItem(2, (int) R.drawable.img_contextmenu_mediainfo, (int) R.string.media_info), new ActionItem(3, (int) R.drawable.img_favourite_selected, (int) R.string.favorite), new ActionItem(4, (int) R.drawable.img_contextmenu_remove, (int) R.string.delete), new ActionItem(5, (int) R.drawable.img_contextmenu_add, (int) R.string.add), new ActionItem(6, (int) R.drawable.img_set_ring, (int) R.string.ringtone)};
    }

    /* renamed from: a */
    private static ActionItem[] getActionItemArray2(boolean z) {
        ActionItem[] actionItemArr = new ActionItem[z ? 4 : 3];
        actionItemArr[0] = new ActionItem(3, (int) R.drawable.img_favourite_selected, (int) R.string.favorite);
        actionItemArr[1] = new ActionItem(7, (int) R.drawable.img_musiccircle_post_detail_header_download_normal, (int) R.string.download_song);
        actionItemArr[2] = new ActionItem(0, (int) R.drawable.img_contextmenu_share, (int) R.string.share);
        if (z) {
            actionItemArr[3] = new ActionItem(8, (int) R.drawable.img_contextmenu_mv, (int) R.string.media_item_menu_mv);
        }
        return actionItemArr;
    }

    /* compiled from: PopupsUtils.java */
    /* renamed from: com.sds.android.ttpod.component.d.d$a */
    /* loaded from: classes.dex */
    private static class ItemHolder2 implements ActionItem.ActionCallback {

        /* renamed from: a */
        private Activity activity;

        /* renamed from: b */
        private MediaItem mediaItem;

        /* renamed from: c */
        private ListDialog listDialog;

        /* renamed from: d */
        private Fragment fragment;

        ItemHolder2(Activity activity, MediaItem mediaItem, ListDialog listDialog, Fragment fragment) {
            this.activity = activity;
            this.mediaItem = mediaItem;
            this.listDialog = listDialog;
            this.fragment = fragment;
        }

        @Override // com.sds.android.ttpod.component.p085b.ActionItem.InterfaceC1135b
        /* renamed from: a */
        public void savePreferenceValue5(ActionItem actionItem, int i) {
            switch (actionItem.getStateValue()) {
                case 0:
                    //LocalStatistic.m5146aH();
                    PopupsUtils.shareMediaItem(this.activity, this.mediaItem);

                    break;
                case 1:
                    //LocalStatistic.m5142aL();
                    BlueToothUtils.sendFiles(this.activity, new File[]{new File(this.mediaItem.getLocalDataSource())});

                    break;
                case 2:
                    //LocalStatistic.m5137aQ();
                    PopupsUtils.showPopup3(this.activity, this.mediaItem, (DialogInterface.OnDismissListener) null);

                    break;
                case 3:
                    this.mediaItem.setFav(false);
                    FavoriteUtils.removeFavorite(this.mediaItem, false);
                    break;
                case 4:
                    if (this.fragment != null && (this.fragment instanceof FavoriteSubMediaListFragment.FavoriteSongFragment)) {
                        ((FavoriteSubMediaListFragment.FavoriteSongFragment) this.fragment).onDeleteMediaItem(this.mediaItem);
                        break;
                    }
                    break;
                case 5:
                    PopupsUtils.handleContext(this.activity, Cache.getInstance().getCustomGroupItems(), this.mediaItem, (ActionItem.ActionCallback) null, (BaseDialog.OnClickListener<EditTextDialog>) null);
                    break;
                case 6:
                    PopupsUtils.getListDialog4((Context) this.activity, this.mediaItem);
                    break;
                case 7:
                    new DownloadMenuHandler(this.activity).savePreferenceValue(this.mediaItem, "favorite-song");
                    break;
                case 8:
                    MvManager.showMv(this.activity, new MvPopupDialogCallBack() { // from class: com.sds.android.ttpod.component.d.d.a.1
                        @Override // com.sds.android.ttpod.fragment.main.findsong.MvPopupDialogCallBack
                        /* renamed from: a */
                        public void onSuccess() {
                            VideoPlayManager.playVideo(ItemHolder2.this.activity, ItemHolder2.this.mediaItem);
                        }

                        @Override // com.sds.android.ttpod.fragment.main.findsong.MvPopupDialogCallBack
                        /* renamed from: b */
                        public void performAction13() {
                            MvManager.executeAddDownloadTask(ItemHolder2.this.mediaItem);
                        }
                    }, 0);
                    break;
            }
            this.listDialog.dismiss();
        }
    }



    /* renamed from: a */
    public static void handleActivity6(Activity activity, FavoriteSubMediaListFragment.FavoriteSongFragment favoriteSongFragment, MediaItem mediaItem) {
        ActionItem[] getActionItemArray;
        if (activity != null && mediaItem != null) {
            if (mediaItem.isOnline() && !FileUtils.exists(mediaItem.getLocalDataSource())) {
                getActionItemArray = getActionItemArray2(mediaItem.containMV());
            } else {
                getActionItemArray = getActionItemArray();
            }
            ListDialog listDialog = new ListDialog(activity, getActionItemArray, (int) R.string.cancel, (BaseDialog.OnClickListener<? extends ListDialog>) null);
            listDialog.setTitle(R.string.more);
            listDialog.setActionCallback2(new ItemHolder2(activity, mediaItem, listDialog, favoriteSongFragment));
            //LocalStatistic.m5147aG();
            listDialog.show();
        }
    }

    /* renamed from: a */
    public static void handleContext(Context context, List<GroupItem> list, MediaItem mediaItem, ActionItem.ActionCallback interfaceC1135b, BaseDialog.OnClickListener<EditTextDialog> onClickListener) {
        MediaItem queryMediaItem;
        ArrayList arrayList = new ArrayList(1);
        if (!mediaItem.isOnline()) {
            arrayList.add(mediaItem);
        } else if (mediaItem.getLocalDataSource() != null) {
            MediaItem fromLocalFile = MediaItemUtils.fromLocalFile(mediaItem.getLocalDataSource());
            if (fromLocalFile != null && (queryMediaItem = MediaStorage.queryMediaItem(BaseApplication.getApplication(), MediaStorage.GROUP_ID_ALL_LOCAL, fromLocalFile.getID())) != null) {
                arrayList.add(queryMediaItem);
            } else {
                return;
            }
        }
        executeAddMediaItemList(context, list, arrayList, interfaceC1135b, onClickListener);
    }

    /* renamed from: a */
    public static void executeAddMediaItemList(final Context context, List<GroupItem> list, final Collection<MediaItem> collection, final ActionItem.ActionCallback interfaceC1135b, final BaseDialog.OnClickListener<EditTextDialog> onClickListener) {
        if (context != null) {
            if (collection == null) {
                throw new IllegalArgumentException("mediaItems should not be null");
            }
            int size = (list == null || list.isEmpty()) ? 0 : list.size();
            ActionItem[] actionItemArr = new ActionItem[size];
            if (size > 0) {
                for (int i = 0; i < size; i++) {
                    GroupItem groupItem = list.get(i);
                    actionItemArr[i] = new ActionItem(groupItem.hashCode(), 0, groupItem.getName()).getT3((Object) groupItem.getGroupID());
                }
            }
            final ListDialog listDialog = new ListDialog(context, actionItemArr, (int) R.string.cancel, (BaseDialog.OnClickListener<? extends ListDialog>) null);
            listDialog.setTitle(R.string.dialog_add_to_group_title);
            listDialog.setHeaderButton(R.string.create_playlist_add, new BaseDialog.OnClickListener<ListDialog>() { // from class: com.sds.android.ttpod.component.d.d.7
                @Override // com.sds.android.ttpod.common.p082a.BaseDialog.InterfaceC1064a
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void onClick(ListDialog listDialog2) {
                    listDialog2.dismiss();
                    PopupsUtils.showActionPopup(context, (String) null, new BaseDialog.OnClickListener<EditTextDialog>() { // from class: com.sds.android.ttpod.component.d.d.7.1
                        @Override // com.sds.android.ttpod.common.p082a.BaseDialog.InterfaceC1064a
                        /* renamed from: a  reason: avoid collision after fix types in other method */
                        public void onClick(EditTextDialog editTextDialog) {
                            String obj = editTextDialog.getItemHolder2(0).getText2().toString();
                            CommandCenter.getInstance().execute(new Command(CommandID.ADD_MEDIA_ITEM_LIST, (String) CommandCenter.getInstance().syncExecute(new Command(CommandID.ADD_GROUP, obj), String.class), collection));
                            PopupsUtils.showPopup2(context.getString(R.string.add_to_group_success, obj));
                            if (onClickListener != null) {
                                onClickListener.onClick(editTextDialog);
                            }
                        }
                    });
                }
            });
            listDialog.show();
            listDialog.setActionCallback2(new ActionItem.ActionCallback() { // from class: com.sds.android.ttpod.component.d.d.8
                @Override // com.sds.android.ttpod.component.p085b.ActionItem.InterfaceC1135b
                /* renamed from: a */
                public void savePreferenceValue5(ActionItem actionItem, int i2) {
                    String str = (String) actionItem.getDataValue();
                    //LocalStatistic.m5143aK();
                    CommandCenter.getInstance().execute(new Command(CommandID.ADD_MEDIA_ITEM_LIST, str, collection));
                    PopupsUtils.showPopup2(context.getString(R.string.add_to_group_success, actionItem.getNameValue()));
                    if (interfaceC1135b != null) {
                        interfaceC1135b.savePreferenceValue5(actionItem, i2);
                    }
                    listDialog.dismiss();
                }
            });
        }
    }

    /* renamed from: a */
    public static void executeDeleteFavoriteMediaItem(Context context, final MediaItem mediaItem, final String str, final BaseDialog.OnClickListener<MoreOptionalDialog> onClickListener) {
        String string;
        if (context != null) {
            if (mediaItem == null || str == null) {
                throw new IllegalArgumentException("mediaItems or groupID should not be null");
            }
            if (TTTextUtils.isValidateMediaString(mediaItem.getArtist())) {
                string = context.getString(R.string.media_delete_single_with_artist, mediaItem.getArtist(), mediaItem.getTitle());
            } else {
                string = context.getString(R.string.media_delete_single, mediaItem.getTitle());
            }
            getMoreOptionalDialog(context, context.getString(R.string.media_delete_title), string, (int) R.string.delete, new BaseDialog.OnClickListener<MoreOptionalDialog>() { // from class: com.sds.android.ttpod.component.d.d.9
                @Override // com.sds.android.ttpod.common.p082a.BaseDialog.InterfaceC1064a
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void onClick(MoreOptionalDialog moreOptionalDialog) {
                    if (str.equals(MediaStorage.GROUP_ID_FAV)) {
                        CommandCenter.getInstance().execute(new Command(CommandID.DELETE_FAVORITE_MEDIA_ITEM, mediaItem, Boolean.valueOf(moreOptionalDialog.checkCondition5())));
                    } else {
                        CommandCenter.getInstance().execute(new Command(CommandID.DELETE_MEDIA_ITEM, str, mediaItem, Boolean.valueOf(moreOptionalDialog.checkCondition5())));
                    }
                    if (onClickListener != null) {
                        onClickListener.onClick(moreOptionalDialog);
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(mediaItem);
                    if (moreOptionalDialog.checkCondition3()) {
                        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.DELETE_PRIVATE_EFFECT_LIST, arrayList));
                    }
                    if (moreOptionalDialog.checkCondition4()) {
                        CommandCenter.getInstance().execute(new Command(CommandID.DELETE_PICTURE, arrayList));
                    }
                    if (moreOptionalDialog.checkCondition2()) {
                        CommandCenter.getInstance().execute(new Command(CommandID.DELETE_LYRIC, arrayList));
                    }
                }
            });
        }
    }

    /* renamed from: a */
    public static void executeDeleteFavoriteMediaItemList(Context context, final Collection<MediaItem> collection, final String str, final BaseDialog.OnClickListener<MoreOptionalDialog> onClickListener) {
        String string;
        if (context != null) {
            DebugUtils.assertNotEmpty((Collection) collection, "mediaItems");
            DebugUtils.assertNotNull(str, "groupID");
            MediaItem next = collection.iterator().next();
            if (TTTextUtils.isValidateMediaString(next.getArtist())) {
                string = context.getString(R.string.media_delete_multi_with_artist, next.getArtist(), next.getTitle(), Integer.valueOf(collection.size()));
            } else {
                string = context.getString(R.string.media_delete_multi, next.getTitle(), Integer.valueOf(collection.size()));
            }
            getMoreOptionalDialog(context, context.getString(R.string.media_delete_title), string, (int) R.string.delete, new BaseDialog.OnClickListener<MoreOptionalDialog>() { // from class: com.sds.android.ttpod.component.d.d.10
                @Override // com.sds.android.ttpod.common.p082a.BaseDialog.InterfaceC1064a
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void onClick(MoreOptionalDialog moreOptionalDialog) {
                    if (str.equals(MediaStorage.GROUP_ID_FAV)) {
                        CommandCenter.getInstance().execute(new Command(CommandID.DELETE_FAVORITE_MEDIA_ITEM_LIST, collection, Boolean.valueOf(moreOptionalDialog.checkCondition5())));
                    } else {
                        CommandCenter.getInstance().execute(new Command(CommandID.DELETE_MEDIA_ITEM_LIST, str, collection, Boolean.valueOf(moreOptionalDialog.checkCondition5())));
                    }
                    if (moreOptionalDialog.checkCondition3()) {
                        PopupsUtils.executeDeletePrivateEffectList(collection);
                    }
                    if (onClickListener != null) {
                        onClickListener.onClick(moreOptionalDialog);
                    }
                    if (moreOptionalDialog.checkCondition4()) {
                        CommandCenter.getInstance().execute(new Command(CommandID.DELETE_PICTURE, collection));
                    }
                    if (moreOptionalDialog.checkCondition2()) {
                        CommandCenter.getInstance().execute(new Command(CommandID.DELETE_LYRIC, collection));
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void executeDeletePrivateEffectList(Collection<MediaItem> collection) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(collection);
        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.DELETE_PRIVATE_EFFECT_LIST, arrayList));
    }

    /* renamed from: a */
    public static void savePreferenceValue2(Activity activity, final String str, final ActionItem.ActionCallback interfaceC1135b) {
        if (activity != null) {
            getSingleChoiceListDialog(activity, activity.getString(R.string.media_order_title), new CheckableActionItem[]{new CheckableActionItem(7, R.string.order_as_title), new CheckableActionItem(8, R.string.order_as_artist), new CheckableActionItem(9, R.string.order_as_album), new CheckableActionItem(13, R.string.order_as_genre), new CheckableActionItem(11, R.string.order_as_file_name), new CheckableActionItem(MediaStorage.GROUP_ID_EFFECT_LOCAL.equals(str) || str.startsWith(MediaStorage.GROUP_ID_EFFECT_ONLINE) || MediaStorage.GROUP_ID_FAV.equals(str) ? 14 : 10, R.string.order_as_add_time)}, CONST_SPARSE_INT_ARRAY.get(Preferences.getSortOrderPrefix(str).hashCode()), new ActionItem.ActionCallback() { // from class: com.sds.android.ttpod.component.d.d.11
                @Override // com.sds.android.ttpod.component.p085b.ActionItem.InterfaceC1135b
                /* renamed from: a */
                public void savePreferenceValue5(ActionItem actionItem, int i) {
                    PopupsUtils.savePreferenceValue(str, actionItem.getStateValue());
                    if (interfaceC1135b != null) {
                        interfaceC1135b.savePreferenceValue5(actionItem, i);
                    }
                }
            }, (BaseDialog.OnClickListener<SingleChoiceListDialog>) null);
        }
    }

    /* renamed from: a */
    public static void savePreferenceValue(String str, int i) {
        Preferences.getSortOrderPrefix(str);
        String str2 = null;
        switch (i) {
            case 7:
                str2 = "title_key";
                break;
            case 8:
                str2 = "artist_key";
                break;
            case 9:
                str2 = "album_key";
                break;
            case 10:
                str2 = MediaStorage.MEDIA_ORDER_BY_ADD_TIME_DESC;
                break;
            case 11:
                str2 = MediaStorage.MEDIA_ORDER_BY_FILE_NAME;
                break;
            case 13:
                str2 = "genre_key";
                break;
            case 14:
                str2 = MediaStorage.MEDIA_ORDER_BY_ADD_CUSTOM_GROUP_TIME_DESC;
                break;
        }
        Preferences.setSortOrderPrefix(str, str2);
    }

    /* renamed from: a */
    public static void bindViews(Context context, View view, final IEditAble.EditRequestListener editRequestListener) {
        if (context != null && view != null) {
            DebugUtils.assertNull(popupWindow, "mEditPanel");
            DebugUtils.assertNotNull(editRequestListener, "editRequestListener");
            View listMediaEditFooterView = View.inflate(context, R.layout.list_media_edit_footer, null);
            listMediaEditFooterView.setClickable(true);
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.sds.android.ttpod.component.d.d.13
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    int id = view2.getId();
                    if (id == R.id.btn_send) {
                        //SUserUtils.m4956a(SAction.ACTION_BATCH_OPERATE_SEND, SPage.PAGE_NONE);
                        editRequestListener.onSendToRequested();
                    } else if (id == R.id.btn_remove) {
                        //SUserUtils.m4956a(SAction.ACTION_BATCH_OPERATE_REMOVE, SPage.PAGE_NONE);
                        editRequestListener.onRemoveRequested();
                    } else if (id == R.id.btn_add) {
                        //SUserUtils.m4956a(SAction.ACTION_BATCH_OPERATE_ADD, SPage.PAGE_NONE);
                        editRequestListener.onAddToRequested();
                    }
                }
            };
            listMediaEditFooterView.findViewById(R.id.btn_remove).setOnClickListener(onClickListener);
            listMediaEditFooterView.findViewById(R.id.btn_add).setOnClickListener(onClickListener);
            listMediaEditFooterView.findViewById(R.id.btn_send).setOnClickListener(onClickListener);
            popupWindow = new PopupWindow(listMediaEditFooterView, view.getWidth(), context.getResources().getDimensionPixelSize(R.dimen.playcontrol_bar_height), false);
            popupWindow.setAnimationStyle(R.style.DialogWindowAnim);
            popupWindow.update();
            popupWindow.showAtLocation(view, 80, 0, 0);
        }
    }

    /* renamed from: a */
    public static void bindViews2(Context context, View view, final IThemeEditable.ActionCallback2 interfaceC1333a) {
        if (context != null && view != null) {
            View listThemeEditFooterView = View.inflate(context, R.layout.list_theme_edit_footer, null);
            listThemeEditFooterView.setClickable(true);
            listThemeEditFooterView.findViewById(R.id.btn_remove).setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.component.d.d.14
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    interfaceC1333a.onRemoveRequested();
                }
            });
            ThemeManager.applyTheme(listThemeEditFooterView, ThemeElement.SUB_BAR_BACKGROUND);
            ThemeManager.applyTheme(listThemeEditFooterView.findViewById(R.id.delete_textView), ThemeElement.SUB_BAR_TEXT);
            ThemeUtils.applyIconTextColor((IconTextView) listThemeEditFooterView.findViewById(R.id.delete_iconTextView), ThemeElement.SUB_BAR_TEXT);
            popupWindow = new PopupWindow(listThemeEditFooterView, view.getWidth(), context.getResources().getDimensionPixelSize(R.dimen.playcontrol_bar_height), false);
            popupWindow.update();
            popupWindow.showAtLocation(view, 80, 0, 0);
        }
    }

    /* renamed from: b */
    public static boolean checkCondition() {
        return popupWindow != null && popupWindow.isShowing();
    }

    /* renamed from: c */
    public static void dismissPopup() {
        if (checkCondition()) {
            popupWindow.dismiss();
            popupWindow = null;
        }
    }

    /* renamed from: a */
    public static void dismissPopup2(PopupWindow popupWindow) {
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }
}
