package com.sds.android.sdk.lib.p061c.p062a;

import android.content.ContentValues;

public class MappingPolicy {
    public static boolean isSupportedType(Class cls) {
        return cls == String.class || cls == Long.class || cls == Integer.class || cls == Double.class || cls == Float.class || cls == Short.class || cls == Boolean.class || cls == Byte.class || cls == Character.class;
    }

    public static String getSqlType(Class cls) {
        if (cls == String.class) {
            return "TEXT";
        }
        if (cls == Long.class) {
            return "INT8";
        }
        if (cls == Integer.class) {
            return "INTEGER";
        }
        if (cls == Double.class) {
            return "DOUBLE";
        }
        if (cls == Float.class) {
            return "FLOAT";
        }
        if (cls == Short.class) {
            return "SHORT";
        }
        if (cls == Boolean.class) {
            return "BOOLEAN";
        }
        if (cls == Byte.class || cls == Character.class) {
            return "SHORT";
        }
        return null;
    }

    private static Object toStringValue(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    private static Object toLongValue(Object obj) {
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof Long)) {
            if (obj instanceof Integer) {
                return Long.valueOf(((Integer) obj).longValue());
            }
            if (obj instanceof Double) {
                return Long.valueOf(((Double) obj).longValue());
            }
            if (obj instanceof Float) {
                return Long.valueOf(((Float) obj).longValue());
            }
            if (obj instanceof Short) {
                return Long.valueOf(((Short) obj).longValue());
            }
            if (obj instanceof Boolean) {
                return Long.valueOf(((Boolean) obj).booleanValue() ? 1L : 0L);
            } else if (obj instanceof Byte) {
                return Long.valueOf(((Byte) obj).longValue());
            } else {
                if (obj instanceof Character) {
                    return Long.valueOf(((Character) obj).charValue());
                }
                try {
                    return Long.valueOf(Long.parseLong(obj.toString()));
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                }
            }
        }
        return obj;
    }

    private static Object toIntegerValue(Object obj) {
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof Integer)) {
            if (obj instanceof Long) {
                return Integer.valueOf(((Long) obj).intValue());
            }
            if (obj instanceof Double) {
                return Integer.valueOf(((Double) obj).intValue());
            }
            if (obj instanceof Float) {
                return Integer.valueOf(((Float) obj).intValue());
            }
            if (obj instanceof Short) {
                return Integer.valueOf(((Short) obj).intValue());
            }
            if (obj instanceof Boolean) {
                return Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
            } else if (obj instanceof Byte) {
                return Integer.valueOf(((Byte) obj).intValue());
            } else {
                if (obj instanceof Character) {
                    return Integer.valueOf(((Character) obj).charValue());
                }
                try {
                    return Integer.valueOf(Integer.parseInt(obj.toString()));
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                }
            }
        }
        return obj;
    }

    private static Object toDoubleValue(Object obj) {
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof Double)) {
            if (obj instanceof Long) {
                return Double.valueOf(((Long) obj).doubleValue());
            }
            if (obj instanceof Integer) {
                return Double.valueOf(((Integer) obj).doubleValue());
            }
            if (obj instanceof Float) {
                return Double.valueOf(((Float) obj).doubleValue());
            }
            if (obj instanceof Short) {
                return Double.valueOf(((Short) obj).doubleValue());
            }
            if (obj instanceof Boolean) {
                return Double.valueOf(((Boolean) obj).booleanValue() ? 1.0d : 0.0d);
            } else if (obj instanceof Byte) {
                return Double.valueOf(((Byte) obj).doubleValue());
            } else {
                if (obj instanceof Character) {
                    return Double.valueOf(((Character) obj).charValue());
                }
                try {
                    return Double.valueOf(Double.parseDouble(obj.toString()));
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                }
            }
        }
        return obj;
    }

    private static Object toFloatValue(Object obj) {
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof Float)) {
            if (obj instanceof Long) {
                return Float.valueOf(((Long) obj).floatValue());
            }
            if (obj instanceof Integer) {
                return Float.valueOf(((Integer) obj).floatValue());
            }
            if (obj instanceof Double) {
                return Float.valueOf(((Double) obj).floatValue());
            }
            if (obj instanceof Short) {
                return Float.valueOf(((Short) obj).floatValue());
            }
            if (obj instanceof Boolean) {
                return Float.valueOf(((Boolean) obj).booleanValue() ? 1.0f : 0.0f);
            } else if (obj instanceof Byte) {
                return Float.valueOf(((Byte) obj).floatValue());
            } else {
                if (obj instanceof Character) {
                    return Float.valueOf(((Character) obj).charValue());
                }
                try {
                    return Float.valueOf(Float.parseFloat(obj.toString()));
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                }
            }
        }
        return obj;
    }

    private static Object toShortValue(Object obj) {
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof Short)) {
            if (obj instanceof Long) {
                return Short.valueOf(((Long) obj).shortValue());
            }
            if (obj instanceof Integer) {
                return Short.valueOf(((Integer) obj).shortValue());
            }
            if (obj instanceof Double) {
                return Short.valueOf(((Double) obj).shortValue());
            }
            if (obj instanceof Float) {
                return Short.valueOf(((Float) obj).shortValue());
            }
            if (obj instanceof Boolean) {
                return Short.valueOf(((Boolean) obj).booleanValue() ? (short) 1 : (short) 0);
            } else if (obj instanceof Byte) {
                return Short.valueOf(((Byte) obj).shortValue());
            } else {
                if (obj instanceof Character) {
                    return Short.valueOf((short) ((Character) obj).charValue());
                }
                try {
                    return Short.valueOf(Short.parseShort(obj.toString()));
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                }
            }
        }
        return obj;
    }

    private static Object toBooleanValue(Object obj) {
        boolean result;
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof Boolean)) {
            if (obj instanceof Long) {
                return Boolean.valueOf(((Long) obj).longValue() != 0);
            } else if (obj instanceof Integer) {
                return Boolean.valueOf(((Integer) obj).intValue() != 0);
            } else if (obj instanceof Double) {
                return Boolean.valueOf(((Double) obj).doubleValue() != 0.0d);
            } else if (obj instanceof Float) {
                return Boolean.valueOf(((Float) obj).floatValue() != 0.0f);
            } else if (obj instanceof Short) {
                return Boolean.valueOf(((Short) obj).shortValue() != 0);
            } else if (obj instanceof Byte) {
                return Boolean.valueOf(((Byte) obj).byteValue() != 0);
            } else if (obj instanceof Character) {
                return Boolean.valueOf(((Character) obj).charValue() != 0);
            } else {
                try {
                    String str = obj.toString();
                    if (str.equalsIgnoreCase("true")) {
                        result = true;
                    } else if (str.equalsIgnoreCase("false")) {
                        result = false;
                    } else {
                        result = Double.parseDouble(str) != 0.0d;
                    }
                    return result;
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                }
            }
        }
        return obj;
    }

    private static Object toByteValue(Object obj) {
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof Byte)) {
            if (obj instanceof Long) {
                return Byte.valueOf(((Long) obj).byteValue());
            }
            if (obj instanceof Integer) {
                return Byte.valueOf(((Integer) obj).byteValue());
            }
            if (obj instanceof Double) {
                return Byte.valueOf(((Double) obj).byteValue());
            }
            if (obj instanceof Float) {
                return Byte.valueOf(((Float) obj).byteValue());
            }
            if (obj instanceof Short) {
                return Byte.valueOf(((Short) obj).byteValue());
            }
            if (obj instanceof Boolean) {
                return Byte.valueOf(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
            } else if (obj instanceof Character) {
                return Byte.valueOf((byte) ((Character) obj).charValue());
            } else {
                try {
                    return Byte.valueOf(Byte.parseByte(obj.toString()));
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                }
            }
        }
        return obj;
    }

    private static Object toCharValue(Object obj) {
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof Character)) {
            if (obj instanceof Long) {
                return Character.valueOf((char) ((Long) obj).shortValue());
            }
            if (obj instanceof Integer) {
                return Character.valueOf((char) ((Integer) obj).shortValue());
            }
            if (obj instanceof Double) {
                return Character.valueOf((char) ((Double) obj).shortValue());
            }
            if (obj instanceof Float) {
                return Character.valueOf((char) ((Float) obj).shortValue());
            }
            if (obj instanceof Short) {
                return Character.valueOf((char) ((Short) obj).shortValue());
            }
            if (obj instanceof Boolean) {
                return Character.valueOf(((Boolean) obj).booleanValue() ? (char) 1 : (char) 0);
            } else if (obj instanceof Byte) {
                return Character.valueOf((char) ((Byte) obj).shortValue());
            } else {
                try {
                    String str = obj.toString();
                    if (str.length() <= 0) {
                        return null;
                    }
                    return Character.valueOf(str.charAt(0));
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                }
            }
        }
        return obj;
    }

    public static Object convertValue(Object obj, Class targetType) {
        if (targetType == String.class) {
            return toStringValue(obj);
        }
        if (targetType == Long.class) {
            return toLongValue(obj);
        }
        if (targetType == Integer.class) {
            return toIntegerValue(obj);
        }
        if (targetType == Double.class) {
            return toDoubleValue(obj);
        }
        if (targetType == Float.class) {
            return toFloatValue(obj);
        }
        if (targetType == Short.class) {
            return toShortValue(obj);
        }
        if (targetType == Boolean.class) {
            return toBooleanValue(obj);
        }
        if (targetType == Byte.class) {
            return toByteValue(obj);
        }
        if (targetType == Character.class) {
            return toCharValue(obj);
        }
        return null;
    }

    static void putContentValue(ContentValues contentValues, String key, Object value) {
        if (value == null) {
            contentValues.putNull(key);
        } else if (value.getClass() == String.class) {
            contentValues.put(key, (String) value);
        } else if (value.getClass() == Long.class) {
            contentValues.put(key, (Long) value);
        } else if (value.getClass() == Integer.class) {
            contentValues.put(key, (Integer) value);
        } else if (value.getClass() == Double.class) {
            contentValues.put(key, (Double) value);
        } else if (value.getClass() == Float.class) {
            contentValues.put(key, (Float) value);
        } else if (value.getClass() == Short.class) {
            contentValues.put(key, (Short) value);
        } else if (value.getClass() == Boolean.class) {
            contentValues.put(key, (Boolean) value);
        } else if (value.getClass() == Byte.class) {
            contentValues.put(key, (Byte) value);
        } else if (value.getClass() == Character.class) {
            contentValues.put(key, Short.valueOf((short) ((Character) value).charValue()));
        } else {
            throw new ClassCastException("");
        }
    }
}
