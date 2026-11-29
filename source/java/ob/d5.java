package ob;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class d5 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f27216g = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27217a;
    public final p0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f27218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f27219d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Object f27220e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Object f27221f = null;

    public /* synthetic */ d5(String str, Object obj, Object obj2, p0 p0Var, byte[] bArr) {
        this.f27217a = str;
        this.f27218c = obj;
        this.b = p0Var;
    }

    public final String a() {
        return this.f27217a;
    }

    public final Object b(Object obj) {
        synchronized (this.f27219d) {
        }
        if (obj != null) {
            return obj;
        }
        if (x4.f27994a == null) {
            return this.f27218c;
        }
        synchronized (f27216g) {
            try {
                if (f.a()) {
                    return this.f27221f == null ? this.f27218c : this.f27221f;
                }
                try {
                    for (d5 d5Var : e5.f27257a) {
                        if (f.a()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        Object objZza = null;
                        try {
                            p0 p0Var = d5Var.b;
                            if (p0Var != null) {
                                objZza = p0Var.zza();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (f27216g) {
                            d5Var.f27221f = objZza;
                        }
                    }
                } catch (SecurityException unused2) {
                }
                p0 p0Var2 = this.b;
                if (p0Var2 != null) {
                    try {
                        return p0Var2.zza();
                    } catch (IllegalStateException | SecurityException unused3) {
                    }
                }
                return this.f27218c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
