package com.sds.android.ttpod.framework.modules.theme;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.NinePatch;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.NinePatchDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.StateSet;

import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.modules.skin.SkinCache;
import com.sds.android.ttpod.framework.p106a.BitmapUtils;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* renamed from: com.sds.android.ttpod.framework.modules.theme.b */
/* loaded from: classes.dex */
public class ThemeFramework {

    /* compiled from: ThemeFramework.java */
    /* renamed from: com.sds.android.ttpod.framework.modules.theme.b$e */
    /* loaded from: classes.dex */
    public static abstract class AbstractTheme {

        /* renamed from: a */
        public static final String[] ORIENTATION = {"LEFT_RIGHT"
                , "TOP_BOTTOM", "RIGHT_LEFT", "BOTTOM_TOP", "TL_BR", "BL_TR", "TR_BL", "BR_TL"};

        /* renamed from: b */
        protected String id;

        /* renamed from: c */
        protected Drawable wildCardDrawable;

        /* renamed from: d */
        protected Drawable selectedDrawable;

        /* renamed from: e */
        protected Drawable drawable;

        /* renamed from: f */
        protected int width;

        /* renamed from: g */
        protected int height;

        /* renamed from: h */
        protected int cornerRadius;

        /* renamed from: i */
        protected int padding;

        public AbstractTheme(String id) {
            this.id = id;
        }

        /* renamed from: a */
        public void recycle() {
            this.wildCardDrawable = null;
            this.selectedDrawable = null;
            this.drawable = null;
        }

        /* renamed from: c */
        public Drawable getWildCardDrawable() {
            return this.wildCardDrawable;
        }

        /* renamed from: d */
        public Drawable getSelectedDrawable() {
            return this.selectedDrawable;
        }

        /* renamed from: e */
        public int getWidth() {
            return this.width;
        }

        /* renamed from: f */
        public int getHeight() {
            return this.height;
        }

        /* renamed from: g */
        public int getCornerRadius() {
            return this.cornerRadius;
        }

        /* renamed from: h */
        public int getPadding() {
            return this.padding;
        }

        /* renamed from: b */
        public Object getThemeObject() {
            if (this.drawable == null) {
                if (this.selectedDrawable != null && this.wildCardDrawable != null) {
                    this.drawable = buildStateListDrawable();
                } else {
                    this.drawable = resolveWildCardDrawable();
                }
            }
            return this.drawable.getConstantState().newDrawable();
        }

        /* renamed from: i */
        private Drawable buildStateListDrawable() {
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(new int[]{16842919}, this.selectedDrawable);
            stateListDrawable.addState(new int[]{16842913}, this.selectedDrawable);
            stateListDrawable.addState(StateSet.WILD_CARD, this.wildCardDrawable);
            return stateListDrawable;
        }

        private Drawable resolveWildCardDrawable() {
            if (this.wildCardDrawable != null) {
                return this.wildCardDrawable;
            }
            if (this.selectedDrawable != null) {
                return this.selectedDrawable;
            }
            return null;
        }
    }

    /* compiled from: ThemeFramework.java */
    /* renamed from: com.sds.android.ttpod.framework.modules.theme.b$c */
    /* loaded from: classes.dex */
    public static class ColorTheme extends AbstractTheme {
        public ColorTheme(String str) {
            super(str);
        }

        /* renamed from: c */
        private int parsePadding(String str) {
            return dp2px(str);
        }

        /* renamed from: a */
        public static int parseColor(String str) {
            try {
                return parseAlphaColor(str);
            } catch (Exception e) {
                e.printStackTrace();
                return 0xff000000;
            }
        }

        /* renamed from: b */
        protected static int parseAlphaColor(String str) {
            String substring;
            if (str != null) {
                if (str.startsWith("#")) {
                    String trim = str.trim();
                    int indexOf = trim.indexOf(" ");
                    int i = -1;
                    if (indexOf > 0) {
                        i = Integer.parseInt(trim.substring(indexOf).trim());
                        substring = trim.substring(1, indexOf);
                    } else {
                        substring = trim.substring(1);
                    }
                    if (substring.length() != 6) {
                        throw new NumberFormatException(String.format("Color value '%s' is incorrect. Format is either#RRGGBB Alpha", substring));
                    }
                    String str2 = "FF" + substring;
                    if (i >= 0 && i <= 100) {
                        str2 = String.format("%02X", Integer.valueOf((int) (((i * 255.0f) / 100.0f) + 0.5f))) + str2.substring(2);
                    }
                    return (int) Long.parseLong(str2, 16);
                }
                throw new NumberFormatException(String.format("Color value '%s' must start with #", str));
            }
            throw new NumberFormatException();
        }


        /* renamed from: a */
        public void parseXmlAttributes(XmlPullParser xmlPullParser) {
            int attributeCount = xmlPullParser.getAttributeCount();
            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
            List<Integer> normal = null;
            for (int i = 0; i < attributeCount; i++) {
                String attributeName = xmlPullParser.getAttributeName(i);
                String attributeValue = xmlPullParser.getAttributeValue(i);
                if ("ID".equals(attributeName)) {
                    this.id = attributeValue;
                } else if ("Normal".equals(attributeName)) {
                    normal = stringToIntArray(attributeValue);
                } else if ("Selected".equals(attributeName)) {
                    this.selectedDrawable = new ColorDrawable(parseColor(attributeValue));
                } else if ("Width".equals(attributeName)) {
                    this.width = dp2px(attributeValue);
                } else if ("Height".equals(attributeName)) {
                    this.height = dp2px(attributeValue);
                } else if ("Orientation".equals(attributeName)) {
                    orientation = GradientDrawable.Orientation.valueOf(ORIENTATION[Integer.parseInt(attributeValue)]);
                } else if ("CornerRadius".equals(attributeName)) {
                    this.cornerRadius = dp2px(attributeValue);
                } else if ("Padding".equals(attributeName)) {
                    this.padding = parsePadding(attributeValue);
                }
            }
            this.wildCardDrawable = createGradientDrawable(normal, orientation);
        }

        @Override // com.sds.android.ttpod.framework.modules.theme.ThemeFramework.AbstractTheme
        /* renamed from: b */
        public Object getThemeObject() {
            if (ThemeElement.isTextElementId(this.id)) {
                return buildColorStateList();
            }
            return super.getThemeObject();
        }

        /* renamed from: i */
        private ColorStateList buildColorStateList() {
            if (this.selectedDrawable != null && this.wildCardDrawable != null) {
                return new ColorStateList(new int[][]{new int[]{16842919}, new int[]{16842913}, StateSet.WILD_CARD}, new int[]{ThemeManager.getColorFromDrawable((ColorDrawable) this.selectedDrawable), ThemeManager.getColorFromDrawable((ColorDrawable) this.selectedDrawable), ThemeManager.getColorFromDrawable((ColorDrawable) this.wildCardDrawable)});
            }
            if (this.wildCardDrawable == null) {
                return null;
            }
            return new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{ThemeManager.getColorFromDrawable((ColorDrawable) this.wildCardDrawable)});
        }

        /* renamed from: d */
        private int dp2px(String dp) {
            try {
                return DisplayUtils.dp2px(Integer.parseInt(dp));
            } catch (NumberFormatException e) {
                e.printStackTrace();
                return -2;
            }
        }

        /* renamed from: a */
        protected Drawable createGradientDrawable(List<Integer> normalList, GradientDrawable.Orientation orientation) {
            int i = 0;
            if (normalList == null) {
                return null;
            }
            if (1 == normalList.size()) {
                return new ColorDrawable(normalList.get(0).intValue());
            }
            int[] iArr = new int[normalList.size()];
            while (true) {
                int i2 = i;
                if (i2 < normalList.size()) {
                    iArr[i2] = normalList.get(i2).intValue();
                    i = i2 + 1;
                } else {
                    return new GradientDrawable(orientation, iArr);
                }
            }
        }

        /* renamed from: e */
        private List<Integer> stringToIntArray(String str) {
            String[] split = str.split(",");
            ArrayList arrayList = new ArrayList();
            for (String str2 : split) {
                arrayList.add(Integer.valueOf(parseColor(str2)));
            }
            return arrayList;
        }
    }

    /* compiled from: ThemeFramework.java */
    /* renamed from: com.sds.android.ttpod.framework.modules.theme.b$f */
    /* loaded from: classes.dex */
    public static class ImageTheme extends AbstractTheme {

        /* renamed from: j */
        private static String[] stringArray = {getDpiSuffix() + ".png", "_n.png", ".png", ".9.png"};

        /* renamed from: k */
        private static String[] stringArray2 = {"_h.png", "_h.9.png"};

        public ImageTheme(String str, Bitmap bitmap) {
            this(str, bitmap, null);
        }

        public ImageTheme(String srcName, Bitmap bitmap, Bitmap bitmap2) {
            super(srcName);
            this.wildCardDrawable = bitmapToDrawable(srcName, bitmap);
            this.selectedDrawable = bitmapToDrawable(srcName, bitmap2);
        }

        /* renamed from: a */
        public static ImageTheme loadImageTheme(ThemeData c2013b, String str) {
            Bitmap decodeSkinBitmap = decodeSkinBitmap(str, c2013b, stringArray);
            Bitmap m3278a2 = decodeSkinBitmap(str, c2013b, stringArray2);
            if (decodeSkinBitmap != null && m3278a2 != null) {
                return new ImageTheme(str, decodeSkinBitmap, m3278a2);
            }
            if (decodeSkinBitmap != null) {
                return new ImageTheme(str, decodeSkinBitmap);
            }
            return null;
        }

        /* renamed from: a */
        private static Bitmap decodeSkinBitmap(String str, ThemeData c2013b, String[] strArr) {
            int length = strArr.length;
            for (int i = 0; i < length; i++) {
                Bitmap loadBitmapFromSkin = loadBitmapFromSkin(c2013b, str + strArr[i]);
                if (loadBitmapFromSkin != null) {
                    return loadBitmapFromSkin;
                }
            }
            return null;
        }

        /* renamed from: b */
        private static Bitmap loadBitmapFromSkin(ThemeData c2013b, String str) {
            if (!c2013b.hasSkinFile(str)) {
                return null;
            }
            return c2013b.getBitmap(str);
        }

        /* renamed from: j */
        private static String getDpiSuffix() {
            String dpiName = DisplayUtils.getDpiName();
            if ("_xhdpi".equals(dpiName)) {
                return dpiName + (((double) DisplayUtils.getDensity()) > 2.0d ? "2" : "1");
            }
            return dpiName;
        }

        /* renamed from: a */
        protected Drawable bitmapToDrawable(String srcName, Bitmap bitmap) {
            if (bitmap == null) {
                return null;
            }
            Resources resources = BaseApplication.getApplication().getResources();
            if (getNinePatchChunk(bitmap)) {
                return new NinePatchDrawable(resources, new NinePatch(bitmap, bitmap.getNinePatchChunk(), srcName));
            }
            return new BitmapDrawable(resources, bitmap);
        }

        /* renamed from: a */
        protected boolean getNinePatchChunk(Bitmap bitmap) {
            byte[] ninePatchChunk = bitmap.getNinePatchChunk();
            return ninePatchChunk != null && NinePatch.isNinePatchChunk(ninePatchChunk);
        }

        @Override // com.sds.android.ttpod.framework.modules.theme.ThemeFramework.AbstractTheme
        /* renamed from: i */
        public Drawable getThemeObject() {
            return (Drawable) super.getThemeObject();
        }
    }

    /* compiled from: ThemeFramework.java */
    /* renamed from: com.sds.android.ttpod.framework.modules.theme.b$a */
    /* loaded from: classes.dex */
    public static class PanelTheme extends AbstractTheme {

        /* renamed from: j */
        private HashMap<String, AbstractTheme> abstractThemeMap;

        public PanelTheme(String str) {
            super(str);
            this.abstractThemeMap = new HashMap<>();
        }

        @Override // com.sds.android.ttpod.framework.modules.theme.ThemeFramework.AbstractTheme
        /* renamed from: a */
        public void recycle() {
            super.recycle();
            for (AbstractTheme abstractC2016e : this.abstractThemeMap.values()) {
                if (abstractC2016e != null) {
                    abstractC2016e.recycle();
                }
            }
            this.abstractThemeMap.clear();
            this.abstractThemeMap = null;
        }

        /* renamed from: a */
        public void parsePanelXml(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
            int eventType = xmlPullParser.getEventType();
            ColorTheme colorTheme = null;
            do {
                String name = xmlPullParser.getName();
                String id = xmlPullParser.getAttributeValue(null, "ID");
                if (2 == eventType) {
                    if ("Color".equals(name)) {
                        colorTheme = new ColorTheme(id);
                        colorTheme.parseXmlAttributes(xmlPullParser);
                    }
                } else if (3 == eventType) {
                    if ("Color".equals(xmlPullParser.getName())) {
                        if (colorTheme != null) {
                            this.abstractThemeMap.put(colorTheme.id, colorTheme);
                        }
                    } else {
                        return;
                    }
                }
                eventType = xmlPullParser.next();
            } while (eventType != 1);
        }

        /* renamed from: a */
        public Object getElementObject(String str) {
            AbstractTheme abstractC2016e = this.abstractThemeMap.get(str);
            if (abstractC2016e != null) {
                return abstractC2016e.getThemeObject();
            }
            return null;
        }

        /* renamed from: b */
        public AbstractTheme getElementTheme(String str) {
            return this.abstractThemeMap.get(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ThemeFramework.java */
    /* renamed from: com.sds.android.ttpod.framework.modules.theme.b$d */
    /* loaded from: classes.dex */
    public static class ThemeXmlParser {

        /* renamed from: a */
        protected String statusBar;

        /* renamed from: c */
        protected String backgroundImage;

        /* renamed from: d */
        protected String homeBackgroundBlur;

        /* renamed from: b */
        protected ColorDrawable backgroundMaskColor = null;

        /* renamed from: e */
        private HashMap<String, PanelTheme> panelThemeMap = new HashMap<>();

        ThemeXmlParser() {
        }

        /* renamed from: a */
        public HashMap<String, PanelTheme> getPanelMap() {
            return this.panelThemeMap;
        }

        /* renamed from: b */
        public void clearPanels() {
            this.panelThemeMap.clear();
            this.panelThemeMap = null;
        }

        /* renamed from: a */
        public void parseStream(InputStream inputStream) {
            PanelTheme parsePanelElement;
            try {
                XmlPullParserFactory newInstance = XmlPullParserFactory.newInstance();
                newInstance.setNamespaceAware(true);
                XmlPullParser newPullParser = newInstance.newPullParser();
                try {
                    newPullParser.setInput(inputStream, null);
                    int eventType = newPullParser.getEventType();
                    do {
                        if (2 == eventType) {
                            String name = newPullParser.getName();
                            String id = newPullParser.getAttributeValue(null, "ID");
                            if (name.equals("View")) {
                                loadXml(newPullParser);
                            } else if (name.equals("Panel") && (parsePanelElement = parsePanelElement(newPullParser, id)) != null) {
                                this.panelThemeMap.put(id, parsePanelElement);
                            }
                        }
                        try {
                            eventType = newPullParser.next();
                            continue;
                        } catch (IOException e) {
                            e.printStackTrace();
                            continue;
                        }
                    } while (1 != eventType);
                } catch (XmlPullParserException e2) {
                    e2.printStackTrace();
                }
            } catch (XmlPullParserException e3) {
                e3.printStackTrace();
            }
        }

        /* renamed from: c */
        ColorDrawable getBackgroundColorDrawable() {
            if (this.backgroundMaskColor != null) {
                return (ColorDrawable) this.backgroundMaskColor.getConstantState().newDrawable();
            }
            return null;
        }

        /* renamed from: a */
        private void loadXml(XmlPullParser xmlPullParser) {
            int attributeCount = xmlPullParser.getAttributeCount();
            for (int i = 0; i < attributeCount; i++) {
                String attributeName = xmlPullParser.getAttributeName(i);
                String attributeValue = xmlPullParser.getAttributeValue(i);
                if ("StatusBar".equals(attributeName)) {
                    this.statusBar = attributeValue;
                } else if ("BackgroundMaskColor".equals(attributeName)) {
                    this.backgroundMaskColor = new ColorDrawable(ColorTheme.parseColor(attributeValue));
                } else if ("BackgroundImage".equals(attributeName)) {
                    this.backgroundImage = attributeValue;
                } else if ("HomeBackgroundBlur".equals(attributeName)) {
                    this.homeBackgroundBlur = attributeName;
                }
            }
        }

        /* renamed from: a */
        private PanelTheme parsePanelElement(XmlPullParser xmlPullParser, String str) {
            PanelTheme c2012a;
            XmlPullParserException e;
            IOException e2;
            c2012a = new PanelTheme(str);
            try {
                c2012a.parsePanelXml(xmlPullParser);
            } catch (IOException e3) {
                e2 = e3;
                e2.printStackTrace();
                return c2012a;
            } catch (XmlPullParserException e4) {
                e = e4;
                e.printStackTrace();
                return c2012a;
            }
            return c2012a;
        }
    }

    /* compiled from: ThemeFramework.java */
    /* renamed from: com.sds.android.ttpod.framework.modules.theme.b$b */
    /* loaded from: classes.dex */
    public static class ThemeData {

        /* renamed from: b */
        private PanelTheme panelTheme;

        /* renamed from: d */
        private SkinCache skinCache;

        /* renamed from: a */
        private List<String> pngList = new ArrayList();

        /* renamed from: e */
        private HashMap<String, ImageTheme> imageThemeMap = new HashMap<>();

        /* renamed from: f */
        private BitmapUtils bitmapUtils = new BitmapUtils();

        /* renamed from: c */
        private ThemeXmlParser themeXmlParser = new ThemeXmlParser();

        ThemeData(SkinCache skinCache) {
            this.skinCache = skinCache;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public static ThemeData loadThemeData(SkinCache skinCache) {
            InputStream inputStream;
            ThemeData c2013b = new ThemeData(skinCache);
            if (skinCache == null || !skinCache.isValidSkin()) {
                inputStream = null;
            } else {
                try {
                    inputStream = new ByteArrayInputStream(skinCache.loadTskResource("/theme.xml"));
                } catch (Exception e) {
                    inputStream = null;
                }
                c2013b.indexSkinFiles();
            }
            if (inputStream == null) {
                c2013b.indexAssetFiles("theme");
                inputStream = openAssetStream("theme/theme.xml");
            }
            if (inputStream != null) {
                c2013b.themeXmlParser.parseStream(inputStream);
                try {
                    inputStream.close();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            return c2013b;
        }

        /* renamed from: d */
        private static InputStream openAssetStream(String str) {
            try {
                return BaseApplication.getApplication().getResources().getAssets().open(str);
            } catch (IOException e) {
                e.printStackTrace();
                return null;
            }
        }

        /* renamed from: a */
        public void release() {
            if (this.panelTheme != null) {
                this.panelTheme.recycle();
                this.panelTheme = null;
            }
            if (this.themeXmlParser != null) {
                this.themeXmlParser.clearPanels();
                this.themeXmlParser = null;
            }
            this.pngList.clear();
            this.pngList = null;
            this.imageThemeMap.clear();
            this.imageThemeMap = null;
            this.skinCache.clear();
            this.skinCache = null;
            System.gc();
        }

        /* renamed from: a */
        Bitmap getBitmap(String str) {
            Bitmap m3586c = this.skinCache != null ? this.skinCache.loadTskBitmap('/' + str) : null;
            if (m3586c == null) {
                InputStream openAssetStream = openAssetStream("theme/" + str);
                try {
                    Bitmap decodeStream = this.bitmapUtils.decodeStream(openAssetStream);
                    if (openAssetStream != null) {
                        try {
                            openAssetStream.close();
                            return decodeStream;
                        } catch (Exception e) {
                            e.printStackTrace();
                            return decodeStream;
                        }
                    }
                    return decodeStream;
                } catch (Throwable th) {
                    if (openAssetStream != null) {
                        try {
                            openAssetStream.close();
                            return null;
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            return null;
                        }
                    }
                    return null;
                }
            }
            return m3586c;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public Object getCommonThemeObject(String str, String str2) {
            PanelTheme getCommonPanel = getCommonPanel();
            if (getCommonPanel == null) {
                return null;
            }
            return getCommonPanel.getElementObject(mapCommonElementId(str, str2));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public Drawable getImageDrawable(String str, String str2) {
            String mapImageElementId = mapImageElementId(str, str2);
            ImageTheme c2017f = this.imageThemeMap.get(mapImageElementId);
            if (c2017f == null && (c2017f = ImageTheme.loadImageTheme(this, mapImageElementId)) != null) {
                this.imageThemeMap.put(mapImageElementId, c2017f);
            }
            if (c2017f != null) {
                return c2017f.getThemeObject().getConstantState().newDrawable();
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public ColorDrawable getBackgroundColorDrawable() {
            return this.themeXmlParser.getBackgroundColorDrawable();
        }

        /* renamed from: b */
        boolean hasSkinFile(String str) {
            return this.pngList != null && this.pngList.contains(str);
        }

        /* renamed from: e */
        private String mapCommonElementId(String str, String str2) {
            if (str.equals(ThemeElement.PANEL_HOME)) {
                if (str2.equals("Text")) {
                    return "ContentText";
                }
                if (str2.equals("SubText")) {
                    return "SubContentText";
                }
                if (str2.equals("Background")) {
                    return "Content";
                }
                return str2;
            } else if (str.equals("TopBar")) {
                if (str2.equals("Text")) {
                    return "TitleText";
                }
                if (str2.equals("SubText")) {
                    return "SubTitleText";
                }
                if (str2.equals("Background")) {
                    return "TopBar";
                }
                return str2;
            } else if (str.equals(ThemeElement.PANEL_SUB_BAR)) {
                if (str2.equals("Text")) {
                    return "TitleText";
                }
                if (str2.equals("SubText")) {
                    return "SubTitleText";
                }
                if (str2.equals("Background")) {
                    return ThemeElement.PANEL_SUB_BAR;
                }
                return str2;
            } else if (str.equals(ThemeElement.PANEL_SONG_LIST_ITEM)) {
                if (str2.equals("Text")) {
                    return "ContentText";
                }
                if (str2.equals("SubText")) {
                    return "SubContentText";
                }
                if (str2.equals("Background")) {
                    return "Content";
                }
                return str2;
            } else if (str.equals(ThemeElement.PANEL_CARD)) {
                if (str2.equals("Text")) {
                    return "ContentText";
                }
                if (str2.equals("SubText") || str2.equals("ControlText")) {
                    return "SubContentText";
                }
                if (str2.equals("Background")) {
                    return "Content";
                }
                return str2;
            } else if (str.equals(ThemeElement.PANEL_PLAY_BAR)) {
                if (str2.equals("Text")) {
                    return "TitleText";
                }
                if (str2.equals("SubText") || str2.equals("TimeText")) {
                    return "SubTitleText";
                }
                if (str2.equals("Background")) {
                    return "BottomBar";
                }
                return str2;
            } else {
                return str2;
            }
        }

        /* renamed from: f */
        private String mapImageElementId(String str, String str2) {
            if (str.equals("TopBar")) {
                if (str2.equals("Background")) {
                    return "top_bar_bkg";
                }
                if (str2.equals("Indicator")) {
                    return "top_bar_indicator";
                }
                return str2;
            } else if (str.equals(ThemeElement.PANEL_SUB_BAR)) {
                if (str2.equals("Background")) {
                    return "sub_bar_bkg";
                }
                if (str2.equals("Indicator")) {
                    return "sub_bar_indicator";
                }
                return str2;
            } else if (str.equals(ThemeElement.PANEL_SONG_LIST_ITEM)) {
                if (str2.equals("Indicator")) {
                    return "song_list_item_indicator";
                }
                return str2;
            } else if (str.equals(ThemeElement.PANEL_PLAY_BAR)) {
                if (str2.equals("Background")) {
                    return "play_bar_bkg2";
                }
                return str2;
            } else if (str.equals(ThemeElement.PANEL_SETTING) && str2.equals("Background")) {
                return "setting_background";
            } else {
                return str2;
            }
        }

        /* renamed from: c */
        PanelTheme getPanelTheme(String str) {
            return this.themeXmlParser.getPanelMap().get(str);
        }

        /* renamed from: c */
        PanelTheme getCommonPanel() {
            if (this.panelTheme == null) {
                this.panelTheme = getPanelTheme(ThemeElement.PANEL_COMMON);
            }
            return this.panelTheme;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: c */
        public Object getPanelElementObject(String str, String str2) {
            PanelTheme getPanelTheme = getPanelTheme(str);
            if (getPanelTheme != null) {
                return getPanelTheme.getElementObject(str2);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: d */
        public AbstractTheme getPanelElementTheme(String str, String str2) {
            PanelTheme getPanelTheme = getPanelTheme(str);
            if (getPanelTheme != null) {
                return getPanelTheme.getElementTheme(str2);
            }
            return null;
        }

        /* renamed from: d */
        private void indexSkinFiles() {
            Iterable<String> m3583e = this.skinCache.getPackHandle();
            if (m3583e != null) {
                for (String str : m3583e) {
                    if (str.endsWith(".png")) {
                        if (str.startsWith("/")) {
                            str = str.substring(1);
                        }
                        this.pngList.add(str);
                    }
                }
            }
        }

        /* renamed from: e */
        private void indexAssetFiles(String str) {
            String[] list;
            try {
                for (String str2 : BaseApplication.getApplication().getAssets().list(str)) {
                    if (str2.endsWith(".png")) {
                        this.pngList.add(str2);
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
