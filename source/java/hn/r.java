package hn;

import ew.l0;
import ew.m0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class r implements l0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ew.h f18409h = ew.h.e("[]{}\"'/#");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ew.h f18410i = ew.h.e("'\\");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ew.h f18411j = ew.h.e("\"\\");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ew.h f18412k = ew.h.e("\r\n");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ew.h f18413l = ew.h.e("*");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ew.h f18414m = ew.h.f14838e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ew.g f18415a;
    public final ew.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ew.e f18416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ew.h f18417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f18418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f18419f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f18420g = false;

    public r(ew.g gVar, ew.e eVar, ew.h hVar, int i10) {
        this.f18415a = gVar;
        this.b = gVar.l();
        this.f18416c = eVar;
        this.f18417d = hVar;
        this.f18418e = i10;
    }

    public final void a(long j10) {
        while (true) {
            long j11 = this.f18419f;
            if (j11 >= j10) {
                return;
            }
            ew.h hVar = this.f18417d;
            ew.h hVar2 = f18414m;
            if (hVar == hVar2) {
                return;
            }
            if (j11 == this.b.getSize()) {
                if (this.f18419f > 0) {
                    return;
                } else {
                    this.f18415a.w1(1L);
                }
            }
            long jS = this.b.s(this.f18417d, this.f18419f);
            if (jS == -1) {
                this.f18419f = this.b.getSize();
            } else {
                byte bO = this.b.o(jS);
                ew.h hVar3 = this.f18417d;
                ew.h hVar4 = f18409h;
                if (hVar3 == hVar4) {
                    if (bO == 34) {
                        this.f18417d = f18411j;
                        this.f18419f = jS + 1;
                    } else if (bO == 35) {
                        this.f18417d = f18412k;
                        this.f18419f = jS + 1;
                    } else if (bO == 39) {
                        this.f18417d = f18410i;
                        this.f18419f = jS + 1;
                    } else if (bO != 47) {
                        if (bO != 91) {
                            if (bO != 93) {
                                if (bO != 123) {
                                    if (bO != 125) {
                                    }
                                }
                            }
                            int i10 = this.f18418e - 1;
                            this.f18418e = i10;
                            if (i10 == 0) {
                                this.f18417d = hVar2;
                            }
                            this.f18419f = jS + 1;
                        }
                        this.f18418e++;
                        this.f18419f = jS + 1;
                    } else {
                        long j12 = 2 + jS;
                        this.f18415a.w1(j12);
                        long j13 = jS + 1;
                        byte bO2 = this.b.o(j13);
                        if (bO2 == 47) {
                            this.f18417d = f18412k;
                            this.f18419f = j12;
                        } else if (bO2 == 42) {
                            this.f18417d = f18413l;
                            this.f18419f = j12;
                        } else {
                            this.f18419f = j13;
                        }
                    }
                } else if (hVar3 == f18410i || hVar3 == f18411j) {
                    if (bO == 92) {
                        long j14 = jS + 2;
                        this.f18415a.w1(j14);
                        this.f18419f = j14;
                    } else {
                        if (this.f18418e > 0) {
                            hVar2 = hVar4;
                        }
                        this.f18417d = hVar2;
                        this.f18419f = jS + 1;
                    }
                } else if (hVar3 == f18413l) {
                    long j15 = 2 + jS;
                    this.f18415a.w1(j15);
                    long j16 = jS + 1;
                    if (this.b.o(j16) == 47) {
                        this.f18419f = j15;
                        this.f18417d = hVar4;
                    } else {
                        this.f18419f = j16;
                    }
                } else {
                    if (hVar3 != f18412k) {
                        throw new AssertionError();
                    }
                    this.f18419f = jS + 1;
                    this.f18417d = hVar4;
                }
            }
        }
    }

    public void b() {
        this.f18420g = true;
        while (this.f18417d != f18414m) {
            a(8192L);
            this.f18415a.skip(this.f18419f);
        }
    }

    @Override // ew.l0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f18420g = true;
    }

    @Override // ew.l0
    public long f3(ew.e eVar, long j10) {
        if (this.f18420g) {
            throw new IllegalStateException("closed");
        }
        if (j10 == 0) {
            return 0L;
        }
        if (!this.f18416c.c2()) {
            long jF3 = this.f18416c.f3(eVar, j10);
            long j11 = j10 - jF3;
            if (!this.b.c2()) {
                long jF4 = f3(eVar, j11);
                if (jF4 != -1) {
                    return jF4 + jF3;
                }
            }
            return jF3;
        }
        a(j10);
        long j12 = this.f18419f;
        if (j12 == 0) {
            if (this.f18417d == f18414m) {
                return -1L;
            }
            throw new AssertionError();
        }
        long jMin = Math.min(j10, j12);
        eVar.R2(this.b, jMin);
        this.f18419f -= jMin;
        return jMin;
    }

    @Override // ew.l0
    /* JADX INFO: renamed from: t */
    public m0 getTimeout() {
        return this.f18415a.getTimeout();
    }
}
