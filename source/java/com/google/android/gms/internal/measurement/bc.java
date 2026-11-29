package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class bc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile sc f6448a;
    public volatile la b;

    public final sc a(sc scVar) {
        sc scVar2 = this.f6448a;
        this.b = null;
        this.f6448a = scVar;
        return scVar2;
    }

    public final int b() {
        if (this.b != null) {
            return ((ka) this.b).f6588c.length;
        }
        if (this.f6448a != null) {
            return this.f6448a.a();
        }
        return 0;
    }

    public final la c() {
        if (this.b != null) {
            return this.b;
        }
        synchronized (this) {
            try {
                if (this.b != null) {
                    return this.b;
                }
                if (this.f6448a == null) {
                    this.b = la.b;
                } else {
                    this.b = this.f6448a.b();
                }
                return this.b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
