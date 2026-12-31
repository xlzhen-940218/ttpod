package com.sds.android.ttpod.component.video;

import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.framework.TTPodConfig;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.p106a.DownloadUtils;
import com.sds.android.ttpod.framework.support.download.DownloadTaskInfo;
import java.io.File;

/* renamed from: com.sds.android.ttpod.component.video.a */
/* loaded from: classes.dex */
public abstract class BasePlayer implements VideoPlayerInterface {

    /* renamed from: a */
    private static String text;

    /* renamed from: b */
    protected abstract String buildText3();

    public BasePlayer() {
    }

    public BasePlayer(String str) {
        text = str;
    }

    @Override // com.sds.android.ttpod.component.video.VideoPlayerInterface
    /* renamed from: a */
    public void executeAddDownloadTask2() {
        if (!StringUtils.isEmpty(text)) {
            CommandCenter.getInstance().postInvokeResult(new Command(CommandID.ADD_DOWNLOAD_TASK, DownloadUtils.createDownloadTaskInfo(text, TTPodConfig.getAppPath() + File.separator + FileUtils.getFilename(text), 0L, buildText3(), DownloadTaskInfo.TYPE_APP, true, "stormvideo")));
        }
    }
}
