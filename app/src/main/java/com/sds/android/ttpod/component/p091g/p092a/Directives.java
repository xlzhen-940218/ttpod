package com.sds.android.ttpod.component.p091g.p092a;

import androidx.core.internal.view.SupportMenu;

/* renamed from: com.sds.android.ttpod.component.g.a.b */
/* loaded from: classes.dex */
public class Directives {

    /* renamed from: a */
    private int stateValue = 0;

    /* renamed from: b */
    private int[] intArray;

    public Directives(int[] iArr) {
        this.intArray = iArr;
    }

    /* renamed from: a */
    public boolean checkCondition3() {
        return this.stateValue < this.intArray.length && this.intArray[this.stateValue] != -1;
    }

    /* renamed from: a */
    public void handleC1217a2(ItemHolder c1217a) {
        c1217a.updateContent(this.stateValue);
        this.stateValue += c1217a.computeValue();
    }

    /* renamed from: b */
    public ItemHolder getItemHolder() {
        return new ItemHolder();
    }

    /* renamed from: a */
    public void handleC1217a(ItemHolder c1217a, int i) {
        c1217a.updateContent(i);
    }

    /* renamed from: c */
    public void performAction() {
        this.stateValue = 0;
    }

    /* compiled from: Directives.java */
    /* renamed from: com.sds.android.ttpod.component.g.a.b$a */
    /* loaded from: classes.dex */
    public final class ItemHolder {

        /* renamed from: b */
        private int stateValue2;

        /* renamed from: c */
        private int stateValue3;

        /* renamed from: d */
        private int stateValue4;

        /* renamed from: e */
        private int stateValue5;

        private ItemHolder() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void updateContent(int i) {
            int i2;
            this.stateValue4 = i;
            int i3 = i + 1;
            this.stateValue2 = Directives.this.intArray[i];
            if (this.stateValue2 != 0 && this.stateValue2 != -1 && i3 < Directives.this.intArray.length) {
                i2 = i3 + 1;
                this.stateValue3 = Directives.this.intArray[i3];
            } else {
                this.stateValue3 = 0;
                i2 = i3;
            }
            this.stateValue5 = i2;
        }

        /* renamed from: a */
        public boolean checkCondition2() {
            return this.stateValue5 < this.stateValue4 + computeValue() && this.stateValue5 < Directives.this.intArray.length;
        }

        /* renamed from: b */
        public int computeValue2() {
            int[] iArr = Directives.this.intArray;
            int i = this.stateValue5;
            this.stateValue5 = i + 1;
            return iArr[i];
        }

        /* renamed from: c */
        public boolean checkCondition() {
            return (this.stateValue2 & SupportMenu.CATEGORY_MASK) != 0;
        }

        /* renamed from: d */
        public int getStateValue2() {
            return this.stateValue2;
        }

        /* renamed from: e */
        public int getStateValue4() {
            return this.stateValue4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f */
        public int computeValue() {
            if (this.stateValue2 == 0) {
                return 1;
            }
            return this.stateValue3 + 2;
        }
    }
}
