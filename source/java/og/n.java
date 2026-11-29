package og;

import java.io.IOException;
import java.util.Objects;
import lg.a0;
import lg.b0;
import lg.s;
import lg.t;
import ng.h0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class n<T> extends m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t<T> f28213a;
    public final lg.k<T> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final lg.f f28214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final sg.a<T> f28215d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b0 f28216e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n<T>.b f28217f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f28218g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile a0<T> f28219h;

    public final class b implements s, lg.j {
        public b() {
        }
    }

    public static final class c implements b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final sg.a<?> f28221a;
        public final boolean b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Class<?> f28222c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final t<?> f28223d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final lg.k<?> f28224e;

        public c(Object obj, sg.a<?> aVar, boolean z10, Class<?> cls) {
            t<?> tVar = obj instanceof t ? (t) obj : null;
            this.f28223d = tVar;
            lg.k<?> kVar = obj instanceof lg.k ? (lg.k) obj : null;
            this.f28224e = kVar;
            if (tVar != null || kVar != null) {
                this.f28221a = aVar;
                this.b = z10;
                this.f28222c = cls;
            } else {
                Objects.requireNonNull(obj);
                throw new IllegalArgumentException("Type adapter " + obj.getClass().getName() + " must implement JsonSerializer or JsonDeserializer");
            }
        }

        @Override // lg.b0
        public <T> a0<T> create(lg.f fVar, sg.a<T> aVar) {
            boolean zIsAssignableFrom;
            sg.a<?> aVar2 = this.f28221a;
            if (aVar2 != null) {
                zIsAssignableFrom = aVar2.equals(aVar) || (this.b && this.f28221a.d() == aVar.c());
            } else {
                zIsAssignableFrom = this.f28222c.isAssignableFrom(aVar.c());
            }
            if (zIsAssignableFrom) {
                return new n(this.f28223d, this.f28224e, fVar, aVar, this);
            }
            return null;
        }
    }

    public n(t<T> tVar, lg.k<T> kVar, lg.f fVar, sg.a<T> aVar, b0 b0Var, boolean z10) {
        this.f28217f = new b();
        this.f28213a = tVar;
        this.b = kVar;
        this.f28214c = fVar;
        this.f28215d = aVar;
        this.f28216e = b0Var;
        this.f28218g = z10;
    }

    private a0<T> b() {
        a0<T> a0Var = this.f28219h;
        if (a0Var != null) {
            return a0Var;
        }
        a0<T> a0VarN = this.f28214c.n(this.f28216e, this.f28215d);
        this.f28219h = a0VarN;
        return a0VarN;
    }

    public static b0 c(sg.a<?> aVar, Object obj) {
        return new c(obj, aVar, aVar.d() == aVar.c(), null);
    }

    @Override // og.m
    public a0<T> a() {
        return this.f28213a != null ? this : b();
    }

    @Override // lg.a0
    public T read(tg.a aVar) {
        if (this.b == null) {
            return b().read(aVar);
        }
        lg.l lVarA = h0.a(aVar);
        if (this.f28218g && lVarA.n()) {
            return null;
        }
        return this.b.a(lVarA, this.f28215d.d(), this.f28217f);
    }

    @Override // lg.a0
    public void write(tg.c cVar, T t8) throws IOException {
        t<T> tVar = this.f28213a;
        if (tVar == null) {
            b().write(cVar, t8);
        } else if (this.f28218g && t8 == null) {
            cVar.s();
        } else {
            h0.b(tVar.a(t8, this.f28215d.d(), this.f28217f), cVar);
        }
    }

    public n(t<T> tVar, lg.k<T> kVar, lg.f fVar, sg.a<T> aVar, b0 b0Var) {
        this(tVar, kVar, fVar, aVar, b0Var, true);
    }
}
