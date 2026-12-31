package com.sds.android.ttpod.framework.modules.skin.serialskin;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseBooleanArray;
import com.sds.android.ttpod.framework.modules.search.p127a.KXmlParser;
import com.sds.android.ttpod.framework.modules.skin.SkinCache;
import java.io.Reader;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: com.sds.android.ttpod.framework.modules.skin.b.aa */
/* loaded from: classes.dex */
public class SerializableSkin implements Container<SBaseView>, Serializable {

    /* renamed from: a */
    private String path;

    /* renamed from: b */
    private long lastModified;

    /* renamed from: c */
    private SSkinInfo sSkinInfo;

    /* renamed from: d */
    private int f6404d;

    /* renamed from: e */
    private SBaseView[] skinViews;

    public SerializableSkin(String path, long lastModified, int i) {
        this.path = path;
        this.lastModified = lastModified;
        this.f6404d = i;
    }

    /* renamed from: a */
    public void parseSkinInfo(KXmlParser kXmlParser) {
        this.sSkinInfo = new SSkinInfo(kXmlParser);
    }

    @Override // com.sds.android.ttpod.framework.modules.skin.p129b.Container
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void setSkinViews(SBaseView[] skinViews) {
        this.skinViews = skinViews;
    }

    /* renamed from: a */
    public SSkinInfo cloneSSKinInfo() {
        if (this.sSkinInfo == null) {
            return null;
        }
        return new SSkinInfo(this.sSkinInfo);
    }

    /* renamed from: a */
    public SBaseView getViewByIdOrTransform(String id, int transform) {
        SBaseView sBaseView;
        SBaseView sBaseView2;
        if (this.skinViews == null || this.skinViews.length <= 0) {
            return null;
        }
        SBaseView[] sBaseViewArr = this.skinViews;
        int length = sBaseViewArr.length;
        int i2 = 0;
        SBaseView sBaseView3 = null;
        while (true) {
            if (i2 >= length) {
                sBaseView = sBaseView3;
                sBaseView2 = null;
                break;
            }
            sBaseView = sBaseViewArr[i2];
            if (!TextUtils.equals(id, sBaseView.id)) {
                sBaseView = sBaseView3;
            } else if (sBaseView.transform == transform) {
                sBaseView2 = sBaseView;
                break;
            }
            i2++;
            sBaseView3 = sBaseView;
        }
        return sBaseView2 == null ? sBaseView : sBaseView2;
    }

    /* renamed from: a */
    public SPlayerView getPlayerViewByTransForm(int transform) {
        SBaseView m3846a = getViewByIdOrTransform("Player", transform);
        if (m3846a instanceof SPlayerView) {
            return (SPlayerView) m3846a;
        }
        return null;
    }

    /* renamed from: b */
    public SPlaylistView getPlayerListViewByTransForm(int transform) {
        SBaseView m3846a = getViewByIdOrTransform("Playlist", transform);
        if (m3846a instanceof SPlaylistView) {
            return (SPlaylistView) m3846a;
        }
        return null;
    }

    /* renamed from: a */
    public Drawable getBackgroundDrawable(Context context, SkinCache skinCache, int transform) {
        SPlayerView sPlayerView;
        Drawable drawable = this.sSkinInfo != null ? skinCache.getDrawable(context.getResources(), this.sSkinInfo.background) : null;
        if (!isVisibleDrawable(drawable) && (sPlayerView = getPlayerViewByTransForm(transform)) != null) {
            drawable = sPlayerView.getDrawable(context, skinCache);
        }
        if (drawable != null) {
            return drawable.getConstantState().newDrawable();
        }
        return null;
    }

    /* renamed from: a */
    private boolean isVisibleDrawable(Drawable drawable) {
        return (drawable == null || ((drawable instanceof ColorDrawable) && ((ColorDrawable) drawable).getAlpha() == 0)) ? false : true;
    }

    /* renamed from: a */
    public static SSkinInfo getSSkinInfoByReader(Reader reader) throws Exception {
        KXmlParser kXmlParser = new KXmlParser();
        kXmlParser.setInput(reader);
        kXmlParser.nextTag();
        kXmlParser.require(2, null, "Theme");
        return new SSkinInfo(kXmlParser);
    }

    /* renamed from: a */
    public static SerializableSkin parse(String str, long lastModified, Reader reader, int i) throws Exception {
        int next;
        Object createComponentFromXml;
        SerializableSkin serializableSkin = new SerializableSkin(str, lastModified, i);
        KXmlParser kXmlParser = new KXmlParser();
        kXmlParser.setInput(reader);
        kXmlParser.nextTag();
        kXmlParser.require(2, null, "Theme");
        serializableSkin.parseSkinInfo(kXmlParser);
        int i2 = serializableSkin.sSkinInfo.loaderVersion;
        ArrayList arrayList = new ArrayList(10);
        HashMap hashMap = new HashMap(10);
        HashMap hashMap2 = new HashMap(10);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray(10);
        arrayList.add(new SkinParseResult(serializableSkin));
        sparseBooleanArray.put(kXmlParser.getDepth(), true);
        do {
            next = kXmlParser.next();
            switch (next) {
                case 2:
                    String name = kXmlParser.getName();
                    if ("Bitmap".equals(name)) {
                        SBitmap sBitmap = new SBitmap(kXmlParser);
                        hashMap.put(sBitmap.id, sBitmap);
                        break;
                    } else if ("Font".equals(name)) {
                        SFont sFont = new SFont(kXmlParser);
                        hashMap2.put(sFont.familyName, sFont);
                        break;
                    } else {
                        int size = arrayList.size();
                        SkinParseResult c1978a = size > 0 ? (SkinParseResult) arrayList.get(size - 1) : null;
                        if (c1978a != null) {
                            if ("View".equals(name)) {
                                createComponentFromXml = createViewFromXml(kXmlParser, hashMap, i2);
                            } else if ("Panel".equals(name)) {
                                createComponentFromXml = new SPanel(kXmlParser);
                            } else {
                                createComponentFromXml = createComponentFromXml(name, kXmlParser, hashMap, hashMap2, i2);
                                if (createComponentFromXml == null) {
                                    if ("Event".equals(name)) {
                                        createComponentFromXml = new SEvent(kXmlParser);
                                    } else if ("Motion".equals(name)) {
                                        createComponentFromXml = new SMotion(kXmlParser);
                                    }
                                }
                            }
                            if (createComponentFromXml != null) {
                                c1978a.m3840a(createComponentFromXml);
                                if (createComponentFromXml instanceof Container) {
                                    arrayList.add(new SkinParseResult((Container) createComponentFromXml));
                                    sparseBooleanArray.put(kXmlParser.getDepth(), true);
                                    break;
                                }
                            }
                        }
                    }
                    break;
                case 3:
                    int depth = kXmlParser.getDepth();
                    if (sparseBooleanArray.get(depth)) {
                        int size2 = arrayList.size();
                        SkinParseResult c1978a2 = size2 > 0 ? (SkinParseResult) arrayList.remove(size2 - 1) : null;
                        if (c1978a2 != null) {
                            c1978a2.m3841a();
                        }
                        sparseBooleanArray.put(depth, false);
                        break;
                    }
                    break;
            }
        } while (next != 1);
        return serializableSkin;
    }

    /* renamed from: a */
    private static SBaseView createViewFromXml(KXmlParser kXmlParser, HashMap<String, SBitmap> hashMap, int i) {
        return "Playlist".equals(kXmlParser.getAttributeValue(null, "ID")) ? new SPlaylistView(kXmlParser, hashMap, i) : new SPlayerView(kXmlParser, hashMap, i);
    }

    /* renamed from: a */
    private static SComponent createComponentFromXml(String key, KXmlParser kXmlParser, HashMap<String, SBitmap> hashMap
            , HashMap<String, SFont> hashMap2, int i) {
        if ("Button".equals(key)) {
            return new SButton(kXmlParser, hashMap, i);
        }
        if ("Region".equals(key)) {
            return new SRegion(kXmlParser, hashMap, i);
        }
        if ("Text".equals(key)) {
            return new SScrollText(kXmlParser, hashMap, hashMap2, i);
        }
        if ("Icon".equals(key)) {
            return new SIcon(kXmlParser, hashMap, i);
        }
        if ("Slide".equals(key)) {
            return new SSlide(kXmlParser, hashMap, i);
        }
        if ("Animation".equals(key)) {
            return new SAnimation(kXmlParser, hashMap, i);
        }
        if ("LyricShow".equals(key)) {
            return new SLyricShow(kXmlParser, hashMap, hashMap2, i);
        }
        if ("Analyzer".equals(key)) {
            return new SAnalyzer(kXmlParser, hashMap, i);
        }
        if ("Image".equals(key)) {
            return new SAnimTransImage(kXmlParser, hashMap, i);
        }
        if ("ComponentGroup".equals(key)) {
            return new SComponentGroup(kXmlParser, hashMap, i);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SerializableSkin.java */
    /* renamed from: com.sds.android.ttpod.framework.modules.skin.b.aa$a */
    /* loaded from: classes.dex */
    public static class SkinParseResult {

        /* renamed from: a */
        private final ArrayList f6406a = new ArrayList(10);

        /* renamed from: b */
        private final ArrayList<SEvent> f6407b = new ArrayList<>(10);

        /* renamed from: c */
        private Container f6408c;

        SkinParseResult(Container container) {
            this.f6408c = container;
        }

        /* renamed from: a */
        void m3840a(Object obj) {
            if (obj instanceof SEvent) {
                this.f6407b.add((SEvent) obj);
            } else {
                this.f6406a.add(obj);
            }
        }

        /* renamed from: a */
        void m3841a() {
            SEvent[] sEventArr;
            int size = this.f6406a.size();
            if (size > 0) {
                if (this.f6408c instanceof SPlayerView) {
                    if (this.f6406a.get(0) instanceof SPanel) {
                        SPanel[] sPanelArr = new SPanel[size];
                        this.f6406a.toArray(sPanelArr);
                        this.f6408c.setSkinViews(sPanelArr);
                    }
                } else if ((this.f6408c instanceof SComponentView) || (this.f6408c instanceof SPanel) || (this.f6408c instanceof SComponentGroup)) {
                    SComponent[] sComponentArr = new SComponent[size];
                    this.f6406a.toArray(sComponentArr);
                    this.f6408c.setSkinViews(sComponentArr);
                } else if (this.f6408c instanceof SEvent) {
                    SMotion[] sMotionArr = new SMotion[size];
                    this.f6406a.toArray(sMotionArr);
                    this.f6408c.setSkinViews(sMotionArr);
                } else if (this.f6408c instanceof SerializableSkin) {
                    SBaseView[] sBaseViewArr = new SBaseView[size];
                    this.f6406a.toArray(sBaseViewArr);
                    this.f6408c.setSkinViews(sBaseViewArr);
                } else {
                    this.f6408c.setSkinViews(null);
                }
            } else {
                this.f6408c.setSkinViews(null);
            }
            if (this.f6408c instanceof HasEvent) {
                int size2 = this.f6407b.size();
                if (size2 > 0) {
                    SEvent[] sEventArr2 = new SEvent[size2];
                    this.f6407b.toArray(sEventArr2);
                    sEventArr = sEventArr2;
                } else {
                    sEventArr = null;
                }
                ((HasEvent) this.f6408c).setSEvents(sEventArr);
            }
        }
    }
}
