package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f1964a;
    public o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile r0 f1965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile g f1966d;

    public void a(r0 r0Var) {
        if (this.f1965c != null) {
            return;
        }
        synchronized (this) {
            if (this.f1965c != null) {
                return;
            }
            try {
                if (this.f1964a != null) {
                    this.f1965c = r0Var.i().a(this.f1964a, this.b);
                    this.f1966d = this.f1964a;
                } else {
                    this.f1965c = r0Var;
                    this.f1966d = g.b;
                }
            } catch (a0 unused) {
                this.f1965c = r0Var;
                this.f1966d = g.b;
            }
        }
    }

    public int b() {
        if (this.f1966d != null) {
            return this.f1966d.size();
        }
        g gVar = this.f1964a;
        if (gVar != null) {
            return gVar.size();
        }
        if (this.f1965c != null) {
            return this.f1965c.c();
        }
        return 0;
    }

    public r0 c(r0 r0Var) {
        a(r0Var);
        return this.f1965c;
    }

    public r0 d(r0 r0Var) {
        r0 r0Var2 = this.f1965c;
        this.f1964a = null;
        this.f1966d = null;
        this.f1965c = r0Var;
        return r0Var2;
    }

    public g e() {
        if (this.f1966d != null) {
            return this.f1966d;
        }
        g gVar = this.f1964a;
        if (gVar != null) {
            return gVar;
        }
        synchronized (this) {
            try {
                if (this.f1966d != null) {
                    return this.f1966d;
                }
                if (this.f1965c == null) {
                    this.f1966d = g.b;
                } else {
                    this.f1966d = this.f1965c.b();
                }
                return this.f1966d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
