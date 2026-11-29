package m0;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import n0.m1;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22695a;
    public l1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g0.f1.h f22696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g0.f1.h f22697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f22698e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f22699f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f22700g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Matrix f22701h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a1 f22702i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f22703j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final pe.x<Void> f22705l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f22706m = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List<Integer> f22704k = new ArrayList();

    public v0(n0.k1 k1Var, l1 l1Var, a1 a1Var, pe.x<Void> xVar, int i10) {
        this.f22695a = i10;
        this.b = l1Var;
        this.f22696c = l1Var.m();
        this.f22697d = l1Var.o();
        this.f22700g = l1Var.k();
        this.f22699f = l1Var.n();
        this.f22698e = l1Var.i();
        this.f22701h = l1Var.p();
        this.f22702i = a1Var;
        this.f22703j = String.valueOf(k1Var.hashCode());
        List<m1> listA = k1Var.a();
        Objects.requireNonNull(listA);
        Iterator<m1> it = listA.iterator();
        while (it.hasNext()) {
            this.f22704k.add(Integer.valueOf(it.next().getId()));
        }
        this.f22705l = xVar;
    }

    public pe.x<Void> a() {
        return this.f22705l;
    }

    public Rect b() {
        return this.f22698e;
    }

    public int c() {
        return this.f22700g;
    }

    public g0.f1.h d() {
        return this.f22696c;
    }

    public int e() {
        return this.f22695a;
    }

    public int f() {
        return this.f22699f;
    }

    public g0.f1.h g() {
        return this.f22697d;
    }

    public Matrix h() {
        return this.f22701h;
    }

    public List<Integer> i() {
        return this.f22704k;
    }

    public String j() {
        return this.f22703j;
    }

    public l1 k() {
        return this.b;
    }

    public boolean l() {
        return this.f22702i.h();
    }

    public boolean m() {
        return d() == null && g() == null;
    }

    public void n(g0.h1 h1Var) {
        this.f22702i.f(h1Var);
    }

    public void o(int i10) {
        if (this.f22706m != i10) {
            this.f22706m = i10;
            this.f22702i.a(i10);
        }
    }

    public void p() {
        this.f22702i.c();
    }

    public void q(androidx.camera.core.d dVar) {
        this.f22702i.g(dVar);
    }

    public void r(g0.f1.i iVar) {
        this.f22702i.d(iVar);
    }

    public void s() {
        if (this.f22706m != -1) {
            o(100);
        }
        this.f22702i.i();
    }

    public void t(Bitmap bitmap) {
        this.f22702i.b(bitmap);
    }

    public void u(g0.h1 h1Var) {
        this.f22702i.e(h1Var);
    }
}
