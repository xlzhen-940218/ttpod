package com.sds.android.ttpod.component.p091g.p093b;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.component.p091g.p092a.EventHandler;
import com.sds.android.ttpod.component.p091g.p093b.p094a.BasePlayerViewController;
import com.sds.android.ttpod.component.p091g.p093b.p094a.ViewEventController;
import com.sds.android.ttpod.component.p091g.p093b.p095b.LyricColorPanel;
import com.sds.android.ttpod.component.p091g.p093b.p095b.LyricFontPanel;
import com.sds.android.ttpod.component.p091g.p093b.p095b.LyricToolMenu;
import com.sds.android.ttpod.framework.modules.skin.SkinCache;
import com.sds.android.ttpod.framework.modules.skin.SkinLayoutParams;
import com.sds.android.ttpod.framework.modules.skin.serialskin.SComponent;
import com.sds.android.ttpod.framework.modules.skin.serialskin.SEvent;
import com.sds.android.ttpod.framework.modules.skin.serialskin.SPanel;
import com.sds.android.ttpod.framework.modules.skin.serialskin.SPlayerView;
import com.sds.android.ttpod.framework.modules.skin.p130c.SkinEventHandler;
import com.sds.android.ttpod.framework.modules.skin.lyric.Lyric;
import com.sds.android.ttpod.framework.modules.skin.view.Icon;
import com.sds.android.ttpod.framework.modules.skin.view.LyricView;
import com.sds.android.ttpod.framework.modules.skin.view.MultiScreenLayout;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.support.p134a.PlayMode;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.player.PlayStatus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: com.sds.android.ttpod.component.g.b.e */
/* loaded from: classes.dex */
public class PlayerPortraitViewController extends BasePlayerViewController implements LyricColorPanel.LyricColorCallback, LyricFontPanel.LyricFontPanelCallback, LyricToolMenu.Callback, MultiScreenLayout.ScreenChangeListener {

    /* renamed from: Y */
    private ArrayList<Icon> icons;

    /* renamed from: Z */
    private int lastDisplayPanelId;

    /* renamed from: a */
    private ArrayList<ViewEventController> viewEventControllers;

    /* renamed from: aa */
    private ViewEventController currentViewEventController;

    /* renamed from: ab */
    private MultiScreenLayout multiScreenLayout;

    /* renamed from: ac */
    private boolean isEnabled;

    /* renamed from: ad */
    private LyricToolMenu lyricToolMenu;

    /* renamed from: ae */
    private LyricColorPanel lyricColorPanel;

    /* renamed from: af */
    private LyricFontPanel lyricFontPanel;

    /* renamed from: b */
    private SparseIntArray controllerNameArray;

    public PlayerPortraitViewController(Context context, SkinCache skinCache) {
        super(context, "Player");
        this.viewEventControllers = new ArrayList<>(4);
        this.controllerNameArray = new SparseIntArray(4);
        this.icons = new ArrayList<>(4);
        this.lastDisplayPanelId = 0;
        this.isEnabled = true;
        handleContext(context, skinCache);
        setPlayLastDisplayPanelId(Preferences.getPlayLastDisplayPanelId());
        this.lyricToolMenu = new LyricToolMenu(context, applyDimension(60), -1);
        this.lyricToolMenu.setCallback(this);
        this.lyricToolMenu.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.sds.android.ttpod.component.g.b.e.1
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                if (PlayerPortraitViewController.this.getCurrentLyricView() != null) {
                    PlayerPortraitViewController.this.performAction6();
                }
            }
        });
        int m6418k = this.context.getResources().getDisplayMetrics().widthPixels - applyDimension(60);
        this.lyricColorPanel = new LyricColorPanel(context, m6418k, -2);
        this.lyricColorPanel.setLyricColorCallback(this);
        this.lyricFontPanel = new LyricFontPanel(context, m6418k, applyDimension(72));
        this.lyricFontPanel.setLyricFontPanelCallback(this);
    }

    /* renamed from: j */
    private void showActionPopup(int i) {
        PopupsUtils.showPopup2(this.context.getString(i > 0 ? R.string.lyric_delay : R.string.lyric_forward) + Math.abs(i / 1000.0f) + this.context.getString(R.string.second));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L */
    public void performAction6() {
        int getTimeOffset;
        LyricView currentLyricView = getCurrentLyricView();
        if (currentLyricView != null && (getTimeOffset = currentLyricView.getTimeOffset()) != 0) {
            updateContent12(getTimeOffset);
            currentLyricView.saveLyricFile(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M */
    public LyricView getCurrentLyricView() {
        LyricView currentLyricView = this.currentViewEventController != null ? this.currentViewEventController.getLyricShowView() : null;
        return currentLyricView != null ? currentLyricView : this.lyricShowView;
    }

    /* renamed from: k */
    private int applyDimension(int number) {
        return (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, number, this.context.getResources().getDisplayMetrics());
    }

    /* renamed from: a */
    private void handleContext(Context context, SkinCache skinCache) {
        ViewEventController mainPanelViewController;
        if (skinCache == null || skinCache.getSerializableSkin() == null) {
            throw new IllegalArgumentException("illegal SkinCache");
        }
        skinCache.isValidSkin();
        SPlayerView m3852a = skinCache.getSerializableSkin().getPlayerViewByTransForm(0);
        long currentTimeMillis = System.currentTimeMillis();
        LogUtils.debug("PlayerPortraitViewController", "create player views.");
        if (m3852a != null) {
            MultiScreenLayout multiScreenLayout = (MultiScreenLayout) m3852a.buildView(context, skinCache);
            multiScreenLayout.setDrawingCacheBackgroundColor(0xff000000);
            setIsEnabled2(m3852a.getFullScreen());
            SPanel[] c = m3852a.getSkinViews();
            if (c != null) {
                ViewEventController[] viewEventControllerArr = new ViewEventController[4];
                for (SPanel sPanel : c) {
                    String mo3794a = sPanel.getId();
                    if (ThemeElement.PANEL_COMMON.equals(mo3794a)) {
                        mainPanelViewController = this;
                    } else if ("Main".equals(mo3794a)) {
                        MainPanelViewController mainPanelViewController2 = new MainPanelViewController(context, mo3794a);
                        viewEventControllerArr[2] = mainPanelViewController2;
                        mainPanelViewController = mainPanelViewController2;
                    } else if ("Visual".equals(mo3794a)) {
                        VisualizerPanelViewController visualizerPanelViewController = new VisualizerPanelViewController(context, mo3794a);
                        viewEventControllerArr[0] = visualizerPanelViewController;
                        mainPanelViewController = visualizerPanelViewController;
                    } else if ("Lyric".equals(mo3794a)) {
                        LyricPanelViewController lyricPanelViewController = new LyricPanelViewController(context, mo3794a);
                        viewEventControllerArr[3] = lyricPanelViewController;
                        mainPanelViewController = lyricPanelViewController;
                    } else if (!"Playing".equals(mo3794a)) {
                        mainPanelViewController = null;
                    } else {
                        PlayingPanelViewController playingPanelViewController = new PlayingPanelViewController(context, mo3794a);
                        viewEventControllerArr[1] = playingPanelViewController;
                        mainPanelViewController = playingPanelViewController;
                    }
                    if (mainPanelViewController != null) {
                        SComponent[] getComponents = sPanel.getComponents();
                        if (getComponents != null) {
                            for (SComponent sComponent : getComponents) {
                                View buildView = sComponent.buildView(context, skinCache);
                                if (buildView != null) {
                                    mainPanelViewController.handleView4(buildView);
                                }
                            }
                        }
                        SEvent[] getEvents = sPanel.getEvents();
                        if (getEvents != null) {
                            EventHandler eventHandler = new EventHandler(Looper.myLooper());
                            for (SEvent sEvent : getEvents) {
                                mainPanelViewController.handleStringArray(sEvent.getTriggers(), eventHandler.getEventExecutor(sEvent));
                            }
                        }
                    }
                }
                for (ViewEventController viewEventController : viewEventControllerArr) {
                    if (viewEventController != null) {
                        handleViewEventController(viewEventController);
                    }
                }
                handleMultiScreenLayout(multiScreenLayout, false);
                LogUtils.debug("PlayerPortraitViewController", "player views created. cost : " + (System.currentTimeMillis() - currentTimeMillis) + " ms");
            }
        }
        skinCache.handleClose();
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: a */
    public void handleSkinEventHandler(SkinEventHandler skinEventHandler) {
        super.handleSkinEventHandler(skinEventHandler);
        Iterator<ViewEventController> it = this.viewEventControllers.iterator();
        while (it.hasNext()) {
            it.next().handleSkinEventHandler(skinEventHandler);
        }
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: a_ */
    public void updateContent12(int i) {
        Iterator<ViewEventController> it = this.viewEventControllers.iterator();
        while (it.hasNext()) {
            it.next().updateContent12(i);
        }
        super.updateContent12(i);
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewEventController, com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: b */
    public void initSetView(View view) {
        Object tag;
        super.initSetView(view);
        if ((view instanceof Icon) && (tag = view.getTag()) != null) {
            if ("MainIcon".equals(tag)) {
                view.setTag(R.id.tag_event_on_click, "Main");
            } else if ("LyricIcon".equals(tag)) {
                view.setTag(R.id.tag_event_on_click, "Lyric");
            } else if ("VisualIcon".equals(tag)) {
                view.setTag(R.id.tag_event_on_click, "Visual");
            } else if ("PlayingIcon".equals(tag)) {
                view.setTag(R.id.tag_event_on_click, "Playing");
            } else if (!"NavigationIcon".equals(tag)) {
                return;
            }
            view.setTag("NavigationIcon");
            setRepeatListener(view, true);
            this.icons.add((Icon) view);
        }
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.BasePlayerViewController, com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: b */
    public void savePreferenceValue() {
        super.savePreferenceValue();
        if (this.multiScreenLayout != null) {
            Preferences.setPlayerLastDisplayPanel(getLastDisplayPanelId());
            this.multiScreenLayout.setScreenChangeListener(null);
            this.multiScreenLayout.removeAllViews();
            this.multiScreenLayout.setMaxScreen(1);
        }
        Iterator<ViewEventController> it = this.viewEventControllers.iterator();
        while (it.hasNext()) {
            it.next().savePreferenceValue();
        }
        this.viewEventControllers.clear();
        this.controllerNameArray.clear();
        this.icons.clear();
        this.lyricToolMenu.dismiss();
        this.lyricColorPanel.dismiss();
        this.lyricFontPanel.dismiss();
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.BasePlayerViewController
    /* renamed from: c */
    public void showActionPopup2() {
        PopupsUtils.dismissPopup2(this.lyricToolMenu);
        PopupsUtils.dismissPopup2(this.lyricColorPanel);
        PopupsUtils.dismissPopup2(this.lyricFontPanel);
    }

    /* renamed from: a */
    public void handleViewEventController(ViewEventController viewEventController) {
        updateContent2(this.viewEventControllers.size(), viewEventController);
    }

    /* renamed from: a */
    public void updateContent2(int i, ViewEventController viewEventController) {
        this.viewEventControllers.add(i, viewEventController);
        String E = viewEventController == null ? null : viewEventController.getControllerName();
        if (E != null) {
            this.controllerNameArray.put(E.hashCode(), i);
        }
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: a */
    public View getViewValue(String str) {
        if (!TextUtils.isEmpty(str)) {
            int lastIndexOf = str.lastIndexOf(46);
            if (lastIndexOf > 0) {
                String substring = str.substring(0, lastIndexOf);
                String substring2 = str.substring(lastIndexOf + 1);
                if (ThemeElement.PANEL_COMMON.equals(substring)) {
                    return super.getViewValue(substring2);
                }
                Iterator<ViewEventController> it = this.viewEventControllers.iterator();
                while (it.hasNext()) {
                    ViewEventController next = it.next();
                    if (substring.equals(next.getControllerName())) {
                        return next.getViewValue(substring2);
                    }
                }
            } else {
                return super.getViewValue(str);
            }
        }
        return null;
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewEventController
    /* renamed from: b */
    public void updateContent10(String str) {
        if (!TextUtils.isEmpty(str) && this.viewEventControllers != null) {
            int lastIndexOf = str.lastIndexOf(46);
            if (lastIndexOf > 0) {
                String substring = str.substring(0, lastIndexOf);
                String substring2 = str.substring(lastIndexOf + 1);
                if (ThemeElement.PANEL_COMMON.equals(substring)) {
                    super.updateContent10(substring2);
                    return;
                }
                Iterator<ViewEventController> it = this.viewEventControllers.iterator();
                while (it.hasNext()) {
                    ViewEventController next = it.next();
                    if (substring.equals(next.getControllerName())) {
                        next.updateContent10(substring2);
                        return;
                    }
                }
                return;
            }
            super.updateContent10(str);
        }
    }

    /* renamed from: d */
    public void performAction3() {
    }

    /* renamed from: g */
    public int getLastDisplayPanelId() {
        return this.lastDisplayPanelId;
    }

    /* renamed from: b */
    public void setPlayLastDisplayPanelId(int id) {
        if (this.multiScreenLayout != null && id >= 0 && id < this.multiScreenLayout.getChildCount()) {
            setLastDisplayPanelId(id);
            this.multiScreenLayout.setCurrentScreen(id);
        }
    }

    /* renamed from: l */
    private void setLastDisplayPanelId(int id) {
        this.lastDisplayPanelId = id;
        this.currentViewEventController = getCurrentViewEventController(id);
        performAction4();
        performAction5();
    }

    /* renamed from: N */
    private void performAction5() {
        String E = this.currentViewEventController == null ? null : this.currentViewEventController.getControllerName();
        if ("Visual".equals(E)) {
            //LocalStatistic.m5134aT();
        } else if ("Lyric".equals(E)) {
            //LocalStatistic.m5133aU();
        }
    }

    /* renamed from: O */
    private void performAction4() {
        String E = this.currentViewEventController == null ? null : this.currentViewEventController.getControllerName();
        Iterator<Icon> it = this.icons.iterator();
        while (it.hasNext()) {
            Icon next = it.next();
            boolean equals = TextUtils.equals(E, String.valueOf(next.getTag(R.id.tag_event_on_click)));
            next.setState(equals ? 1 : 0);
            next.setEnabled(!equals);
        }
    }

    /* renamed from: c */
    public ViewEventController getCurrentViewEventController(int i) {
        int size = this.viewEventControllers.size();
        if (this.isEnabled) {
            if (i < 0) {
                i = size - 1;
            } else if (i >= size) {
                i = 0;
            }
        }
        if (i < 0 || i >= size) {
            return null;
        }
        return this.viewEventControllers.get(i);
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: a */
    public void updateContent14(long playingTime, float progress) {
        if (this.viewEventControllers != null) {
            Iterator<ViewEventController> it = this.viewEventControllers.iterator();
            while (it.hasNext()) {
                it.next().updateContent14(playingTime, progress);
            }
        }
        super.updateContent14(playingTime, progress);
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewEventController, com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: a */
    public void onMetaChange(MediaItem mediaItem) {
        super.onMetaChange(mediaItem);
        Iterator<ViewEventController> it = this.viewEventControllers.iterator();
        while (it.hasNext()) {
            it.next().onMetaChange(mediaItem);
        }
        if (this.lyricToolMenu.isShowing()) {
            this.lyricToolMenu.dismiss();
        }
        if (this.lyricFontPanel.isShowing()) {
            this.lyricFontPanel.dismiss();
        }
        if (this.lyricColorPanel.isShowing()) {
            this.lyricColorPanel.dismiss();
        }
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: a */
    public void savePreferenceValue2(MediaItem mediaItem, Bitmap bitmap, Lyric lyric) {
        Iterator<ViewEventController> it = this.viewEventControllers.iterator();
        while (it.hasNext()) {
            it.next().savePreferenceValue2(mediaItem, bitmap, lyric);
        }
        super.savePreferenceValue2(mediaItem, bitmap, lyric);
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: d */
    public void updateContent9(int i) {
        Iterator<ViewEventController> it = this.viewEventControllers.iterator();
        while (it.hasNext()) {
            it.next().updateContent9(i);
        }
        super.updateContent9(i);
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewEventController, com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: a */
    public void handlePlayStatus2(PlayStatus playStatus) {
        Iterator<ViewEventController> it = this.viewEventControllers.iterator();
        while (it.hasNext()) {
            it.next().handlePlayStatus2(playStatus);
        }
        super.handlePlayStatus2(playStatus);
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: a */
    public void updateContent13(boolean z) {
        super.updateContent13(z);
        Iterator<ViewEventController> it = this.viewEventControllers.iterator();
        while (it.hasNext()) {
            it.next().updateContent13(z);
        }
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: h */
    public void performAction22() {
        Iterator<ViewEventController> it = this.viewEventControllers.iterator();
        while (it.hasNext()) {
            it.next().performAction22();
        }
        super.performAction22();
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: i */
    public void performAction21() {
        Iterator<ViewEventController> it = this.viewEventControllers.iterator();
        while (it.hasNext()) {
            it.next().performAction21();
        }
        super.performAction21();
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: j */
    public void performAction20() {
        Iterator<ViewEventController> it = this.viewEventControllers.iterator();
        while (it.hasNext()) {
            it.next().performAction20();
        }
        super.performAction20();
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: k */
    public void performAction19() {
        Iterator<ViewEventController> it = this.viewEventControllers.iterator();
        while (it.hasNext()) {
            it.next().performAction19();
        }
        super.performAction19();
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: l */
    public void performAction18() {
        Iterator<ViewEventController> it = this.viewEventControllers.iterator();
        while (it.hasNext()) {
            it.next().performAction18();
        }
        super.performAction18();
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: m */
    public void performAction17() {
        Iterator<ViewEventController> it = this.viewEventControllers.iterator();
        while (it.hasNext()) {
            it.next().performAction17();
        }
        super.performAction17();
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewEventController, com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: a */
    public void handleLyric2(Lyric lyric) {
        Iterator<ViewEventController> it = this.viewEventControllers.iterator();
        while (it.hasNext()) {
            it.next().handleLyric2(lyric);
        }
        super.handleLyric2(lyric);
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewEventController, com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: a */
    public void handleBitmap4(Bitmap bitmap) {
        Iterator<ViewEventController> it = this.viewEventControllers.iterator();
        while (it.hasNext()) {
            it.next().handleBitmap4(bitmap);
        }
        super.handleBitmap4(bitmap);
        handleBitmap(bitmap);
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: b */
    public void handleBitmap3(Bitmap bitmap) {
        Iterator<ViewEventController> it = this.viewEventControllers.iterator();
        while (it.hasNext()) {
            it.next().handleBitmap3(bitmap);
        }
        super.handleBitmap3(bitmap);
        handleBitmap(bitmap);
    }

    /* renamed from: c */
    private void handleBitmap(Bitmap bitmap) {
        if (this.multiScreenLayout != null) {
            this.multiScreenLayout.setSecondBackgroundBitmap(bitmap);
        }
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: n */
    public void performAction16() {
        Iterator<ViewEventController> it = this.viewEventControllers.iterator();
        while (it.hasNext()) {
            it.next().performAction16();
        }
        super.performAction16();
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: o */
    public void performAction15() {
        Iterator<ViewEventController> it = this.viewEventControllers.iterator();
        while (it.hasNext()) {
            it.next().performAction15();
        }
        super.performAction15();
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: p */
    public void performAction14() {
        Iterator<ViewEventController> it = this.viewEventControllers.iterator();
        while (it.hasNext()) {
            it.next().performAction14();
        }
        super.performAction14();
    }

    /* renamed from: a */
    private void handleMultiScreenLayout(MultiScreenLayout multiScreenLayout, boolean z) {
        if (multiScreenLayout != null) {
            if (multiScreenLayout != this.multiScreenLayout || z) {
                handleViewList(getViews(), multiScreenLayout, -1);
                multiScreenLayout.setMaxScreen(this.viewEventControllers.size());
                Iterator<ViewEventController> it = this.viewEventControllers.iterator();
                int i = 0;
                while (it.hasNext()) {
                    ViewEventController next = it.next();
                    next.performAction8();
                    int i2 = i + 1;
                    handleViewList(next.getViews(), multiScreenLayout, i);
                    next.performAction13();
                    if (next instanceof PanelViewController) {
                        ((PanelViewController) next).setPlayerPortraitViewController(this);
                        if (next instanceof VisualizerPanelViewController) {
                            this.lineVisualization = next.getVisualizationView();
                        }
                    }
                    i = i2;
                }
                this.multiScreenLayout = multiScreenLayout;
                setRepeatListener((View) this.multiScreenLayout, true);
                performAction8();
                performAction13();
                this.multiScreenLayout.setScreenChangeListener(this);
                this.multiScreenLayout.setLayoutParams(new ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
            }
        }
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewEventController, com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: a */
    public void handleView6(View view) {
        Object tag;
        int i;
        if ("NavigationIcon".equals(view.getTag()) && (tag = view.getTag(R.id.tag_event_on_click)) != null
                && (i = this.controllerNameArray.get(tag.hashCode(), -1)) >= 0) {
            setPlayLastDisplayPanelId(i);
        } else if ((view == this.multiScreenLayout || view == this.albumCoverAnimTransView) && this.currentViewEventController != null) {
            this.currentViewEventController.handleView6(view);
        } else {
            super.handleView6(view);
        }
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.BasePlayerViewController
    /* renamed from: a */
    public View getMultiScreenLayout() {
        return this.multiScreenLayout;
    }

    /* renamed from: a */
    private void handleViewList(Collection<View> collection, MultiScreenLayout multiScreenLayout, int i) {
        if (collection != null) {
            for (View view : collection) {
                SkinLayoutParams getSkinLayoutParams = SkinLayoutParams.getSkinLayoutParams(view);
                getSkinLayoutParams.setScaleMode(i);
                int getZOrder = getSkinLayoutParams.getZOrder();
                int childCount = multiScreenLayout.getChildCount() - 1;
                while (childCount >= 0) {
                    multiScreenLayout.getChildAt(childCount);
                    SkinLayoutParams m3559a2 = SkinLayoutParams.getSkinLayoutParams(multiScreenLayout.getChildAt(childCount));
                    if (getZOrder > (m3559a2 == null ? 0 : m3559a2.getZOrder())) {
                        break;
                    }
                    childCount--;
                }
                if (view.getParent() == null) {
                    multiScreenLayout.addView(view, childCount + 1);
                }
            }
        }
    }

    @Override // com.sds.android.ttpod.framework.modules.skin.view.MultiScreenLayout.InterfaceC2002b
    /* renamed from: a */
    public void changed(int i, int i2) {
        if (i != i2) {
            int size = this.viewEventControllers.size();
            int width = this.multiScreenLayout.getWidth();
            for (int i3 = 0; i3 < size; i3++) {
                this.viewEventControllers.get(i3).setStateValue2((i3 - i) * width);
            }
            setLastDisplayPanelId(i);
            if (i2 >= 0 && i2 < size) {
                this.viewEventControllers.get(i2).onPanelDisappear();
            }
            if (this.currentViewEventController != null) {
                this.currentViewEventController.onPanelShow();
            }
        }
        if (checkCondition()) {
            performAction11();
        }
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewEventController, com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: a */
    public void onPlayModeChange(PlayMode playMode) {
        super.onPlayModeChange(playMode);
        Iterator<ViewEventController> it = this.viewEventControllers.iterator();
        while (it.hasNext()) {
            it.next().onPlayModeChange(playMode);
        }
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: b */
    public void updateContent11(int i, int i2) {
        super.updateContent11(i, i2);
        Iterator<ViewEventController> it = this.viewEventControllers.iterator();
        while (it.hasNext()) {
            it.next().updateContent11(i, i2);
        }
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.BasePlayerViewController, com.sds.android.ttpod.component.p091g.p093b.p094a.ViewEventController, com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: q */
    public void onPanelDisappear() {
        super.onPanelDisappear();
        getMultiScreenLayout().setKeepScreenOn(false);
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.BasePlayerViewController, com.sds.android.ttpod.component.p091g.p093b.p094a.ViewEventController, com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: r */
    public void onPanelShow() {
        super.onPanelShow();
        getMultiScreenLayout().setKeepScreenOn(Preferences.isBacklightPlayerEnabled());
        performAction5();
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p095b.LyricFontPanel.InterfaceC1229a
    /* renamed from: e */
    public void onDismiss(int i) {
        Iterator<ViewEventController> it = this.viewEventControllers.iterator();
        while (it.hasNext()) {
            it.next().updateContent4(i);
        }
        super.updateContent4(i);
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p095b.LyricToolMenu.InterfaceC1231a
    /* renamed from: s */
    public void slowUp() {
        updateContent(-500);
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p095b.LyricToolMenu.InterfaceC1231a
    /* renamed from: t */
    public void slowDown() {
        updateContent(500);
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p095b.LyricToolMenu.InterfaceC1231a
    /* renamed from: u */
    public void reset() {
        updateContent(0);
        PopupsUtils.updateContent((int) R.string.lyric_reset);
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p095b.LyricToolMenu.InterfaceC1231a
    /* renamed from: a */
    public void setFont(View view, int i) {
        this.lyricFontPanel.showAtLocation(view, 49, -40, i);
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p095b.LyricToolMenu.InterfaceC1231a
    /* renamed from: b */
    public void setColor(View view, int i) {
        this.lyricColorPanel.showAtLocation(view, 49, -40, i);
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p095b.LyricToolMenu.InterfaceC1231a
    /* renamed from: b */
    public void kalaOkEnabled(boolean z) {
        Preferences.setLyricKalaOkEnabled(z);
        if (this.currentViewEventController instanceof LyricPanelViewController) {
            getCurrentLyricView().setKalaOK(z);
        }
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p095b.LyricToolMenu.InterfaceC1231a
    /* renamed from: v */
    public void deleteLyric() {
        this.skinEventHandler.requestSetPosition(32, null);
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p095b.LyricColorPanel.InterfaceC1226b
    /* renamed from: f */
    public void onItemClick(int i) {
        Preferences.setLyricHighlightColor(i);
        updateContent9(i);
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p095b.LyricFontPanel.InterfaceC1229a
    /* renamed from: g */
    public void onTouch(int i) {
        if (this.currentViewEventController != null) {
            this.currentViewEventController.updateContent4(i);
        }
    }

    /* renamed from: w */
    public void performAction2() {
        if (this.multiScreenLayout != null) {
            if (this.currentViewEventController instanceof LyricPanelViewController) {
                this.lyricToolMenu.setVisibility(0);
            } else {
                this.lyricToolMenu.setVisibility(4);
            }
            this.lyricToolMenu.showAtLocation(this.multiScreenLayout, 21, 0, 0);
        }
    }

    /* renamed from: m */
    private void updateContent(int i) {
        LyricView m6464M = getCurrentLyricView();
        if (m6464M != null) {
            if (i == 0) {
                m6464M.resetTimeOffset();
            } else {
                showActionPopup(m6464M.adjustTimeOffset(i));
            }
        }
    }
}
