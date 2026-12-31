package com.sds.android.ttpod.component.lockscreen.p101a.p102a;

import android.view.View;
import com.sds.android.ttpod.component.lockscreen.p101a.p103b.Property;
import com.sds.android.ttpod.component.lockscreen.p101a.p104c.p105a.AnimatorProxy;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.sds.android.ttpod.component.lockscreen.a.a.h */
/* loaded from: classes.dex */
public final class ObjectAnimator extends ValueAnimator {

    /* renamed from: h */
    private static final Map<String, Property> CONST_PROPERTY_MAP = new HashMap();

    /* renamed from: i */
    private Object data;

    /* renamed from: j */
    private String text;

    /* renamed from: k */
    private Property property;

    static {
        CONST_PROPERTY_MAP.put("alpha", PreHoneycombCompat.property);
        CONST_PROPERTY_MAP.put("pivotX", PreHoneycombCompat.property2);
        CONST_PROPERTY_MAP.put("pivotY", PreHoneycombCompat.property3);
        CONST_PROPERTY_MAP.put("translationX", PreHoneycombCompat.property4);
        CONST_PROPERTY_MAP.put("translationY", PreHoneycombCompat.property5);
        CONST_PROPERTY_MAP.put("rotation", PreHoneycombCompat.property6);
        CONST_PROPERTY_MAP.put("rotationX", PreHoneycombCompat.property7);
        CONST_PROPERTY_MAP.put("rotationY", PreHoneycombCompat.property8);
        CONST_PROPERTY_MAP.put("scaleX", PreHoneycombCompat.property9);
        CONST_PROPERTY_MAP.put("scaleY", PreHoneycombCompat.property10);
        CONST_PROPERTY_MAP.put("scrollX", PreHoneycombCompat.property11);
        CONST_PROPERTY_MAP.put("scrollY", PreHoneycombCompat.property12);
        CONST_PROPERTY_MAP.put("x", PreHoneycombCompat.property13);
        CONST_PROPERTY_MAP.put("y", PreHoneycombCompat.property14);
    }

    /* renamed from: a */
    public void updateContent4(String str) {
        if (this.propertyValuesHolderArray != null) {
            PropertyValuesHolder propertyValuesHolder = this.propertyValuesHolderArray[0];
            String getTextValue = propertyValuesHolder.getTextValue();
            propertyValuesHolder.setTextValue(str);
            this.propertyValuesHolderMap.remove(getTextValue);
            this.propertyValuesHolderMap.put(str, propertyValuesHolder);
        }
        this.text = str;
        this.isEnabled5 = false;
    }

    /* renamed from: a */
    public void handleProperty(Property property) {
        if (this.propertyValuesHolderArray != null) {
            PropertyValuesHolder propertyValuesHolder = this.propertyValuesHolderArray[0];
            String getTextValue = propertyValuesHolder.getTextValue();
            propertyValuesHolder.setProperty(property);
            this.propertyValuesHolderMap.remove(getTextValue);
            this.propertyValuesHolderMap.put(this.text, propertyValuesHolder);
        }
        if (this.property != null) {
            this.text = property.getTextValue();
        }
        this.property = property;
        this.isEnabled5 = false;
    }

    public ObjectAnimator() {
    }

    private ObjectAnimator(Object obj, String str) {
        this.data = obj;
        updateContent4(str);
    }

    /* renamed from: a */
    public static ObjectAnimator getObjectAnimator(Object obj, String str, int... iArr) {
        ObjectAnimator objectAnimator = new ObjectAnimator(obj, str);
        objectAnimator.updateContent5(iArr);
        return objectAnimator;
    }

    /* renamed from: a */
    public static ObjectAnimator getObjectAnimator2(Object obj, String str, float... fArr) {
        ObjectAnimator objectAnimator = new ObjectAnimator(obj, str);
        objectAnimator.updateContent6(fArr);
        return objectAnimator;
    }

    @Override // com.sds.android.ttpod.component.lockscreen.p101a.p102a.ValueAnimator
    /* renamed from: a */
    public void updateContent5(int... iArr) {
        if (this.propertyValuesHolderArray == null || this.propertyValuesHolderArray.length == 0) {
            if (this.property != null) {
                updateContent2(PropertyValuesHolder.getPropertyValuesHolder3((Property<?, Integer>) this.property, iArr));
                return;
            } else {
                updateContent2(PropertyValuesHolder.getPropertyValuesHolder(this.text, iArr));
                return;
            }
        }
        super.updateContent5(iArr);
    }

    @Override // com.sds.android.ttpod.component.lockscreen.p101a.p102a.ValueAnimator
    /* renamed from: a */
    public void updateContent6(float... fArr) {
        if (this.propertyValuesHolderArray == null || this.propertyValuesHolderArray.length == 0) {
            if (this.property != null) {
                updateContent2(PropertyValuesHolder.getPropertyValuesHolder4(this.property, fArr));
                return;
            } else {
                updateContent2(PropertyValuesHolder.getPropertyValuesHolder2(this.text, fArr));
                return;
            }
        }
        super.updateContent6(fArr);
    }

    @Override // com.sds.android.ttpod.component.lockscreen.p101a.p102a.ValueAnimator, com.sds.android.ttpod.component.lockscreen.p101a.p102a.Animator
    /* renamed from: a */
    public void performAction5() {
        super.performAction5();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.sds.android.ttpod.component.lockscreen.p101a.p102a.ValueAnimator
    /* renamed from: d */
    public void performAction3() {
        if (!this.isEnabled5) {
            if (this.property == null && AnimatorProxy.CONST_ENABLED && (this.data instanceof View) && CONST_PROPERTY_MAP.containsKey(this.text)) {
                handleProperty(CONST_PROPERTY_MAP.get(this.text));
            }
            int length = this.propertyValuesHolderArray.length;
            for (int i = 0; i < length; i++) {
                this.propertyValuesHolderArray[i].updateContent(this.data);
            }
            super.performAction3();
        }
    }

    @Override // com.sds.android.ttpod.component.lockscreen.p101a.p102a.ValueAnimator
    /* renamed from: a */
    public ObjectAnimator getValueAnimator(long j) {
        super.getValueAnimator(j);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.sds.android.ttpod.component.lockscreen.p101a.p102a.ValueAnimator
    /* renamed from: a */
    public void handleRatio(float f) {
        super.handleRatio(f);
        for (PropertyValuesHolder propertyValuesHolder : this.propertyValuesHolderArray) {
            propertyValuesHolder.updateContent2(this.data);
        }
    }

    @Override // com.sds.android.ttpod.component.lockscreen.p101a.p102a.ValueAnimator
    /* renamed from: e */
    public ObjectAnimator clone() {
        return (ObjectAnimator) super.clone();
    }

    @Override // com.sds.android.ttpod.component.lockscreen.p101a.p102a.ValueAnimator
    public String toString() {
        PropertyValuesHolder[] propertyValuesHolderArr = new PropertyValuesHolder[0];
        String str = "ObjectAnimator@" + Integer.toHexString(hashCode()) + ", target " + this.data;
        if (this.propertyValuesHolderArray != null) {
            int i = 0;
            while (i < this.propertyValuesHolderArray.length) {
                i++;
                str = str + "\n    " + propertyValuesHolderArr[i].toString();
            }
        }
        return str;
    }
}
