package com.sds.android.sdk.lib.util;

import java.lang.reflect.Method;

public class ReflectUtils {
    public static Method loadMethod(Class cls, String methodName, Class<?>... paramTypes) throws NoSuchMethodException {
        Method[] declaredMethods;
        DebugUtils.assertNotNull(cls, "cls");
        DebugUtils.assertNotNull(methodName, "methodName");
        try {
            return cls.getMethod(methodName, paramTypes);
        } catch (Exception e) {
            try {
                return cls.getDeclaredMethod(methodName, paramTypes);
            } catch (Exception e2) {
                Class currentClass = cls;
                do {
                    try {
                        declaredMethods = currentClass.getMethods();
                    } catch (Exception e3) {
                        declaredMethods = currentClass.getDeclaredMethods();
                    }
                    try {
                        for (Method method : declaredMethods) {
                            if (method.getName().equals(methodName) && isParameterTypesMatch(paramTypes, method.getParameterTypes())) {
                                return method;
                            }
                        }
                    } catch (Exception e4) {
                        e4.printStackTrace();
                        currentClass = currentClass.getSuperclass();
                        if (currentClass == null) {
                            throw new NoSuchMethodException(methodName + " not found in class " + cls.getName());
                        }
                    }
                    currentClass = currentClass.getSuperclass();
                } while (currentClass == null);
                throw new NoSuchMethodException(methodName + " not found in class " + cls.getName());
            }
        }
    }

    private static boolean isParameterTypesMatch(Class[] types1, Class[] types2) {
        if (types1 == null && types2 == null) {
            return true;
        }
        if (types1 == null || types2 == null || types1.length != types2.length) {
            return false;
        }
        int length = types1.length;
        for (int i = 0; i < length; i++) {
            if (!types1[i].getName().equals(types2[i].getName())) {
                return false;
            }
        }
        return true;
    }
}
