package com.sds.android.ttpod.component.p091g.p093b.p094a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.component.p091g.p092a.AnimationCommand;
import com.sds.android.ttpod.component.p091g.p092a.EventCallback;
import com.sds.android.ttpod.component.p091g.p092a.EventExecutor;
import com.sds.android.ttpod.framework.modules.skin.lyric.Lyric;
import com.sds.android.ttpod.framework.support.p134a.PlayMode;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.player.PlayStatus;
import java.util.HashMap;

/* renamed from: com.sds.android.ttpod.component.g.b.a.c */
/* loaded from: classes.dex */
public abstract class ViewEventController extends ViewController implements EventCallback {

    /* renamed from: W */
    protected PlayStatus playStatus2;

    /* renamed from: X */
    protected PlayStatus playStatus3;

    /* renamed from: Y */
    private int stateValue;

    /* renamed from: a */
    private final HashMap<String, EventExecutor> eventExecutorMap;

    /* renamed from: b */
    private final Rect rect2;

    /* renamed from: c */
    private int stateValue2;

    /* renamed from: e */
    public abstract int computeValue3();

    /* renamed from: f */
    public abstract int computeValue2();

    public ViewEventController(Context context, String str) {
        super(context, str);
        this.eventExecutorMap = new HashMap<>(10);
        this.rect2 = new Rect();
        this.playStatus2 = PlayStatus.STATUS_PAUSED;
    }

    @Override // com.sds.android.ttpod.component.p091g.p092a.EventCallback
    /* renamed from: a */
    public void handleStringArray6(String[] strArr, AnimationCommand animationCommand) {
        for (String str : strArr) {
            View a = getViewValue(str);
            if (a != null) {
                a.setVisibility(View.VISIBLE);
                handleView(a, animationCommand);
            }
        }
    }

    @Override // com.sds.android.ttpod.component.p091g.p092a.EventCallback
    /* renamed from: b */
    public void handleStringArray3(String[] strArr, AnimationCommand animationCommand) {
        for (String str : strArr) {
            View a = getViewValue(str);
            if (a != null && a.getVisibility() == View.VISIBLE) {
                handleView(a, animationCommand);
                a.setVisibility(View.INVISIBLE);
            }
        }
    }

    @Override // com.sds.android.ttpod.component.p091g.p092a.EventCallback
    /* renamed from: a */
    public void handleStringArray5(String[] strArr, boolean z, AnimationCommand animationCommand) {
        for (String str : strArr) {
            View a = getViewValue(str);
            if (a != null) {
                a.setEnabled(z);
                handleView(a, animationCommand);
            }
        }
    }

    @Override // com.sds.android.ttpod.component.p091g.p092a.EventCallback
    /* renamed from: a */
    public void handleStringArray8(String[] strArr, int i, int i2, int i3, AnimationCommand animationCommand) {
        int i4;
        int i5;
        int i6 = i + this.stateValue2;
        int i7 = i2 + this.stateValue;
        for (String str : strArr) {
            View a = getViewValue(str);
            if (a != null) {
                int[] iArr = (int[]) a.getTag(R.id.tag_layout_offset);
                if (iArr != null) {
                    i5 = iArr[0] + i6;
                    i4 = iArr[1] + i7;
                } else {
                    i4 = i7;
                    i5 = i6;
                }
                int left = i5 - a.getLeft();
                int top = i4 - a.getTop();
                if (left != 0 || top != 0) {
                    a.offsetLeftAndRight(left);
                    a.offsetTopAndBottom(top);
                    handleView2(a, -left, 0, -top, 0, i3, animationCommand);
                }
            }
        }
    }

    @Override // com.sds.android.ttpod.component.p091g.p092a.EventCallback
    /* renamed from: b */
    public void handleStringArray4(String[] strArr, int i, int i2, int i3, AnimationCommand animationCommand) {
        if (i != 0 || i2 != 0 || animationCommand.computeValue2() != 0) {
            for (String str : strArr) {
                View a = getViewValue(str);
                if (a != null) {
                    a.offsetLeftAndRight(i);
                    a.offsetTopAndBottom(i2);
                    handleView2(a, -i, 0, -i2, 0, i3, animationCommand);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private void handleView2(View view, int i, int i2, int i3, int i4, int i5, AnimationCommand animationCommand) {
        if (view.isShown()) {
            Animation getAnimationSet = animationCommand.getAnimationSet();
            if (i5 > 0) {
                TranslateAnimation translateAnimation = new TranslateAnimation(i, i2, i3, i4);
                translateAnimation.setDuration(i5);
                if (!view.getGlobalVisibleRect(this.rect2)) {
                    getAnimationSet = translateAnimation;
                } else if (getAnimationSet instanceof AnimationSet) {
                    ((AnimationSet)getAnimationSet).addAnimation(translateAnimation);
                } else if (getAnimationSet != null) {
                    AnimationSet animationSet = new AnimationSet(false);
                    animationSet.addAnimation(getAnimationSet);
                    animationSet.addAnimation(translateAnimation);
                    getAnimationSet = animationSet;
                } else {
                    getAnimationSet = translateAnimation;
                }
            }
            if (getAnimationSet != null) {
                view.startAnimation(getAnimationSet);
            } else {
                view.invalidate();
            }
        }
    }

    /* renamed from: a */
    private void handleView(View view, AnimationCommand animationCommand) {
        if (view.isShown() && view.getGlobalVisibleRect(this.rect2)) {
            AnimationSet getAnimationSet = animationCommand.getAnimationSet();
            if (getAnimationSet != null) {
                view.startAnimation(getAnimationSet);
            } else {
                view.invalidate();
            }
        }
    }

    @Override // com.sds.android.ttpod.component.p091g.p092a.EventCallback
    /* renamed from: c */
    public void handleStringArray2(String[] strArr, AnimationCommand animationCommand) {
        for (String str : strArr) {
            View a = getViewValue(str);
            if (a != null) {
                handleView(a, animationCommand);
            }
        }
    }

    @Override // com.sds.android.ttpod.component.p091g.p092a.EventCallback
    /* renamed from: a */
    public void handleStringArray7(String[] strArr, int i, int i2, AnimationCommand animationCommand) {
        int i3;
        int i4;
        int i5 = i + this.stateValue2;
        int i6 = i2 + this.stateValue;
        for (String str : strArr) {
            View a = getViewValue(str);
            if (a != null) {
                a.setVisibility(View.VISIBLE);
                int[] iArr = (int[]) a.getTag(R.id.tag_layout_offset);
                if (iArr != null) {
                    i4 = i5 - iArr[0];
                    i3 = i6 - iArr[1];
                } else {
                    i3 = i6;
                    i4 = i5;
                }
                a.offsetLeftAndRight(i4 - a.getLeft());
                a.offsetTopAndBottom(i3 - a.getTop());
                handleView(a, animationCommand);
                a.invalidate();
            }
        }
    }

    /* renamed from: a */
    public void handleStringArray(String[] strArr, EventExecutor eventExecutor) {
        if (strArr != null && eventExecutor != null) {
            eventExecutor.handleEventCallback(this);
            for (String str : strArr) {
                this.eventExecutorMap.put(str, eventExecutor);
            }
        }
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: a */
    public void onMetaChange(MediaItem mediaItem) {
        super.onMetaChange(mediaItem);
        updateContent10("OnMetaChange");
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: r */
    public void onPanelShow() {
        super.onPanelShow();
        updateContent10("OnPanelShow");
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: q */
    public void onPanelDisappear() {
        super.onPanelDisappear();
        updateContent10("OnPanelDisappear");
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: a */
    public void onPlayModeChange(PlayMode playMode) {
        if (getPlayMode() != playMode) {
            super.onPlayModeChange(playMode);
            updateContent10("OnPlayModeChange");
        }
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: a */
    public void handlePlayStatus2(PlayStatus playStatus) {
        String str = null;
        super.handlePlayStatus2(playStatus);
        if (PlayStatus.STATUS_STOPPED != playStatus && this.playStatus3 != playStatus) {
            this.playStatus3 = playStatus;
            updateContent10("OnPlayStateChange");
            if (this.playStatus2 == null || playStatus != this.playStatus2) {
                this.playStatus2 = null;
                if (PlayStatus.STATUS_PLAYING == playStatus) {
                    str = "OnPlay";
                } else if (PlayStatus.STATUS_PAUSED == playStatus) {
                    str = "OnPause";
                }
                if (str != null) {
                    updateContent10(str);
                }
            }
        }
    }

    /* renamed from: b */
    public void updateContent10(String str) {
        EventExecutor eventExecutor = this.eventExecutorMap.get(str);
        if (eventExecutor != null) {
            eventExecutor.updateContent(computeValue3(), computeValue2());
        }
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: b */
    public void initSetView(View view) {
        setRepeatListener(view, view.getTag(R.id.tag_event_on_click) != null);
        super.initSetView(view);
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: a */
    public void handleView6(View view) {
        super.handleView6(view);
        Object tag = view.getTag(R.id.tag_event_on_click);
        if (tag != null) {
            updateContent10(tag.toString());
        }
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: a */
    public void handleBitmap4(Bitmap bitmap) {
        super.handleBitmap4(bitmap);
        updateContent10(bitmap == null ? "OnArtUnload" : "OnArtLoad");
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: a */
    public void handleLyric2(Lyric lyric) {
        super.handleLyric2(lyric);
        updateContent10(lyric == null ? "OnLyricUnload" : "OnLyricLoad");
    }

    /* renamed from: i */
    public void setStateValue2(int i) {
        this.stateValue2 = i;
    }
}
