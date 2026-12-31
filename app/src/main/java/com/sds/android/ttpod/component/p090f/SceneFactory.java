package com.sds.android.ttpod.component.p090f;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLSurfaceView;
import com.sds.android.ttpod.framework.modules.search.p127a.KXmlParser;
import com.sds.android.ttpod.framework.modules.skin.SkinCache;
import com.sds.android.ttpod.framework.modules.skin.p130c.ValueParser;
import com.sds.android.ttpod.framework.p106a.CodeIdentifyInputStreamReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: com.sds.android.ttpod.component.f.a */
/* loaded from: classes.dex */
public class SceneFactory {
    /* renamed from: a */
    public static GLSurfaceView.Renderer getRenderer(Context context, SkinCache skinCache) {
        SnowSceneRenderer snowSceneRenderer = null;
        if (skinCache != null) {
            skinCache.isValidSkin();
            try {
                byte[] sceneData = skinCache.loadTskResource("/scene.xml");
                if (sceneData != null && sceneData.length > 0) {
                    CodeIdentifyInputStreamReader codeIdentifyInputStreamReader = new CodeIdentifyInputStreamReader(new ByteArrayInputStream(sceneData));
                    KXmlParser kXmlParser = new KXmlParser();
                    kXmlParser.setInput(codeIdentifyInputStreamReader);
                    kXmlParser.nextTag();
                    kXmlParser.require(2, null, "Scene");
                    if ("Snow".equals(kXmlParser.getAttributeValue(null, "Name"))) {
                        snowSceneRenderer = getSnowSceneRenderer(context, skinCache, kXmlParser);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                skinCache.handleClose();
            }
        }
        return snowSceneRenderer;
    }

    /* renamed from: a */
    private static SnowSceneRenderer getSnowSceneRenderer(Context context, SkinCache skinCache, KXmlParser kXmlParser) throws IOException, XmlPullParserException {
        Bitmap m3586c;
        SnowSceneRenderer snowSceneRenderer = new SnowSceneRenderer(context);
        String attributeValue = kXmlParser.getAttributeValue(null, "SnowTexture");
        if (attributeValue != null && (m3586c = skinCache.loadTskBitmap(attributeValue)) != null) {
            snowSceneRenderer.handleBitmap(m3586c);
        }
        snowSceneRenderer.setRatio2(ValueParser.parseFloat(kXmlParser.getAttributeValue(null, "WindSpeed"), snowSceneRenderer.getRatio2()));
        snowSceneRenderer.setRatio3(ValueParser.parseFloat(kXmlParser.getAttributeValue(null, "Gravity"), snowSceneRenderer.getRatio3()));
        snowSceneRenderer.handleRatio(ValueParser.parseFloat(kXmlParser.getAttributeValue(null, "MinStartXSpeed"), snowSceneRenderer.getRatio4()), ValueParser.parseFloat(kXmlParser.getAttributeValue(null, "MaxStartXSpeed"), snowSceneRenderer.getRatio5()));
        snowSceneRenderer.handleRatio2(ValueParser.parseFloat(kXmlParser.getAttributeValue(null, "MinStartYSpeed"), snowSceneRenderer.getRatio6()), ValueParser.parseFloat(kXmlParser.getAttributeValue(null, "MaxStartYSpeed"), snowSceneRenderer.getRatio7()));
        snowSceneRenderer.handleRatio4(ValueParser.parseFloat(kXmlParser.getAttributeValue(null, "MinStartZ"), snowSceneRenderer.getRatio8()), ValueParser.parseFloat(kXmlParser.getAttributeValue(null, "MaxStartZ"), snowSceneRenderer.getRatio9()));
        snowSceneRenderer.updateContent(ValueParser.parseInt(kXmlParser.getAttributeValue(null, "SnowNumber"), snowSceneRenderer.getStateValue()));
        return snowSceneRenderer;
    }
}
