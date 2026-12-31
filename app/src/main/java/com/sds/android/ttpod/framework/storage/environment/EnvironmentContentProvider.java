package com.sds.android.ttpod.framework.storage.environment;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.SharedPreferencesUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.framework.base.Action;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.base.ReceiverUtils;

import java.util.Set;

/* loaded from: classes.dex */
public final class EnvironmentContentProvider extends ContentProvider {

    /* renamed from: e */
    private SharedPreferences sharedPreferences;

    /* renamed from: c */
    private static final String className = EnvironmentContentProvider.class.getName();

    /* renamed from: d */
    private static final String contentHost = "content://" + className;

    /* renamed from: a */
    static final String preferencesContent = contentHost + "/" + Preferences.class.getSimpleName() + "/";

    /* renamed from: b */
    static final String runTimeHost = contentHost + "/" + RunTime.class.getSimpleName() + "/";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sds.android.ttpod.framework.storage.environment.EnvironmentContentProvider$a */
    /* loaded from: classes.dex */
    public enum EnumC2029a {
        STRING,
        SET,
        MAP
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        this.sharedPreferences = getContext().getSharedPreferences("preference", 0);
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        validateUri(uri);
        if (isPreferenceUri(uri)) {
            return queryPreference(uri, str);
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        validateUri(uri);
        if (isPreferenceUri(uri)) {
            return removePreference(uri);
        }
        return 0;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        validateUri(uri);
        if (isPreferenceUri(uri)) {
            return updatePreference(uri, contentValues, str);
        }
        return 0;
    }

    /* renamed from: a */
    private boolean isPreferenceUri(Uri uri) {
        return uri.toString().startsWith(preferencesContent);
    }

    /* renamed from: b */
    private String extractKeyFromUri(Uri uri) {
        validateUri(uri);
        return uri.toString().substring(isPreferenceUri(uri) ? preferencesContent.length() : runTimeHost.length());
    }

    /* renamed from: a */
    private Cursor queryPreference(Uri uri, String str) {
        String extractKeyFromUri = extractKeyFromUri(uri);
        if (this.sharedPreferences.contains(extractKeyFromUri)) {
            if (StringUtils.equals(EnumC2029a.STRING.name(), str)) {
                MatrixCursor matrixCursor = new MatrixCursor(new String[]{extractKeyFromUri});
                matrixCursor.addRow(new Object[]{this.sharedPreferences.getString(extractKeyFromUri, "")});
                return matrixCursor;
            } else if (StringUtils.equals(EnumC2029a.SET.name(), str)) {
                Set<String> parseStringSet = AccessHelper.parseStringSet(this.sharedPreferences.getString(extractKeyFromUri, null));
                String[] strArr = new String[parseStringSet.size()];
                Object[] objArr = new Object[parseStringSet.size()];
                int i = 0;
                for (String str2 : parseStringSet) {
                    strArr[i] = str2;
                    objArr[i] = str2;
                    i++;
                }
                MatrixCursor matrixCursor2 = new MatrixCursor(strArr);
                matrixCursor2.addRow(objArr);
                return matrixCursor2;
            }
        }
        return null;
    }

    /* renamed from: c */
    private int removePreference(Uri uri) {
        SharedPreferencesUtils.apply(this.sharedPreferences.edit().remove(extractKeyFromUri(uri)));
        return 0;
    }

    /* renamed from: a */
    private int updatePreference(Uri uri, ContentValues contentValues, String str) {
        String extractKeyFromUri = extractKeyFromUri(uri);
        if (StringUtils.equals(EnumC2029a.STRING.name(), str)) {
            SharedPreferencesUtils.apply(this.sharedPreferences.edit().putString(extractKeyFromUri, contentValues.getAsString(extractKeyFromUri)));
        } else if (StringUtils.equals(EnumC2029a.SET.name(), str)) {
            SharedPreferencesUtils.apply(this.sharedPreferences.edit().putString(extractKeyFromUri, contentValues.getAsString(extractKeyFromUri)));
        }
        try {
            if (extractKeyFromUri.contains("PREFIX")) {
                extractKeyFromUri = extractKeyFromUri.substring(0, extractKeyFromUri.indexOf("PREFIX") + "PREFIX".length());
            }
            if (PreferencesID.valueOf(extractKeyFromUri).isNotifyChanged()) {
                ReceiverUtils.sendBroadcast(BaseApplication.getApplication(), new Intent(Action.PREFERENCES_CHANGED).putExtra("preferences_id", extractKeyFromUri));
            }
        } catch (Exception e) {
            LogUtils.warning("EnvironmentContentProvider", "key:" + extractKeyFromUri + " not existed!");
        }
        return 0;
    }

    /* renamed from: d */
    private void validateUri(Uri uri) {
        if (EnvironmentUtils.AppConfig.getTestMode()) {
            String uri2 = uri.toString();
            if (!uri2.startsWith(preferencesContent) && !uri2.startsWith(runTimeHost)) {
                throw new UnsupportedOperationException(uri2 + ": Type not be supported!");
            }
        }
    }
}
