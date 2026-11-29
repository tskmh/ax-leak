package fo;

import ao.k;
import ao.q;
import ao.u;
import eo.s;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<ho.e> f16237a;
    public final List<go.b> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<io.a> f16238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<go.e> f16239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Set<Character> f16240e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f16241f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List<h> f16242g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final fo.a f16243h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f16244i;

    public static class a {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public d f16251h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<ho.e> f16245a = new ArrayList();
        public final List<go.b> b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<io.a> f16246c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<go.e> f16247d = new ArrayList();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final List<h> f16248e = new ArrayList();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Set<Character> f16249f = new HashSet();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Set<Class<? extends eo.a>> f16250g = k.t();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public fo.a f16252i = fo.a.NONE;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f16253j = Integer.MAX_VALUE;

        public f k() {
            return new f(this);
        }

        public final d l() {
            d dVar = this.f16251h;
            return dVar != null ? dVar : new d() { // from class: fo.e
                @Override // fo.d
                public final b a(c cVar) {
                    return new u(cVar);
                }
            };
        }
    }

    public final k a() {
        return new k(this.f16237a, this.f16241f, this.b, this.f16238c, this.f16239d, this.f16240e, this.f16243h, this.f16244i);
    }

    public s b(String str) {
        Objects.requireNonNull(str, "input must not be null");
        return c(a().u(str));
    }

    public final s c(s sVar) {
        Iterator<h> it = this.f16242g.iterator();
        while (it.hasNext()) {
            sVar = it.next().a(sVar);
        }
        return sVar;
    }

    public f(a aVar) {
        this.f16237a = k.m(aVar.f16245a, aVar.f16250g);
        d dVarL = aVar.l();
        this.f16241f = dVarL;
        this.f16242g = aVar.f16248e;
        List<go.b> list = aVar.b;
        this.b = list;
        List<io.a> list2 = aVar.f16246c;
        this.f16238c = list2;
        List<go.e> list3 = aVar.f16247d;
        this.f16239d = list3;
        Set<Character> set = aVar.f16249f;
        this.f16240e = set;
        this.f16243h = aVar.f16252i;
        this.f16244i = aVar.f16253j;
        dVarL.a(new q(list, list2, list3, set, new ao.f()));
    }
}
