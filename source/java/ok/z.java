package ok;

import android.content.Context;
import android.content.SharedPreferences;
import bh.b1;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class z {
    public static z b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f28289a;

    public z(Context context) {
        this.f28289a = context;
    }

    @Deprecated
    public static SharedPreferences a(Context context, String str) {
        return b(context, str, false);
    }

    @Deprecated
    public static SharedPreferences b(Context context, String str, boolean z10) {
        if (!z10 && wh.b.a() && b1.s0()) {
            str = b1.O() + "_" + str;
            q.b("rbx.prefs", "Using SharedPreference file:" + str);
        }
        return context.getSharedPreferences(str, 0);
    }

    public static z e(Context context) {
        if (b == null) {
            synchronized (z.class) {
                try {
                    if (b == null) {
                        b = new z(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return b;
    }

    public SharedPreferences c(String str) {
        return d(str, false);
    }

    public SharedPreferences d(String str, boolean z10) {
        String strG = g(str, z10);
        q.b("rbx.prefs", "Using SharedPreference file:" + strG);
        return this.f28289a.getSharedPreferences(strG, 0);
    }

    public String f() {
        return g("prefs", false);
    }

    public String g(String str, boolean z10) {
        if (z10 || !wh.b.a() || !b1.s0()) {
            return str;
        }
        return b1.O() + "_" + str;
    }
}
