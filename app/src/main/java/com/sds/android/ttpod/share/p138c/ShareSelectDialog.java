package com.sds.android.ttpod.share.p138c;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.ArrayMap;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.Toast;
import com.sds.android.cloudapi.ttpod.data.OnlineMediaItem;
import com.sds.android.cloudapi.ttpod.api.OnlineMediaItemAPI;
import com.sds.android.cloudapi.ttpod.result.OnlineMediaItemsResult;


import com.sds.android.sdk.lib.p065e.TaskScheduler;
import com.sds.android.sdk.lib.request.RequestCallback;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.activities.mediascan.ApShareEntryActivity;
import com.sds.android.ttpod.adapter.p075f.ShareSelectAdapter;
import com.sds.android.ttpod.common.p082a.BaseDialog;
import com.sds.android.ttpod.common.p082a.ShareWaitingDialog;
import com.sds.android.ttpod.framework.p106a.p107a.SAction;
import com.sds.android.ttpod.share.IShareAction;
import com.sds.android.ttpod.share.ShareApiFactory;
import com.sds.android.ttpod.share.ShareInfo;
import com.sds.android.ttpod.share.ShareLoadListener;
import com.sds.android.ttpod.share.ShareType;
import com.sds.android.ttpod.share.p136a.ApiCallback;
import com.sds.android.ttpod.share.p136a.BaseApi;
import com.sds.android.ttpod.share.p136a.ShareResult;
import com.sds.android.ttpod.share.p136a.WeChatApi;
import com.sds.android.ttpod.share.p137b.AuthCallback;
import com.sds.android.ttpod.share.p137b.AuthHandler;
import com.sds.android.ttpod.share.p139d.AccessTokenUtil;
import com.sds.android.ttpod.share.p139d.ShareContentUtil;
import com.sds.android.ttpod.wxapi.WXEntryActivity;

import java.io.File;
import java.io.FileOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: com.sds.android.ttpod.share.c.c */
/* loaded from: classes.dex */
public class ShareSelectDialog extends BaseDialog {

    /* renamed from: f */
    private static BaseApi baseApi2;

    /* renamed from: n */
    private static Map<ShareType, Integer> integerMap = new ArrayMap();

    /* renamed from: o */
    private static Map<ShareType, Integer> integerMap2 = new ArrayMap();

    /* renamed from: p */
    private static Map<ShareType, Integer> integerMap3 = new ArrayMap();

    /* renamed from: a */
    protected Map<ShareType, Integer> integerMap4;

    /* renamed from: b */
    protected Map<ShareType, SAction> sActionMap;

    /* renamed from: c */
    private GridView gridviewShareSelect;

    /* renamed from: d */
    private ShareSelectAdapter shareSelectAdapter;

    /* renamed from: e */
    private List<ShareSelectAdapter.ItemHolder> itemHolderList;

    /* renamed from: g */
    private Activity activity;

    /* renamed from: h */
    private String filePath;

    /* renamed from: i */
    private ShareWaitingDialog shareWaitingDialog;

    /* renamed from: j */
    private AuthHandler authHandler;

    /* renamed from: k */
    private ShareType shareType2;

    /* renamed from: l */
    private ShareInfo shareInfo2;

    /* renamed from: m */
    private IShareAction iShareAction;

    /* renamed from: q */
    private ApiCallback apiCallback2;

    /* renamed from: r */
    private AuthCallback authCallback;

    /* renamed from: s */
    private Handler handler;

    static {
        integerMap.put(ShareType.SINA_WEIBO, Integer.valueOf((int) R.string.sina_weibo_accredit_fail));
        integerMap.put(ShareType.QQ_WEIBO, Integer.valueOf((int) R.string.qq_weibo_accredit_fail));
        integerMap.put(ShareType.QZONE, Integer.valueOf((int) R.string.qzone_accredit_fail));
        integerMap2.put(ShareType.SINA_WEIBO, Integer.valueOf((int) R.string.sina_weibo_share_success));
        integerMap2.put(ShareType.QQ_WEIBO, Integer.valueOf((int) R.string.qq_weibo_share_success));
        integerMap2.put(ShareType.QZONE, Integer.valueOf((int) R.string.qzone_share_success));
        integerMap3.put(ShareType.SINA_WEIBO, Integer.valueOf((int) R.string.sina_weibo_share_fail));
        integerMap3.put(ShareType.QQ_WEIBO, Integer.valueOf((int) R.string.qq_weibo_share_fail));
        integerMap3.put(ShareType.QZONE, Integer.valueOf((int) R.string.qzone_share_fail));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public boolean checkCondition8() {
        if (baseApi2.checkCondition6()) {
            AccessTokenUtil.savePreferenceValue3(getContext(), baseApi2.buildText3());
            performAction11();
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public void setIShareAction(IShareAction iShareAction) {
        this.iShareAction = iShareAction;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void handleBundle(Bundle bundle) {
        if (getContext() != null) {
            baseApi2.handleContext2(getContext(), bundle);
            performAction13();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void showPopup(Integer num) {
        if (num != null && num.intValue() > 0) {
            Toast.makeText(getContext(), num.intValue(), Toast.LENGTH_SHORT).show();
        }
    }

    public ShareSelectDialog(Activity activity, ShareInfo shareInfo) {
        super(activity);
        this.shareType2 = ShareType.NONE;
        this.integerMap4 = new ArrayMap();
        this.sActionMap = new ArrayMap();
        this.apiCallback2 = new ApiCallback() { // from class: com.sds.android.ttpod.share.c.c.1
            @Override // com.sds.android.ttpod.share.p136a.ApiCallback
            /* renamed from: a */
            public void handleShareResult(ShareResult shareResult) {
                if (shareResult.checkCondition()) {
                    LogUtils.debug("ShareSelectDialog", "share success: " + shareResult.getTextValue());
                    ShareSelectDialog.this.showPopup((Integer) ShareSelectDialog.integerMap2.get(ShareSelectDialog.this.shareType2));
                } else {
                    LogUtils.debug("ShareSelectDialog", "share failed: " + shareResult.getTextValue());
                    if (!ShareSelectDialog.this.checkCondition8()) {
                        ShareSelectDialog.this.showPopup((Integer) ShareSelectDialog.integerMap3.get(ShareSelectDialog.this.shareType2));
                    }
                }
                if (ShareSelectDialog.this.iShareAction != null) {
                    ShareSelectDialog.this.iShareAction.handleShareType(ShareSelectDialog.this.shareType2, ShareSelectDialog.this.shareInfo2, shareResult);
                }
            }
        };
        this.authCallback = new AuthCallback() { // from class: com.sds.android.ttpod.share.c.c.6
            @Override // com.sds.android.ttpod.share.p137b.AuthCallback
            /* renamed from: a */
            public void onSuccess(Bundle bundle) {
                ShareSelectDialog.this.updateContent7(0, bundle);
            }

            @Override // com.sds.android.ttpod.share.p137b.AuthCallback
            /* renamed from: a */
            public void onError(String errorMessage) {
                ShareSelectDialog.this.updateContent7(1, errorMessage);
            }
        };
        this.handler = new Handler() { // from class: com.sds.android.ttpod.share.c.c.7
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                switch (message.what) {
                    case 0:
                        LogUtils.debug("ShareSelectDialog", "auth success");
                        ShareSelectDialog.this.handleBundle((Bundle) message.obj);
                        return;
                    case 1:
                        LogUtils.debug("ShareSelectDialog", "auth failed");
                        ShareSelectDialog.this.showPopup((Integer) ShareSelectDialog.integerMap.get(ShareSelectDialog.this.shareType2));
                        return;
                    case 2:
                        ShareSelectDialog.this.showPopup(Integer.valueOf((int) R.string.share_no_network));
                        return;
                    case 3:
                        ShareSelectDialog.this.showPopup(Integer.valueOf((int) R.string.no_wechat));
                        ShareSelectDialog.this.dismiss();
                        return;
                    case 4:
                        ShareSelectDialog.this.showPopup(Integer.valueOf((int) R.string.wechat_not_support_friend));
                        return;
                    case 5:
                    case 6:
                        ShareSelectDialog.this.showPopup(Integer.valueOf((int) R.string.local_song_no_share));
                        ShareSelectDialog.this.dismiss();
                        return;
                    default:
                        return;
                }
            }
        };
        if (activity != null && !activity.isFinishing() && shareInfo != null) {
            this.activity = activity;
            this.shareInfo2 = shareInfo;
            this.filePath = EnvironmentUtils.StorageConfig.getCacheDirPath(activity);
            performAction6();
            this.shareSelectAdapter.setC1000aList(this.itemHolderList);
            this.shareSelectAdapter.notifyDataSetChanged();
            setTitle(R.string.share_to);
            setButton(2, 8, 0, (OnClickListener) null);
            setButton(0, 8, 0, (OnClickListener) null);
            performAction15();
            performAction5();
        }
    }

    @Override // com.sds.android.ttpod.common.p082a.BaseDialog
    /* renamed from: a */
    protected View inflate(Context context) {
        View inflate = View.inflate(context, R.layout.dialog_share_select, null);
        this.shareSelectAdapter = new ShareSelectAdapter(getContext());
        this.gridviewShareSelect = (GridView) inflate.findViewById(R.id.gridview_share_select);
        this.gridviewShareSelect.setAdapter((ListAdapter) this.shareSelectAdapter);
        this.gridviewShareSelect.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.sds.android.ttpod.share.c.c.8
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                ShareSelectDialog.this.updateContent6(i);
            }
        });
        return inflate;
    }

    /* renamed from: e */
    protected void performAction15() {
        this.integerMap4.put(ShareType.WECHAT, 272);
        this.integerMap4.put(ShareType.WECHAT_FRIENDS, 273);
        this.integerMap4.put(ShareType.QQ, 270);
        this.integerMap4.put(ShareType.QZONE, 271);
        this.integerMap4.put(ShareType.SINA_WEIBO, 274);
        this.integerMap4.put(ShareType.QQ_WEIBO, 275);
        this.integerMap4.put(ShareType.OTHER, 276);
        this.integerMap4.put(ShareType.FRIEND, 269);
    }

    /* renamed from: c */
    protected void performAction5() {
        this.sActionMap.put(ShareType.WECHAT, SAction.ACTION_SONG_SHARE_TO_WECHAT);
        this.sActionMap.put(ShareType.WECHAT_FRIENDS, SAction.ACTION_SONG_SHARE_TO_WECHAT_FRIEND_CIRCLE);
        this.sActionMap.put(ShareType.QQ, SAction.ACTION_SONG_SHARE_TO_QQ_FRIEND);
        this.sActionMap.put(ShareType.QZONE, SAction.ACTION_SONG_SHARE_TO_QQ_ZONE);
        this.sActionMap.put(ShareType.SINA_WEIBO, SAction.ACTION_SONG_SHARE_TO_SINA_WEIBO);
        this.sActionMap.put(ShareType.QQ_WEIBO, SAction.ACTION_SONG_SHARE_TO_TENCENT_WEIBO);
        this.sActionMap.put(ShareType.OTHER, SAction.ACTION_SONG_SHARE_TO_OTHER);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.common.p082a.BaseDialog
    /* renamed from: f */
    public ShareSelectDialog getDialog() {
        return this;
    }

    /* renamed from: a */
    public void updateContent8(int i, int i2, Intent intent) {
        if (this.authHandler != null) {
            this.authHandler.updateContent(i, i2, intent);
            this.authHandler = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void updateContent7(int i, Object obj) {
        Message obtain = Message.obtain();
        obtain.what = i;
        obtain.obj = obj;
        this.handler.sendMessage(obtain);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ShareSelectDialog.java */
    /* renamed from: com.sds.android.ttpod.share.c.c$a */
    /* loaded from: classes.dex */
    public static class ActionRunnable implements Runnable {

        /* renamed from: a */
        private Activity activity2;

        /* renamed from: b */
        private String text6;

        public ActionRunnable(Activity activity, String str) {
            this.activity2 = activity;
            this.text6 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.activity2 != null) {
                Intent intent = new Intent(this.activity2, ApShareEntryActivity.class);
                intent.putExtra("key_media_id", this.text6);
                this.activity2.startActivity(intent);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void updateContent6(int i) {
        this.shareType2 = this.itemHolderList.get(i).getShareType();
        baseApi2 = ShareApiFactory.getBaseApi(this.shareType2, this.activity);
        handleShareType(this.shareType2);
        if (this.shareType2 == ShareType.OTHER) {
            this.shareInfo2.setText3((this.shareInfo2.isEnabled3() ? this.shareInfo2.getText3() : ShareContentUtil.buildText4(this.shareInfo2, this.shareType2)) + " " + getContext().getString(R.string.share_text_tail_info));
            if (this.iShareAction != null) {
                this.iShareAction.handleShareType2(this.shareType2, this.shareInfo2);
            }
            baseApi2.handleShareInfo(this.shareInfo2, this.apiCallback2);
            dismiss();
        } else if (this.shareType2 == ShareType.FRIEND && !this.shareInfo2.isEnabled3()) {
            this.gridviewShareSelect.postDelayed(new ActionRunnable(this.activity, this.shareInfo2.getText8()), 500L);
            dismiss();
        } else if (!EnvironmentUtils.DeviceConfig.isConnected()) {
            this.handler.sendEmptyMessage(2);
        } else {
            if (this.iShareAction != null) {
                this.iShareAction.handleShareType2(this.shareType2, this.shareInfo2);
            }
            switch (this.shareType2) {
                case WECHAT:
                case WECHAT_FRIENDS:
                    performAction8();
                    break;
                case MUSIC_CYCLE:
                    performAction14();
                    break;
                case QQ:
                case QZONE:
                    performAction10();
                    break;
                case SINA_WEIBO:
                case QQ_WEIBO:
                    performAction12();
                    break;
            }
            hide();
        }
    }

    /* renamed from: a */
    protected void handleShareType(ShareType shareType) {
        if (this.shareInfo2 != null && shareType != null) {
            //new SUserEvent("PAGE_CLICK", m2017b(shareType), SPage.PAGE_SHARE_DIALOG.getValue(), SPage.PAGE_NONE.getValue()).append("song_id", this.f7408l.m1952h()).post();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public int computeValue(ShareType shareType) {
        Integer num = this.integerMap4.get(shareType);
        SAction sAction = this.sActionMap.get(shareType);
        if (num != null && num.intValue() > 0) {
            //StatisticUtils.m4917a(num.intValue(), (int) 65537, 1L);
        }
        return sAction != null ? sAction.getValue() : SAction.ACTION_NONE.getValue();
    }

    /* renamed from: m */
    private void performAction14() {
        dismiss();
        openTargetActivity2();
    }

    /* renamed from: n */
    private boolean checkCondition7() {
        String buildText="";
        final String str = buildText3() + buildText.hashCode() + ".jpg";
        if (!StringUtils.isEmpty(this.shareInfo2.buildText())) {
            if (FileUtils.exists(str)) {
                this.shareInfo2.setText2(str);
                updateContent4(this.shareInfo2.getText4());
            } else {
                handleShareLoadListener(new ShareLoadListener<String>() { // from class: com.sds.android.ttpod.share.c.c.9
                    @Override // com.sds.android.ttpod.share.ShareLoadListener
                    /* renamed from: a  reason: avoid collision after fix types in other method */
                    public void updateContent9(String str2) {
                        ShareSelectDialog.this.dismissPopup();
                        if (!StringUtils.isEmpty(str2)) {
                            ShareSelectDialog.this.shareInfo2.setText2(str);
                        }
                        ShareSelectDialog.this.updateContent4(ShareSelectDialog.this.shareInfo2.getText4());
                    }
                }, str, this.shareInfo2.buildText());
            }
        } else {
            updateContent4(this.shareInfo2.getText4());
        }
        return this.shareInfo2.isEnabled3();
    }

    /* renamed from: o */
    private void performAction13() {
        if (!checkCondition7()) {
            final String string = getContext().getString(ShareType.getShareContentDialogTitle(this.shareType2));
            if (this.shareInfo2.getFieldVal().longValue() > 0) {
                performAction7();
                handleShareLoadListener2(new ShareLoadListener<ShareInfo>() { // from class: com.sds.android.ttpod.share.c.c.10
                    @Override // com.sds.android.ttpod.share.ShareLoadListener
                    /* renamed from: a  reason: avoid collision after fix types in other method */
                    public void updateContent9(ShareInfo shareInfo) {
                        ShareSelectDialog.this.dismissPopup();
                        ShareSelectDialog.this.updateContent4(string);
                    }
                });
                return;
            }
            updateContent4(string);
        }
    }

    /* renamed from: p */
    private void performAction12() {
        baseApi2.handleContext3(getContext());
        if (baseApi2.checkCondition4()) {
            performAction11();
        } else {
            performAction13();
        }
    }

    /* renamed from: q */
    private void performAction11() {
        this.authHandler = ShareApiFactory.getAuthHandler(this.shareType2, this.activity);
        this.authHandler.handleAuthCallback3(this.authCallback);
    }

    /* renamed from: r */
    private void performAction10() {
        if (this.shareInfo2.isEnabled3()) {
            performAction9();
        } else if (this.shareInfo2.getFieldVal().longValue() > 0) {
            handleShareLoadListener2(new ShareLoadListener<ShareInfo>() { // from class: com.sds.android.ttpod.share.c.c.11
                @Override // com.sds.android.ttpod.share.ShareLoadListener
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void updateContent9(ShareInfo shareInfo) {
                    ShareSelectDialog.this.performAction9();
                }
            });
        } else {
            this.handler.sendEmptyMessage(5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void performAction9() {
        baseApi2.handleShareInfo(this.shareInfo2, this.apiCallback2);
        if ((baseApi2 instanceof WeChatApi) && !this.activity.isFinishing()) {
            WXEntryActivity.setApiCallback(this.apiCallback2);
        }
        dismiss();
    }

    /* renamed from: a */
    public void handleShareInfo(ShareInfo shareInfo) {
        if (StringUtils.isEmpty(shareInfo.buildText())) {
            this.shareInfo2.setTextValue(ShareContentUtil.buildText7(shareInfo.getTimeMs()));
        }
    }

    /* renamed from: a */
    private void handleShareLoadListener2(final ShareLoadListener<ShareInfo> shareLoadListener) {
        performAction7();
        OnlineMediaItemAPI.getDownloadSongs(this.shareInfo2.getFieldVal()).executeAsync(new RequestCallback<OnlineMediaItemsResult>() { // from class: com.sds.android.ttpod.share.c.c.12
            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: a */
            public void onRequestSuccess(OnlineMediaItemsResult onlineMediaItemsResult) {
                ArrayList<OnlineMediaItem> dataList = onlineMediaItemsResult.getDataList();
                if (dataList == null || dataList.isEmpty()) {
                    ShareSelectDialog.this.dismissPopup();
                    ShareSelectDialog.this.handler.sendEmptyMessage(6);
                    return;
                }
                OnlineMediaItem onlineMediaItem = dataList.get(0);
                String buildText6 = ShareContentUtil.buildText6(onlineMediaItem);
                if (onlineMediaItem != null) {
                    ShareSelectDialog.this.shareInfo2.setText6(buildText6);
                    ShareSelectDialog.this.shareInfo2.setTimeMs(onlineMediaItem.getArtistId());
                    ShareSelectDialog.this.handleShareInfo(ShareSelectDialog.this.shareInfo2);
                    shareLoadListener.updateContent9(ShareSelectDialog.this.shareInfo2);
                }
            }

            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: b */
            public void onRequestFailure(OnlineMediaItemsResult onlineMediaItemsResult) {
                ShareSelectDialog.this.dismissPopup();
                ShareSelectDialog.this.handler.sendEmptyMessage(6);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void openTargetActivity2() {
    }

    /* renamed from: t */
    private void performAction8() {
        if (baseApi2 instanceof WeChatApi) {
            WeChatApi weChatApi = (WeChatApi) baseApi2;
            if (!weChatApi.checkCondition()) {
                this.handler.sendEmptyMessage(3);
            } else if (!weChatApi.checkCondition5()) {
                this.handler.sendEmptyMessage(4);
            } else if (this.shareInfo2.isEnabled3()) {
                updateContent5(this.shareInfo2.buildText());
            } else if (this.shareInfo2.getFieldVal().longValue() > 0) {
                handleShareLoadListener2(new ShareLoadListener<ShareInfo>() { // from class: com.sds.android.ttpod.share.c.c.13
                    @Override // com.sds.android.ttpod.share.ShareLoadListener
                    /* renamed from: a  reason: avoid collision after fix types in other method */
                    public void updateContent9(ShareInfo shareInfo) {
                        ShareSelectDialog.this.updateContent5(ShareSelectDialog.this.shareInfo2.buildText());
                    }
                });
            } else {
                this.handler.sendEmptyMessage(5);
            }
        }
    }

    /* renamed from: u */
    private String buildText3() {
        String str = this.filePath + File.separator + "image" + File.separator;
        if (!new File(str).exists()) {
            FileUtils.createFolder(str);
        }
        return str;
    }

    /* renamed from: a */
    private void handleShareLoadListener(final ShareLoadListener<String> shareLoadListener, final String str, String str2) {
        performAction7();
        TaskScheduler.execute(new TaskScheduler.SchedulerAsyncTask<String, String>(str2) { // from class: com.sds.android.ttpod.share.c.c.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.sds.android.sdk.lib.p065e.TaskScheduler.AbstractAsyncTaskC0595a
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public String inBackground(String str3) {
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str3).openConnection();
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.connect();
                    Bitmap decodeStream = BitmapFactory.decodeStream(httpURLConnection.getInputStream());
                    FileOutputStream fileOutputStream = new FileOutputStream(str);
                    decodeStream.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    if (decodeStream != null) {
                        decodeStream.recycle();
                    }
                    return str;
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                } catch (OutOfMemoryError e2) {
                    e2.printStackTrace();
                    return null;
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.sds.android.sdk.lib.p065e.TaskScheduler.AbstractAsyncTaskC0595a
            /* renamed from: b  reason: avoid collision after fix types in other method */
            public void postExecute(String str3) {
                ShareSelectDialog.this.dismissPopup();
                shareLoadListener.updateContent9(str3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void updateContent5(String str) {
        if (!StringUtils.isEmpty(str)) {
            final String str2 = buildText3() + str.hashCode() + ".jpg";
            if (new File(str2).exists()) {
                this.shareInfo2.setText2(str2);
                performAction9();
                return;
            }
            handleShareLoadListener(new ShareLoadListener<String>() { // from class: com.sds.android.ttpod.share.c.c.3
                @Override // com.sds.android.ttpod.share.ShareLoadListener
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void updateContent9(String str3) {
                    ShareSelectDialog.this.dismissPopup();
                    if (!StringUtils.isEmpty(str3)) {
                        ShareSelectDialog.this.shareInfo2.setText2(str2);
                    }
                    ShareSelectDialog.this.performAction9();
                }
            }, str2, str);
            return;
        }
        performAction9();
    }

    /* renamed from: v */
    private void performAction7() {
        if (this.shareWaitingDialog == null && this.activity != null && !this.activity.isFinishing()) {
            this.shareWaitingDialog = new ShareWaitingDialog(this.activity);
            this.shareWaitingDialog.setMessage((CharSequence) this.activity.getString(R.string.share_message));
            this.shareWaitingDialog.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public void dismissPopup() {
        if (this.shareWaitingDialog != null) {
            this.shareWaitingDialog.dismiss();
            this.shareWaitingDialog = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void updateContent4(String str) {
        if (this.activity != null && !this.activity.isFinishing()) {
            ShareContentDialog shareContentDialog = new ShareContentDialog(this.activity, baseApi2, this.apiCallback2);
            shareContentDialog.setTitle(str);
            shareContentDialog.handleShareType2(this.shareType2, this.shareInfo2);
            shareContentDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.sds.android.ttpod.share.c.c.4
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    ShareSelectDialog.this.dismiss();
                }
            });
            shareContentDialog.show();
        }
    }

    /* renamed from: x */
    private void performAction6() {
        this.itemHolderList = new ArrayList(8);
        if (this.shareInfo2.isEnabled2()) {
            this.itemHolderList.add(new ShareSelectAdapter.ItemHolder(R.string.share_friend, R.drawable.icon_share_sns_friend, ShareType.FRIEND));
        }
        if (this.shareInfo2 != null && this.shareInfo2.isEnabledState()) {
            this.itemHolderList.add(new ShareSelectAdapter.ItemHolder(R.string.music_circle, R.drawable.icon_share_sns_music_circle, ShareType.MUSIC_CYCLE));
        }
        this.itemHolderList.add(new ShareSelectAdapter.ItemHolder(R.string.qq, R.drawable.icon_share_sns_qq, ShareType.QQ));
        this.itemHolderList.add(new ShareSelectAdapter.ItemHolder(R.string.qq_zone, R.drawable.icon_share_sns_qzone, ShareType.QZONE));
        this.itemHolderList.add(new ShareSelectAdapter.ItemHolder(R.string.wechat, R.drawable.icon_share_sns_weixin, ShareType.WECHAT));
        this.itemHolderList.add(new ShareSelectAdapter.ItemHolder(R.string.wechat_friend, R.drawable.icon_share_sns_weixinfriend, ShareType.WECHAT_FRIENDS));
        this.itemHolderList.add(new ShareSelectAdapter.ItemHolder(R.string.sina_weibo, R.drawable.icon_share_sns_sina, ShareType.SINA_WEIBO));
        this.itemHolderList.add(new ShareSelectAdapter.ItemHolder(R.string.qq_weibo, R.drawable.icon_share_sns_tencent, ShareType.QQ_WEIBO));
        this.itemHolderList.add(new ShareSelectAdapter.ItemHolder(R.string.other, R.drawable.icon_share_sns_other, ShareType.OTHER));
    }

    /* renamed from: g */
    public ShareType getShareType2() {
        return this.shareType2;
    }

    /* renamed from: h */
    public BaseApi getBaseApi2() {
        return baseApi2;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
    }
}
