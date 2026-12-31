package com.sds.android.ttpod.component.landscape.p098b;

import android.content.Context;
import android.util.Xml;

import com.sds.android.ttpod.framework.TTPodConfig;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: com.sds.android.ttpod.component.landscape.b.k */
/* loaded from: classes.dex */
public class TTPodParticleSystem extends ParticleSystemWithConfig {

    /* renamed from: n */
    private static final String CONST_TEXT4 = TTPodConfig.getLandscapePath() + File.separator + "ttpod_particle_effect_configuration.xml";

    /* renamed from: o */
    private static final String CONST_TEXT5 = CONST_TEXT2 + "ttpod_particle_effect_configuration.xml";

    /* renamed from: p */
    private ArrayList<EffectConfig> c1259bList;

    /* renamed from: q */
    private ArrayList<ArrayList<EffectConfig>> arrayListC1259bList;

    /* renamed from: r */
    private float ratio78;

    /* renamed from: s */
    private float ratio79;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TTPodParticleSystem.java */
    /* renamed from: com.sds.android.ttpod.component.landscape.b.k$b */
    /* loaded from: classes.dex */
    public static class EffectConfig {

        /* renamed from: a */
        private boolean isEnabled19;

        /* renamed from: b */
        private boolean isEnabled20;

        /* renamed from: c */
        private boolean isEnabled21;

        /* renamed from: d */
        private float ratio80;

        /* renamed from: e */
        private boolean isEnabled22;

        /* renamed from: f */
        private float ratio81;

        /* renamed from: g */
        private float ratio82;

        /* renamed from: h */
        private boolean isEnabled23;

        /* renamed from: i */
        private boolean isEnabled24;

        /* renamed from: j */
        private boolean isEnabled25;

        /* renamed from: k */
        private boolean isEnabled26;

        private EffectConfig() {
        }
    }

    /* compiled from: TTPodParticleSystem.java */
    /* renamed from: com.sds.android.ttpod.component.landscape.b.k$a */
    /* loaded from: classes.dex */
    private class CustomBaseParticleSystem extends BaseParticleSystem {

        /* renamed from: h */
        private BaseParticleSystem.ItemHolder2 itemHolder22;

        /* renamed from: i */
        private EffectConfig itemHolder3;

        public CustomBaseParticleSystem(BaseParticleSystem.ItemHolder2 c1255b) {
            super(c1255b);
            this.itemHolder22 = new BaseParticleSystem.ItemHolder2(c1255b);
        }

        @Override // com.sds.android.ttpod.component.landscape.p098b.BaseParticleSystem
        /* renamed from: h */
        protected BaseParticleSystem.ItemHolder2 getItemHolder222() {
            return this.itemHolder22;
        }

        @Override // com.sds.android.ttpod.component.landscape.p098b.BaseParticleSystem, com.sds.android.ttpod.component.landscape.p098b.Scene, com.sds.android.ttpod.component.landscape.Scheduler.InterfaceC1275a
        /* renamed from: a */
        public void handleRatio13(float f) {
            if (this.itemHolder3 == null) {
                this.itemHolder3 = TTPodParticleSystem.this.getItemHolder2(this.itemHolder2.stateValue11);
            }
            if (this.itemHolder3.isEnabled19) {
                this.itemHolder22.ratio56 = this.itemHolder2.ratio56 * TTPodParticleSystem.this.ratio78;
            }
            if (this.itemHolder3.isEnabled21) {
                this.itemHolder22.ratio38 = this.itemHolder2.ratio38 * TTPodParticleSystem.this.ratio78 * TTPodParticleSystem.this.ratio79;
            }
            if (this.itemHolder3.ratio80 > 1.0f) {
                float f2 = this.itemHolder2.ratio35 - this.itemHolder3.ratio80;
                this.itemHolder22.ratio35 = f2 + (this.itemHolder3.ratio80 * TTPodParticleSystem.this.ratio78 * 2.0f);
            }
            if (this.itemHolder3.isEnabled22) {
                this.itemHolder22.ratio37 = this.itemHolder2.ratio37 * TTPodParticleSystem.this.ratio78;
            }
            if (this.itemHolder3.ratio81 > 1.0f) {
                float f3 = this.itemHolder2.pointF6.x - this.itemHolder3.ratio81;
                this.itemHolder22.pointF6.x = f3 + (this.itemHolder3.ratio81 * TTPodParticleSystem.this.ratio78 * 2.0f);
            } else if (this.itemHolder3.ratio82 > 1.0f) {
                float f4 = this.itemHolder2.pointF6.y - this.itemHolder3.ratio82;
                this.itemHolder22.pointF6.y = f4 + (this.itemHolder3.ratio82 * TTPodParticleSystem.this.ratio78 * 2.0f);
            }
            if (this.itemHolder3.isEnabled23) {
                this.itemHolder22.ratio42 = this.itemHolder2.ratio42 * TTPodParticleSystem.this.ratio78;
            }
            if (this.itemHolder3.isEnabled24 && this.itemHolder2.ratio44 != this.itemHolder2.ratio46) {
                float min = Math.min(this.itemHolder2.ratio44, this.itemHolder2.ratio46);
                float max = min + ((Math.max(this.itemHolder2.ratio44, this.itemHolder2.ratio46) - min) * TTPodParticleSystem.this.ratio78);
                this.itemHolder22.ratio44 = max;
                this.itemHolder22.ratio46 = max;
            }
            if (this.itemHolder3.isEnabled25) {
                this.itemHolder22.ratio50 = this.itemHolder2.ratio50 * TTPodParticleSystem.this.ratio78;
            }
            if (this.itemHolder3.isEnabled26 && this.itemHolder2.ratio52 != this.itemHolder2.ratio54) {
                float min2 = Math.min(this.itemHolder2.ratio52, this.itemHolder2.ratio54);
                float max2 = min2 + ((Math.max(this.itemHolder2.ratio52, this.itemHolder2.ratio54) - min2) * TTPodParticleSystem.this.ratio78);
                this.itemHolder22.ratio52 = max2;
                this.itemHolder22.ratio54 = max2;
            }
            super.handleRatio13(f);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.sds.android.ttpod.component.landscape.p098b.BaseParticleSystem
        /* renamed from: b */
        public float computeValue13(float f) {
            return this.itemHolder3.isEnabled20 ? (this.itemHolder2.ratio34 * f * TTPodParticleSystem.this.ratio78) + this.ratio31 : super.computeValue13(f);
        }
    }

    public TTPodParticleSystem(Context context) {
        super(context);
        performAction7();
        this.c1259bList = this.arrayListC1259bList.get(this.position);
    }

    @Override // com.sds.android.ttpod.component.landscape.p098b.ParticleSystemWithConfig
    /* renamed from: a */
    protected BaseParticleSystem getBaseParticleSystem(BaseParticleSystem.ItemHolder2 c1255b) {
        return new CustomBaseParticleSystem(c1255b);
    }

    /* renamed from: o */
    protected void performAction7() {
        try {
            InputStream open = this.context2.getAssets().open(CONST_TEXT5);
            this.arrayListC1259bList = getArrayListC1259bList(open);
            open.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    private ArrayList<ArrayList<EffectConfig>> getArrayListC1259bList(InputStream inputStream) throws Throwable {
        XmlPullParser newPullParser = Xml.newPullParser();
        newPullParser.setInput(inputStream, "UTF-8");
        ArrayList<EffectConfig> arrayList = null;
        ArrayList<ArrayList<EffectConfig>> arrayList2 = null;
        EffectConfig c1259b = null;
        for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
            switch (eventType) {
                case 0:
                    arrayList2 = new ArrayList<>();
                    break;
                case 2:
                    String name = newPullParser.getName();
                    if ("ttpod_particle_effect_list".equals(name)) {
                        arrayList = new ArrayList<>();
                        break;
                    } else if (arrayList == null) {
                        break;
                    } else if ("ttpod_particle_effect".equals(name)) {
                        c1259b = new EffectConfig();
                        break;
                    } else if (c1259b == null) {
                        break;
                    } else if ("impact_emit_count".equals(name)) {
                        c1259b.isEnabled20 = true;
                        break;
                    } else if ("impact_life".equals(name)) {
                        c1259b.isEnabled19 = true;
                        break;
                    } else if ("impact_speed".equals(name)) {
                        c1259b.isEnabled21 = true;
                        break;
                    } else if ("impact_emit_angle".equals(name)) {
                        c1259b.ratio80 = computeValue2(newPullParser);
                        break;
                    } else if ("impact_emit_angle_delta".equals(name)) {
                        c1259b.isEnabled22 = true;
                        break;
                    } else if ("impact_position_x".equals(name)) {
                        c1259b.ratio81 = computeValue2(newPullParser);
                        break;
                    } else if ("impact_position_y".equals(name)) {
                        c1259b.ratio82 = computeValue2(newPullParser);
                        break;
                    } else if ("impact_revolution_angle".equals(name)) {
                        c1259b.isEnabled23 = true;
                        break;
                    } else if ("impact_revolution_radius".equals(name)) {
                        c1259b.isEnabled24 = true;
                        break;
                    } else if ("impact_rotate_angle".equals(name)) {
                        c1259b.isEnabled25 = true;
                        break;
                    } else if ("impact_size".equals(name)) {
                        c1259b.isEnabled26 = true;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if ("ttpod_particle_effect".equals(newPullParser.getName())) {
                        arrayList.add(c1259b);
                        c1259b = null;
                        break;
                    } else if ("ttpod_particle_effect_list".equals(newPullParser.getName())) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public EffectConfig getItemHolder2(int i) {
        if (i < this.c1259bList.size()) {
            return this.c1259bList.get(i);
        }
        return this.c1259bList.get(0);
    }

    /* renamed from: a */
    public void updateContent5(int i) {
        this.ratio79 = i / 800.0f;
    }

    /* renamed from: c */
    public void handleRatio3(float f) {
        this.ratio78 = 0.0f;
        if (f > 0.0f) {
            this.ratio78 = f / 80.0f;
            if (this.ratio78 > 1.0f) {
                this.ratio78 = 1.0f;
            }
        }
    }

    @Override // com.sds.android.ttpod.component.landscape.p098b.ParticleSystemWithConfig, com.sds.android.ttpod.component.landscape.p098b.NextEffect
    /* renamed from: f_ */
    public void performAction28() {
        super.performAction28();
        int i = 0;
        if (this.arrayListC1259bList.size() > this.position) {
            i = this.position;
        }
        this.c1259bList = this.arrayListC1259bList.get(i);
    }

    @Override // com.sds.android.ttpod.component.landscape.p098b.ParticleSystemWithConfig, com.sds.android.ttpod.component.landscape.p098b.BaseParticleSystem, com.sds.android.ttpod.component.landscape.p098b.Scene, com.sds.android.ttpod.component.landscape.p098b.Node
    /* renamed from: a */
    public void performAction27() {
        super.performAction27();
        Iterator<ArrayList<EffectConfig>> it = this.arrayListC1259bList.iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        this.arrayListC1259bList.clear();
        this.c1259bList.clear();
    }
}
