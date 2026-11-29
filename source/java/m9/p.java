package m9;

import androidx.annotation.NonNull;
import l9.a.b;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class p<A extends l9.a.b, L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final o<A, L> f23082a;

    @NonNull
    public final w b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Runnable f23083c;

    public static class a<A extends l9.a.b, L> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public q f23084a;
        public q b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public k f23086d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public k9.d[] f23087e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f23089g;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Runnable f23085c = new Runnable() { // from class: m9.x0
            @Override // java.lang.Runnable
            public final void run() {
            }
        };

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f23088f = true;

        public /* synthetic */ a(a1 a1Var) {
        }

        @NonNull
        public p<A, L> a() {
            o9.s.b(this.f23084a != null, "Must set register function");
            o9.s.b(this.b != null, "Must set unregister function");
            o9.s.b(this.f23086d != null, "Must set holder");
            return new p<>(new y0(this, this.f23086d, this.f23087e, this.f23088f, this.f23089g), new z0(this, (k.a) o9.s.m(this.f23086d.b(), "Key must not be null")), this.f23085c, null);
        }

        @NonNull
        public a<A, L> b(@NonNull q<A, tb.k<Void>> qVar) {
            this.f23084a = qVar;
            return this;
        }

        @NonNull
        public a<A, L> c(boolean z10) {
            this.f23088f = z10;
            return this;
        }

        @NonNull
        public a<A, L> d(@NonNull k9.d... dVarArr) {
            this.f23087e = dVarArr;
            return this;
        }

        @NonNull
        public a<A, L> e(int i10) {
            this.f23089g = i10;
            return this;
        }

        @NonNull
        public a<A, L> f(@NonNull q<A, tb.k<Boolean>> qVar) {
            this.b = qVar;
            return this;
        }

        @NonNull
        public a<A, L> g(@NonNull k<L> kVar) {
            this.f23086d = kVar;
            return this;
        }
    }

    public /* synthetic */ p(o oVar, w wVar, Runnable runnable, b1 b1Var) {
        this.f23082a = oVar;
        this.b = wVar;
        this.f23083c = runnable;
    }

    @NonNull
    public static <A extends l9.a.b, L> a<A, L> a() {
        return new a<>(null);
    }
}
