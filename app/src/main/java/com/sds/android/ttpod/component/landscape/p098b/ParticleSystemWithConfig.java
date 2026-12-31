package com.sds.android.ttpod.component.landscape.p098b;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PointF;
import android.util.Xml;

import com.sds.android.ttpod.component.landscape.p100d.Color4F;
import com.sds.android.ttpod.framework.TTPodConfig;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: com.sds.android.ttpod.component.landscape.b.g */
/* loaded from: classes.dex */
public class ParticleSystemWithConfig extends BaseParticleSystem implements NextEffect {

    /* renamed from: h */
    protected int position;

    /* renamed from: i */
    protected ArrayList<BaseParticleSystem.ItemHolder2> c1255bList;

    /* renamed from: j */
    protected ArrayList<BaseParticleSystem> baseParticleSystemList;

    /* renamed from: k */
    protected Context context2;

    /* renamed from: p */
    private ArrayList<ArrayList<BaseParticleSystem.ItemHolder2>> c1255bList2;

    /* renamed from: n */
    private static final String CONST_TEXT = TTPodConfig.getLandscapePath() + File.separator + "particle_effect_configuration.xml";

    /* renamed from: g */
    protected static final String CONST_TEXT2 = "landscape" + File.separator;

    /* renamed from: o */
    private static final String CONST_TEXT3 = CONST_TEXT2 + "particle_effect_configuration.xml";

    @Override // com.sds.android.ttpod.component.landscape.p098b.BaseParticleSystem, com.sds.android.ttpod.component.landscape.p098b.Scene, com.sds.android.ttpod.component.landscape.p098b.Node
    /* renamed from: a */
    public void performAction27() {
        super.performAction27();
        Iterator<ArrayList<BaseParticleSystem.ItemHolder2>> it = this.c1255bList2.iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        this.c1255bList2.clear();
        this.c1255bList.clear();
        if (this.baseParticleSystemList != null) {
            this.baseParticleSystemList.clear();
        }
    }

    public ParticleSystemWithConfig(Context context) {
        this.context2 = context;
        performAction13();
        this.position = Preferences.getLandscapeEffectIndex();
        if (this.position >= this.c1255bList2.size()) {
            this.position = this.c1255bList2.size() - 1;
        }
        this.c1255bList = this.c1255bList2.get(this.position);
        performAction12();
    }

    /* renamed from: k */
    protected void performAction13() {
        try {
            InputStream open = this.context2.getAssets().open(CONST_TEXT3);
            this.c1255bList2 = getC1255bList(open);
            open.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public float computeValue2(XmlPullParser xmlPullParser) throws Throwable {
        String nextText = xmlPullParser.nextText();
        if (nextText != null) {
            return Float.parseFloat(nextText);
        }
        return 0.0f;
    }

    /* renamed from: a */
    protected void handleXmlPullParser3(XmlPullParser xmlPullParser, PointF pointF) throws Throwable {
        String attributeValue = xmlPullParser.getAttributeValue(null, "x");
        if (attributeValue != null) {
            pointF.x = Float.parseFloat(attributeValue);
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "y");
        if (attributeValue2 != null) {
            pointF.y = Float.parseFloat(attributeValue2);
        }
    }

    /* renamed from: a */
    protected void handleXmlPullParser(XmlPullParser xmlPullParser, Color4F color4F) throws Throwable {
        String attributeValue = xmlPullParser.getAttributeValue(null, "r");
        if (attributeValue != null) {
            color4F.setRatio(Float.parseFloat(attributeValue));
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "g");
        if (attributeValue2 != null) {
            color4F.setRatio2(Float.parseFloat(attributeValue2));
        }
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "b");
        if (attributeValue3 != null) {
            color4F.setRatio3(Float.parseFloat(attributeValue3));
        }
        String attributeValue4 = xmlPullParser.getAttributeValue(null, "a");
        if (attributeValue4 != null) {
            color4F.setRatio4(Float.parseFloat(attributeValue4));
        }
    }

    /* renamed from: b */
    protected int computeValue(XmlPullParser xmlPullParser) throws Throwable {
        String nextText = xmlPullParser.nextText();
        if (nextText != null) {
            return Integer.parseInt(nextText);
        }
        return 0;
    }

    /* renamed from: a */
    private void handleXmlPullParser2(XmlPullParser xmlPullParser, BaseParticleSystem.ItemHolder2 c1255b, String str) throws Throwable {
        if ("life".equals(str)) {
            c1255b.ratio56 = computeValue2(xmlPullParser);
        } else if ("life_var".equals(str)) {
            c1255b.ratio57 = computeValue2(xmlPullParser);
        } else if ("emit_angle".equals(str)) {
            c1255b.ratio35 = computeValue2(xmlPullParser);
        } else if ("emit_angle_var".equals(str)) {
            c1255b.ratio36 = computeValue2(xmlPullParser);
        } else if ("emit_angle_delta".equals(str)) {
            c1255b.ratio37 = computeValue2(xmlPullParser);
        } else if ("speed".equals(str)) {
            c1255b.ratio38 = computeValue2(xmlPullParser);
        } else if ("speed_var".equals(str)) {
            c1255b.ratio39 = computeValue2(xmlPullParser);
        } else if ("position".equals(str)) {
            handleXmlPullParser3(xmlPullParser, c1255b.pointF6);
        } else if ("position_var".equals(str)) {
            handleXmlPullParser3(xmlPullParser, c1255b.pointF7);
        } else if ("revolution_angle".equals(str)) {
            c1255b.ratio40 = computeValue2(xmlPullParser);
        } else if ("revolution_angle_var".equals(str)) {
            c1255b.ratio41 = computeValue2(xmlPullParser);
        } else if ("revolution_angle_delta".equals(str)) {
            c1255b.ratio42 = computeValue2(xmlPullParser);
        } else if ("revolution_angle_delta_var".equals(str)) {
            c1255b.ratio43 = computeValue2(xmlPullParser);
        } else if ("start_revolution_radius".equals(str)) {
            c1255b.ratio44 = computeValue2(xmlPullParser);
        } else if ("start_revolution_radius_var".equals(str)) {
            c1255b.ratio45 = computeValue2(xmlPullParser);
        } else if ("end_revolution_radius".equals(str)) {
            c1255b.ratio46 = computeValue2(xmlPullParser);
        } else if ("end_revolution_radius_var".equals(str)) {
            c1255b.ratio47 = computeValue2(xmlPullParser);
        } else if ("rotate_angle".equals(str)) {
            c1255b.ratio48 = computeValue2(xmlPullParser);
        } else if ("rotate_angle_var".equals(str)) {
            c1255b.ratio49 = computeValue2(xmlPullParser);
        } else if ("rotate_angle_delta".equals(str)) {
            c1255b.ratio50 = computeValue2(xmlPullParser);
        } else if ("rotate_angle_delta_var".equals(str)) {
            c1255b.ratio51 = computeValue2(xmlPullParser);
        } else if ("start_width_size".equals(str)) {
            c1255b.ratio52 = computeValue2(xmlPullParser);
        } else if ("start_width_size_var".equals(str)) {
            c1255b.ratio53 = computeValue2(xmlPullParser);
        } else if ("end_width_size".equals(str)) {
            c1255b.ratio54 = computeValue2(xmlPullParser);
        } else if ("end_width_size_var".equals(str)) {
            c1255b.ratio55 = computeValue2(xmlPullParser);
        } else if ("start_color".equals(str)) {
            handleXmlPullParser(xmlPullParser, c1255b.color4F);
        } else if ("start_color_var".equals(str)) {
            handleXmlPullParser(xmlPullParser, c1255b.color4F2);
        } else if ("end_color".equals(str)) {
            handleXmlPullParser(xmlPullParser, c1255b.color4F3);
        } else if ("end_color_var".equals(str)) {
            handleXmlPullParser(xmlPullParser, c1255b.color4F4);
        } else if ("total_count".equals(str)) {
            c1255b.stateValue10 = computeValue(xmlPullParser);
        } else if ("emit_count".equals(str)) {
            c1255b.ratio34 = computeValue2(xmlPullParser);
        } else if ("particle_image".equals(str)) {
            c1255b.text = xmlPullParser.nextText();
        }
    }

    /* renamed from: a */
    private ArrayList<ArrayList<BaseParticleSystem.ItemHolder2>> getC1255bList(InputStream inputStream) throws Throwable {
        XmlPullParser newPullParser = Xml.newPullParser();
        newPullParser.setInput(inputStream, "UTF-8");
        ArrayList<BaseParticleSystem.ItemHolder2> arrayList = null;
        ArrayList<ArrayList<BaseParticleSystem.ItemHolder2>> arrayList2 = null;
        BaseParticleSystem.ItemHolder2 c1255b = null;
        for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
            switch (eventType) {
                case 0:
                    arrayList2 = new ArrayList<>();
                    break;
                case 2:
                    String name = newPullParser.getName();
                    if ("particle_effect_list".equals(name)) {
                        arrayList = new ArrayList<>();
                        break;
                    } else if (arrayList == null) {
                        break;
                    } else if ("particle_effect".equals(name)) {
                        c1255b = new BaseParticleSystem.ItemHolder2();
                        break;
                    } else if (c1255b != null) {
                        handleXmlPullParser2(newPullParser, c1255b, name);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if ("particle_effect".equals(newPullParser.getName())) {
                        arrayList.add(c1255b);
                        c1255b = null;
                        break;
                    } else if ("particle_effect_list".equals(newPullParser.getName())) {
                        arrayList2.add(arrayList);
                        arrayList = null;
                        break;
                    } else {
                        break;
                    }
            }
        }
        return arrayList2;
    }

    /* renamed from: l */
    protected void performAction12() {
        Bitmap bitmap;
        if (this.baseParticleSystemList != null) {
            Iterator<BaseParticleSystem> it = this.baseParticleSystemList.iterator();
            while (it.hasNext()) {
                it.next().performAction27();
            }
            this.baseParticleSystemList.clear();
        }
        this.baseParticleSystemList = new ArrayList<>();
        Bitmap bitmap2 = null;
        Iterator<BaseParticleSystem.ItemHolder2> it2 = this.c1255bList.iterator();
        int i = 0;
        while (it2.hasNext()) {
            BaseParticleSystem.ItemHolder2 next = it2.next();
            next.stateValue11 = i;
            BaseParticleSystem getBaseParticleSystem = getBaseParticleSystem(next);
            try {
                bitmap = BitmapFactory.decodeStream(this.context2.getAssets().open(CONST_TEXT2 + next.text));
            } catch (IOException e) {
                e.printStackTrace();
                bitmap = bitmap2;
            }
            getBaseParticleSystem.handleBitmap4(bitmap, true);
            this.baseParticleSystemList.add(getBaseParticleSystem);
            i++;
            bitmap2 = bitmap;
        }
    }

    /* renamed from: a */
    protected BaseParticleSystem getBaseParticleSystem(BaseParticleSystem.ItemHolder2 c1255b) {
        return new BaseParticleSystem(c1255b);
    }

    @Override // com.sds.android.ttpod.component.landscape.p098b.BaseParticleSystem, com.sds.android.ttpod.component.landscape.p098b.Scene, com.sds.android.ttpod.component.landscape.Scheduler.InterfaceC1275a
    /* renamed from: a */
    public void handleRatio13(float f) {
        if (this.baseParticleSystemList != null) {
            Iterator<BaseParticleSystem> it = this.baseParticleSystemList.iterator();
            while (it.hasNext()) {
                it.next().handleRatio13(f);
            }
        }
    }

    @Override // com.sds.android.ttpod.component.landscape.p098b.BaseParticleSystem, com.sds.android.ttpod.component.landscape.p098b.Scene
    /* renamed from: b */
    public void performAction26() {
        if (this.baseParticleSystemList != null) {
            Iterator<BaseParticleSystem> it = this.baseParticleSystemList.iterator();
            while (it.hasNext()) {
                it.next().performAction26();
            }
        }
    }

    @Override // com.sds.android.ttpod.component.landscape.p098b.NextEffect
    /* renamed from: f_ */
    public synchronized void performAction28() {
        int size = this.c1255bList2.size();
        this.position++;
        if (this.position >= size) {
            this.position = 0;
        }
        Preferences.setLandscapeEffectIndex(this.position);
        this.c1255bList = this.c1255bList2.get(this.position);
        performAction12();
    }
}
