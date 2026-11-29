package lk;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public mk.a f22309a = new mk.a();
    public InterfaceC0434b b;

    public class a implements lk.a {
        public a() {
        }

        @Override // lk.a
        public void a(String str) {
            cm.a aVarB = cm.a.b(str);
            nk.c.c().u(aVarB);
            b.this.c(aVarB);
        }
    }

    /* JADX INFO: renamed from: lk.b$b, reason: collision with other inner class name */
    public interface InterfaceC0434b {
        void a(cm.a aVar);
    }

    public void b(InterfaceC0434b interfaceC0434b) {
        this.b = interfaceC0434b;
        this.f22309a.d(nk.c.c().j(), new a());
    }

    public final void c(cm.a aVar) {
        InterfaceC0434b interfaceC0434b = this.b;
        if (interfaceC0434b != null) {
            interfaceC0434b.a(aVar);
        }
    }
}
