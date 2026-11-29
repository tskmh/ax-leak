package p7;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import androidx.core.view.ViewCompat;
import g7.h0;
import j7.p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import o7.o;
import r7.j;
import t7.m;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public abstract class b implements i7.e, j7.a.b, m7.f {
    public Paint A;
    public float B;
    public BlurMaskFilter C;
    public h7.a D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f28993a = new Path();
    public final Matrix b = new Matrix();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f28994c = new Matrix();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f28995d = new h7.a(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f28996e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f28997f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f28998g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f28999h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f29000i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RectF f29001j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final RectF f29002k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final RectF f29003l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final RectF f29004m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f29005n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Matrix f29006o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final h0 f29007p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final e f29008q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public j7.h f29009r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public j7.d f29010s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public b f29011t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public b f29012u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public List<b> f29013v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final List<j7.a<?, ?>> f29014w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final p f29015x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f29016y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f29017z;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29018a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[o7.i.a.values().length];
            b = iArr;
            try {
                iArr[o7.i.a.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[o7.i.a.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[o7.i.a.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[o7.i.a.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[e.a.values().length];
            f29018a = iArr2;
            try {
                iArr2[e.a.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f29018a[e.a.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f29018a[e.a.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f29018a[e.a.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f29018a[e.a.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f29018a[e.a.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f29018a[e.a.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public b(h0 h0Var, e eVar) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.f28996e = new h7.a(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f28997f = new h7.a(1, mode2);
        h7.a aVar = new h7.a(1);
        this.f28998g = aVar;
        this.f28999h = new h7.a(PorterDuff.Mode.CLEAR);
        this.f29000i = new RectF();
        this.f29001j = new RectF();
        this.f29002k = new RectF();
        this.f29003l = new RectF();
        this.f29004m = new RectF();
        this.f29006o = new Matrix();
        this.f29014w = new ArrayList();
        this.f29016y = true;
        this.B = 0.0f;
        this.f29007p = h0Var;
        this.f29008q = eVar;
        this.f29005n = eVar.j() + "#draw";
        if (eVar.i() == e.b.INVERT) {
            aVar.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            aVar.setXfermode(new PorterDuffXfermode(mode));
        }
        p pVarB = eVar.x().b();
        this.f29015x = pVarB;
        pVarB.b(this);
        if (eVar.h() != null && !eVar.h().isEmpty()) {
            j7.h hVar = new j7.h(eVar.h());
            this.f29009r = hVar;
            Iterator<j7.a<o, Path>> it = hVar.a().iterator();
            while (it.hasNext()) {
                it.next().a(this);
            }
            for (j7.a<Integer, Integer> aVar2 : this.f29009r.c()) {
                j(aVar2);
                aVar2.a(this);
            }
        }
        P();
    }

    public static b v(c cVar, e eVar, h0 h0Var, g7.i iVar) {
        switch (a.f29018a[eVar.g().ordinal()]) {
            case 1:
                return new g(h0Var, eVar, cVar, iVar);
            case 2:
                return new c(h0Var, eVar, iVar.o(eVar.n()), iVar);
            case 3:
                return new h(h0Var, eVar);
            case 4:
                return new d(h0Var, eVar);
            case 5:
                return new f(h0Var, eVar);
            case 6:
                return new i(h0Var, eVar);
            default:
                t7.e.c("Unknown layer type " + eVar.g());
                return null;
        }
    }

    public j A() {
        return this.f29008q.d();
    }

    public e B() {
        return this.f29008q;
    }

    public boolean C() {
        j7.h hVar = this.f29009r;
        return (hVar == null || hVar.a().isEmpty()) ? false : true;
    }

    public boolean D() {
        return this.f29011t != null;
    }

    public final void E(RectF rectF, Matrix matrix) {
        this.f29002k.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (C()) {
            int size = this.f29009r.b().size();
            for (int i10 = 0; i10 < size; i10++) {
                o7.i iVar = this.f29009r.b().get(i10);
                Path pathH = this.f29009r.a().get(i10).h();
                if (pathH != null) {
                    this.f28993a.set(pathH);
                    this.f28993a.transform(matrix);
                    int i11 = a.b[iVar.a().ordinal()];
                    if (i11 == 1 || i11 == 2) {
                        return;
                    }
                    if ((i11 == 3 || i11 == 4) && iVar.d()) {
                        return;
                    }
                    this.f28993a.computeBounds(this.f29004m, false);
                    if (i10 == 0) {
                        this.f29002k.set(this.f29004m);
                    } else {
                        RectF rectF2 = this.f29002k;
                        rectF2.set(Math.min(rectF2.left, this.f29004m.left), Math.min(this.f29002k.top, this.f29004m.top), Math.max(this.f29002k.right, this.f29004m.right), Math.max(this.f29002k.bottom, this.f29004m.bottom));
                    }
                }
            }
            if (rectF.intersect(this.f29002k)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    public final void F(RectF rectF, Matrix matrix) {
        if (D() && this.f29008q.i() != e.b.INVERT) {
            this.f29003l.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.f29011t.g(this.f29003l, matrix, true);
            if (rectF.intersect(this.f29003l)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    public final void G() {
        this.f29007p.invalidateSelf();
    }

    public final void H(float f10) {
        this.f29007p.J().n().a(this.f29008q.j(), f10);
    }

    public void I(j7.a<?, ?> aVar) {
        this.f29014w.remove(aVar);
    }

    public void J(m7.e eVar, int i10, List<m7.e> list, m7.e eVar2) {
    }

    public void K(b bVar) {
        this.f29011t = bVar;
    }

    public void L(boolean z10) {
        if (z10 && this.A == null) {
            this.A = new h7.a();
        }
        this.f29017z = z10;
    }

    public void M(b bVar) {
        this.f29012u = bVar;
    }

    public void N(float f10) {
        if (g7.e.h()) {
            g7.e.b("BaseLayer#setProgress");
            g7.e.b("BaseLayer#setProgress.transform");
        }
        this.f29015x.j(f10);
        if (g7.e.h()) {
            g7.e.c("BaseLayer#setProgress.transform");
        }
        if (this.f29009r != null) {
            if (g7.e.h()) {
                g7.e.b("BaseLayer#setProgress.mask");
            }
            for (int i10 = 0; i10 < this.f29009r.a().size(); i10++) {
                this.f29009r.a().get(i10).n(f10);
            }
            if (g7.e.h()) {
                g7.e.c("BaseLayer#setProgress.mask");
            }
        }
        if (this.f29010s != null) {
            if (g7.e.h()) {
                g7.e.b("BaseLayer#setProgress.inout");
            }
            this.f29010s.n(f10);
            if (g7.e.h()) {
                g7.e.c("BaseLayer#setProgress.inout");
            }
        }
        if (this.f29011t != null) {
            if (g7.e.h()) {
                g7.e.b("BaseLayer#setProgress.matte");
            }
            this.f29011t.N(f10);
            if (g7.e.h()) {
                g7.e.c("BaseLayer#setProgress.matte");
            }
        }
        if (g7.e.h()) {
            g7.e.b("BaseLayer#setProgress.animations." + this.f29014w.size());
        }
        for (int i11 = 0; i11 < this.f29014w.size(); i11++) {
            this.f29014w.get(i11).n(f10);
        }
        if (g7.e.h()) {
            g7.e.c("BaseLayer#setProgress.animations." + this.f29014w.size());
            g7.e.c("BaseLayer#setProgress");
        }
    }

    public final void O(boolean z10) {
        if (z10 != this.f29016y) {
            this.f29016y = z10;
            G();
        }
    }

    public final void P() {
        if (this.f29008q.f().isEmpty()) {
            O(true);
            return;
        }
        j7.d dVar = new j7.d(this.f29008q.f());
        this.f29010s = dVar;
        dVar.m();
        this.f29010s.a(new j7.a.b() { // from class: p7.a
            @Override // j7.a.b
            public final void a() {
                b bVar = this.f28992a;
                bVar.O(bVar.f29010s.r() == 1.0f);
            }
        });
        O(this.f29010s.h().floatValue() == 1.0f);
        j(this.f29010s);
    }

    @Override // j7.a.b
    public void a() {
        G();
    }

    @Override // i7.c
    public void b(List<i7.c> list, List<i7.c> list2) {
    }

    @Override // m7.f
    public void c(m7.e eVar, int i10, List<m7.e> list, m7.e eVar2) {
        b bVar = this.f29011t;
        if (bVar != null) {
            m7.e eVarA = eVar2.a(bVar.getName());
            if (eVar.c(this.f29011t.getName(), i10)) {
                list.add(eVarA.i(this.f29011t));
            }
            if (eVar.g(this.f29011t.getName(), i10) && eVar.h(getName(), i10)) {
                this.f29011t.J(eVar, eVar.e(this.f29011t.getName(), i10) + i10, list, eVarA);
            }
        }
        if (eVar.g(getName(), i10)) {
            if (!"__container".equals(getName())) {
                eVar2 = eVar2.a(getName());
                if (eVar.c(getName(), i10)) {
                    list.add(eVar2.i(this));
                }
            }
            if (eVar.h(getName(), i10)) {
                J(eVar, i10 + eVar.e(getName(), i10), list, eVar2);
            }
        }
    }

    @Override // i7.e
    public void d(Canvas canvas, Matrix matrix, int i10, t7.b bVar) {
        Paint paint;
        Integer numH;
        g7.e.b(this.f29005n);
        if (!this.f29016y || this.f29008q.y()) {
            g7.e.c(this.f29005n);
            return;
        }
        s();
        if (g7.e.h()) {
            g7.e.b("Layer#parentMatrix");
        }
        this.b.reset();
        this.b.set(matrix);
        for (int size = this.f29013v.size() - 1; size >= 0; size--) {
            this.b.preConcat(this.f29013v.get(size).f29015x.f());
        }
        if (g7.e.h()) {
            g7.e.c("Layer#parentMatrix");
        }
        j7.a<?, Integer> aVarH = this.f29015x.h();
        int iIntValue = (int) ((((i10 / 255.0f) * ((aVarH == null || (numH = aVarH.h()) == null) ? 100 : numH.intValue())) / 100.0f) * 255.0f);
        if (!D() && !C() && w() == o7.h.NORMAL) {
            this.b.preConcat(this.f29015x.f());
            if (g7.e.h()) {
                g7.e.b("Layer#drawLayer");
            }
            u(canvas, this.b, iIntValue, bVar);
            if (g7.e.h()) {
                g7.e.c("Layer#drawLayer");
            }
            H(g7.e.c(this.f29005n));
            return;
        }
        if (g7.e.h()) {
            g7.e.b("Layer#computeBounds");
        }
        g(this.f29000i, this.b, false);
        F(this.f29000i, matrix);
        this.b.preConcat(this.f29015x.f());
        E(this.f29000i, this.b);
        this.f29001j.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        canvas.getMatrix(this.f28994c);
        if (!this.f28994c.isIdentity()) {
            Matrix matrix2 = this.f28994c;
            matrix2.invert(matrix2);
            this.f28994c.mapRect(this.f29001j);
        }
        if (!this.f29000i.intersect(this.f29001j)) {
            this.f29000i.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
        if (g7.e.h()) {
            g7.e.c("Layer#computeBounds");
        }
        if (this.f29000i.width() >= 1.0f && this.f29000i.height() >= 1.0f) {
            if (g7.e.h()) {
                g7.e.b("Layer#saveLayer");
            }
            this.f28995d.setAlpha(255);
            androidx.core.graphics.d.b(this.f28995d, w().b());
            m.n(canvas, this.f29000i, this.f28995d);
            if (g7.e.h()) {
                g7.e.c("Layer#saveLayer");
            }
            if (w() != o7.h.MULTIPLY) {
                t(canvas);
            } else {
                if (this.D == null) {
                    h7.a aVar = new h7.a();
                    this.D = aVar;
                    aVar.setColor(-1);
                }
                RectF rectF = this.f29000i;
                canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.D);
            }
            if (g7.e.h()) {
                g7.e.b("Layer#drawLayer");
            }
            u(canvas, this.b, iIntValue, bVar);
            if (g7.e.h()) {
                g7.e.c("Layer#drawLayer");
            }
            if (C()) {
                p(canvas, this.b);
            }
            if (D()) {
                if (g7.e.h()) {
                    g7.e.b("Layer#drawMatte");
                    g7.e.b("Layer#saveLayer");
                }
                m.o(canvas, this.f29000i, this.f28998g, 19);
                if (g7.e.h()) {
                    g7.e.c("Layer#saveLayer");
                }
                t(canvas);
                this.f29011t.d(canvas, matrix, i10, null);
                if (g7.e.h()) {
                    g7.e.b("Layer#restoreLayer");
                }
                canvas.restore();
                if (g7.e.h()) {
                    g7.e.c("Layer#restoreLayer");
                    g7.e.c("Layer#drawMatte");
                }
            }
            if (g7.e.h()) {
                g7.e.b("Layer#restoreLayer");
            }
            canvas.restore();
            if (g7.e.h()) {
                g7.e.c("Layer#restoreLayer");
            }
        }
        if (this.f29017z && (paint = this.A) != null) {
            paint.setStyle(Paint.Style.STROKE);
            this.A.setColor(-251901);
            this.A.setStrokeWidth(4.0f);
            canvas.drawRect(this.f29000i, this.A);
            this.A.setStyle(Paint.Style.FILL);
            this.A.setColor(1357638635);
            canvas.drawRect(this.f29000i, this.A);
        }
        H(g7.e.c(this.f29005n));
    }

    @Override // m7.f
    public <T> void e(T t8, u7.c<T> cVar) {
        this.f29015x.c(t8, cVar);
    }

    @Override // i7.e
    public void g(RectF rectF, Matrix matrix, boolean z10) {
        this.f29000i.set(0.0f, 0.0f, 0.0f, 0.0f);
        s();
        this.f29006o.set(matrix);
        if (z10) {
            List<b> list = this.f29013v;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f29006o.preConcat(this.f29013v.get(size).f29015x.f());
                }
            } else {
                b bVar = this.f29012u;
                if (bVar != null) {
                    this.f29006o.preConcat(bVar.f29015x.f());
                }
            }
        }
        this.f29006o.preConcat(this.f29015x.f());
    }

    @Override // i7.c
    public String getName() {
        return this.f29008q.j();
    }

    public void j(j7.a<?, ?> aVar) {
        if (aVar == null) {
            return;
        }
        this.f29014w.add(aVar);
    }

    public final void k(Canvas canvas, Matrix matrix, j7.a<o, Path> aVar, j7.a<Integer, Integer> aVar2) {
        this.f28993a.set(aVar.h());
        this.f28993a.transform(matrix);
        this.f28995d.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        canvas.drawPath(this.f28993a, this.f28995d);
    }

    public final void l(Canvas canvas, Matrix matrix, j7.a<o, Path> aVar, j7.a<Integer, Integer> aVar2) {
        m.n(canvas, this.f29000i, this.f28996e);
        this.f28993a.set(aVar.h());
        this.f28993a.transform(matrix);
        this.f28995d.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        canvas.drawPath(this.f28993a, this.f28995d);
        canvas.restore();
    }

    public final void m(Canvas canvas, Matrix matrix, j7.a<o, Path> aVar, j7.a<Integer, Integer> aVar2) {
        m.n(canvas, this.f29000i, this.f28995d);
        canvas.drawRect(this.f29000i, this.f28995d);
        this.f28993a.set(aVar.h());
        this.f28993a.transform(matrix);
        this.f28995d.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        canvas.drawPath(this.f28993a, this.f28997f);
        canvas.restore();
    }

    public final void n(Canvas canvas, Matrix matrix, j7.a<o, Path> aVar, j7.a<Integer, Integer> aVar2) {
        m.n(canvas, this.f29000i, this.f28996e);
        canvas.drawRect(this.f29000i, this.f28995d);
        this.f28997f.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        this.f28993a.set(aVar.h());
        this.f28993a.transform(matrix);
        canvas.drawPath(this.f28993a, this.f28997f);
        canvas.restore();
    }

    public final void o(Canvas canvas, Matrix matrix, j7.a<o, Path> aVar, j7.a<Integer, Integer> aVar2) {
        m.n(canvas, this.f29000i, this.f28997f);
        canvas.drawRect(this.f29000i, this.f28995d);
        this.f28997f.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        this.f28993a.set(aVar.h());
        this.f28993a.transform(matrix);
        canvas.drawPath(this.f28993a, this.f28997f);
        canvas.restore();
    }

    public final void p(Canvas canvas, Matrix matrix) {
        if (g7.e.h()) {
            g7.e.b("Layer#saveLayer");
        }
        m.o(canvas, this.f29000i, this.f28996e, 19);
        if (Build.VERSION.SDK_INT < 28) {
            t(canvas);
        }
        if (g7.e.h()) {
            g7.e.c("Layer#saveLayer");
        }
        for (int i10 = 0; i10 < this.f29009r.b().size(); i10++) {
            o7.i iVar = this.f29009r.b().get(i10);
            j7.a<o, Path> aVar = this.f29009r.a().get(i10);
            j7.a<Integer, Integer> aVar2 = this.f29009r.c().get(i10);
            int i11 = a.b[iVar.a().ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    if (i10 == 0) {
                        this.f28995d.setColor(ViewCompat.MEASURED_STATE_MASK);
                        this.f28995d.setAlpha(255);
                        canvas.drawRect(this.f29000i, this.f28995d);
                    }
                    if (iVar.d()) {
                        o(canvas, matrix, aVar, aVar2);
                    } else {
                        q(canvas, matrix, aVar);
                    }
                } else if (i11 != 3) {
                    if (i11 == 4) {
                        if (iVar.d()) {
                            m(canvas, matrix, aVar, aVar2);
                        } else {
                            k(canvas, matrix, aVar, aVar2);
                        }
                    }
                } else if (iVar.d()) {
                    n(canvas, matrix, aVar, aVar2);
                } else {
                    l(canvas, matrix, aVar, aVar2);
                }
            } else if (r()) {
                this.f28995d.setAlpha(255);
                canvas.drawRect(this.f29000i, this.f28995d);
            }
        }
        if (g7.e.h()) {
            g7.e.b("Layer#restoreLayer");
        }
        canvas.restore();
        if (g7.e.h()) {
            g7.e.c("Layer#restoreLayer");
        }
    }

    public final void q(Canvas canvas, Matrix matrix, j7.a<o, Path> aVar) {
        this.f28993a.set(aVar.h());
        this.f28993a.transform(matrix);
        canvas.drawPath(this.f28993a, this.f28997f);
    }

    public final boolean r() {
        if (this.f29009r.a().isEmpty()) {
            return false;
        }
        for (int i10 = 0; i10 < this.f29009r.b().size(); i10++) {
            if (this.f29009r.b().get(i10).a() != o7.i.a.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    public final void s() {
        if (this.f29013v != null) {
            return;
        }
        if (this.f29012u == null) {
            this.f29013v = Collections.EMPTY_LIST;
            return;
        }
        this.f29013v = new ArrayList();
        for (b bVar = this.f29012u; bVar != null; bVar = bVar.f29012u) {
            this.f29013v.add(bVar);
        }
    }

    public final void t(Canvas canvas) {
        if (g7.e.h()) {
            g7.e.b("Layer#clearLayer");
        }
        RectF rectF = this.f29000i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f28999h);
        if (g7.e.h()) {
            g7.e.c("Layer#clearLayer");
        }
    }

    public abstract void u(Canvas canvas, Matrix matrix, int i10, t7.b bVar);

    public o7.h w() {
        return this.f29008q.a();
    }

    public o7.a y() {
        return this.f29008q.b();
    }

    public BlurMaskFilter z(float f10) {
        if (this.B == f10) {
            return this.C;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f10 / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.C = blurMaskFilter;
        this.B = f10;
        return blurMaskFilter;
    }
}
