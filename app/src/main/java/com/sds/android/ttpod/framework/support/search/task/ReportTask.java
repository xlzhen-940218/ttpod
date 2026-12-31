package com.sds.android.ttpod.framework.support.search.task;

import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.ModuleID;
import com.sds.android.ttpod.media.mediastore.MediaItem;


import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.apache.http.NameValuePair;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpConnectionParams;

/* renamed from: com.sds.android.ttpod.framework.support.search.task.d */
/* loaded from: classes.dex */
public class ReportTask implements Runnable {

    /* renamed from: a */
    private ReportReason reportReason;

    /* renamed from: b */
    private ReportType reportType;

    /* renamed from: c */
    private MediaItem mediaItem;

    /* compiled from: ReportTask.java */
    /* renamed from: com.sds.android.ttpod.framework.support.search.task.d$a */
    /* loaded from: classes.dex */
    public enum ReportType {
        REPORT_NO_CONTENT_STATE,
        REPORT_NO_MATCH_STATE,
        REPORT_LOW_QUALITY_STATE
    }

    /* compiled from: ReportTask.java */
    /* renamed from: com.sds.android.ttpod.framework.support.search.task.d$b */
    /* loaded from: classes.dex */
    public enum ReportReason {
        REPORT_TYPE_LYRIC,
        REPORT_TYPE_PICTURE
    }

    public ReportTask(ReportReason enumC2097b, ReportType enumC2096a, MediaItem mediaItem) {
        this.reportReason = enumC2097b;
        this.reportType = enumC2096a;
        this.mediaItem = mediaItem;
    }

    @Override // java.lang.Runnable
    public void run() {
        Boolean valueOf;
        Boolean.valueOf(false);
        if (ReportReason.REPORT_TYPE_LYRIC == this.reportReason) {
            //StatisticUtils.m4907a("lyric_pic", "report", "lyric", this.reportType.ordinal(), this.mediaItem.getSongID().longValue(), this.mediaItem.getArtist(), this.mediaItem.getTitle());
            valueOf = Boolean.valueOf(postReport("http://lrc.ttpod.com/report?", getBasicNameValuePairList2()));
        } else {
            //StatisticUtils.m4907a("lyric_pic", "report", "picture", this.reportType.ordinal(), this.mediaItem.getSongID().longValue(), this.mediaItem.getArtist(), this.mediaItem.getTitle());
            valueOf = Boolean.valueOf(postReport("http://picdown.ttpod.cn/picreport?", getBasicNameValuePairList()));
        }
        CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_REPORT, this.reportReason, this.mediaItem, valueOf), ModuleID.SEARCH);
    }

    /* renamed from: a */
    protected boolean postReport(String str, List<? extends NameValuePair> list) {
        BasicHttpParams basicHttpParams = new BasicHttpParams();
        HttpConnectionParams.setConnectionTimeout(basicHttpParams, (int) TimeUnit.SECONDS.toMillis(5L));
        DefaultHttpClient defaultHttpClient = new DefaultHttpClient(basicHttpParams);
        HttpPost httpPost = new HttpPost(str);
        if (list != null) {
            try {
                httpPost.setEntity(new UrlEncodedFormEntity(list, "UTF-8"));
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }
        int statusCode = 0;
        try {
            statusCode = defaultHttpClient.execute(httpPost).getStatusLine().getStatusCode();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return statusCode == 200 || statusCode == 202;
    }

    /* renamed from: a */
    ArrayList<BasicNameValuePair> getBasicNameValuePairList2() {
        ArrayList<BasicNameValuePair> arrayList = new ArrayList<>();
        arrayList.add(new BasicNameValuePair("lrcid", ""));
        arrayList.add(new BasicNameValuePair("level", String.valueOf(this.reportType)));
        arrayList.add(new BasicNameValuePair("ti", ""));
        arrayList.add(new BasicNameValuePair("ar", ""));
        appendMediaParams(arrayList);
        HashMap<String, Object> m8488e = EnvironmentUtils.UUIDConfig.getUuidMaps();
        for (String str : m8488e.keySet()) {
            arrayList.add(new BasicNameValuePair(str, m8488e.get(str).toString()));
        }
        return arrayList;
    }

    /* renamed from: b */
    ArrayList<BasicNameValuePair> getBasicNameValuePairList() {
        ArrayList<BasicNameValuePair> arrayList = new ArrayList<>();
        arrayList.add(new BasicNameValuePair("arpic", ""));
        arrayList.add(new BasicNameValuePair("level", String.valueOf(this.reportType)));
        arrayList.add(new BasicNameValuePair("ar", ""));
        appendMediaParams(arrayList);
        HashMap<String, Object> m8488e = EnvironmentUtils.UUIDConfig.getUuidMaps();
        for (String str : m8488e.keySet()) {
            arrayList.add(new BasicNameValuePair(str, m8488e.get(str).toString()));
        }
        return arrayList;
    }

    /* renamed from: a */
    private void appendMediaParams(ArrayList<BasicNameValuePair> arrayList) {
        arrayList.add(new BasicNameValuePair("title", this.mediaItem.getTitle()));
        arrayList.add(new BasicNameValuePair("artist", this.mediaItem.getArtist()));
        arrayList.add(new BasicNameValuePair("album", this.mediaItem.getAlbum()));
        String m8402j = FileUtils.getFilename(this.mediaItem.getLocalDataSource());
        arrayList.add(new BasicNameValuePair("filename", m8402j));
        arrayList.add(new BasicNameValuePair("mediatype", m8402j.substring(m8402j.lastIndexOf(46) + 1)));
        arrayList.add(new BasicNameValuePair("duration", String.valueOf(this.mediaItem.getDuration())));
        arrayList.add(new BasicNameValuePair("bitrate", String.valueOf(this.mediaItem.getBitRate())));
        arrayList.add(new BasicNameValuePair("srate", String.valueOf(this.mediaItem.getSampleRate())));
    }
}
