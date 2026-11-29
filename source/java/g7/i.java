package g7;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<String, List<p7.e>> f17499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<String, k0> f17500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f17501e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<String, m7.c> f17502f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List<m7.h> f17503g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public w1.k<m7.d> f17504h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public w1.g<p7.e> f17505i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public List<p7.e> f17506j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Rect f17507k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f17508l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f17509m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f17510n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f17511o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f17513q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f17514r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u0 f17498a = new u0();
    public final HashSet<String> b = new HashSet<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f17512p = 0;

    public void a(String str) {
        t7.e.c(str);
        this.b.add(str);
    }

    public Rect b() {
        return this.f17507k;
    }

    public w1.k<m7.d> c() {
        return this.f17504h;
    }

    public float d() {
        return (long) ((e() / this.f17510n) * 1000.0f);
    }

    public float e() {
        return this.f17509m - this.f17508l;
    }

    public float f() {
        return this.f17509m;
    }

    public Map<String, m7.c> g() {
        return this.f17502f;
    }

    public float h(float f10) {
        return t7.j.i(this.f17508l, this.f17509m, f10);
    }

    public float i() {
        return this.f17510n;
    }

    public Map<String, k0> j() {
        float fE = t7.m.e();
        if (fE != this.f17501e) {
            for (Map.Entry<String, k0> entry : this.f17500d.entrySet()) {
                this.f17500d.put(entry.getKey(), entry.getValue().a(this.f17501e / fE));
            }
        }
        this.f17501e = fE;
        return this.f17500d;
    }

    public List<p7.e> k() {
        return this.f17506j;
    }

    public m7.h l(String str) {
        int size = this.f17503g.size();
        for (int i10 = 0; i10 < size; i10++) {
            m7.h hVar = this.f17503g.get(i10);
            if (hVar.a(str)) {
                return hVar;
            }
        }
        return null;
    }

    public int m() {
        return this.f17512p;
    }

    public u0 n() {
        return this.f17498a;
    }

    public List<p7.e> o(String str) {
        return this.f17499c.get(str);
    }

    public float p() {
        return this.f17508l;
    }

    public boolean q() {
        return this.f17511o;
    }

    public void r(int i10) {
        this.f17512p += i10;
    }

    public void s(Rect rect, float f10, float f11, float f12, List<p7.e> list, w1.g<p7.e> gVar, Map<String, List<p7.e>> map, Map<String, k0> map2, float f13, w1.k<m7.d> kVar, Map<String, m7.c> map3, List<m7.h> list2, int i10, int i11) {
        this.f17507k = rect;
        this.f17508l = f10;
        this.f17509m = f11;
        this.f17510n = f12;
        this.f17506j = list;
        this.f17505i = gVar;
        this.f17499c = map;
        this.f17500d = map2;
        this.f17501e = f13;
        this.f17504h = kVar;
        this.f17502f = map3;
        this.f17503g = list2;
        this.f17513q = i10;
        this.f17514r = i11;
    }

    public p7.e t(long j10) {
        return this.f17505i.e(j10);
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("LottieComposition:\n");
        Iterator<p7.e> it = this.f17506j.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().z("\t"));
        }
        return sb2.toString();
    }

    public void u(boolean z10) {
        this.f17511o = z10;
    }

    public void v(boolean z10) {
        this.f17498a.b(z10);
    }
}
