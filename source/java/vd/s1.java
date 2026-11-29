package vd;

import android.content.Context;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static l1 f34369a;

    public static synchronized l1 a(Context context) {
        try {
            if (f34369a == null) {
                j1 j1Var = new j1(null);
                j1Var.a(ge.h.a(context));
                f34369a = j1Var.b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f34369a;
    }
}
