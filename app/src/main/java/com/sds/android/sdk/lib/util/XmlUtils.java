package com.sds.android.sdk.lib.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

public class XmlUtils {
    public static Map<String, String> parseStringMap(InputStream inputStream) throws XmlPullParserException, IOException {
        HashMap<String, String> resultMap = new HashMap<>();
        XmlPullParser pullParser = XmlPullParserFactory.newInstance().newPullParser();
        pullParser.setInput(inputStream, "utf-8");
        for (int eventType = pullParser.getEventType(); eventType != XmlPullParser.END_DOCUMENT; eventType = pullParser.next()) {
            if (eventType == XmlPullParser.START_TAG && pullParser.getName().equals("string")) {
                String key = pullParser.getAttributeValue(0);
                String value = pullParser.nextText();
                if (key != null) {
                    resultMap.put(key, value);
                }
            }
        }
        return resultMap;
    }
}
