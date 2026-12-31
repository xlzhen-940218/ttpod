package com.sds.android.ttpod.fragment.audioeffect;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.sds.android.cloudapi.ttpod.data.AudioEffectItem;
import com.sds.android.cloudapi.ttpod.result.AudioEffectAddResult;
import com.sds.android.cloudapi.ttpod.result.AudioEffectCommResult;
import com.sds.android.cloudapi.ttpod.result.AudioEffectItemResult;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.ThirdParty.update.VersionUpdateConst;
import com.sds.android.ttpod.activities.user.LoginActivity;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.component.p084a.EffectLevelItemHelper;
import com.sds.android.ttpod.component.p084a.EqualizerWaveViewHelper;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.component.p087d.p088a.RecommendsEffectHelpDialog;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.base.BaseFragment;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.core.audioeffect.AudioEffectCache;
import com.sds.android.ttpod.framework.modules.core.audioeffect.AudioEffectParam;
import com.sds.android.ttpod.framework.p106a.ImageCacheUtils;
import com.sds.android.ttpod.framework.p106a.Pager;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.storage.p133a.Cache;
import com.sds.android.ttpod.framework.support.SupportFactory;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.utils.EffectPickUtils;
import com.sds.android.ttpod.utils.ListViewUtils;
import com.sds.android.ttpod.widget.DataListFooterView;
import com.sds.android.ttpod.widget.StateView;
import com.sds.android.ttpod.widget.audioeffect.CircularProgress;
import com.sds.android.ttpod.widget.audioeffect.EqualizerAnimationWaveView;
import com.sds.android.ttpod.widget.audioeffect.RadialProgressWidget;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class RecommandAudioEffectFragment extends BaseFragment {
    private static final int DEFAULT_PAGE = 1;
    private static final int DELAY_UPDATE_LIST_TIME = 800;
    private static final int EFFECT_PICK_REPEAT = 20001;
    private static final int EFFECT_STATUS_USE_LOCAL = 4;
    private static final int EFFECT_STATUS_USE_UNINIT = 0;
    private static final int PAGE_SIZE = 20;
    private static final int START_PAGE = 1;
    private BaseAdapter mAdapter;
    private List<AudioEffectItem> mDatas;
    private DataListFooterView mFooterView;
    private ListView mListView;
    private View mRecommandAudioEffectRootView;
    private StateView mStateView;
    private Pager mPager = new Pager();
    private boolean mIsLoading = true;
    private long mContinuesTime = 0;
    private boolean mIsItemClicked = false;
    private HashMap<String, Boolean> mPickedHashMap = new HashMap<>();
    private AbsListView.OnScrollListener mOnScrollListener = new AbsListView.OnScrollListener() { // from class: com.sds.android.ttpod.fragment.audioeffect.RecommandAudioEffectFragment.1
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
            if (ListViewUtils.isNearBottom(i, i2, i3) && !RecommandAudioEffectFragment.this.mIsLoading) {
                if (RecommandAudioEffectFragment.this.mPager.getCurrentPage() >= RecommandAudioEffectFragment.this.mPager.getLastPage()) {
                    RecommandAudioEffectFragment.this.mFooterView.performAction2();
                    return;
                }
                RecommandAudioEffectFragment.this.mIsLoading = true;
                RecommandAudioEffectFragment.this.mFooterView.performAction4();
                RecommandAudioEffectFragment.this.requestRecommendsEffect(Integer.valueOf(RecommandAudioEffectFragment.this.mPager.getNextPage()));
                RecommandAudioEffectFragment.this.mPager.setCurrentPage(RecommandAudioEffectFragment.this.mPager.getNextPage());
            }
        }
    };
    private View.OnClickListener mOnClickListener = new View.OnClickListener() { // from class: com.sds.android.ttpod.fragment.audioeffect.RecommandAudioEffectFragment.2
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view.getId() == R.id.layout_play) {
                RecommandAudioEffectFragment.this.performPickClick(((Integer) view.getTag()).intValue());
            }
        }
    };
    private View.OnClickListener mListener = new View.OnClickListener() { // from class: com.sds.android.ttpod.fragment.audioeffect.RecommandAudioEffectFragment.3
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RecommandAudioEffectFragment.this.hit(((Integer) view.getTag()).intValue());
        }
    };

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (this.mRecommandAudioEffectRootView == null) {
            this.mRecommandAudioEffectRootView = layoutInflater.inflate(R.layout.activity_others_effect, viewGroup, false);
            initRecommandAudioEffectViews();
        }
        return this.mRecommandAudioEffectRootView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.framework.base.BaseFragment
    public void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        super.onLoadCommandMap(map);
        Class<?> cls = getClass();
        map.put(CommandID.UPDATE_QUERY_EFFECT, ReflectUtils.loadMethod(cls, "updateQueryEffect", AudioEffectItemResult.class));
        map.put(CommandID.UPDATE_PICK_EFFECT, ReflectUtils.loadMethod(cls, "updatePickEffect", AudioEffectCommResult.class, String.class));
        map.put(CommandID.UPDATE_SAVE_EFFECT_TO_NETWORK, ReflectUtils.loadMethod(cls, "updateSaveEffectToNetwork", AudioEffectAddResult.class));
        map.put(CommandID.UPDATE_MANUAL_SETTING_EFFECT, ReflectUtils.loadMethod(cls, "updateManualSettingEffect", new Class[0]));
        map.put(CommandID.UPDATE_AUDIO_EFFECT_INFO, ReflectUtils.loadMethod(cls, "updateAudioEffectList", new Class[0]));
    }

    public void updateAudioEffectList() {
        notifyUpdateRecommandList();
    }

    public void updateManualSettingEffect() {
        ((ListItemAdapter14) this.mAdapter).setStateValue41(-1);
        this.mAdapter.notifyDataSetChanged();
    }

    public void notifyUpdateRecommandList() {
        this.mIsItemClicked = false;
        if (this.mAdapter != null) {
            this.mAdapter.notifyDataSetChanged();
        }
    }

    @Override // com.sds.android.ttpod.framework.base.BaseFragment, android.support.v4.app.Fragment
    public void onPostViewCreated(View view, Bundle bundle) {
        super.onPostViewCreated(view, bundle);
        initData();
    }

    public void updateRecommandList() {
        if (this.mContinuesTime == 0) {
            this.mContinuesTime = System.currentTimeMillis();
            do {
            } while (System.currentTimeMillis() - this.mContinuesTime < 800);
            this.mContinuesTime = 0L;
            initData();
        }
    }

    @Override // com.sds.android.ttpod.framework.base.BaseFragment
    public void onBackPressed() {
        super.onBackPressed();
    }

    public void updateSaveEffectToNetwork(AudioEffectAddResult audioEffectAddResult) {
        if (audioEffectAddResult.getCode() == 1) {
            initData();
        }
    }

    public void updateQueryEffect(AudioEffectItemResult audioEffectItemResult) {
        this.mIsItemClicked = false;
        if (audioEffectItemResult.getCode() == 1) {
            int allPage = audioEffectItemResult.getAllPage();
            List<AudioEffectItem> effectList = audioEffectItemResult.getEffectList();
            if (effectList.size() == 0) {
                this.mStateView.setState(StateView.ResultStatus.NO_DATA);
                this.mListView.setVisibility(View.INVISIBLE);
            } else {
                this.mListView.setVisibility(View.VISIBLE);
                this.mPager.setTotalPages(allPage);
                if (this.mPager.getCurrentPage() > 1) {
                    this.mDatas.addAll(effectList);
                    this.mFooterView.performAction2();
                } else {
                    this.mPickedHashMap.clear();
                    this.mDatas = effectList;
                }
                this.mAdapter.notifyDataSetChanged();
                this.mStateView.setState(StateView.ResultStatus.SUCCESS);
            }
        } else {
            PopupsUtils.showPopup2(getString(R.string.string_effect_net_error));
            if (this.mDatas == null || this.mDatas.size() == 0) {
                this.mStateView.setState(StateView.ResultStatus.FAILED);
            }
        }
        this.mIsLoading = false;
    }

    public void updatePickEffect(AudioEffectCommResult audioEffectCommResult, String str) {
        if (audioEffectCommResult.getCode() == 1) {
            EffectPickUtils.showPickAnimation();
            PopupsUtils.showPopup2(getString(R.string.string_effect_Liked));
            int i = 0;
            while (true) {
                int i2 = i;
                if (i2 >= this.mDatas.size()) {
                    break;
                }
                AudioEffectItem audioEffectItem = this.mDatas.get(i2);
                if (audioEffectItem.getID() == null || !audioEffectItem.getID().equals(str)) {
                    i = i2 + 1;
                } else {
                    audioEffectItem.setPickCount(audioEffectItem.getPickCount() + 1);
                    break;
                }
            }
            this.mAdapter.notifyDataSetChanged();
        } else if (audioEffectCommResult.getCode() == 20001) {
            PopupsUtils.showPopup2("已经点过赞了.");
        } else {
            PopupsUtils.showPopup2(getString(R.string.string_effect_unliked));
        }
    }

    private void initData() {
        this.mIsItemClicked = false;
        if (this.mDatas != null) {
            this.mDatas.clear();
            this.mListView.setAdapter((ListAdapter) this.mAdapter);
            this.mPager.setCurrentPage(1);
            this.mIsLoading = true;
            ((ListItemAdapter14) this.mAdapter).setStateValue41(-1);
            this.mAdapter.notifyDataSetChanged();
        }
        this.mStateView.setState(StateView.ResultStatus.LOADING);
        requestRecommendsEffect(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestRecommendsEffect(Integer num) {
        requestRecommendsEffect(num, 20);
    }

    private void requestRecommendsEffect(Integer num, Integer num2) {
        MediaItem m3225N = Cache.getInstance().getCurrentPlayMediaItem();
        if (!m3225N.isNull()) {
            CommandCenter.getInstance().postInvokeResult(new Command(CommandID.QUERY_EFFECT, m3225N, num, num2));
        } else {
            this.mStateView.setState(StateView.ResultStatus.NO_DATA);
        }
    }

    private void performActionItemHelpClick() {
        new RecommendsEffectHelpDialog(getActivity()).show();
    }

    private void initRecommandAudioEffectViews() {
        this.mStateView = (StateView) this.mRecommandAudioEffectRootView.findViewById(R.id.stateview_recommends_effect);
        this.mListView = (ListView) this.mRecommandAudioEffectRootView.findViewById(R.id.listview_others_effect);
        this.mListView.setFooterDividersEnabled(false);
        this.mListView.setBackgroundColor(Color.parseColor("#1d1f1f"));
        this.mFooterView = new DataListFooterView(getActivity());
        this.mFooterView.setBackgroundResource(R.color.effect_dialog_background);
        this.mFooterView.setTextColor(Color.parseColor("#4f5051"));
        this.mListView.addFooterView(this.mFooterView);
        this.mAdapter = new ListItemAdapter14();
        this.mListView.setAdapter((ListAdapter) this.mAdapter);
        this.mListView.setOnScrollListener(this.mOnScrollListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hit(int i) {
        int headerViewsCount = i + this.mListView.getHeaderViewsCount();
        this.mIsItemClicked = true;
        ((ListItemAdapter14) this.mAdapter).setStateValue41(i);
        this.mAdapter.notifyDataSetChanged();
        performPlayClick(headerViewsCount, true);
        performSaveClick(i);
        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.SET_LOCAL_AUDIO_EFFECT, false));
        //AudioEffectStatistic.m5269c();
        //SUserUtils.m4953a("PAGE_CLICK", SAction.ACTION_EFFECT_APPLY, SPage.PAGE_AUDIO_CLOUD_EFFECT, SPage.PAGE_NONE);
    }

    @Override // com.sds.android.ttpod.framework.base.BaseFragment, com.sds.android.ttpod.framework.modules.theme.ThemeManager.OnThemeLoadedListener
    public void onThemeLoaded() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.sds.android.ttpod.fragment.audioeffect.RecommandAudioEffectFragment$a */
    /* loaded from: classes.dex */
    public class ListItemAdapter14 extends BaseAdapter {

        /* renamed from: b */
        private int stateValue41;

        private ListItemAdapter14() {
            this.stateValue41 = -1;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            if (RecommandAudioEffectFragment.this.mDatas == null) {
                return 0;
            }
            return RecommandAudioEffectFragment.this.mDatas.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return null;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return 0L;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = View.inflate(RecommandAudioEffectFragment.this.getActivity(), R.layout.effect_recommend_item_new, null);
                view.setTag(new ViewHolder12(view));
            }
            ViewHolder12 c1412b = (ViewHolder12) view.getTag();
            AudioEffectItem audioEffectItem = (AudioEffectItem) RecommandAudioEffectFragment.this.mDatas.get(i);
            ImageCacheUtils.displayImage(c1412b.imageviewAvatar, audioEffectItem.getPic(), DisplayUtils.dp2px(40), DisplayUtils.dp2px(40), (int) R.drawable.img_avatar_default);
            c1412b.textviewNickname.setText(audioEffectItem.getNickName());
            c1412b.imageviewLevel.setImageResource(EffectLevelItemHelper.getEffectLevelItem(audioEffectItem.getTotal()).getStateValue());
            c1412b.textviewPickcount.setText(audioEffectItem.getPickCount() + "");
            if (!RecommandAudioEffectFragment.this.mIsItemClicked) {
                AudioEffectParam getAudioEffectParam = SupportFactory.getInstance(BaseApplication.getApplication()).getAudioEffectParam();
                if (getAudioEffectParam != null && StringUtils.equals(audioEffectItem.getID(), getAudioEffectParam.getEffectId()) && getAudioEffectParam.getStyle() != 0 && getAudioEffectParam.getStyle() != 4) {
                    this.stateValue41 = i;
                } else {
                    this.stateValue41 = -1;
                }
            }
            c1412b.rotatebuttonBassBoost2.setValue(RadialProgressWidget.computeValue2(audioEffectItem.getDataBass()));
            c1412b.rotatebuttonTrebleBoost2.setValue(RadialProgressWidget.computeValue2(audioEffectItem.getDataTreble()));
            c1412b.rotatebuttonSurround2.setValue(RadialProgressWidget.computeValue2(audioEffectItem.getDataVirtualizer()));
            c1412b.layoutPlay.setOnClickListener(RecommandAudioEffectFragment.this.mOnClickListener);
            c1412b.layoutPlay.setTag(Integer.valueOf(i));
            EqualizerWaveViewHelper.handleEqualizerAnimationWaveView(c1412b.waveviewEffectEqualizerEqu2, audioEffectItem.getDataEqualizer());
            c1412b.rootHit.setSelected(i == this.stateValue41);
            c1412b.recommandLeft.setTag(Integer.valueOf(i));
            c1412b.recommandMiddle.setTag(Integer.valueOf(i));
            return view;
        }

        /* renamed from: a */
        public void setStateValue41(int i) {
            this.stateValue41 = i;
        }
    }

    private void performPlayClick(int i, boolean z) {
        int getDataPosition = ListViewUtils.getDataPosition(this.mListView.getHeaderViewsCount(), i, this.mAdapter.getCount());
        if (getDataPosition != -1) {
            CommandCenter.getInstance().postInvokeResult(new Command(CommandID.SET_CLOUD_AUDIO_EFFECT, this.mDatas.get(getDataPosition), Boolean.valueOf(z)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void performPickClick(int i) {
        if (Preferences.getUserInfo() == null) {
            PopupsUtils.showPopup2(getString(R.string.string_effect_unlogin));
            startActivity(new Intent(getActivity(), LoginActivity.class));
            return;
        }
        AudioEffectItem audioEffectItem = this.mDatas.get(i);
        if (Boolean.TRUE.equals(this.mPickedHashMap.get(audioEffectItem.getID()))) {
            PopupsUtils.showPopup2(getString(R.string.string_effect_already_liked));
        } else {
            EffectPickUtils.pickEffect(audioEffectItem.getID());
            this.mPickedHashMap.put(audioEffectItem.getID(), true);
        }
        //AudioEffectStatistic.m5270b();
        //SUserUtils.m4953a("PAGE_CLICK", SAction.ACTION_EFFECT_LIKE, SPage.PAGE_AUDIO_CLOUD_EFFECT, SPage.PAGE_NONE);
    }

    private Boolean isPickedEffect(String str) {
        return (Boolean) CommandCenter.getInstance().syncExecute(new Command(CommandID.IS_PICKED_EFFECT, str), Boolean.class);
    }

    private void performSaveClick(int i) {
        AudioEffectItem audioEffectItem = this.mDatas.get(i);
        saveCloudAudioEffect(audioEffectItem);
        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.BIND_EFFECT, audioEffectItem.getID()));
        if (!Preferences.isCloudAudioEffectEnabled()) {
            Preferences.setCloudAudioEffectEnabled(true);
        }
        PopupsUtils.showPopup2(getString(R.string.cloud_effect_use_sucess));
    }

    private void saveCloudAudioEffect(AudioEffectItem audioEffectItem) {
        MediaItem m3225N = Cache.getInstance().getCurrentPlayMediaItem();
        String title = m3225N.getTitle();
        String artist = m3225N.getArtist();
        Long songID = m3225N.getSongID();
        AudioEffectCache audioEffectCache = new AudioEffectCache();
        audioEffectCache.setEffectId(audioEffectItem.getID());
        audioEffectCache.setSongId(songID);
        audioEffectCache.setSongName(artist);
        audioEffectCache.setSingerName(title);
        audioEffectCache.setStyle(audioEffectItem.getStyle());
        audioEffectCache.setOutput(audioEffectItem.getOutput());
        audioEffectCache.setDevice(audioEffectItem.getDevice());
        audioEffectCache.setPickCount(audioEffectItem.getTotal());
        audioEffectCache.setUserId(audioEffectItem.getPickCount());
        audioEffectCache.setNickName(audioEffectItem.getNickName());
        audioEffectCache.setUserPic(audioEffectItem.getPic());
        audioEffectCache.setCreateTime(audioEffectItem.getUserId());
        audioEffectCache.setBass(audioEffectItem.getDataBass());
        audioEffectCache.setTreble(audioEffectItem.getDataTreble());
        audioEffectCache.setVirtualizer(audioEffectItem.getDataVirtualizer());
        audioEffectCache.setReverb(audioEffectItem.getDataReverb());
        audioEffectCache.setChannelBalance(audioEffectItem.getDataBalance());
        audioEffectCache.setBoostLimit(audioEffectItem.getDataIsLimit());
        audioEffectCache.setEqualizerData(audioEffectItem.getDataEqualizer());
        audioEffectCache.setUpdateTime(System.currentTimeMillis());
        if (!StringUtils.isEmpty(m3225N.getLocalDataSource())) {
            audioEffectCache.setFilePath(m3225N.getLocalDataSource());
        }
        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.SAVE_EFFECT_TO_LOCAL, m3225N, audioEffectCache));
    }

    private String getCurrentTime() {
        return new SimpleDateFormat("yyyy-MM-dd hh:mm:ss").format(new Date(System.currentTimeMillis()));
    }

    /* renamed from: com.sds.android.ttpod.fragment.audioeffect.RecommandAudioEffectFragment$b */
    /* loaded from: classes.dex */
    private class ViewHolder12 {

        /* renamed from: b */
        private ImageView imageviewAvatar;

        /* renamed from: c */
        private TextView textviewNickname;

        /* renamed from: d */
        private ImageView imageviewLevel;

        /* renamed from: e */
        private TextView textviewPickcount;

        /* renamed from: f */
        private View layoutPlay;

        /* renamed from: g */
        private EqualizerAnimationWaveView waveviewEffectEqualizerEqu2;

        /* renamed from: h */
        private CircularProgress rotatebuttonBassBoost2;

        /* renamed from: i */
        private CircularProgress rotatebuttonTrebleBoost2;

        /* renamed from: j */
        private CircularProgress rotatebuttonSurround2;

        /* renamed from: k */
        private RelativeLayout rootHit;

        /* renamed from: l */
        private RelativeLayout recommandLeft;

        /* renamed from: m */
        private RelativeLayout recommandMiddle;

        public ViewHolder12(View view) {
            this.imageviewAvatar = (ImageView) view.findViewById(R.id.imageview_avatar);
            this.textviewNickname = (TextView) view.findViewById(R.id.textview_nickname);
            this.imageviewLevel = (ImageView) view.findViewById(R.id.imageview_level);
            this.textviewPickcount = (TextView) view.findViewById(R.id.textview_pickcount);
            this.layoutPlay = view.findViewById(R.id.layout_play);
            this.waveviewEffectEqualizerEqu2 = (EqualizerAnimationWaveView) view.findViewById(R.id.waveview_effect_equalizer_equ);
            this.rotatebuttonBassBoost2 = (CircularProgress) view.findViewById(R.id.rotatebutton_bass_boost);
            this.rotatebuttonBassBoost2.setPaintText(VersionUpdateConst.KEY_BAIDU_UPDATE_CATEGORY);
            this.rotatebuttonTrebleBoost2 = (CircularProgress) view.findViewById(R.id.rotatebutton_treble_boost);
            this.rotatebuttonTrebleBoost2.setPaintText("T");
            this.rotatebuttonSurround2 = (CircularProgress) view.findViewById(R.id.rotatebutton_surround);
            this.rotatebuttonSurround2.setPaintText("S");
            this.recommandLeft = (RelativeLayout) view.findViewById(R.id.recommand_left);
            this.recommandMiddle = (RelativeLayout) view.findViewById(R.id.recommand_middle);
            this.recommandLeft.setOnClickListener(RecommandAudioEffectFragment.this.mListener);
            this.recommandMiddle.setOnClickListener(RecommandAudioEffectFragment.this.mListener);
            this.rootHit = (RelativeLayout) view.findViewById(R.id.root_hit);
        }
    }
}
