package com.sds.android.ttpod.activities.musiccircle.radar;

import android.app.Activity;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.sds.android.cloudapi.ttpod.data.AlikeTTPodUser;
import com.sds.android.cloudapi.ttpod.result.AlikeUserListResult;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.activities.musiccircle.MusicCircleStatistic;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.fragment.musiccircle.WrapUserPostListFragment;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.p106a.ImageCacheUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* renamed from: com.sds.android.ttpod.activities.musiccircle.radar.c */
/* loaded from: classes.dex */
public class RadarAnimationManager implements View.OnClickListener {

    /* renamed from: C */
    private ActionCallback3 actionCallback3;

    /* renamed from: D */
    private WrapUserPostListFragment.ActionCallback43 actionCallback43;

    /* renamed from: a */
    private Activity activity;

    /* renamed from: b */
    private View view;

    /* renamed from: e */
    private FrameLayout layoutRadar;

    /* renamed from: f */
    private ImageView radarLineView;

    /* renamed from: g */
    private RadarAnimation radarAnimation;

    /* renamed from: h */
    private Button rescan;

    /* renamed from: o */
    private int stateValue;

    /* renamed from: v */
    private List<AlikeTTPodUser> alikeTTPodUserList;

    /* renamed from: w */
    private List<DrawView> drawViewList;

    /* renamed from: x */
    private TextSwitcher info;

    /* renamed from: z */
    private String[] stringArray;

    /* renamed from: c */
    private int stateValue2 = 0;

    /* renamed from: d */
    private ResultStatus resultStatus = ResultStatus.NONE;

    /* renamed from: i */
    private ImageView[] imageViewArray = new ImageView[4];

    /* renamed from: j */
    private RelativeLayout[] relativeLayoutArray = new RelativeLayout[4];

    /* renamed from: k */
    private Point[] pointArray = new Point[4];

    /* renamed from: l */
    private double[] doubleArray = new double[4];

    /* renamed from: m */
    private boolean[] booleanArray = new boolean[4];

    /* renamed from: n */
    private Map<Object, Object> objectMap = new HashMap();

    /* renamed from: p */
    private int stateValue3 = 4;

    /* renamed from: q */
    private int stateValue4 = 0;

    /* renamed from: r */
    private List<Number> numberList = new ArrayList();

    /* renamed from: s */
    private List<Number> numberList2 = new ArrayList();

    /* renamed from: t */
    private int stateValue5 = 0;

    /* renamed from: u */
    private int stateValue6 = 0;

    /* renamed from: y */
    private int stateValue7 = 0;

    /* renamed from: A */
    private int stateValue8 = 0;

    /* renamed from: B */
    private int stateValue9 = 0;

    /* compiled from: RadarAnimationManager.java */
    /* renamed from: com.sds.android.ttpod.activities.musiccircle.radar.c$a */
    /* loaded from: classes.dex */
    public interface ActionCallback3 {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RadarAnimationManager.java */
    /* renamed from: com.sds.android.ttpod.activities.musiccircle.radar.c$c */
    /* loaded from: classes.dex */
    public enum ResultStatus {
        ERROR,
        NONE,
        HAS_RESULT,
        FINISH
    }

    /* renamed from: a */
    public void setActionCallback43(WrapUserPostListFragment.ActionCallback43 interfaceC1704a) {
        this.actionCallback43 = interfaceC1704a;
    }

    /* renamed from: a */
    public void performAction19() {
        this.radarLineView.clearAnimation();
        this.objectMap.clear();
        this.numberList.clear();
        this.numberList2.clear();
        this.alikeTTPodUserList.clear();
        performAction6();
    }

    /* renamed from: b */
    public void performAction18() {
        this.radarAnimation = new RadarAnimation();
        this.radarAnimation.setRepeatMode(1);
        this.radarAnimation.setRepeatCount(-1);
        this.radarAnimation.setInterpolator(new LinearInterpolator());
        this.radarAnimation.setActionCallback2(new RadarAnimation.ActionCallback2() { // from class: com.sds.android.ttpod.activities.musiccircle.radar.c.1
            @Override // com.sds.android.ttpod.activities.musiccircle.radar.RadarAnimation.InterfaceC0831a
            /* renamed from: a */
            public void handleRatio2(float f) {
                RadarAnimationManager.this.handleRatio(f);
            }
        });
        this.radarAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.sds.android.ttpod.activities.musiccircle.radar.c.2
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                if (RadarAnimationManager.this.resultStatus != ResultStatus.HAS_RESULT) {
                    RadarAnimationManager.this.performAction3();
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
                RadarAnimationManager.this.performAction14();
            }
        });
        this.radarLineView.startAnimation(this.radarAnimation);
        executeRequestAlikeUsers();
    }

    /* renamed from: f */
    private void performAction15() {
        Collections.shuffle(this.numberList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void handleRatio(float f) {
        if (this.stateValue4 >= this.stateValue3 && this.stateValue3 != 0) {
            this.resultStatus = ResultStatus.FINISH;
        }
        ImageView getImageView2 = getImageView2(f);
        if (getImageView2 != null) {
            TextView textView = (TextView) this.relativeLayoutArray[this.stateValue7].findViewById(R.id.info1);
            LogUtils.debug("TEST", "get point view to display.... : " + getImageView2 + " status: " + this.resultStatus);
            getImageView2.setVisibility(View.VISIBLE);
            if (this.resultStatus == ResultStatus.HAS_RESULT && checkCondition2(this.stateValue7)) {
                if (!StringUtils.isEmpty(textView.getText().toString())) {
                    LogUtils.debug("TEST", "is allow to display... : " + this.stateValue7);
                    Animation getAnimationValue2 = getAnimationValue2();
                    getImageView2.startAnimation(getAnimationValue2);
                    this.objectMap.put(getAnimationValue2, new ItemViewHolder(getImageView2, this.stateValue7));
                    this.stateValue4++;
                    this.booleanArray[this.stateValue7] = true;
                } else if (this.stateValue7 < this.alikeTTPodUserList.size()) {
                    LogUtils.error("TEST", "error in radar animation, wrong result:" + this.stateValue7 + " name: " + this.alikeTTPodUserList.get(this.stateValue7).getNickName() + " fans: " + this.alikeTTPodUserList.get(this.stateValue7).getFollowersCount() + " same song: " + this.alikeTTPodUserList.get(this.stateValue7).getSameSongCount());
                } else {
                    LogUtils.error("TEST", "error in radar animation, wrong scope: " + this.stateValue7 + " data size: " + this.alikeTTPodUserList.size());
                }
            } else {
                LogUtils.debug("TEST", "hideFlashAnimation start...");
                getImageView2.startAnimation(getAnimationValue());
                this.booleanArray[this.stateValue7] = true;
            }
            performAction13();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void performAction14() {
        LogUtils.debug("TEST", "onAnimationRepeat, count: " + this.stateValue2 + " status: " + this.resultStatus + " display count: " + this.stateValue4);
        this.stateValue2++;
        if (this.stateValue2 >= 4) {
            if (this.stateValue4 > 0) {
                this.resultStatus = ResultStatus.FINISH;
                LogUtils.debug("TEST", "set Status to FINISH, repeat count: " + this.stateValue2 + " display count: " + this.stateValue4);
            } else {
                this.resultStatus = ResultStatus.ERROR;
            }
        }
        if (this.resultStatus == ResultStatus.FINISH) {
            if (this.stateValue3 == 0) {
                LogUtils.debug("TEST", "handleErrorStatus: " + this.resultStatus + " resultCount: " + this.stateValue3);
                showActionPopup();
                return;
            }
            performAction12();
        } else if (this.resultStatus == ResultStatus.ERROR) {
            LogUtils.debug("TEST", "handleErrorStatus: " + this.resultStatus);
            showActionPopup();
        } else if (this.stateValue4 == 0) {
            performAction2();
            if (this.resultStatus != ResultStatus.HAS_RESULT) {
                performAction3();
            }
        }
    }

    /* renamed from: h */
    private void performAction13() {
        int i = this.stateValue9;
        this.stateValue9 = i + 1;
        if (i % 2 == 0) {
            this.stateValue8 %= this.stringArray.length;
            TextSwitcher textSwitcher = this.info;
            String[] strArr = this.stringArray;
            int i2 = this.stateValue8;
            this.stateValue8 = i2 + 1;
            textSwitcher.setText(strArr[i2]);
        }
    }

    /* renamed from: i */
    private void performAction12() {
        this.radarLineView.clearAnimation();
        this.info.setVisibility(View.GONE);
        this.rescan.setVisibility(View.VISIBLE);
    }

    /* renamed from: j */
    private void showActionPopup() {
        this.radarLineView.clearAnimation();
        this.radarLineView.setVisibility(View.INVISIBLE);
        PopupsUtils.showPopup2("知音少，弦断有谁听？");
        this.layoutRadar.setBackgroundResource(R.drawable.img_musiccircle_radar_error);
        this.info.setVisibility(View.GONE);
        this.rescan.setVisibility(View.VISIBLE);
    }

    /* renamed from: c */
    public void performAction17() {
        performAction8();
        this.radarLineView.setVisibility(View.VISIBLE);
        this.rescan.setVisibility(View.GONE);
        this.info.setText("");
        this.info.setVisibility(View.VISIBLE);
        this.layoutRadar.setBackgroundResource(R.drawable.img_musiccircle_radar);
        performAction7();
        performAction6();
        performAction18();
        MusicCircleStatistic.performAction12();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.rescan == view) {
            performAction17();
        }
    }

    /* renamed from: k */
    private void executeRequestAlikeUsers() {
        CommandCenter.getInstance().execute(new Command(CommandID.REQUEST_ALIKE_USERS, "alike"));
    }

    /* renamed from: a */
    public void handleAlikeUserListResult(AlikeUserListResult alikeUserListResult) {
        if (checkCondition(alikeUserListResult)) {
            handleAlikeTTPodUserList(alikeUserListResult.getDataList());
        }
    }

    /* renamed from: b */
    private boolean checkCondition(AlikeUserListResult alikeUserListResult) {
        return alikeUserListResult.getCode() == 1 && alikeUserListResult.getDataList() != null && alikeUserListResult.getDataList().size() >= 1 && alikeUserListResult.getDataList().size() <= 4;
    }

    public RadarAnimationManager(Activity activity, View view) {
        this.activity = activity;
        this.view = view;
    }

    /* renamed from: d */
    public void bindViews2() {
        this.rescan = (Button) this.view.findViewById(R.id.rescan);
        this.stringArray = this.activity.getResources().getStringArray(R.array.poetry);
        this.rescan.setOnClickListener(this);
        this.rescan.setVisibility(View.GONE);
        this.layoutRadar = (FrameLayout) this.view.findViewById(R.id.layout_radar);
        this.radarLineView = (ImageView) this.view.findViewById(R.id.radar_line_view);
        this.imageViewArray[0] = (ImageView) this.view.findViewById(R.id.point1);
        this.imageViewArray[1] = (ImageView) this.view.findViewById(R.id.point2);
        this.imageViewArray[2] = (ImageView) this.view.findViewById(R.id.point3);
        this.imageViewArray[3] = (ImageView) this.view.findViewById(R.id.point4);
        this.relativeLayoutArray[0] = (RelativeLayout) this.view.findViewById(R.id.layout_user_info1);
        this.relativeLayoutArray[1] = (RelativeLayout) this.view.findViewById(R.id.layout_user_info2);
        this.relativeLayoutArray[2] = (RelativeLayout) this.view.findViewById(R.id.layout_user_info3);
        this.relativeLayoutArray[3] = (RelativeLayout) this.view.findViewById(R.id.layout_user_info4);
        this.info = (TextSwitcher) this.view.findViewById(R.id.info);
        this.info.setFactory(new ViewSwitcher.ViewFactory() { // from class: com.sds.android.ttpod.activities.musiccircle.radar.c.3
            @Override // android.widget.ViewSwitcher.ViewFactory
            public View makeView() {
                TextView textView = new TextView(RadarAnimationManager.this.activity);
                textView.setGravity(49);
                textView.setTextSize(20.0f);
                return textView;
            }
        });
        Animation loadAnimation = AnimationUtils.loadAnimation(this.activity, android.R.anim.fade_in);
        Animation loadAnimation2 = AnimationUtils.loadAnimation(this.activity, android.R.anim.fade_out);
        this.info.setInAnimation(loadAnimation);
        this.info.setOutAnimation(loadAnimation2);
        performAction11();
        this.alikeTTPodUserList = new ArrayList();
        this.drawViewList = new ArrayList();
        performAction7();
        performAction6();
        performAction2();
        performAction3();
        performAction10();
    }

    /* renamed from: l */
    private void performAction11() {
        this.numberList.add(0);
        this.numberList.add(1);
        this.numberList.add(2);
        this.numberList.add(3);
    }

    /* renamed from: m */
    private void performAction10() {
        this.stateValue8 = computeValue4(this.stringArray.length - 1, 0);
        if (this.stateValue8 % 2 == 1) {
            this.stateValue8++;
        }
    }

    /* renamed from: n */
    private Animation getAnimationValue2() {
        Animation loadAnimation = AnimationUtils.loadAnimation(this.activity, R.anim.flash_show_animation);
        loadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.sds.android.ttpod.activities.musiccircle.radar.c.4
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                LogUtils.debug("TEST", " showFlashAnimation start...");
                ItemViewHolder c0839b = (ItemViewHolder) RadarAnimationManager.this.objectMap.get(animation);
                if (c0839b != null) {
                    RadarAnimationManager.this.handleView((View) c0839b.getImageView(), c0839b.getStateValue10());
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }
        });
        return loadAnimation;
    }

    /* renamed from: o */
    private Animation getAnimationValue() {
        Animation loadAnimation = AnimationUtils.loadAnimation(this.activity, R.anim.flash_hide_animation);
        loadAnimation.setFillAfter(true);
        return loadAnimation;
    }

    /* renamed from: a */
    public void handleAlikeTTPodUserList(List<AlikeTTPodUser> list) {
        if (!this.numberList.isEmpty()) {
            this.alikeTTPodUserList.addAll(list);
            this.stateValue3 = this.alikeTTPodUserList.size();
            this.stateValue4 = 0;
            if (this.stateValue3 > 4) {
                this.stateValue3 = 4;
            }
            this.numberList2.clear();
            for (int i = 0; i < this.stateValue3; i++) {
                this.numberList2.add(this.numberList.get(i));
            }
            LogUtils.debug("TEST", "return " + this.stateValue3 + " result!list size:" + list.size() + " index: " + this.numberList2.toString());
            this.resultStatus = ResultStatus.HAS_RESULT;
            performAction2();
            bindViews();
            MusicCircleStatistic.updateContent13(this.stateValue3);
        }
    }

    /* renamed from: e */
    public void performAction16() {
        this.resultStatus = ResultStatus.ERROR;
    }

    /* renamed from: a */
    public void setActionCallback3(ActionCallback3 interfaceC0838a) {
        this.actionCallback3 = interfaceC0838a;
    }

    /* renamed from: p */
    private void bindViews() {
        int i = 0;
        int i2 = 0;
        while (i < this.stateValue3) {
            Number number = this.numberList.get(i);
            LogUtils.debug("TEST", "show number: " + number.intValue());
            RelativeLayout relativeLayout = this.relativeLayoutArray[number.intValue()];
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.activities.musiccircle.radar.c.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    RadarAnimationManager.this.actionCallback43.openTargetFragment2((AlikeTTPodUser) view.getTag());
                }
            });
            int i3 = i2 + 1;
            AlikeTTPodUser alikeTTPodUser = this.alikeTTPodUserList.get(i2);
            relativeLayout.setTag(alikeTTPodUser);
            ((TextView) relativeLayout.findViewById(R.id.user_name)).setText(alikeTTPodUser.getNickName());
            ((TextView) relativeLayout.findViewById(R.id.info1)).setText("粉丝：" + alikeTTPodUser.getFollowersCount());
            ((TextView) relativeLayout.findViewById(R.id.info2)).setText(String.format("共同歌曲: %d", Integer.valueOf(alikeTTPodUser.getSameSongCount())));
            LogUtils.debug("TEST", "name: " + alikeTTPodUser.getNickName() + "fans: " + alikeTTPodUser.getFollowersCount() + " avatar: " + alikeTTPodUser.getAvatarUrl());
            String avatarUrl = alikeTTPodUser.getAvatarUrl();
            int m7229a = DisplayUtils.dp2px(70);
            ImageCacheUtils.displayImage((ImageView) relativeLayout.findViewById(R.id.avatar), avatarUrl, m7229a, m7229a, (int) R.drawable.img_avatar_default);
            i++;
            i2 = i3;
        }
    }

    /* renamed from: b */
    private ImageView getImageView2(float f) {
        for (int i = 0; i < 4; i++) {
            double d = this.doubleArray[i];
            if (f >= d && !this.booleanArray[i]) {
                int computeValue2 = computeValue2((float) d);
                this.stateValue7 = computeValue2;
                return this.imageViewArray[computeValue2];
            }
        }
        return null;
    }

    /* renamed from: a */
    private boolean checkCondition2(int i) {
        for (Number number : this.numberList2) {
            if (i == number.intValue()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    private int computeValue2(float f) {
        return (int) (f / 90.0f);
    }

    /* renamed from: q */
    private void performAction9() {
        for (int i = 0; i < 4; i++) {
            handleImageView(this.imageViewArray[i], i);
        }
    }

    /* renamed from: r */
    private void performAction8() {
        this.resultStatus = ResultStatus.NONE;
        this.stateValue3 = 0;
        this.stateValue4 = 0;
        this.stateValue2 = 0;
        this.stateValue9 = 0;
        this.objectMap.clear();
        this.alikeTTPodUserList.clear();
        performAction2();
        performAction10();
    }

    /* renamed from: s */
    private void performAction7() {
        for (RelativeLayout relativeLayout : this.relativeLayoutArray) {
            relativeLayout.setVisibility(View.INVISIBLE);
        }
        for (ImageView imageView : this.imageViewArray) {
            imageView.setVisibility(View.INVISIBLE);
        }
    }

    /* renamed from: t */
    private void performAction6() {
        RelativeLayout relativeLayout = (RelativeLayout) this.view.findViewById(R.id.root);
        for (DrawView drawView : this.drawViewList) {
            drawView.setVisibility(View.GONE);
            drawView.performAction();
            relativeLayout.removeView(drawView);
        }
        this.drawViewList.clear();
    }

    /* renamed from: u */
    private void performAction5() {
        if (this.stateValue5 == 0 || this.stateValue5 == 128) {
            Rect rect = new Rect();
            this.radarLineView.getGlobalVisibleRect(rect);
            this.stateValue5 = (rect.width() / 2) - 10;
        }
        if (this.stateValue5 <= 0) {
            this.stateValue5 = 128;
        }
        LogUtils.debug("TEST", "radar radius: " + this.stateValue5);
    }

    /* renamed from: v */
    private void performAction4() {
        if (this.stateValue6 == 0) {
            Rect rect = new Rect();
            this.imageViewArray[0].getGlobalVisibleRect(rect);
            this.stateValue6 = rect.width() / 2;
        }
        if (this.stateValue6 < 0) {
            this.stateValue6 = 10;
        }
        LogUtils.debug("TEST", "point radius: " + this.stateValue6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public void performAction3() {
        performAction15();
        performAction5();
        performAction4();
        performAction();
        performAction9();
    }

    /* renamed from: x */
    private void performAction2() {
        LogUtils.debug("TEST", "resetPointAngleFlag...");
        for (int i = 0; i < 4; i++) {
            this.booleanArray[i] = false;
        }
    }

    /* renamed from: y */
    private void performAction() {
        int i = this.stateValue5 - (this.stateValue6 * 2);
        int i2 = (this.stateValue5 / 3) + 1;
        performAction2();
        for (int i3 = 0; i3 < 4; i3++) {
            int computeValue4 = computeValue4(i, i2);
            double m7898a2 = computeValue4(70, 20);
            int sin = (int) (computeValue4 * Math.sin(Math.toRadians(m7898a2)));
            int cos = (int) (computeValue4 * Math.cos(Math.toRadians(m7898a2)));
            this.pointArray[i3] = new Point(sin, cos);
            this.doubleArray[i3] = computeValue3(this.pointArray[i3]) + (i3 * 90);
            LogUtils.debug("TEST", "r: " + computeValue4 + " x: " + sin + " y:" + cos + " a: " + m7898a2 + " an: " + this.doubleArray[i3]);
        }
    }

    /* renamed from: a */
    private double computeValue3(Point point) {
        return Math.atan2(point.x, point.y) * 57.29577951308232d;
    }

    /* renamed from: a */
    private void handleImageView(ImageView imageView, int i) {
        imageView.setVisibility(View.INVISIBLE);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        switch (i) {
            case 0:
                layoutParams.setMargins(this.pointArray[0].x, 0, 0, this.pointArray[0].y);
                break;
            case 1:
                layoutParams.setMargins(this.pointArray[1].x, this.pointArray[1].y, 0, 0);
                break;
            case 2:
                layoutParams.setMargins(0, this.pointArray[2].y, this.pointArray[2].x, 0);
                break;
            default:
                layoutParams.setMargins(0, 0, this.pointArray[3].x, this.pointArray[3].y);
                break;
        }
        imageView.setLayoutParams(layoutParams);
    }

    /* renamed from: a */
    private int computeValue4(int i, int i2) {
        return new Random().nextInt(i - i2) + i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void handleView(View view, int i) {
        float width;
        float f;
        int dimension = ((int) this.activity.getResources().getDimension(R.dimen.dialog_header_height)) + computeValue();
        int[] getIntArray = getIntArray(view);
        ImageView imageView = (ImageView) this.relativeLayoutArray[i].findViewById(R.id.avatar);
        int[] m7895a2 = getIntArray(imageView);
        m7895a2[1] = m7895a2[1] - dimension;
        float width2 = getIntArray[0] + (view.getWidth() / 2);
        float height = (getIntArray[1] + (view.getHeight() / 2)) - dimension;
        switch (i) {
            case 0:
                width = m7895a2[0] + imageView.getWidth();
                f = imageView.getHeight() + m7895a2[1];
                break;
            case 1:
            case 2:
                width = imageView.getWidth() + m7895a2[0];
                f = m7895a2[1];
                break;
            default:
                width = m7895a2[0] + imageView.getWidth();
                f = imageView.getHeight() + m7895a2[1];
                break;
        }
        updateContent2(i, width2, height, width, f);
    }

    /* renamed from: a */
    private int[] getIntArray(View view) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        return iArr;
    }

    /* renamed from: z */
    private int computeValue() {
        if (this.stateValue == 0) {
            Rect rect = new Rect();
            this.activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
            this.stateValue = rect.top;
        }
        return this.stateValue;
    }

    /* renamed from: a */
    private void updateContent2(int i, float f, float f2, float f3, float f4) {
        DrawView drawView = new DrawView(this.activity, i, new DrawView.ActionCallback() { // from class: com.sds.android.ttpod.activities.musiccircle.radar.c.6
            @Override // com.sds.android.ttpod.activities.musiccircle.radar.DrawView.InterfaceC0830a
            /* renamed from: a */
            public void updateContent3(int i2, int i3, int i4) {
                RadarAnimationManager.this.updateContent(i2, i3, i4);
            }
        });
        ((RelativeLayout) this.view.findViewById(R.id.root)).addView(drawView);
        this.drawViewList.add(drawView);
        drawView.handleRatio(f, f3, f2, f4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void updateContent(int i, int i2, int i3) {
        this.relativeLayoutArray[i].setVisibility(View.VISIBLE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RadarAnimationManager.java */
    /* renamed from: com.sds.android.ttpod.activities.musiccircle.radar.c$b */
    /* loaded from: classes.dex */
    public class ItemViewHolder {

        /* renamed from: b */
        private ImageView imageView;

        /* renamed from: c */
        private int stateValue10;

        public ItemViewHolder(ImageView imageView, int i) {
            this.imageView = imageView;
            this.stateValue10 = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public ImageView getImageView() {
            return this.imageView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public int getStateValue10() {
            return this.stateValue10;
        }
    }
}
