package ib;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t<f> f19349a;
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f19350c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<m9.k.a<mb.e>, l> f19351d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map<m9.k.a, j> f19352e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map<m9.k.a<mb.d>, i> f19353f = new HashMap();

    public m(Context context, t<f> tVar) {
        this.b = context;
        this.f19349a = tVar;
    }

    public final void a(boolean z10) {
        ((w) this.f19349a).f19374a.checkConnected();
        ((w) this.f19349a).a().q2(z10);
        this.f19350c = z10;
    }

    public final void b() {
        synchronized (this.f19351d) {
            try {
                for (l lVar : this.f19351d.values()) {
                    if (lVar != null) {
                        ((w) this.f19349a).a().k2(r.a(lVar, null));
                    }
                }
                this.f19351d.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        synchronized (this.f19353f) {
            try {
                for (i iVar : this.f19353f.values()) {
                    if (iVar != null) {
                        ((w) this.f19349a).a().k2(r.A3(iVar, null));
                    }
                }
                this.f19353f.clear();
            } catch (Throwable th3) {
                throw th3;
            }
        }
        synchronized (this.f19352e) {
            try {
                for (j jVar : this.f19352e.values()) {
                    if (jVar != null) {
                        ((w) this.f19349a).a().D1(new a0(2, null, jVar, null));
                    }
                }
                this.f19352e.clear();
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public final void c() {
        if (this.f19350c) {
            a(false);
        }
    }
}
