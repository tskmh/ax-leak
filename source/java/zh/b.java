package zh;

import android.content.Context;
import bh.r0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class b {
    public static String a(Context context, String str) {
        if (context == null) {
            return null;
        }
        str.getClass();
        switch (str) {
            case "SETTINGS_TAG":
                return context.getString(r0.L);
            case "FRIENDS_TAG":
                return context.getString(r0.C);
            case "MESSAGES_TAG":
                return context.getString(r0.F);
            case "CATALOG_TAG":
                return context.getString(r0.A);
            default:
                return null;
        }
    }
}
