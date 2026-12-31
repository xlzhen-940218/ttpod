package com.sds.android.ttpod.activities.user;

import com.sds.android.ttpod.R;
import java.util.Calendar;
import java.util.concurrent.TimeUnit;

/* renamed from: com.sds.android.ttpod.activities.user.a */
/* loaded from: classes.dex */
public class BirthdayDate {

    /* renamed from: a */
    private final int stateValue;

    /* renamed from: b */
    private final int stateValue2;

    /* renamed from: c */
    private final int stateValue3;

    public BirthdayDate(int i, int i2, int i3) {
        this.stateValue = i;
        this.stateValue2 = i2;
        this.stateValue3 = i3;
    }

    public BirthdayDate(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(TimeUnit.SECONDS.toMillis(j));
        this.stateValue = calendar.get(1);
        this.stateValue2 = calendar.get(2);
        this.stateValue3 = calendar.get(5);
    }

    /* renamed from: a */
    public int getStateValue() {
        return this.stateValue;
    }

    /* renamed from: b */
    public int getStateValue2() {
        return this.stateValue2;
    }

    /* renamed from: c */
    public int getStateValue3() {
        return this.stateValue3;
    }

    public String toString() {
        return String.format("%d-%d-%d", Integer.valueOf(this.stateValue), Integer.valueOf(this.stateValue2 + 1), Integer.valueOf(this.stateValue3));
    }

    /* renamed from: d */
    public long computeValue4() {
        return TimeUnit.MILLISECONDS.toSeconds(computeValue3());
    }

    /* renamed from: e */
    public long computeValue3() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(this.stateValue, this.stateValue2, this.stateValue3);
        return calendar.getTimeInMillis();
    }

    public boolean equals(Object obj) {
        return (obj instanceof BirthdayDate) && this.stateValue == ((BirthdayDate) obj).stateValue && this.stateValue2 == ((BirthdayDate) obj).stateValue2 && this.stateValue3 == ((BirthdayDate) obj).stateValue3;
    }

    public int hashCode() {
        return (int) computeValue4();
    }

    /* renamed from: f */
    public int computeValue2() {
        switch (computeValue()) {
            case 0:
                return R.string.capricorn;
            case 1:
                return R.string.aquarius;
            case 2:
                return R.string.pisces;
            case 3:
                return R.string.aries;
            case 4:
                return R.string.taurus;
            case 5:
                return R.string.gemini;
            case 6:
                return R.string.cancer;
            case 7:
                return R.string.leo;
            case 8:
                return R.string.virgo;
            case 9:
                return R.string.libra;
            case 10:
                return R.string.scorpio;
            case 11:
                return R.string.sagittarius;
            default:
                return R.string.unknown;
        }
    }

    /* renamed from: g */
    public int computeValue() {
        switch (this.stateValue2) {
            case 0:
                return this.stateValue3 >= 20 ? 1 : 0;
            case 1:
                return this.stateValue3 < 20 ? 1 : 2;
            case 2:
                if (this.stateValue3 < 21) {
                    return 2;
                }
                return 3;
            case 3:
                if (this.stateValue3 < 21) {
                    return 3;
                }
                return 4;
            case 4:
                if (this.stateValue3 < 21) {
                    return 4;
                }
                return 5;
            case 5:
                if (this.stateValue3 < 22) {
                    return 5;
                }
                return 6;
            case 6:
                if (this.stateValue3 < 23) {
                    return 6;
                }
                return 7;
            case 7:
                if (this.stateValue3 < 23) {
                    return 7;
                }
                return 8;
            case 8:
                if (this.stateValue3 < 23) {
                    return 8;
                }
                return 9;
            case 9:
                if (this.stateValue3 < 23) {
                    return 9;
                }
                return 10;
            case 10:
                if (this.stateValue3 < 22) {
                    return 10;
                }
                return 11;
            case 11:
                return this.stateValue3 < 22 ? 11 : 0;
            default:
                return 0;
        }
    }
}
