package com.sds.android.ttpod.common.p083b;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.sds.android.ttpod.common.p082a.BaseDialog;
import java.util.ArrayList;

public final class AutoDelloc {

    private static final ArrayList<String> IGNORED_PREFIXES = new ArrayList<>();

    static {
        IGNORED_PREFIXES.add("android.");
        IGNORED_PREFIXES.add("java.");
        IGNORED_PREFIXES.add("org.");
        IGNORED_PREFIXES.add("javax.");
        IGNORED_PREFIXES.add("com.android.");
        IGNORED_PREFIXES.add("junit.");
        IGNORED_PREFIXES.add("dalvik.");
    }

    private static void dealloc(Object obj) {
    }

    public static void dealloc(BaseDialog baseDialog) {
        dealloc((Object) baseDialog);
    }

    public static void dealloc(Fragment fragment) {
        dealloc((Object) fragment);
    }

    public static void dealloc(Activity activity) {
        dealloc((Object) activity);
    }
}
