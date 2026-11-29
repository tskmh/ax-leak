package d2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class f implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p f11733d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11735f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11736g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f11731a = null;
    public boolean b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11732c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f11734e = a.UNKNOWN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11737h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g f11738i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f11739j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List<d> f11740k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public List<f> f11741l = new ArrayList();

    public enum a {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public f(p pVar) {
        this.f11733d = pVar;
    }

    @Override // d2.d
    public void a(d dVar) {
        Iterator<f> it = this.f11741l.iterator();
        while (it.hasNext()) {
            if (!it.next().f11739j) {
                return;
            }
        }
        this.f11732c = true;
        d dVar2 = this.f11731a;
        if (dVar2 != null) {
            dVar2.a(this);
        }
        if (this.b) {
            this.f11733d.a(this);
            return;
        }
        f fVar = null;
        int i10 = 0;
        for (f fVar2 : this.f11741l) {
            if (!(fVar2 instanceof g)) {
                i10++;
                fVar = fVar2;
            }
        }
        if (fVar != null && i10 == 1 && fVar.f11739j) {
            g gVar = this.f11738i;
            if (gVar != null) {
                if (!gVar.f11739j) {
                    return;
                } else {
                    this.f11735f = this.f11737h * gVar.f11736g;
                }
            }
            d(fVar.f11736g + this.f11735f);
        }
        d dVar3 = this.f11731a;
        if (dVar3 != null) {
            dVar3.a(this);
        }
    }

    public void b(d dVar) {
        this.f11740k.add(dVar);
        if (this.f11739j) {
            dVar.a(dVar);
        }
    }

    public void c() {
        this.f11741l.clear();
        this.f11740k.clear();
        this.f11739j = false;
        this.f11736g = 0;
        this.f11732c = false;
        this.b = false;
    }

    public void d(int i10) {
        if (this.f11739j) {
            return;
        }
        this.f11739j = true;
        this.f11736g = i10;
        for (d dVar : this.f11740k) {
            dVar.a(dVar);
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f11733d.b.t());
        sb2.append(":");
        sb2.append(this.f11734e);
        sb2.append("(");
        sb2.append(this.f11739j ? Integer.valueOf(this.f11736g) : "unresolved");
        sb2.append(") <t=");
        sb2.append(this.f11741l.size());
        sb2.append(":d=");
        sb2.append(this.f11740k.size());
        sb2.append(">");
        return sb2.toString();
    }
}
