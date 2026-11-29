package d2;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class l extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int[] f11753k = new int[2];

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11754a;

        static {
            int[] iArr = new int[p.b.values().length];
            f11754a = iArr;
            try {
                iArr[p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11754a[p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11754a[p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public l(c2.e eVar) {
        super(eVar);
        this.f11783h.f11734e = f.a.LEFT;
        this.f11784i.f11734e = f.a.RIGHT;
        this.f11781f = 0;
    }

    /* JADX WARN: Code duplicated, block: B:122:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:124:0x02d9  */
    @Override // d2.p, d2.d
    public void a(d dVar) {
        int iG;
        int i10;
        int iG2;
        float f10;
        float fV;
        float fV2;
        int i11;
        int i12 = a.f11754a[this.f11785j.ordinal()];
        if (i12 == 1) {
            p(dVar);
        } else if (i12 == 2) {
            o(dVar);
        } else if (i12 == 3) {
            c2.e eVar = this.b;
            n(dVar, eVar.O, eVar.Q, 0);
            return;
        }
        if (!this.f11780e.f11739j && this.f11779d == c2.e.b.MATCH_CONSTRAINT) {
            c2.e eVar2 = this.b;
            int i13 = eVar2.f4699w;
            if (i13 == 2) {
                c2.e eVarK = eVar2.K();
                if (eVarK != null) {
                    g gVar = eVarK.f4663e.f11780e;
                    if (gVar.f11739j) {
                        this.f11780e.d((int) ((gVar.f11736g * this.b.B) + 0.5f));
                    }
                }
            } else if (i13 == 3) {
                int i14 = eVar2.f4701x;
                if (i14 == 0 || i14 == 3) {
                    n nVar = eVar2.f4665f;
                    f fVar = nVar.f11783h;
                    f fVar2 = nVar.f11784i;
                    boolean z10 = eVar2.O.f4643f != null;
                    boolean z11 = eVar2.P.f4643f != null;
                    boolean z12 = eVar2.Q.f4643f != null;
                    boolean z13 = eVar2.R.f4643f != null;
                    int iW = eVar2.w();
                    if (z10 && z11 && z12 && z13) {
                        float fV3 = this.b.v();
                        if (fVar.f11739j && fVar2.f11739j) {
                            f fVar3 = this.f11783h;
                            if (fVar3.f11732c && this.f11784i.f11732c) {
                                q(f11753k, this.f11783h.f11735f + fVar3.f11741l.get(0).f11736g, this.f11784i.f11741l.get(0).f11736g - this.f11784i.f11735f, fVar.f11735f + fVar.f11736g, fVar2.f11736g - fVar2.f11735f, fV3, iW);
                                this.f11780e.d(f11753k[0]);
                                this.b.f4665f.f11780e.d(f11753k[1]);
                                return;
                            }
                            return;
                        }
                        f fVar4 = this.f11783h;
                        if (fVar4.f11739j) {
                            f fVar5 = this.f11784i;
                            if (fVar5.f11739j) {
                                if (!fVar.f11732c || !fVar2.f11732c) {
                                    return;
                                }
                                q(f11753k, fVar4.f11736g + fVar4.f11735f, fVar5.f11736g - fVar5.f11735f, fVar.f11735f + fVar.f11741l.get(0).f11736g, fVar2.f11741l.get(0).f11736g - fVar2.f11735f, fV3, iW);
                                this.f11780e.d(f11753k[0]);
                                this.b.f4665f.f11780e.d(f11753k[1]);
                            }
                        }
                        f fVar6 = this.f11783h;
                        if (!fVar6.f11732c || !this.f11784i.f11732c || !fVar.f11732c || !fVar2.f11732c) {
                            return;
                        }
                        q(f11753k, this.f11783h.f11735f + fVar6.f11741l.get(0).f11736g, this.f11784i.f11741l.get(0).f11736g - this.f11784i.f11735f, fVar.f11735f + fVar.f11741l.get(0).f11736g, fVar2.f11741l.get(0).f11736g - fVar2.f11735f, fV3, iW);
                        this.f11780e.d(f11753k[0]);
                        this.b.f4665f.f11780e.d(f11753k[1]);
                    } else if (z10 && z12) {
                        if (!this.f11783h.f11732c || !this.f11784i.f11732c) {
                            return;
                        }
                        float fV4 = this.b.v();
                        int i15 = this.f11783h.f11741l.get(0).f11736g + this.f11783h.f11735f;
                        int i16 = this.f11784i.f11741l.get(0).f11736g - this.f11784i.f11735f;
                        if (iW == -1 || iW == 0) {
                            int iG3 = g(i16 - i15, 0);
                            int i17 = (int) ((iG3 * fV4) + 0.5f);
                            int iG4 = g(i17, 1);
                            if (i17 != iG4) {
                                iG3 = (int) ((iG4 / fV4) + 0.5f);
                            }
                            this.f11780e.d(iG3);
                            this.b.f4665f.f11780e.d(iG4);
                        } else if (iW == 1) {
                            int iG5 = g(i16 - i15, 0);
                            int i18 = (int) ((iG5 / fV4) + 0.5f);
                            int iG6 = g(i18, 1);
                            if (i18 != iG6) {
                                iG5 = (int) ((iG6 * fV4) + 0.5f);
                            }
                            this.f11780e.d(iG5);
                            this.b.f4665f.f11780e.d(iG6);
                        }
                    } else if (z11 && z13) {
                        if (!fVar.f11732c || !fVar2.f11732c) {
                            return;
                        }
                        float fV5 = this.b.v();
                        int i19 = fVar.f11741l.get(0).f11736g + fVar.f11735f;
                        int i20 = fVar2.f11741l.get(0).f11736g - fVar2.f11735f;
                        if (iW == -1) {
                            iG = g(i20 - i19, 1);
                            i10 = (int) ((iG / fV5) + 0.5f);
                            iG2 = g(i10, 0);
                            if (i10 != iG2) {
                                iG = (int) ((iG2 * fV5) + 0.5f);
                            }
                            this.f11780e.d(iG2);
                            this.b.f4665f.f11780e.d(iG);
                        } else if (iW == 0) {
                            int iG7 = g(i20 - i19, 1);
                            int i21 = (int) ((iG7 * fV5) + 0.5f);
                            int iG8 = g(i21, 0);
                            if (i21 != iG8) {
                                iG7 = (int) ((iG8 / fV5) + 0.5f);
                            }
                            this.f11780e.d(iG8);
                            this.b.f4665f.f11780e.d(iG7);
                        } else if (iW == 1) {
                            iG = g(i20 - i19, 1);
                            i10 = (int) ((iG / fV5) + 0.5f);
                            iG2 = g(i10, 0);
                            if (i10 != iG2) {
                                iG = (int) ((iG2 * fV5) + 0.5f);
                            }
                            this.f11780e.d(iG2);
                            this.b.f4665f.f11780e.d(iG);
                        }
                    }
                } else {
                    int iW2 = eVar2.w();
                    if (iW2 != -1) {
                        if (iW2 == 0) {
                            c2.e eVar3 = this.b;
                            fV2 = eVar3.f4665f.f11780e.f11736g / eVar3.v();
                            i11 = (int) (fV2 + 0.5f);
                        } else if (iW2 != 1) {
                            i11 = 0;
                        } else {
                            c2.e eVar4 = this.b;
                            f10 = eVar4.f4665f.f11780e.f11736g;
                            fV = eVar4.v();
                        }
                        this.f11780e.d(i11);
                    } else {
                        c2.e eVar5 = this.b;
                        f10 = eVar5.f4665f.f11780e.f11736g;
                        fV = eVar5.v();
                    }
                    fV2 = f10 * fV;
                    i11 = (int) (fV2 + 0.5f);
                    this.f11780e.d(i11);
                }
            }
        }
        f fVar7 = this.f11783h;
        if (fVar7.f11732c) {
            f fVar8 = this.f11784i;
            if (fVar8.f11732c) {
                if (fVar7.f11739j && fVar8.f11739j && this.f11780e.f11739j) {
                    return;
                }
                if (!this.f11780e.f11739j && this.f11779d == c2.e.b.MATCH_CONSTRAINT) {
                    c2.e eVar6 = this.b;
                    if (eVar6.f4699w == 0 && !eVar6.i0()) {
                        f fVar9 = this.f11783h.f11741l.get(0);
                        f fVar10 = this.f11784i.f11741l.get(0);
                        int i22 = fVar9.f11736g;
                        f fVar11 = this.f11783h;
                        int i23 = i22 + fVar11.f11735f;
                        int i24 = fVar10.f11736g + this.f11784i.f11735f;
                        fVar11.d(i23);
                        this.f11784i.d(i24);
                        this.f11780e.d(i24 - i23);
                        return;
                    }
                }
                if (!this.f11780e.f11739j && this.f11779d == c2.e.b.MATCH_CONSTRAINT && this.f11777a == 1 && this.f11783h.f11741l.size() > 0 && this.f11784i.f11741l.size() > 0) {
                    int iMin = Math.min((this.f11784i.f11741l.get(0).f11736g + this.f11784i.f11735f) - (this.f11783h.f11741l.get(0).f11736g + this.f11783h.f11735f), this.f11780e.f11750m);
                    c2.e eVar7 = this.b;
                    int i25 = eVar7.A;
                    int iMax = Math.max(eVar7.f4705z, iMin);
                    if (i25 > 0) {
                        iMax = Math.min(i25, iMax);
                    }
                    this.f11780e.d(iMax);
                }
                if (this.f11780e.f11739j) {
                    f fVar12 = this.f11783h.f11741l.get(0);
                    f fVar13 = this.f11784i.f11741l.get(0);
                    int i26 = fVar12.f11736g + this.f11783h.f11735f;
                    int i27 = fVar13.f11736g + this.f11784i.f11735f;
                    float fY = this.b.y();
                    if (fVar12 == fVar13) {
                        i26 = fVar12.f11736g;
                        i27 = fVar13.f11736g;
                        fY = 0.5f;
                    }
                    this.f11783h.d((int) (i26 + 0.5f + (((i27 - i26) - this.f11780e.f11736g) * fY)));
                    this.f11784i.d(this.f11783h.f11736g + this.f11780e.f11736g);
                }
            }
        }
    }

    @Override // d2.p
    public void d() {
        c2.e eVarK;
        c2.e eVarK2;
        c2.e eVar = this.b;
        if (eVar.f4656a) {
            this.f11780e.d(eVar.W());
        }
        if (this.f11780e.f11739j) {
            c2.e.b bVar = this.f11779d;
            c2.e.b bVar2 = c2.e.b.MATCH_PARENT;
            if (bVar == bVar2 && (eVarK = this.b.K()) != null && (eVarK.A() == c2.e.b.FIXED || eVarK.A() == bVar2)) {
                b(this.f11783h, eVarK.f4663e.f11783h, this.b.O.f());
                b(this.f11784i, eVarK.f4663e.f11784i, -this.b.Q.f());
                return;
            }
        } else {
            c2.e.b bVarA = this.b.A();
            this.f11779d = bVarA;
            if (bVarA != c2.e.b.MATCH_CONSTRAINT) {
                c2.e.b bVar3 = c2.e.b.MATCH_PARENT;
                if (bVarA == bVar3 && (eVarK2 = this.b.K()) != null && (eVarK2.A() == c2.e.b.FIXED || eVarK2.A() == bVar3)) {
                    int iW = (eVarK2.W() - this.b.O.f()) - this.b.Q.f();
                    b(this.f11783h, eVarK2.f4663e.f11783h, this.b.O.f());
                    b(this.f11784i, eVarK2.f4663e.f11784i, -this.b.Q.f());
                    this.f11780e.d(iW);
                    return;
                }
                if (this.f11779d == c2.e.b.FIXED) {
                    this.f11780e.d(this.b.W());
                }
            }
        }
        g gVar = this.f11780e;
        if (gVar.f11739j) {
            c2.e eVar2 = this.b;
            if (eVar2.f4656a) {
                c2.d[] dVarArr = eVar2.W;
                c2.d dVar = dVarArr[0];
                c2.d dVar2 = dVar.f4643f;
                if (dVar2 != null && dVarArr[1].f4643f != null) {
                    if (eVar2.i0()) {
                        this.f11783h.f11735f = this.b.W[0].f();
                        this.f11784i.f11735f = -this.b.W[1].f();
                        return;
                    }
                    f fVarH = h(this.b.W[0]);
                    if (fVarH != null) {
                        b(this.f11783h, fVarH, this.b.W[0].f());
                    }
                    f fVarH2 = h(this.b.W[1]);
                    if (fVarH2 != null) {
                        b(this.f11784i, fVarH2, -this.b.W[1].f());
                    }
                    this.f11783h.b = true;
                    this.f11784i.b = true;
                    return;
                }
                if (dVar2 != null) {
                    f fVarH3 = h(dVar);
                    if (fVarH3 != null) {
                        b(this.f11783h, fVarH3, this.b.W[0].f());
                        b(this.f11784i, this.f11783h, this.f11780e.f11736g);
                        return;
                    }
                    return;
                }
                c2.d dVar3 = dVarArr[1];
                if (dVar3.f4643f != null) {
                    f fVarH4 = h(dVar3);
                    if (fVarH4 != null) {
                        b(this.f11784i, fVarH4, -this.b.W[1].f());
                        b(this.f11783h, this.f11784i, -this.f11780e.f11736g);
                        return;
                    }
                    return;
                }
                if ((eVar2 instanceof c2.i) || eVar2.K() == null || this.b.o(c2.d.a.CENTER).f4643f != null) {
                    return;
                }
                b(this.f11783h, this.b.K().f4663e.f11783h, this.b.X());
                b(this.f11784i, this.f11783h, this.f11780e.f11736g);
                return;
            }
        }
        if (this.f11779d == c2.e.b.MATCH_CONSTRAINT) {
            c2.e eVar3 = this.b;
            int i10 = eVar3.f4699w;
            if (i10 == 2) {
                c2.e eVarK3 = eVar3.K();
                if (eVarK3 != null) {
                    g gVar2 = eVarK3.f4665f.f11780e;
                    this.f11780e.f11741l.add(gVar2);
                    gVar2.f11740k.add(this.f11780e);
                    g gVar3 = this.f11780e;
                    gVar3.b = true;
                    gVar3.f11740k.add(this.f11783h);
                    this.f11780e.f11740k.add(this.f11784i);
                }
            } else if (i10 == 3) {
                if (eVar3.f4701x == 3) {
                    this.f11783h.f11731a = this;
                    this.f11784i.f11731a = this;
                    n nVar = eVar3.f4665f;
                    nVar.f11783h.f11731a = this;
                    nVar.f11784i.f11731a = this;
                    gVar.f11731a = this;
                    if (eVar3.k0()) {
                        this.f11780e.f11741l.add(this.b.f4665f.f11780e);
                        this.b.f4665f.f11780e.f11740k.add(this.f11780e);
                        n nVar2 = this.b.f4665f;
                        nVar2.f11780e.f11731a = this;
                        this.f11780e.f11741l.add(nVar2.f11783h);
                        this.f11780e.f11741l.add(this.b.f4665f.f11784i);
                        this.b.f4665f.f11783h.f11740k.add(this.f11780e);
                        this.b.f4665f.f11784i.f11740k.add(this.f11780e);
                    } else if (this.b.i0()) {
                        this.b.f4665f.f11780e.f11741l.add(this.f11780e);
                        this.f11780e.f11740k.add(this.b.f4665f.f11780e);
                    } else {
                        this.b.f4665f.f11780e.f11741l.add(this.f11780e);
                    }
                } else {
                    g gVar4 = eVar3.f4665f.f11780e;
                    gVar.f11741l.add(gVar4);
                    gVar4.f11740k.add(this.f11780e);
                    this.b.f4665f.f11783h.f11740k.add(this.f11780e);
                    this.b.f4665f.f11784i.f11740k.add(this.f11780e);
                    g gVar5 = this.f11780e;
                    gVar5.b = true;
                    gVar5.f11740k.add(this.f11783h);
                    this.f11780e.f11740k.add(this.f11784i);
                    this.f11783h.f11741l.add(this.f11780e);
                    this.f11784i.f11741l.add(this.f11780e);
                }
            }
        }
        c2.e eVar4 = this.b;
        c2.d[] dVarArr2 = eVar4.W;
        c2.d dVar4 = dVarArr2[0];
        c2.d dVar5 = dVar4.f4643f;
        if (dVar5 != null && dVarArr2[1].f4643f != null) {
            if (eVar4.i0()) {
                this.f11783h.f11735f = this.b.W[0].f();
                this.f11784i.f11735f = -this.b.W[1].f();
                return;
            }
            f fVarH5 = h(this.b.W[0]);
            f fVarH6 = h(this.b.W[1]);
            if (fVarH5 != null) {
                fVarH5.b(this);
            }
            if (fVarH6 != null) {
                fVarH6.b(this);
            }
            this.f11785j = p.b.CENTER;
            return;
        }
        if (dVar5 != null) {
            f fVarH7 = h(dVar4);
            if (fVarH7 != null) {
                b(this.f11783h, fVarH7, this.b.W[0].f());
                c(this.f11784i, this.f11783h, 1, this.f11780e);
                return;
            }
            return;
        }
        c2.d dVar6 = dVarArr2[1];
        if (dVar6.f4643f != null) {
            f fVarH8 = h(dVar6);
            if (fVarH8 != null) {
                b(this.f11784i, fVarH8, -this.b.W[1].f());
                c(this.f11783h, this.f11784i, -1, this.f11780e);
                return;
            }
            return;
        }
        if ((eVar4 instanceof c2.i) || eVar4.K() == null) {
            return;
        }
        b(this.f11783h, this.b.K().f4663e.f11783h, this.b.X());
        c(this.f11784i, this.f11783h, 1, this.f11780e);
    }

    @Override // d2.p
    public void e() {
        f fVar = this.f11783h;
        if (fVar.f11739j) {
            this.b.n1(fVar.f11736g);
        }
    }

    @Override // d2.p
    public void f() {
        this.f11778c = null;
        this.f11783h.c();
        this.f11784i.c();
        this.f11780e.c();
        this.f11782g = false;
    }

    @Override // d2.p
    public boolean m() {
        return this.f11779d != c2.e.b.MATCH_CONSTRAINT || this.b.f4699w == 0;
    }

    public final void q(int[] iArr, int i10, int i11, int i12, int i13, float f10, int i14) {
        int i15 = i11 - i10;
        int i16 = i13 - i12;
        if (i14 != -1) {
            if (i14 == 0) {
                iArr[0] = (int) ((i16 * f10) + 0.5f);
                iArr[1] = i16;
                return;
            } else {
                if (i14 != 1) {
                    return;
                }
                iArr[0] = i15;
                iArr[1] = (int) ((i15 * f10) + 0.5f);
                return;
            }
        }
        int i17 = (int) ((i16 * f10) + 0.5f);
        int i18 = (int) ((i15 / f10) + 0.5f);
        if (i17 <= i15) {
            iArr[0] = i17;
            iArr[1] = i16;
        } else if (i18 <= i16) {
            iArr[0] = i15;
            iArr[1] = i18;
        }
    }

    public void r() {
        this.f11782g = false;
        this.f11783h.c();
        this.f11783h.f11739j = false;
        this.f11784i.c();
        this.f11784i.f11739j = false;
        this.f11780e.f11739j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.b.t();
    }
}
