package com.sds.android.ttpod.framework.modules.skin;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.sds.android.sdk.lib.util.SDKVersionUtils;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.skin.serialskin.SBitmap;
import com.sds.android.ttpod.framework.modules.skin.serialskin.SFont;
import com.sds.android.ttpod.framework.modules.skin.serialskin.SSkinInfo;
import com.sds.android.ttpod.framework.modules.skin.serialskin.SerializableSkin;
import com.sds.android.ttpod.framework.modules.skin.p130c.BitmapDrawableCreator;
import com.sds.android.ttpod.framework.modules.skin.p130c.ColorDrawableCreator;
import com.sds.android.ttpod.framework.modules.skin.p130c.DrawableCreator;
import com.sds.android.ttpod.framework.modules.skin.p130c.StateListDrawableCreator;
import com.sds.android.ttpod.framework.modules.skin.p130c.ValueParser;
import com.sds.android.ttpod.framework.modules.skin.p130c.ViewWrapper;
import com.sds.android.ttpod.framework.p106a.BitmapUtils;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;

/* renamed from: com.sds.android.ttpod.framework.modules.skin.j */
/* loaded from: classes.dex */
public class SkinCache extends SkinReader {

    /* renamed from: a */
    private HashMap<String, Bitmap> imageBitMaps = new HashMap<>();

    /* renamed from: c */
    private HashMap<String, DrawableCreator> imageDrawableCreatorMaps = new HashMap<>();

    /* renamed from: d */
    private HashMap<String, Typeface> typefaceMaps = new HashMap<>();

    /* renamed from: e */
    private String path = null;

    /* renamed from: f */
    private SerializableSkin serializableSkin = null;

    /* renamed from: g */
    private SSkinInfo sSkinInfo = null;

    /* renamed from: h */
    private long lastModified = 0;

    /* renamed from: i */
    private String name;

    /* renamed from: j */
    private int type;

    public SkinCache(String str) {
        setSkinPath(str);
    }

    /* renamed from: a */
    public void setSkinPath(String str) {
        if (!TextUtils.equals(str, this.path)) {
            clear();
            this.path = str;
            if (str.startsWith("assets://")) {
                this.type = 1;
                this.name = str.substring("assets://".length());
            } else if (str.startsWith("package://")) {
                this.type = 2;
                this.name = str.substring("package://".length());
            } else if (str.startsWith("file://")) {
                this.type = 0;
                this.name = str.substring("file://".length());
            } else {
                this.type = 0;
                this.name = str;
            }
            initPackHandle();
        }
    }

    /* renamed from: m */
    private void initPackHandle() {
        if (this.type == 0) {
            this.lastModified = new File(this.name).lastModified();
        }
    }

    /* renamed from: a */
    public String getPath() {
        return this.path;
    }

    /* renamed from: b */
    public SerializableSkin getSerializableSkin() {
        return this.serializableSkin;
    }

    /* renamed from: c */
    public long getLastModified() {
        return this.lastModified;
    }

    /* renamed from: d */
    public boolean serializableSkinNotNull() {
        return this.serializableSkin != null;
    }

    /* renamed from: a */
    public Typeface getTypeFace(SFont sFont) {
        String str;
        if (sFont == null || this.typefaceMaps == null) {
            return null;
        }
        String m3801b = sFont.getFamilyName();
        int max = Math.max(0, sFont.getStyle());
        if (m3801b == null) {
            str = String.valueOf(max);
        } else {
            str = m3801b + max;
        }
        Typeface typeface = this.typefaceMaps.get(str);
        if (typeface == null) {
            if (m3801b != null) {
                if (m3801b.startsWith("file://")) {
                    typeface = Typeface.createFromFile(m3801b);
                }
            } else if (max > 0) {
                typeface = Typeface.create(m3801b, max);
            }
            if (typeface != null) {
                this.typefaceMaps.put(str, typeface);
                if (max != typeface.getStyle()) {
                    return Typeface.create(typeface, max);
                }
                return typeface;
            }
            return typeface;
        }
        return typeface;
    }

    /* renamed from: a */
    public final DrawableCreator getStateListDrawableCreator(SBitmap sBitmap) {
        if (sBitmap != null) {
            if (sBitmap.hasImageData()) {
                StateListDrawableCreator stateListDrawableCreator = new StateListDrawableCreator();
                stateListDrawableCreator.addStateDrawableCreator(ViewWrapper.PRESSED_ENABLED_STATE_SET, getDrawableCreator(sBitmap.getPressed()));
                stateListDrawableCreator.addStateDrawableCreator(ViewWrapper.ENABLED_STATE_SET, getDrawableCreator(sBitmap.getEnabled()));
                stateListDrawableCreator.addStateDrawableCreator(ViewWrapper.SELECTED_STATE_SET, getDrawableCreator(sBitmap.getChecked()));
                stateListDrawableCreator.addStateDrawableCreator(ViewWrapper.FOCUSED_STATE_SET, getDrawableCreator(sBitmap.getFocused()));
                stateListDrawableCreator.addStateDrawableCreator(ViewWrapper.EMPTY_STATE_SET, getDrawableCreator(sBitmap.getEmpty()));
                return stateListDrawableCreator;
            }
            return getDrawableCreator(sBitmap.getFile());
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final DrawableCreator getDrawableCreator(String str) {
        String str2;
        String str3;
        DrawableCreator colorDrawableCreator;
        if (str == null || this.imageDrawableCreatorMaps == null) {
            return null;
        }
        DrawableCreator drawableCreator = this.imageDrawableCreatorMaps.get(str);
        if (drawableCreator == null) {
            int lastIndexOf = str.lastIndexOf(124);
            if (lastIndexOf > 0) {
                str3 = str.substring(0, lastIndexOf);
                str2 = str.substring(lastIndexOf + 1);
            } else {
                str2 = null;
                str3 = str;
            }
            Bitmap bitmap = this.imageBitMaps.get(str3);
            if (bitmap == null) {
                bitmap = loadTskBitmap(str3);
            }
            if (bitmap != null) {
                this.imageBitMaps.put(str3, bitmap);
                BitmapDrawableCreator bitmapDrawableCreator = new BitmapDrawableCreator(bitmap);
                if (str2 != null) {
                    TextUtils.SimpleStringSplitter simpleStringSplitter = new TextUtils.SimpleStringSplitter(',');
                    simpleStringSplitter.setString(str2);
                    if (simpleStringSplitter.hasNext()) {
                        bitmapDrawableCreator.setTargetSize(ValueParser.parseInt(simpleStringSplitter.next(), -1), simpleStringSplitter.hasNext() ? ValueParser.parseInt(simpleStringSplitter.next(), -1) : -1);
                    }
                }
                colorDrawableCreator = bitmapDrawableCreator;
            } else {
                colorDrawableCreator = new ColorDrawableCreator(ValueParser.stringToIntArray(str3, (int[]) null), ValueParser.parseInt(str2, 0));
            }
            this.imageDrawableCreatorMaps.put(str, colorDrawableCreator);
            return colorDrawableCreator;
        }
        return drawableCreator;
    }

    /* renamed from: a */
    public final Drawable getDrawable(Resources resources, SBitmap sBitmap) {
        DrawableCreator m3594a = getStateListDrawableCreator(sBitmap);
        if (m3594a != null) {
            return m3594a.getDrawable(resources);
        }
        return null;
    }

    /* renamed from: a */
    public final Drawable getDrawable(Resources resources, String resName) {
        DrawableCreator m3588b = getDrawableCreator(resName);
        if (m3588b != null) {
            return m3588b.getDrawable(resources);
        }
        return null;
    }

    /* renamed from: c */
    public Bitmap loadTskBitmap(String name) {
        String str2;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPurgeable = true;
        options.inInputShareable = true;
        if (name.startsWith("file://")) {
            return BitmapFactory.decodeFile(name.substring("file://".length()), options);
        }
        if (name.startsWith("assets://")) {
            throw new UnsupportedOperationException("not support yet");
        }
        if (this.packHandle == null || !this.packHandle.streamNotNull()) {
            return null;
        }
        int indexOf = name.indexOf(File.separatorChar);
        options.inTargetDensity = DisplayUtils.getDensityDpi();
        options.inScaled = true;
        options.inDensity = DisplayUtils.getDpi();
        String dpiName = DisplayUtils.getDpiName();
        if (indexOf >= 0) {
            str2 = "/" + dpiName + name;
        } else {
            str2 = name + dpiName;
        }
        Bitmap bitmap = loadTskBitmap(str2, options);
        if (bitmap == null) {
            return loadTskBitmap(name, options);
        }
        return bitmap;
    }

    /* renamed from: a */
    public Bitmap loadTskBitmap(String resource, BitmapFactory.Options options) {
        Bitmap bitmap = null;
        try {
            byte[] bytes = this.packHandle.loadTskResource(resource);
            if (bytes != null) {
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeByteArray(bytes, 0, bytes.length, options);
                if (BitmapUtils.scaleBitmap(options, DisplayUtils.getWidth(), DisplayUtils.getHeight())) {
                    bitmap = BitmapFactory.decodeByteArray(bytes, 0, bytes.length, options);
                    if (SDKVersionUtils.sdkThan12()) {
                        bitmap.setHasAlpha(!BitmapUtils.isNotPng(options));
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return bitmap;
    }

    /* renamed from: d */
    public byte[] loadTskResource(String name) throws IOException {
        return this.packHandle.loadTskResource(name);
    }

    /* renamed from: e */
    public Iterable<String> getPackHandle() {
        return this.packHandle;
    }

    /* renamed from: f */
    public SSkinInfo getSkinInfo() {
        return this.serializableSkin == null ? this.sSkinInfo : this.serializableSkin.cloneSSKinInfo();
    }

    /* renamed from: g */
    public boolean isValidSkin() {
        if (this.name == null || TextUtils.isEmpty(this.name)) {
            this.name = (String) CommandCenter.getInstance().syncExecute(new Command(CommandID.GET_SKIN_PROTOCOL_PATH, new Object[0]), String.class);
        }
        return this.type == 0 ? openSkinFile(this.name) : openStream(openResourceStream(this.type, this.name));
    }

    /* renamed from: h */
    public void loadSkinInfoIfNeeded() {
        if (isValidSkin()) {
            BufferedReader k = openXmlReader();
            try {
                if (k != null) {
                    try {
                        this.serializableSkin = SerializableSkin.parse(getPath(), getLastModified(), k, 65552);
                    } catch (Exception e) {
                        e.printStackTrace();
                        try {
                            k.close();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                }
            } finally {
                try {
                    k.close();
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        }
    }

    /* renamed from: i */
    public void clear() {
        this.imageBitMaps.clear();
        this.imageDrawableCreatorMaps.clear();
        this.typefaceMaps.clear();
        this.path = null;
        this.serializableSkin = null;
        this.sSkinInfo = null;
        this.lastModified = 0L;
        this.name = null;
        this.type = 0;
        handleClose();
        System.gc();
    }

    /* renamed from: a */
    public Drawable getBackground(Context context) {
        Drawable bitmapDrawable;
        if (!isValidSkin()) {
            return null;
        }
        Bitmap m3586c = loadTskBitmap("/background.jpg");
        if (m3586c == null) {
            bitmapDrawable = getSerializableSkin().getBackgroundDrawable(context, this, 0);
        } else {
            bitmapDrawable = new BitmapDrawable(m3586c);
        }
        handleClose();
        return bitmapDrawable;
    }

    /* renamed from: b */
    public Drawable loadBackgroundDrawable(Context context) {
        if (!isValidSkin()) {
            return null;
        }
        Drawable getBackgroundDrawable = getSerializableSkin().getBackgroundDrawable(context, this, 0);
        handleClose();
        return getBackgroundDrawable;
    }
}
