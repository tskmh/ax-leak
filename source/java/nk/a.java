package nk;

import bh.b1;
import mi.g;
import mi.i;
import mi.j;
import mi.m;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f25830a;
    public boolean b = true;

    /* JADX INFO: renamed from: nk.a$a, reason: collision with other inner class name */
    public class C0502a extends i {
        public C0502a() {
        }

        @Override // mi.l
        public void b(j jVar) {
            if (a.this.f25830a != null) {
                a.this.f25830a.a(jVar);
            }
        }
    }

    public static class b extends pi.b {
        @Override // pi.b, pi.d
        /* JADX INFO: renamed from: a */
        public boolean e(j jVar) {
            return (jVar.b() == 200 || jVar.b() == 401) ? false : true;
        }

        public b() {
        }
    }

    public a(m mVar) {
        this.f25830a = mVar;
    }

    public void b() {
        this.b = false;
    }

    public void c() {
        mi.d dVarB = g.a().b(b1.b1(), null, new C0502a());
        if (this.b) {
            dVarB.g(new b());
        }
        dVarB.b();
    }
}
