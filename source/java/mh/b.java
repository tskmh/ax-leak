package mh;

import w1.g;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static b f23278d;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f23280c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g<a> f23279a = new g<>();

    public static b b() {
        if (f23278d == null) {
            synchronized (b.class) {
                try {
                    if (f23278d == null) {
                        f23278d = new b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f23278d;
    }

    public void a() {
        this.f23279a.a();
        this.b = 0;
    }

    public int c() {
        return this.b;
    }

    public a d(long j10) {
        return this.f23279a.e(j10);
    }

    public void e(a aVar) {
        synchronized (this.f23280c) {
            try {
                a aVarE = this.f23279a.e(aVar.b());
                if (aVarE != null) {
                    aVarE.i(aVar);
                } else {
                    this.f23279a.k(aVar.b(), aVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
