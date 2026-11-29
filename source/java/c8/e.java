package c8;

import android.content.Context;
import j8.w;
import j8.x;
import java.util.concurrent.Executor;
import k8.m0;
import k8.n0;
import k8.u0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class e extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public yt.a<Executor> f4911a;
    public yt.a<Context> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public yt.a f4912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public yt.a f4913d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public yt.a f4914e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public yt.a<String> f4915f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public yt.a<m0> f4916g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public yt.a<j8.f> f4917h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public yt.a<x> f4918i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public yt.a<i8.c> f4919j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public yt.a<j8.r> f4920k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public yt.a<j8.v> f4921l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public yt.a<t> f4922m;

    public static final class b implements u.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f4923a;

        public b() {
        }

        @Override // c8.u.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b a(Context context) {
            this.f4923a = (Context) e8.d.b(context);
            return this;
        }

        @Override // c8.u.a
        public u build() {
            e8.d.a(this.f4923a, Context.class);
            return new e(this.f4923a);
        }
    }

    public static u.a c() {
        return new b();
    }

    @Override // c8.u
    public k8.d a() {
        return this.f4916g.get();
    }

    @Override // c8.u
    public t b() {
        return this.f4922m.get();
    }

    public final void d(Context context) {
        this.f4911a = e8.a.a(k.a());
        e8.b bVarA = e8.c.a(context);
        this.b = bVarA;
        d8.j jVarA = d8.j.a(bVarA, m8.c.a(), m8.d.a());
        this.f4912c = jVarA;
        this.f4913d = e8.a.a(d8.l.a(this.b, jVarA));
        this.f4914e = u0.a(this.b, k8.g.a(), k8.i.a());
        this.f4915f = e8.a.a(k8.h.a(this.b));
        this.f4916g = e8.a.a(n0.a(m8.c.a(), m8.d.a(), k8.j.a(), this.f4914e, this.f4915f));
        i8.g gVarB = i8.g.b(m8.c.a());
        this.f4917h = gVarB;
        i8.i iVarA = i8.i.a(this.b, this.f4916g, gVarB, m8.d.a());
        this.f4918i = iVarA;
        yt.a<Executor> aVar = this.f4911a;
        yt.a aVar2 = this.f4913d;
        yt.a<m0> aVar3 = this.f4916g;
        this.f4919j = i8.d.a(aVar, aVar2, iVarA, aVar3, aVar3);
        yt.a<Context> aVar4 = this.b;
        yt.a aVar5 = this.f4913d;
        yt.a<m0> aVar6 = this.f4916g;
        this.f4920k = j8.s.a(aVar4, aVar5, aVar6, this.f4918i, this.f4911a, aVar6, m8.c.a(), m8.d.a(), this.f4916g);
        yt.a<Executor> aVar7 = this.f4911a;
        yt.a<m0> aVar8 = this.f4916g;
        this.f4921l = w.a(aVar7, aVar8, this.f4918i, aVar8);
        this.f4922m = e8.a.a(v.a(m8.c.a(), m8.d.a(), this.f4919j, this.f4920k, this.f4921l));
    }

    public e(Context context) {
        d(context);
    }
}
