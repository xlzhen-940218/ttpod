package com.sds.android.ttpod.fragment.main.findsong;

import android.os.Bundle;
import com.sds.android.cloudapi.ttpod.data.IntroductionData;
import com.sds.android.cloudapi.ttpod.data.User;
import com.sds.android.cloudapi.ttpod.result.IntroductionResult;

import com.sds.android.sdk.lib.request.Extra;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.fragment.main.ResultHelper;
import com.sds.android.ttpod.fragment.main.findsong.singer.SceneRecommendFragment;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.MediaItemListResult;
import com.sds.android.ttpod.framework.support.SupportFactory;
import com.sds.android.ttpod.media.mediastore.MediaItem;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes.dex */
public class DailyRecommendFragment extends SceneRecommendFragment {
    private IntroductionData mIntroductionData;
    private long mIntroductionId;
    private MediaItemListResult mResult;

    public DailyRecommendFragment(long j) {
        this.mIntroductionId = j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.fragment.main.findsong.base.ImageHeaderMusicListFragment, com.sds.android.ttpod.framework.base.BaseFragment
    public void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        super.onLoadCommandMap(map);
        map.put(CommandID.UPDATE_DAILY_RECOMMEND, ReflectUtils.loadMethod(getClass(), "updateDailyRecommendResult", MediaItemListResult.class));
        map.put(CommandID.UPDATE_POPULAR_SONG_INTRODUCTION, ReflectUtils.loadMethod(getClass(), "updateDailyRecommendHeader", IntroductionResult.class));
    }

    public void updateDailyRecommendResult(MediaItemListResult mediaItemListResult) {
        this.mResult = mediaItemListResult;
        ResultHelper.handleILoadFinished(this, mediaItemListResult, new ResultHelper.ActionCallback<MediaItemListResult>() { // from class: com.sds.android.ttpod.fragment.main.findsong.DailyRecommendFragment.1
            @Override // com.sds.android.ttpod.fragment.main.ResultHelper.InterfaceC1510a
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void handleFindSongModuleResult(MediaItemListResult mediaItemListResult2) {
                DailyRecommendFragment.this.updateDailyRecommendList(mediaItemListResult2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDailyRecommendList(MediaItemListResult mediaItemListResult) {
        if (mediaItemListResult != null) {
            ArrayList<MediaItem> getDataList = mediaItemListResult.getDataList();
            Extra getExtra = mediaItemListResult.getExtra();
            int getAllPage = getExtra == null ? 1 : getExtra.getAllPage();
            this.mOnlineMediaListFragment.clearMediaList();
            if (getDetailHeader() != null) {
                getDetailHeader().performAction();
            }
            updateData(getDataList, Integer.valueOf(getAllPage));
            removeSecondLoadView();
            this.mOnlineMediaListFragment.showLastPageFooterText();
        }
    }

    public void updateDailyRecommendHeader(IntroductionResult introductionResult) {
        if (introductionResult == null || introductionResult.getData() == null || !introductionResult.isSuccess()) {
            PopupsUtils.updateContent((int) R.string.request_detail_fail);
            return;
        }
        this.mIntroductionData = introductionResult.getData().get(0);
        if (this.mIntroductionData != null) {
            getDetailHeader().updateContent(this.mIntroductionData.getDetail(), this.mIntroductionData.getPicUrl());
            this.mOnlineMediaListFragment.onThemeChanged();
            hideListFootLoadView();
            updatePlayStatus(SupportFactory.getInstance(BaseApplication.getApplication()).getPlayStatus());
            showSecondLoadView();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.fragment.main.findsong.base.ImageHeaderMusicListFragment
    public void requestDataList(int i) {
        super.requestDataList(i);
        CommandCenter.getInstance().execute(new Command(CommandID.GET_DAILY_RECOMMEND, Integer.valueOf(i)));
    }

    @Override // com.sds.android.ttpod.fragment.main.findsong.singer.SceneRecommendFragment
    protected Bundle buildForwardIntroductionArguments() {
        Bundle bundle = new Bundle();
        bundle.putString("name", onLoadTitleText());
        if (this.mIntroductionData != null) {
            bundle.putString(User.KEY_AVATAR, this.mIntroductionData.getPicUrl());
            bundle.putString("desc", this.mIntroductionData.getDetail());
        }
        return bundle;
    }

    @Override // com.sds.android.ttpod.framework.base.BaseFragment
    public void onLoadFinished() {
        super.onLoadFinished();
        updateDailyRecommendList(this.mResult);
        if (this.mIntroductionId != 0) {
            CommandCenter.getInstance().execute(new Command(CommandID.GET_POPULAR_SONG_INTRODUCTION, Long.valueOf(this.mIntroductionId)));
        }
    }


    @Override // com.sds.android.ttpod.fragment.main.findsong.base.ImageHeaderMusicListFragment
    protected String onLoadTitleText() {
        return this.mIntroductionData == null ? getString(R.string.daily_recommend_title) : this.mIntroductionData.getName();
    }


}
