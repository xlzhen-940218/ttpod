package com.sds.android.ttpod.component.lockscreen.p101a.p102a;

import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.component.lockscreen.p101a.p103b.FloatProperty;
import com.sds.android.ttpod.component.lockscreen.p101a.p103b.IntProperty;
import com.sds.android.ttpod.component.lockscreen.p101a.p103b.Property;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: com.sds.android.ttpod.component.lockscreen.a.a.j */
/* loaded from: classes.dex */
public class PropertyValuesHolder implements Cloneable {

    /* renamed from: i */
    private static final TypeEvaluator CONST_TYPE_EVALUATOR = new IntEvaluator();

    /* renamed from: j */
    private static final TypeEvaluator CONST_TYPE_EVALUATOR2 = new FloatEvaluator();

    /* renamed from: k */
    private static Class[] classArray = {Float.TYPE, Float.class, Double.TYPE, Integer.TYPE, Double.class, Integer.class};

    /* renamed from: l */
    private static Class[] classArray2 = {Integer.TYPE, Integer.class, Float.TYPE, Double.TYPE, Float.class, Double.class};

    /* renamed from: m */
    private static Class[] classArray3 = {Double.TYPE, Double.class, Float.TYPE, Integer.TYPE, Float.class, Integer.class};

    /* renamed from: n */
    private static final HashMap<Class, HashMap<String, Method>> CONST_METHOD_MAP = new HashMap<>();

    /* renamed from: o */
    private static final HashMap<Class, HashMap<String, Method>> CONST_METHOD_MAP2 = new HashMap<>();

    /* renamed from: a */
    String text;

    /* renamed from: b */
    protected Property property;

    /* renamed from: c */
    Method method;

    /* renamed from: d */
    Class fieldVal;

    /* renamed from: e */
    KeyframeSet keyframeSet;

    /* renamed from: f */
    final ReentrantReadWriteLock reentrantReadWriteLock;

    /* renamed from: g */
    final Object[] objectArray;

    /* renamed from: h */
    private Method method2;

    /* renamed from: p */
    private TypeEvaluator typeEvaluator;

    /* renamed from: q */
    private Object data;

    private PropertyValuesHolder(String str) {
        this.method = null;
        this.method2 = null;
        this.keyframeSet = null;
        this.reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.objectArray = new Object[1];
        this.text = str;
    }

    private PropertyValuesHolder(Property property) {
        this.method = null;
        this.method2 = null;
        this.keyframeSet = null;
        this.reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.objectArray = new Object[1];
        this.property = property;
        if (property != null) {
            this.text = property.getTextValue();
        }
    }

    /* renamed from: a */
    public static PropertyValuesHolder getPropertyValuesHolder(String str, int... iArr) {
        return new CustomPropertyValuesHolder2(str, iArr);
    }

    /* renamed from: a */
    public static PropertyValuesHolder getPropertyValuesHolder3(Property<?, Integer> property, int... iArr) {
        return new CustomPropertyValuesHolder2(property, iArr);
    }

    /* renamed from: a */
    public static PropertyValuesHolder getPropertyValuesHolder2(String str, float... fArr) {
        return new CustomPropertyValuesHolder(str, fArr);
    }

    /* renamed from: a */
    public static PropertyValuesHolder getPropertyValuesHolder4(Property<?, Float> property, float... fArr) {
        return new CustomPropertyValuesHolder(property, fArr);
    }

    /* renamed from: a */
    public void updateContent3(int... iArr) {
        this.fieldVal = Integer.TYPE;
        this.keyframeSet = KeyframeSet.getKeyframeSet(iArr);
    }

    /* renamed from: a */
    public void updateContent4(float... fArr) {
        this.fieldVal = Float.TYPE;
        this.keyframeSet = KeyframeSet.getKeyframeSet2(fArr);
    }

    /* renamed from: a */
    private Method getMethod2(Class cls, String str, Class cls2) {
        Method method;
        Class<?>[] clsArr;
        Method method2 = null;
        String buildText = buildText(str, this.text);
        if (cls2 == null) {
            try {
                return cls.getMethod(buildText, (Class<?>[]) null);
            } catch (NoSuchMethodException e) {
                try {
                    method = cls.getDeclaredMethod(buildText, (Class<?>[]) null);
                } catch (NoSuchMethodException e2) {
                    method = null;
                }
                method.setAccessible(true);
                return method;
            }
        }
        Class<?>[] clsArr2 = new Class[1];
        if (this.fieldVal.equals(Float.class)) {
            clsArr = classArray;
        } else if (this.fieldVal.equals(Integer.class)) {
            clsArr = classArray2;
        } else {
            clsArr = this.fieldVal.equals(Double.class) ? classArray3 : new Class[]{this.fieldVal};
        }
        for (Class<?> cls3 : clsArr) {
            clsArr2[0] = cls3;
            try {
                method2 = cls.getMethod(buildText, clsArr2);
                this.fieldVal = cls3;
                return method2;
            } catch (NoSuchMethodException e4) {
                try {
                    method2 = cls.getDeclaredMethod(buildText, clsArr2);
                    method2.setAccessible(true);
                    this.fieldVal = cls3;
                    return method2;
                } catch (NoSuchMethodException e5) {
                }
            }
        }
        LogUtils.error("PropertyValuesHolder", "Couldn't find setter/getter for property " + this.text + " with value type " + this.fieldVal);
        return method2;
    }

    /* renamed from: a */
    private Method getMethod(Class cls, HashMap<Class, HashMap<String, Method>> hashMap, String str, Class cls2) {
        Method method = null;
        try {
            this.reentrantReadWriteLock.writeLock().lock();
            HashMap<String, Method> hashMap2 = hashMap.get(cls);
            if (hashMap2 != null) {
                method = hashMap2.get(this.text);
            }
            if (method == null) {
                method = getMethod2(cls, str, cls2);
                if (hashMap2 == null) {
                    hashMap2 = new HashMap<>();
                    hashMap.put(cls, hashMap2);
                }
                hashMap2.put(this.text, method);
            }
            Method method2 = method;
            return method2;
        } finally {
            this.reentrantReadWriteLock.writeLock().unlock();
        }
    }

    /* renamed from: a */
    void handleClass2(Class cls) {
        this.method = getMethod(cls, CONST_METHOD_MAP, "set", this.fieldVal);
    }

    /* renamed from: b */
    private void handleClass(Class cls) {
        this.method2 = getMethod(cls, CONST_METHOD_MAP2, "get", null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void updateContent(Object obj) {
        if (this.property != null) {
            try {
                this.property.getInteger(obj);
                Iterator<Keyframe> it = this.keyframeSet.keyframeList.iterator();
                while (it.hasNext()) {
                    Keyframe next = it.next();
                    if (!next.isEnabledState()) {
                        next.updateContent(this.property.getInteger(obj));
                    }
                }
                return;
            } catch (ClassCastException e) {
                LogUtils.error("PropertyValuesHolder", "No such property (" + this.property.getTextValue() + ") on target object " + obj + ". Trying reflection instead");
                this.property = null;
            }
        }
        Class<?> cls = obj.getClass();
        if (this.method == null) {
            handleClass2((Class) cls);
        }
        Iterator<Keyframe> it2 = this.keyframeSet.keyframeList.iterator();
        while (it2.hasNext()) {
            Keyframe next2 = it2.next();
            if (!next2.isEnabledState()) {
                if (this.method2 == null) {
                    handleClass((Class) cls);
                }
                try {
                    next2.updateContent(this.method2.invoke(obj, new Object[0]));
                } catch (IllegalAccessException e2) {
                    LogUtils.error("PropertyValuesHolder", e2.toString());
                } catch (InvocationTargetException e3) {
                    LogUtils.error("PropertyValuesHolder", e3.toString());
                }
            }
        }
    }

    @Override // 
    /* renamed from: a */
    public PropertyValuesHolder clone() {
        try {
            PropertyValuesHolder propertyValuesHolder = (PropertyValuesHolder) super.clone();
            propertyValuesHolder.text = this.text;
            propertyValuesHolder.property = this.property;
            propertyValuesHolder.keyframeSet = this.keyframeSet.clone();
            propertyValuesHolder.typeEvaluator = this.typeEvaluator;
            return propertyValuesHolder;
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void updateContent2(Object obj) {
        if (this.property != null) {
            this.property.handleT3(obj, resolveResult());
        }
        if (this.method != null) {
            try {
                this.objectArray[0] = resolveResult();
                this.method.invoke(obj, this.objectArray);
            } catch (IllegalAccessException e) {
                LogUtils.error("PropertyValuesHolder", e.toString());
            } catch (InvocationTargetException e2) {
                LogUtils.error("PropertyValuesHolder", e2.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void performAction() {
        TypeEvaluator typeEvaluator;
        if (this.typeEvaluator == null) {
            if (this.fieldVal == Integer.class) {
                typeEvaluator = CONST_TYPE_EVALUATOR;
            } else {
                typeEvaluator = this.fieldVal == Float.class ? CONST_TYPE_EVALUATOR2 : null;
            }
            this.typeEvaluator = typeEvaluator;
        }
        if (this.typeEvaluator != null) {
            this.keyframeSet.setTypeEvaluator(this.typeEvaluator);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void handleRatio(float f) {
        this.data = this.keyframeSet.resolveResult(f);
    }

    /* renamed from: a */
    public void setTextValue(String str) {
        this.text = str;
    }

    /* renamed from: a */
    public void setProperty(Property property) {
        this.property = property;
    }

    /* renamed from: c */
    public String getTextValue() {
        return this.text;
    }

    /* renamed from: d */
    Object resolveResult() {
        return this.data;
    }

    public String toString() {
        return this.text + ": " + this.keyframeSet.toString();
    }

    /* renamed from: a */
    static String buildText(String str, String str2) {
        if (str2 != null && str2.length() != 0) {
            char upperCase = Character.toUpperCase(str2.charAt(0));
            return str + upperCase + str2.substring(1);
        }
        return str;
    }

    /* compiled from: PropertyValuesHolder.java */
    /* renamed from: com.sds.android.ttpod.component.lockscreen.a.a.j$b */
    /* loaded from: classes.dex */
    static class CustomPropertyValuesHolder2 extends PropertyValuesHolder {

        /* renamed from: h */
        IntKeyframeSet intKeyframeSet;

        /* renamed from: i */
        int stateValue;

        /* renamed from: j */
        private IntProperty intProperty;

        public CustomPropertyValuesHolder2(String str, int... iArr) {
            super(str);
            updateContent3(iArr);
        }

        public CustomPropertyValuesHolder2(Property property, int... iArr) {
            super(property);
            updateContent3(iArr);
            if (property instanceof IntProperty) {
                this.intProperty = (IntProperty) this.property;
            }
        }

        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p102a.PropertyValuesHolder
        /* renamed from: a */
        public void updateContent3(int... iArr) {
            super.updateContent3(iArr);
            this.intKeyframeSet = (IntKeyframeSet) this.keyframeSet;
        }

        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p102a.PropertyValuesHolder
        /* renamed from: a */
        public void handleRatio(float f) {
            this.stateValue = this.intKeyframeSet.computeValue(f);
        }

        @Override
            // com.sds.android.ttpod.component.lockscreen.p101a.p102a.PropertyValuesHolder
            /* renamed from: d */
        Object resolveResult() {
            return Integer.valueOf(this.stateValue);
        }

        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p102a.PropertyValuesHolder
        /* renamed from: e */
        public CustomPropertyValuesHolder2 clone() {
            CustomPropertyValuesHolder2 c1302b = (CustomPropertyValuesHolder2) super.clone();
            c1302b.intKeyframeSet = (IntKeyframeSet) c1302b.keyframeSet;
            return c1302b;
        }

        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p102a.PropertyValuesHolder
        /* renamed from: b */
        public void updateContent2(Object obj) {
            if (this.intProperty != null) {
                this.intProperty.handleView((IntProperty) obj, this.stateValue);
            } else if (this.property != null) {
                this.property.handleT3(obj, Integer.valueOf(this.stateValue));
            } else if (this.method != null) {
                try {
                    this.objectArray[0] = Integer.valueOf(this.stateValue);
                    this.method.invoke(obj, this.objectArray);
                } catch (IllegalAccessException e) {
                    LogUtils.error("PropertyValuesHolder", e.toString());
                } catch (InvocationTargetException e2) {
                    LogUtils.error("PropertyValuesHolder", e2.toString());
                }
            }
        }

        @Override
            // com.sds.android.ttpod.component.lockscreen.p101a.p102a.PropertyValuesHolder
            /* renamed from: a */
        void handleClass2(Class cls) {
            if (this.property == null) {
                super.handleClass2(cls);
            }
        }
    }

    /* compiled from: PropertyValuesHolder.java */
    /* renamed from: com.sds.android.ttpod.component.lockscreen.a.a.j$a */
    /* loaded from: classes.dex */
    static class CustomPropertyValuesHolder extends PropertyValuesHolder {

        /* renamed from: h */
        FloatKeyframeSet floatKeyframeSet;

        /* renamed from: i */
        float ratio;

        /* renamed from: j */
        private FloatProperty floatProperty;

        public CustomPropertyValuesHolder(String str, float... fArr) {
            super(str);
            updateContent4(fArr);
        }

        public CustomPropertyValuesHolder(Property property, float... fArr) {
            super(property);
            updateContent4(fArr);
            if (property instanceof FloatProperty) {
                this.floatProperty = (FloatProperty) this.property;
            }
        }

        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p102a.PropertyValuesHolder
        /* renamed from: a */
        public void updateContent4(float... fArr) {
            super.updateContent4(fArr);
            this.floatKeyframeSet = (FloatKeyframeSet) this.keyframeSet;
        }

        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p102a.PropertyValuesHolder
        /* renamed from: a */
        public void handleRatio(float f) {
            this.ratio = this.floatKeyframeSet.computeValue2(f);
        }

        @Override
            // com.sds.android.ttpod.component.lockscreen.p101a.p102a.PropertyValuesHolder
            /* renamed from: d */
        Object resolveResult() {
            return Float.valueOf(this.ratio);
        }

        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p102a.PropertyValuesHolder
        /* renamed from: e */
        public CustomPropertyValuesHolder clone() {
            CustomPropertyValuesHolder c1301a = (CustomPropertyValuesHolder) super.clone();
            c1301a.floatKeyframeSet = (FloatKeyframeSet) c1301a.keyframeSet;
            return c1301a;
        }

        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p102a.PropertyValuesHolder
        /* renamed from: b */
        public void updateContent2(Object obj) {
            if (this.floatProperty != null) {
                this.floatProperty.handleView2((FloatProperty) obj, this.ratio);
            } else if (this.property != null) {
                this.property.handleT3(obj, Float.valueOf(this.ratio));
            } else if (this.method != null) {
                try {
                    this.objectArray[0] = Float.valueOf(this.ratio);
                    this.method.invoke(obj, this.objectArray);
                } catch (IllegalAccessException e) {
                    LogUtils.error("PropertyValuesHolder", e.toString());
                } catch (InvocationTargetException e2) {
                    LogUtils.error("PropertyValuesHolder", e2.toString());
                }
            }
        }

        @Override
            // com.sds.android.ttpod.component.lockscreen.p101a.p102a.PropertyValuesHolder
            /* renamed from: a */
        void handleClass2(Class cls) {
            if (this.property == null) {
                super.handleClass2(cls);
            }
        }
    }
}
