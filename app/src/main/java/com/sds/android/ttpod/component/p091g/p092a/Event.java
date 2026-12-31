package com.sds.android.ttpod.component.p091g.p092a;


import com.sds.android.ttpod.framework.modules.skin.serialskin.SMotion;
import com.sds.android.ttpod.framework.modules.skin.p130c.ValueParser;

/* compiled from: Event.java */
/* renamed from: com.sds.android.ttpod.component.g.a.c */
/* loaded from: classes.dex */
public class Event {

    /* renamed from: a */
    private String[] stringArray;

    /* renamed from: b */
    private Directives directives;

    /* renamed from: c */
    private EventCallback eventCallback;

    /* renamed from: d */
    private int stateValue = 0;

    /* renamed from: e */
    private int stateValue2 = hashCode();

    /* renamed from: f */
    private int stateValue3;

    /* renamed from: g */
    private int stateValue4;

    /* renamed from: h */
    private int stateValue5;

    /* renamed from: i */
    private int stateValue6;

    /* renamed from: j */
    private EventHandler eventHandler;

    /* renamed from: k */
    private int stateValue7;

    /* renamed from: l */
    private int stateValue8;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Event(SMotion sMotion, EventHandler eventHandler) {
        this.eventHandler = eventHandler;
        this.stringArray = sMotion.getTargetIds();
        this.directives = new Directives(sMotion.getActions());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int getStateValue7() {
        return this.stateValue7;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int getStateValue8() {
        return this.stateValue8;
    }

    /* renamed from: a */
    public void setStateValue(int i) {
        this.stateValue = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:199:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x00f0 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void updateContent(int i, int i2) {
        int i3 = 0;
        int max;
        this.stateValue7 = i;
        this.stateValue8 = i2;
        if (this.eventCallback != null) {
            if (this.stateValue == 1) {
                this.stateValue6++;
            }
            this.eventHandler.removeMessages(this.stateValue2);
            if (this.stateValue == 2 && this.stateValue5 > 0) {
                this.eventHandler.sendMessageDelayed(this.eventHandler.obtainMessage(this.stateValue2, this), this.stateValue5);
                return;
            }
            this.stateValue5 = 0;
            if (!this.directives.checkCondition3()) {
                this.directives.performAction();
                if (this.stateValue6 > 0) {
                    this.stateValue6--;
                } else if (this.stateValue == 3) {
                    this.stateValue = 0;
                    return;
                }
            }
            this.stateValue = 0;
            AnimationCommand animationCommand = new AnimationCommand();
            int i4 = 0;
            Directives.ItemHolder getItemHolder = this.directives.getItemHolder();
            boolean z = false;
            while (true) {
                int i5 = i4;
                if (this.directives.checkCondition3()) {
                    this.directives.handleC1217a2(getItemHolder);
                    switch (getItemHolder.getStateValue2()) {
                        case 0:
                            int i6 = 0;
                            if (z) {
                                this.directives.handleC1217a(getItemHolder, i5);
                                switch (getItemHolder.getStateValue2()) {
                                    case 65537 /* 65537 */:
                                        if (getItemHolder.checkCondition2()) {
                                            this.eventCallback.handleStringArray7(this.stringArray, ValueParser.getSize(this.stateValue3 + getItemHolder.computeValue2(), i), ValueParser.getSize((getItemHolder.checkCondition2() ? getItemHolder.computeValue2() : 0) + this.stateValue4, i2), animationCommand);
                                            i3 = 1;
                                            break;
                                        } else {
                                            this.eventCallback.handleStringArray6(this.stringArray, animationCommand);
                                            i3 = 1;
                                            break;
                                        }
                                    case 65538:
                                        this.eventCallback.handleStringArray3(this.stringArray, animationCommand);
                                        i3 = 1;
                                        break;
                                    case 65539:
                                        if (getItemHolder.checkCondition2()) {
                                            int computeValue2 = getItemHolder.computeValue2() + this.stateValue3;
                                            int m6574b2 = (getItemHolder.checkCondition2() ? getItemHolder.computeValue2() : 0) + this.stateValue4;
                                            i6 = getItemHolder.checkCondition2() ? getItemHolder.computeValue2() : 0;
                                            this.eventCallback.handleStringArray8(this.stringArray, ValueParser.getSize(computeValue2, i), ValueParser.getSize(m6574b2, i2), i6, animationCommand);
                                            i3 = 1;
                                            break;
                                        }
                                        break;
                                    case 65540:
                                    default:
                                        i3 = 1;
                                        break;
                                    case 65541:
                                        if (animationCommand.computeValue() > 0) {
                                            this.eventCallback.handleStringArray2(this.stringArray, animationCommand);
                                        }
                                        if (getItemHolder.checkCondition2()) {
                                            i6 = getItemHolder.computeValue2();
                                            i3 = 1;
                                            break;
                                        } else {
                                            return;
                                        }
                                    case 65542:
                                        if (animationCommand.computeValue() > 0) {
                                            this.eventCallback.handleStringArray2(this.stringArray, animationCommand);
                                        }
                                        if (getItemHolder.checkCondition2()) {
                                            i6 = getItemHolder.computeValue2();
                                            this.stateValue5 = i6;
                                            if (i6 > 0) {
                                                i3 = 2;
                                                this.stateValue6--;
                                                break;
                                            }
                                        } else {
                                            this.stateValue5 = 0;
                                            if (this.stateValue6 > 0) {
                                                this.stateValue6--;
                                                i3 = 1;
                                                break;
                                            } else {
                                                this.stateValue = 2;
                                                return;
                                            }
                                        }
                                        break;
                                    case 65543:
                                        if (getItemHolder.checkCondition2()) {
                                            int m6574b3 = getItemHolder.computeValue2();
                                            int m6574b4 = getItemHolder.checkCondition2() ? getItemHolder.computeValue2() : 0;
                                            i6 = getItemHolder.checkCondition2() ? getItemHolder.computeValue2() : 0;
                                            this.eventCallback.handleStringArray4(this.stringArray, ValueParser.getSize(m6574b3, i), ValueParser.getSize(m6574b4, i2), i6, animationCommand);
                                            i3 = 1;
                                            break;
                                        }
                                        break;
                                    case 65544:
                                        this.eventCallback.handleStringArray5(this.stringArray, true, animationCommand);
                                        i3 = 1;
                                        break;
                                    case 65545:
                                        this.eventCallback.handleStringArray5(this.stringArray, false, animationCommand);
                                        i3 = 1;
                                        break;
                                }
                                max = Math.max(i6, animationCommand.computeValue2());
                                animationCommand.performAction();
                                if (max > 0) {
                                    z = false;
                                    break;
                                } else {
                                    this.stateValue = i3;
                                    this.eventHandler.sendMessageDelayed(this.eventHandler.obtainMessage(this.stateValue2, this), max);
                                    return;
                                }
                            } else {
                                this.eventCallback.handleStringArray2(this.stringArray, animationCommand);
                            }
                            i3 = 1;
                            max = Math.max(i6, animationCommand.computeValue2());
                            animationCommand.performAction();
                            if (max > 0) {
                            }
                        case 36864:
                            if (!getItemHolder.checkCondition2()) {
                                break;
                            } else {
                                animationCommand.updateContent(getItemHolder.computeValue2(), getItemHolder.checkCondition2() ? getItemHolder.computeValue2() : 0, getItemHolder.checkCondition2() ? getItemHolder.computeValue2() : 0);
                                break;
                            }
                        case 36865:
                            if (!getItemHolder.checkCondition2()) {
                                break;
                            } else {
                                animationCommand.handleRatio(getItemHolder.computeValue2() / 100.0f, getItemHolder.checkCondition2() ? getItemHolder.computeValue2() / 100.0f : 0.0f, getItemHolder.checkCondition2() ? getItemHolder.computeValue2() : 0, getItemHolder.checkCondition2() ? getItemHolder.computeValue2() : 0);
                                break;
                            }
                        case 36866:
                            if (!getItemHolder.checkCondition2()) {
                                break;
                            } else {
                                animationCommand.handleRatio4(getItemHolder.computeValue2() / 100.0f, getItemHolder.checkCondition2() ? getItemHolder.computeValue2() / 100.0f : 1.0f, getItemHolder.checkCondition2() ? getItemHolder.computeValue2() / 100.0f : 0.0f, getItemHolder.checkCondition2() ? getItemHolder.computeValue2() / 100.0f : 1.0f, getItemHolder.checkCondition2() ? getItemHolder.computeValue2() / 100.0f : 0.5f, getItemHolder.checkCondition2() ? getItemHolder.computeValue2() / 100.0f : 0.5f, getItemHolder.checkCondition2() ? getItemHolder.computeValue2() : 0, getItemHolder.checkCondition2() ? getItemHolder.computeValue2() : 0);
                                break;
                            }
                        case 36867:
                            if (!getItemHolder.checkCondition2()) {
                                break;
                            } else {
                                animationCommand.handleRatio2(getItemHolder.computeValue2() / 100.0f, getItemHolder.checkCondition2() ? getItemHolder.computeValue2() / 100.0f : 180.0f, getItemHolder.checkCondition2() ? getItemHolder.computeValue2() / 100.0f : 0.5f, getItemHolder.checkCondition2() ? getItemHolder.computeValue2() / 100.0f : 0.5f, getItemHolder.checkCondition2() ? getItemHolder.computeValue2() : 0, getItemHolder.checkCondition2() ? getItemHolder.computeValue2() : 0);
                                break;
                            }
                        case 36868:
                            if (!getItemHolder.checkCondition2()) {
                                break;
                            } else {
                                animationCommand.handleRatio3(getItemHolder.computeValue2() / 100.0f, getItemHolder.checkCondition2() ? getItemHolder.computeValue2() / 100.0f : 360.0f, getItemHolder.checkCondition2() ? getItemHolder.computeValue2() / 100.0f : 0.5f, getItemHolder.checkCondition2() ? getItemHolder.computeValue2() / 100.0f : 0.5f, getItemHolder.checkCondition2() ? getItemHolder.computeValue2() / 100.0f : 0.5f, getItemHolder.checkCondition2() ? getItemHolder.computeValue2() : 0, getItemHolder.checkCondition2() ? getItemHolder.computeValue2() : 0);
                                break;
                            }
                        default:
                            if (!getItemHolder.checkCondition()) {
                                break;
                            } else {
                                z = true;
                                i5 = getItemHolder.getStateValue4();
                                break;
                            }
                    }
                    i4 = i5;
                } else {
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public void setEventCallback(EventCallback eventCallback) {
        this.eventCallback = eventCallback;
    }
}
