package d2;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public abstract class p implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11777a;
    public c2.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m f11778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c2.e.b f11779d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f11780e = new g(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11781f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11782g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f f11783h = new f(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f11784i = new f(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b f11785j = b.NONE;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11786a;

        static {
            int[] iArr = new int[c2.d.a.values().length];
            f11786a = iArr;
            try {
                iArr[c2.d.a.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11786a[c2.d.a.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11786a[c2.d.a.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11786a[c2.d.a.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11786a[c2.d.a.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public enum b {
        NONE,
        START,
        END,
        CENTER
    }

    public p(c2.e eVar) {
        this.b = eVar;
    }

    @Override // d2.d
    public void a(d dVar) {
    }

    public final void b(f fVar, f fVar2, int i10) {
        fVar.f11741l.add(fVar2);
        fVar.f11735f = i10;
        fVar2.f11740k.add(fVar);
    }

    public final void c(f fVar, f fVar2, int i10, g gVar) {
        fVar.f11741l.add(fVar2);
        fVar.f11741l.add(this.f11780e);
        fVar.f11737h = i10;
        fVar.f11738i = gVar;
        fVar2.f11740k.add(fVar);
        gVar.f11740k.add(fVar);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i10, int i11) {
        if (i11 == 0) {
            c2.e eVar = this.b;
            int i12 = eVar.A;
            int iMax = Math.max(eVar.f4705z, i10);
            if (i12 > 0) {
                iMax = Math.min(i12, i10);
            }
            if (iMax != i10) {
                return iMax;
            }
        } else {
            c2.e eVar2 = this.b;
            int i13 = eVar2.D;
            int iMax2 = Math.max(eVar2.C, i10);
            if (i13 > 0) {
                iMax2 = Math.min(i13, i10);
            }
            if (iMax2 != i10) {
                return iMax2;
            }
        }
        return i10;
    }

    public final f h(c2.d dVar) {
        c2.d dVar2 = dVar.f4643f;
        if (dVar2 == null) {
            return null;
        }
        c2.e eVar = dVar2.f4641d;
        int i10 = a.f11786a[dVar2.f4642e.ordinal()];
        if (i10 == 1) {
            return eVar.f4663e.f11783h;
        }
        if (i10 == 2) {
            return eVar.f4663e.f11784i;
        }
        if (i10 == 3) {
            return eVar.f4665f.f11783h;
        }
        if (i10 == 4) {
            return eVar.f4665f.f11762k;
        }
        if (i10 != 5) {
            return null;
        }
        return eVar.f4665f.f11784i;
    }

    public final f i(c2.d dVar, int i10) {
        c2.d dVar2 = dVar.f4643f;
        if (dVar2 == null) {
            return null;
        }
        c2.e eVar = dVar2.f4641d;
        p pVar = i10 == 0 ? eVar.f4663e : eVar.f4665f;
        int i11 = a.f11786a[dVar2.f4642e.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 5) {
                        return null;
                    }
                }
            }
            return pVar.f11784i;
        }
        return pVar.f11783h;
    }

    public long j() {
        g gVar = this.f11780e;
        if (gVar.f11739j) {
            return gVar.f11736g;
        }
        return 0L;
    }

    public boolean k() {
        return this.f11782g;
    }

    public final void l(int i10, int i11) {
        int i12 = this.f11777a;
        if (i12 == 0) {
            this.f11780e.d(g(i11, i10));
            return;
        }
        if (i12 == 1) {
            this.f11780e.d(Math.min(g(this.f11780e.f11750m, i10), i11));
            return;
        }
        if (i12 == 2) {
            c2.e eVarK = this.b.K();
            if (eVarK != null) {
                g gVar = (i10 == 0 ? eVarK.f4663e : eVarK.f4665f).f11780e;
                if (gVar.f11739j) {
                    this.f11780e.d(g((int) ((gVar.f11736g * (i10 == 0 ? this.b.B : this.b.E)) + 0.5f), i10));
                    return;
                }
                return;
            }
            return;
        }
        if (i12 != 3) {
            return;
        }
        c2.e eVar = this.b;
        p pVar = eVar.f4663e;
        c2.e.b bVar = pVar.f11779d;
        c2.e.b bVar2 = c2.e.b.MATCH_CONSTRAINT;
        if (bVar == bVar2 && pVar.f11777a == 3) {
            n nVar = eVar.f4665f;
            if (nVar.f11779d == bVar2 && nVar.f11777a == 3) {
                return;
            }
        }
        if (i10 == 0) {
            pVar = eVar.f4665f;
        }
        if (pVar.f11780e.f11739j) {
            float fV = eVar.v();
            this.f11780e.d(i10 == 1 ? (int) ((pVar.f11780e.f11736g / fV) + 0.5f) : (int) ((fV * pVar.f11780e.f11736g) + 0.5f));
        }
    }

    public abstract boolean m();

    public void n(d dVar, c2.d dVar2, c2.d dVar3, int i10) {
        f fVarH = h(dVar2);
        f fVarH2 = h(dVar3);
        if (fVarH.f11739j && fVarH2.f11739j) {
            int iF = fVarH.f11736g + dVar2.f();
            int iF2 = fVarH2.f11736g - dVar3.f();
            int i11 = iF2 - iF;
            if (!this.f11780e.f11739j && this.f11779d == c2.e.b.MATCH_CONSTRAINT) {
                l(i10, i11);
            }
            g gVar = this.f11780e;
            if (gVar.f11739j) {
                if (gVar.f11736g == i11) {
                    this.f11783h.d(iF);
                    this.f11784i.d(iF2);
                    return;
                }
                float fY = i10 == 0 ? this.b.y() : this.b.R();
                if (fVarH == fVarH2) {
                    iF = fVarH.f11736g;
                    iF2 = fVarH2.f11736g;
                    fY = 0.5f;
                }
                this.f11783h.d((int) (iF + 0.5f + (((iF2 - iF) - this.f11780e.f11736g) * fY)));
                this.f11784i.d(this.f11783h.f11736g + this.f11780e.f11736g);
            }
        }
    }

    public void o(d dVar) {
    }

    public void p(d dVar) {
    }
}
