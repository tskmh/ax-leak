package f4;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.annotation.NonNull;
import l4.CreationExtras;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class x0 implements androidx.p000lifecycle.j, e5.i, androidx.p000lifecycle.c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f15645a;
    public final androidx.p000lifecycle.b1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Runnable f15646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.lifecycle.a1.c f15647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.p000lifecycle.u f15648e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e5.h f15649f = null;

    public x0(@NonNull q qVar, @NonNull androidx.p000lifecycle.b1 b1Var, @NonNull Runnable runnable) {
        this.f15645a = qVar;
        this.b = b1Var;
        this.f15646c = runnable;
    }

    @Override // e5.i
    @NonNull
    public e5.f A() {
        c();
        return this.f15649f.getSavedStateRegistry();
    }

    @Override // androidx.p000lifecycle.j
    @NonNull
    public androidx.lifecycle.a1.c W() {
        Application application;
        androidx.lifecycle.a1.c cVarW = this.f15645a.W();
        if (!cVarW.equals(this.f15645a.Y)) {
            this.f15647d = cVarW;
            return cVarW;
        }
        if (this.f15647d == null) {
            Context applicationContext = this.f15645a.I1().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            q qVar = this.f15645a;
            this.f15647d = new androidx.p000lifecycle.t0(application, qVar, qVar.t());
        }
        return this.f15647d;
    }

    @Override // androidx.p000lifecycle.j
    @NonNull
    public CreationExtras Y() {
        Application application;
        Context applicationContext = this.f15645a.I1().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        l4.b bVar = new l4.b();
        if (application != null) {
            bVar.c(androidx.lifecycle.a1.a.f2301h, application);
        }
        bVar.c(androidx.p000lifecycle.o0.f2383a, this.f15645a);
        bVar.c(androidx.p000lifecycle.o0.b, this);
        if (this.f15645a.t() != null) {
            bVar.c(androidx.p000lifecycle.o0.f2384c, this.f15645a.t());
        }
        return bVar;
    }

    @Override // androidx.p000lifecycle.s
    @NonNull
    public androidx.p000lifecycle.l a() {
        c();
        return this.f15648e;
    }

    public void b(@NonNull androidx.lifecycle.l.a aVar) {
        this.f15648e.j(aVar);
    }

    public void c() {
        if (this.f15648e == null) {
            this.f15648e = new androidx.p000lifecycle.u(this);
            e5.h hVarA = e5.h.a(this);
            this.f15649f = hVarA;
            hVarA.c();
            this.f15646c.run();
        }
    }

    public boolean d() {
        return this.f15648e != null;
    }

    public void e(Bundle bundle) {
        this.f15649f.d(bundle);
    }

    public void f(@NonNull Bundle bundle) {
        this.f15649f.e(bundle);
    }

    public void g(@NonNull androidx.lifecycle.l.b bVar) {
        this.f15648e.o(bVar);
    }

    @Override // androidx.p000lifecycle.c1
    @NonNull
    public androidx.p000lifecycle.b1 w() {
        c();
        return this.b;
    }
}
