package com.sds.android.cloudapi.ttpod.api;

import com.sds.android.cloudapi.ttpod.data.AudioEffectItemData;
import com.sds.android.cloudapi.ttpod.result.AudioEffectAddResult;
import com.sds.android.cloudapi.ttpod.result.AudioEffectCommResult;
import com.sds.android.cloudapi.ttpod.result.AudioEffectItemResult;
import com.sds.android.cloudapi.ttpod.result.AudioEffectUserResult;

import com.sds.android.sdk.lib.request.GetMethodRequest;
import com.sds.android.sdk.lib.request.PostMethodRequest;
import com.sds.android.sdk.lib.request.Request;
import com.sds.android.sdk.lib.util.JSONUtils;


/* renamed from: com.sds.android.cloudapi.ttpod.a.e */
/* loaded from: classes.dex */
public class CloudAudioEffectAPI {
    /* renamed from: a */
    public static Request<AudioEffectUserResult> getUserInfo(String str) {
        return new GetMethodRequest(AudioEffectUserResult.class, "http://ae.hotchanson.com/user/info/" + str, "eq");
    }

    /* renamed from: a */
    public static Request<AudioEffectItemResult> queryBySongId(long j, int i, int i2) {
        return new GetMethodRequest(AudioEffectItemResult.class, "http://ae.hotchanson.com/public/query_by_song_id", "eq").putParams("song_id", Long.valueOf(j)).putParams("page", Integer.valueOf(i)).putParams("size", Integer.valueOf(i2));
    }

    /* renamed from: a */
    public static Request<AudioEffectItemResult> queryBySongInfo(String str, String str2, int i, int i2) {
        return new GetMethodRequest(AudioEffectItemResult.class, "http://ae.hotchanson.com/public/query_by_song_info", "eq").putParams("song_name", str).putParams("singer_name", str2).putParams("page", Integer.valueOf(i)).putParams("size", Integer.valueOf(i2));
    }

    /* renamed from: a */
    public static Request<AudioEffectAddResult> createAudioEffect(String str, String str2, int i, long j, String str3, String str4, int i2, String str5, AudioEffectItemData audioEffectItemData) {
        return new PostMethodRequest(AudioEffectAddResult.class, "http://ae.hotchanson.com/ae/create/" + str).putPart("_id", str2).putPart("style", Integer.valueOf(i)).putPart("song_id", Long.valueOf(j)).putPart("song_name", str3).putPart("singer_name", str4).putPart("output", Integer.valueOf(i2)).putPart("device", str5).putPart("audio_effect", JSONUtils.toJson(audioEffectItemData));
    }

    /* renamed from: a */
    public static Request<AudioEffectAddResult> createAudioEffect(String str, String str2, int i, String str3, String str4, int i2, String str5, AudioEffectItemData audioEffectItemData) {
        return new PostMethodRequest(AudioEffectAddResult.class, "http://ae.hotchanson.com/ae/create/" + str, "eq").putPart("_id", str2).putPart("style", Integer.valueOf(i)).putPart("song_name", str3).putPart("singer_name", str4).putPart("output", Integer.valueOf(i2)).putPart("device", str5).putPart("audio_effect", JSONUtils.toJson(audioEffectItemData));
    }

    /* renamed from: a */
    public static Request<AudioEffectCommResult> pickAudioEffect(String str, String str2) {
        return new GetMethodRequest(AudioEffectCommResult.class, "http://ae.hotchanson.com/ae/pick/" + str + "/" + str2, "eq");
    }

    /* renamed from: b */
    public static Request<AudioEffectCommResult> bindAudioEffect(String str, String str2) {
        return new GetMethodRequest(AudioEffectCommResult.class, "http://ae.hotchanson.com/ae/bind/" + str + "/" + str2, "eq");
    }
}
