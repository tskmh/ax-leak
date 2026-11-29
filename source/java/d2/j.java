package d2;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class j extends p {
    public j(c2.e eVar) {
        super(eVar);
        eVar.f4663e.f();
        eVar.f4665f.f();
        this.f11781f = ((c2.h) eVar).t1();
    }

    @Override // d2.p, d2.d
    public void a(d dVar) {
        f fVar = this.f11783h;
        if (fVar.f11732c && !fVar.f11739j) {
            this.f11783h.d((int) ((fVar.f11741l.get(0).f11736g * ((c2.h) this.b).w1()) + 0.5f));
        }
    }

    @Override // d2.p
    public void d() {
        c2.h hVar = (c2.h) this.b;
        int iU1 = hVar.u1();
        int iV1 = hVar.v1();
        hVar.w1();
        if (hVar.t1() == 1) {
            if (iU1 != -1) {
                this.f11783h.f11741l.add(this.b.f4657a0.f4663e.f11783h);
                this.b.f4657a0.f4663e.f11783h.f11740k.add(this.f11783h);
                this.f11783h.f11735f = iU1;
            } else if (iV1 != -1) {
                this.f11783h.f11741l.add(this.b.f4657a0.f4663e.f11784i);
                this.b.f4657a0.f4663e.f11784i.f11740k.add(this.f11783h);
                this.f11783h.f11735f = -iV1;
            } else {
                f fVar = this.f11783h;
                fVar.b = true;
                fVar.f11741l.add(this.b.f4657a0.f4663e.f11784i);
                this.b.f4657a0.f4663e.f11784i.f11740k.add(this.f11783h);
            }
            q(this.b.f4663e.f11783h);
            q(this.b.f4663e.f11784i);
            return;
        }
        if (iU1 != -1) {
            this.f11783h.f11741l.add(this.b.f4657a0.f4665f.f11783h);
            this.b.f4657a0.f4665f.f11783h.f11740k.add(this.f11783h);
            this.f11783h.f11735f = iU1;
        } else if (iV1 != -1) {
            this.f11783h.f11741l.add(this.b.f4657a0.f4665f.f11784i);
            this.b.f4657a0.f4665f.f11784i.f11740k.add(this.f11783h);
            this.f11783h.f11735f = -iV1;
        } else {
            f fVar2 = this.f11783h;
            fVar2.b = true;
            fVar2.f11741l.add(this.b.f4657a0.f4665f.f11784i);
            this.b.f4657a0.f4665f.f11784i.f11740k.add(this.f11783h);
        }
        q(this.b.f4665f.f11783h);
        q(this.b.f4665f.f11784i);
    }

    @Override // d2.p
    public void e() {
        if (((c2.h) this.b).t1() == 1) {
            this.b.n1(this.f11783h.f11736g);
        } else {
            this.b.o1(this.f11783h.f11736g);
        }
    }

    @Override // d2.p
    public void f() {
        this.f11783h.c();
    }

    @Override // d2.p
    public boolean m() {
        return false;
    }

    public final void q(f fVar) {
        this.f11783h.f11740k.add(fVar);
        fVar.f11741l.add(this.f11783h);
    }
}
