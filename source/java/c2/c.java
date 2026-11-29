package c2;

import java.util.ArrayList;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f4618a;
    public e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f4619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e f4620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e f4621e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f4622f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e f4623g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList<e> f4624h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4625i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4626j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f4627k = 0.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4628l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4629m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4630n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4631o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4632p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f4633q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f4634r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f4635s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f4636t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4637u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f4638v;

    public c(e eVar, int i10, boolean z10) {
        this.f4618a = eVar;
        this.f4632p = i10;
        this.f4633q = z10;
    }

    public static boolean c(e eVar, int i10) {
        if (eVar.V() == 8 || eVar.Z[i10] != e.b.MATCH_CONSTRAINT) {
            return false;
        }
        int i11 = eVar.f4703y[i10];
        return i11 == 0 || i11 == 3;
    }

    public void a() {
        if (!this.f4638v) {
            b();
        }
        this.f4638v = true;
    }

    public final void b() {
        int i10 = this.f4632p * 2;
        e eVar = this.f4618a;
        this.f4631o = true;
        e eVar2 = eVar;
        boolean z10 = false;
        while (!z10) {
            this.f4625i++;
            e[] eVarArr = eVar.F0;
            int i11 = this.f4632p;
            e eVar3 = null;
            eVarArr[i11] = null;
            eVar.E0[i11] = null;
            if (eVar.V() != 8) {
                this.f4628l++;
                e.b bVarU = eVar.u(this.f4632p);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (bVarU != bVar) {
                    this.f4629m += eVar.E(this.f4632p);
                }
                int iF = this.f4629m + eVar.W[i10].f();
                this.f4629m = iF;
                int i12 = i10 + 1;
                this.f4629m = iF + eVar.W[i12].f();
                int iF2 = this.f4630n + eVar.W[i10].f();
                this.f4630n = iF2;
                this.f4630n = iF2 + eVar.W[i12].f();
                if (this.b == null) {
                    this.b = eVar;
                }
                this.f4620d = eVar;
                e.b[] bVarArr = eVar.Z;
                int i13 = this.f4632p;
                if (bVarArr[i13] == bVar) {
                    int i14 = eVar.f4703y[i13];
                    if (i14 == 0 || i14 == 3 || i14 == 2) {
                        this.f4626j++;
                        float f10 = eVar.D0[i13];
                        if (f10 > 0.0f) {
                            this.f4627k += f10;
                        }
                        if (c(eVar, i13)) {
                            if (f10 < 0.0f) {
                                this.f4634r = true;
                            } else {
                                this.f4635s = true;
                            }
                            if (this.f4624h == null) {
                                this.f4624h = new ArrayList<>();
                            }
                            this.f4624h.add(eVar);
                        }
                        if (this.f4622f == null) {
                            this.f4622f = eVar;
                        }
                        e eVar4 = this.f4623g;
                        if (eVar4 != null) {
                            eVar4.E0[this.f4632p] = eVar;
                        }
                        this.f4623g = eVar;
                    }
                    if (this.f4632p == 0) {
                        if (eVar.f4699w != 0 || eVar.f4705z != 0 || eVar.A != 0) {
                            this.f4631o = false;
                        }
                    } else if (eVar.f4701x != 0 || eVar.C != 0 || eVar.D != 0) {
                        this.f4631o = false;
                    }
                    if (eVar.f4662d0 != 0.0f) {
                        this.f4631o = false;
                        this.f4637u = true;
                    }
                }
            }
            if (eVar2 != eVar) {
                eVar2.F0[this.f4632p] = eVar;
            }
            d dVar = eVar.W[i10 + 1].f4643f;
            if (dVar != null) {
                e eVar5 = dVar.f4641d;
                d dVar2 = eVar5.W[i10].f4643f;
                if (dVar2 != null && dVar2.f4641d == eVar) {
                    eVar3 = eVar5;
                }
            }
            if (eVar3 == null) {
                eVar3 = eVar;
                z10 = true;
            }
            eVar2 = eVar;
            eVar = eVar3;
        }
        e eVar6 = this.b;
        if (eVar6 != null) {
            this.f4629m -= eVar6.W[i10].f();
        }
        e eVar7 = this.f4620d;
        if (eVar7 != null) {
            this.f4629m -= eVar7.W[i10 + 1].f();
        }
        this.f4619c = eVar;
        if (this.f4632p == 0 && this.f4633q) {
            this.f4621e = eVar;
        } else {
            this.f4621e = this.f4618a;
        }
        this.f4636t = this.f4635s && this.f4634r;
    }
}
