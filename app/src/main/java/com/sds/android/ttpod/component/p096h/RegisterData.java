package com.sds.android.ttpod.component.p096h;

import android.util.Xml;
import com.sds.android.sdk.lib.util.FileUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Vector;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlSerializer;

/* renamed from: com.sds.android.ttpod.component.h.b */
/* loaded from: classes.dex */
public final class RegisterData {

    /* renamed from: c */
    private static RegisterData registerData;

    /* renamed from: d */
    private static String text = "user_data";

    /* renamed from: e */
    private static String text2;

    /* renamed from: a */
    private HashMap<String, String> stringMap = new HashMap<>();

    /* renamed from: b */
    private Vector<String> vector = new Vector<>();

    private RegisterData(String str) {
        updateContent2(str);
    }

    /* renamed from: a */
    public static RegisterData getRegisterData(String str) {
        text2 = str;
        if (registerData == null) {
            registerData = new RegisterData(str);
        }
        return registerData;
    }

    /* renamed from: b */
    private void updateContent2(String str) {
        text2 = str;
        XmlPullParser newPullParser = Xml.newPullParser();
        try {
            FileInputStream fileInputStream = new FileInputStream(new File(str));
            try {
                newPullParser.setInput(fileInputStream, "UTF-8");
                for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
                    switch (eventType) {
                        case 2:
                            String name = newPullParser.getName();
                            if (!name.equals(text) && !name.equals("")) {
                                updateContent(name, newPullParser.nextText());
                                break;
                            }
                            break;
                    }
                }
                fileInputStream.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public void performAction() {
        FileOutputStream fileOutputStream;
        FileUtils.createFolder(FileUtils.getParentPath(text2));
        XmlSerializer newSerializer = Xml.newSerializer();
        try {
            fileOutputStream = new FileOutputStream(new File(text2));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            fileOutputStream = null;
        }
        try {
            newSerializer.setOutput(fileOutputStream, "UTF-8");
            newSerializer.startDocument(null, true);
            newSerializer.setFeature("http://xmlpull.org/v1/doc/features.html#indent-output", true);
            newSerializer.startTag(null, text);
            handleXmlSerializer2(newSerializer);
            newSerializer.endTag(null, text);
            newSerializer.endDocument();
            newSerializer.flush();
            fileOutputStream.close();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    private void handleXmlSerializer(XmlSerializer xmlSerializer, String str, String str2) {
        try {
            xmlSerializer.startTag(null, str);
            xmlSerializer.text(str2);
            xmlSerializer.endTag(null, str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    private void handleXmlSerializer2(XmlSerializer xmlSerializer) {
        for (int size = this.vector.size() - 1; size >= 0; size--) {
            String str = this.vector.get(size);
            handleXmlSerializer(xmlSerializer, str, this.stringMap.get(str));
        }
    }

    /* renamed from: a */
    public String buildText(String str, String str2) {
        return this.stringMap.get(str) == null ? str2 : this.stringMap.get(str);
    }

    /* renamed from: b */
    public void updateContent(String str, String str2) {
        this.stringMap.put(str, str2);
        if (!this.vector.contains(str)) {
            this.vector.add(str);
        }
    }
}
