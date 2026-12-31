package com.sds.android.sdk.lib.util;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.http.client.utils.URLEncodedUtils;
import org.apache.http.message.BasicNameValuePair;

public class UrlUtils {
    public static String buildGetParamsUrl(String url, HashMap<String, Object> paramsMaps) {
        if (paramsMaps != null && paramsMaps.size() != 0) {
            ArrayList<BasicNameValuePair> params = new ArrayList<>(paramsMaps.size());
            for (String key : paramsMaps.keySet()) {
                params.add(new BasicNameValuePair(key, String.valueOf(paramsMaps.get(key))));
            }
            StringBuilder sb = new StringBuilder(url);
            if (params.size() > 0) {
                sb.append(sb.indexOf("?") == -1 ? "?" : "&").append(URLEncodedUtils.format(params, "UTF-8"));
            }
            return sb.toString();
        }
        return url;
    }

    public static String removeQueryString(String url) {
        if (!StringUtils.isEmpty(url) && url.indexOf('?') > 0) {
            return url.substring(0, url.indexOf('?'));
        }
        return url;
    }
}
