package com.sds.android.ttpod.component.lockscreen.p101a.p102a;

import android.view.View;
import com.sds.android.ttpod.component.lockscreen.p101a.p103b.FloatProperty;
import com.sds.android.ttpod.component.lockscreen.p101a.p103b.IntProperty;
import com.sds.android.ttpod.component.lockscreen.p101a.p103b.Property;
import com.sds.android.ttpod.component.lockscreen.p101a.p104c.p105a.AnimatorProxy;

/* renamed from: com.sds.android.ttpod.component.lockscreen.a.a.i */
/* loaded from: classes.dex */
final class PreHoneycombCompat {

    /* renamed from: a */
    static Property<View, Float> property = new FloatProperty<View>("alpha") { // from class: com.sds.android.ttpod.component.lockscreen.a.a.i.1
        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p103b.FloatProperty
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void handleView2(View view, float f) {
            AnimatorProxy.getAnimatorProxy(view).handleRatio12(f);
        }

        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p103b.Property
        /* renamed from: a */
        public Float getInteger(View view) {
            return Float.valueOf(AnimatorProxy.getAnimatorProxy(view).getRatio8());
        }
    };

    /* renamed from: b */
    static Property<View, Float> property2 = new FloatProperty<View>("pivotX") { // from class: com.sds.android.ttpod.component.lockscreen.a.a.i.7
        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p103b.FloatProperty
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void handleView2(View view, float f) {
            AnimatorProxy.getAnimatorProxy(view).handleRatio11(f);
        }

        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p103b.Property
        /* renamed from: a */
        public Float getInteger(View view) {
            return Float.valueOf(AnimatorProxy.getAnimatorProxy(view).getRatio());
        }
    };

    /* renamed from: c */
    static Property<View, Float> property3 = new FloatProperty<View>("pivotY") { // from class: com.sds.android.ttpod.component.lockscreen.a.a.i.8
        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p103b.FloatProperty
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void handleView2(View view, float f) {
            AnimatorProxy.getAnimatorProxy(view).handleRatio10(f);
        }

        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p103b.Property
        /* renamed from: a */
        public Float getInteger(View view) {
            return Float.valueOf(AnimatorProxy.getAnimatorProxy(view).getRatio2());
        }
    };

    /* renamed from: d */
    static Property<View, Float> property4 = new FloatProperty<View>("translationX") { // from class: com.sds.android.ttpod.component.lockscreen.a.a.i.9
        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p103b.FloatProperty
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void handleView2(View view, float f) {
            AnimatorProxy.getAnimatorProxy(view).handleRatio4(f);
        }

        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p103b.Property
        /* renamed from: a */
        public Float getInteger(View view) {
            return Float.valueOf(AnimatorProxy.getAnimatorProxy(view).getRatio6());
        }
    };

    /* renamed from: e */
    static Property<View, Float> property5 = new FloatProperty<View>("translationY") { // from class: com.sds.android.ttpod.component.lockscreen.a.a.i.10
        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p103b.FloatProperty
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void handleView2(View view, float f) {
            AnimatorProxy.getAnimatorProxy(view).handleRatio3(f);
        }

        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p103b.Property
        /* renamed from: a */
        public Float getInteger(View view) {
            return Float.valueOf(AnimatorProxy.getAnimatorProxy(view).getRatio7());
        }
    };

    /* renamed from: f */
    static Property<View, Float> property6 = new FloatProperty<View>("rotation") { // from class: com.sds.android.ttpod.component.lockscreen.a.a.i.11
        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p103b.FloatProperty
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void handleView2(View view, float f) {
            AnimatorProxy.getAnimatorProxy(view).handleRatio9(f);
        }

        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p103b.Property
        /* renamed from: a */
        public Float getInteger(View view) {
            return Float.valueOf(AnimatorProxy.getAnimatorProxy(view).getRatio5());
        }
    };

    /* renamed from: g */
    static Property<View, Float> property7 = new FloatProperty<View>("rotationX") { // from class: com.sds.android.ttpod.component.lockscreen.a.a.i.12
        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p103b.FloatProperty
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void handleView2(View view, float f) {
            AnimatorProxy.getAnimatorProxy(view).handleRatio8(f);
        }

        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p103b.Property
        /* renamed from: a */
        public Float getInteger(View view) {
            return Float.valueOf(AnimatorProxy.getAnimatorProxy(view).getRatio3());
        }
    };

    /* renamed from: h */
    static Property<View, Float> property8 = new FloatProperty<View>("rotationY") { // from class: com.sds.android.ttpod.component.lockscreen.a.a.i.13
        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p103b.FloatProperty
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void handleView2(View view, float f) {
            AnimatorProxy.getAnimatorProxy(view).handleRatio7(f);
        }

        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p103b.Property
        /* renamed from: a */
        public Float getInteger(View view) {
            return Float.valueOf(AnimatorProxy.getAnimatorProxy(view).getRatio4());
        }
    };

    /* renamed from: i */
    static Property<View, Float> property9 = new FloatProperty<View>("scaleX") { // from class: com.sds.android.ttpod.component.lockscreen.a.a.i.14
        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p103b.FloatProperty
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void handleView2(View view, float f) {
            AnimatorProxy.getAnimatorProxy(view).handleRatio6(f);
        }

        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p103b.Property
        /* renamed from: a */
        public Float getInteger(View view) {
            return Float.valueOf(AnimatorProxy.getAnimatorProxy(view).getRatio9());
        }
    };

    /* renamed from: j */
    static Property<View, Float> property10 = new FloatProperty<View>("scaleY") { // from class: com.sds.android.ttpod.component.lockscreen.a.a.i.2
        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p103b.FloatProperty
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void handleView2(View view, float f) {
            AnimatorProxy.getAnimatorProxy(view).handleRatio5(f);
        }

        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p103b.Property
        /* renamed from: a */
        public Float getInteger(View view) {
            return Float.valueOf(AnimatorProxy.getAnimatorProxy(view).getRatio10());
        }
    };

    /* renamed from: k */
    static Property<View, Integer> property11 = new IntProperty<View>("scrollX") { // from class: com.sds.android.ttpod.component.lockscreen.a.a.i.3
        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p103b.IntProperty
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void handleView(View view, int i) {
            AnimatorProxy.getAnimatorProxy(view).updateContent2(i);
        }

        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p103b.Property
        /* renamed from: a */
        public Integer getInteger(View view) {
            return Integer.valueOf(AnimatorProxy.getAnimatorProxy(view).computeValue4());
        }
    };

    /* renamed from: l */
    static Property<View, Integer> property12 = new IntProperty<View>("scrollY") { // from class: com.sds.android.ttpod.component.lockscreen.a.a.i.4
        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p103b.IntProperty
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void handleView(View view, int i) {
            AnimatorProxy.getAnimatorProxy(view).updateContent(i);
        }

        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p103b.Property
        /* renamed from: a */
        public Integer getInteger(View view) {
            return Integer.valueOf(AnimatorProxy.getAnimatorProxy(view).computeValue3());
        }
    };

    /* renamed from: m */
    static Property<View, Float> property13 = new FloatProperty<View>("x") { // from class: com.sds.android.ttpod.component.lockscreen.a.a.i.5
        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p103b.FloatProperty
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void handleView2(View view, float f) {
            AnimatorProxy.getAnimatorProxy(view).handleRatio2(f);
        }

        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p103b.Property
        /* renamed from: a */
        public Float getInteger(View view) {
            return Float.valueOf(AnimatorProxy.getAnimatorProxy(view).computeValue2());
        }
    };

    /* renamed from: n */
    static Property<View, Float> property14 = new FloatProperty<View>("y") { // from class: com.sds.android.ttpod.component.lockscreen.a.a.i.6
        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p103b.FloatProperty
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void handleView2(View view, float f) {
            AnimatorProxy.getAnimatorProxy(view).handleRatio(f);
        }

        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p103b.Property
        /* renamed from: a */
        public Float getInteger(View view) {
            return Float.valueOf(AnimatorProxy.getAnimatorProxy(view).computeValue());
        }
    };
}
