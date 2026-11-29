package n4;

import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.p000lifecycle.a1;
import androidx.p000lifecycle.b1;
import androidx.p000lifecycle.d0;
import androidx.p000lifecycle.e0;
import androidx.p000lifecycle.s;
import androidx.p000lifecycle.x0;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import w1.k;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class b extends n4.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f25364c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final s f25365a;

    @NonNull
    public final c b;

    public static class a<D> extends d0<D> implements o4.b.a<D> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final int f25366l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final Bundle f25367m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @NonNull
        public final o4.b<D> f25368n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public s f25369o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public C0493b<D> f25370p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public o4.b<D> f25371q;

        public a(int i10, Bundle bundle, @NonNull o4.b<D> bVar, o4.b<D> bVar2) {
            this.f25366l = i10;
            this.f25367m = bundle;
            this.f25368n = bVar;
            this.f25371q = bVar2;
            bVar.r(i10, this);
        }

        @Override // o4.b.a
        public void a(@NonNull o4.b<D> bVar, D d10) {
            if (b.f25364c) {
                Log.v("LoaderManager", "onLoadComplete: " + this);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                o(d10);
                return;
            }
            if (b.f25364c) {
                Log.w("LoaderManager", "onLoadComplete was incorrectly called on a background thread");
            }
            m(d10);
        }

        @Override // androidx.p000lifecycle.a0
        public void k() {
            if (b.f25364c) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            this.f25368n.u();
        }

        @Override // androidx.p000lifecycle.a0
        public void l() {
            if (b.f25364c) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            this.f25368n.v();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.p000lifecycle.a0
        public void n(@NonNull e0<? super D> e0Var) {
            super.n(e0Var);
            this.f25369o = null;
            this.f25370p = null;
        }

        @Override // androidx.p000lifecycle.d0, androidx.p000lifecycle.a0
        public void o(D d10) {
            super.o(d10);
            o4.b<D> bVar = this.f25371q;
            if (bVar != null) {
                bVar.s();
                this.f25371q = null;
            }
        }

        public o4.b<D> p(boolean z10) {
            if (b.f25364c) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            this.f25368n.b();
            this.f25368n.a();
            C0493b<D> c0493b = this.f25370p;
            if (c0493b != null) {
                n(c0493b);
                if (z10) {
                    c0493b.d();
                }
            }
            this.f25368n.w(this);
            if ((c0493b == null || c0493b.c()) && !z10) {
                return this.f25368n;
            }
            this.f25368n.s();
            return this.f25371q;
        }

        public void q(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f25366l);
            printWriter.print(" mArgs=");
            printWriter.println(this.f25367m);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.f25368n);
            this.f25368n.g(str + "  ", fileDescriptor, printWriter, strArr);
            if (this.f25370p != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.f25370p);
                this.f25370p.b(str + "  ", printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(r().d(f()));
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(h());
        }

        @NonNull
        public o4.b<D> r() {
            return this.f25368n;
        }

        public void s() {
            s sVar = this.f25369o;
            C0493b<D> c0493b = this.f25370p;
            if (sVar == null || c0493b == null) {
                return;
            }
            super.n(c0493b);
            i(sVar, c0493b);
        }

        @NonNull
        public o4.b<D> t(@NonNull s sVar, @NonNull n4.a.InterfaceC0492a<D> interfaceC0492a) {
            C0493b<D> c0493b = new C0493b<>(this.f25368n, interfaceC0492a);
            i(sVar, c0493b);
            C0493b<D> c0493b2 = this.f25370p;
            if (c0493b2 != null) {
                n(c0493b2);
            }
            this.f25369o = sVar;
            this.f25370p = c0493b;
            return this.f25368n;
        }

        @NonNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append("LoaderInfo{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" #");
            sb2.append(this.f25366l);
            sb2.append(" : ");
            Class<?> cls = this.f25368n.getClass();
            sb2.append(cls.getSimpleName());
            sb2.append("{");
            sb2.append(Integer.toHexString(System.identityHashCode(cls)));
            sb2.append("}}");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: n4.b$b, reason: collision with other inner class name */
    public static class C0493b<D> implements e0<D> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final o4.b<D> f25372a;

        @NonNull
        public final n4.a.InterfaceC0492a<D> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f25373c = false;

        public C0493b(@NonNull o4.b<D> bVar, @NonNull n4.a.InterfaceC0492a<D> interfaceC0492a) {
            this.f25372a = bVar;
            this.b = interfaceC0492a;
        }

        @Override // androidx.p000lifecycle.e0
        public void a(D d10) {
            if (b.f25364c) {
                Log.v("LoaderManager", "  onLoadFinished in " + this.f25372a + ": " + this.f25372a.d(d10));
            }
            this.f25373c = true;
            this.b.a(this.f25372a, d10);
        }

        public void b(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.f25373c);
        }

        public boolean c() {
            return this.f25373c;
        }

        public void d() {
            if (this.f25373c) {
                if (b.f25364c) {
                    Log.v("LoaderManager", "  Resetting: " + this.f25372a);
                }
                this.b.c(this.f25372a);
            }
        }

        @NonNull
        public String toString() {
            return this.b.toString();
        }
    }

    public static class c extends x0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a1.c f25374d = new a();
        public k<a> b = new k<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f25375c = false;

        public static class a implements a1.c {
            @Override // androidx.lifecycle.a1.c
            @NonNull
            public <T extends x0> T a(@NonNull Class<T> cls) {
                return new c();
            }
        }

        @NonNull
        public static c g(b1 b1Var) {
            return (c) new a1(b1Var, f25374d).a(c.class);
        }

        @Override // androidx.p000lifecycle.x0
        public void d() {
            super.d();
            int iL = this.b.l();
            for (int i10 = 0; i10 < iL; i10++) {
                this.b.o(i10).p(true);
            }
            this.b.b();
        }

        public void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.b.l() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i10 = 0; i10 < this.b.l(); i10++) {
                    a aVarO = this.b.o(i10);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.b.i(i10));
                    printWriter.print(": ");
                    printWriter.println(aVarO.toString());
                    aVarO.q(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        public void f() {
            this.f25375c = false;
        }

        public <D> a<D> h(int i10) {
            return this.b.e(i10);
        }

        public boolean i() {
            return this.f25375c;
        }

        public void j() {
            int iL = this.b.l();
            for (int i10 = 0; i10 < iL; i10++) {
                this.b.o(i10).s();
            }
        }

        public void k(int i10, @NonNull a aVar) {
            this.b.k(i10, aVar);
        }

        public void l() {
            this.f25375c = true;
        }
    }

    public b(@NonNull s sVar, @NonNull b1 b1Var) {
        this.f25365a = sVar;
        this.b = c.g(b1Var);
    }

    @Override // n4.a
    @Deprecated
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.b.e(str, fileDescriptor, printWriter, strArr);
    }

    @Override // n4.a
    @NonNull
    public <D> o4.b<D> c(int i10, Bundle bundle, @NonNull n4.a.InterfaceC0492a<D> interfaceC0492a) {
        if (this.b.i()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        a<D> aVarH = this.b.h(i10);
        if (f25364c) {
            Log.v("LoaderManager", "initLoader in " + this + ": args=" + bundle);
        }
        if (aVarH == null) {
            return e(i10, bundle, interfaceC0492a, null);
        }
        if (f25364c) {
            Log.v("LoaderManager", "  Re-using existing loader " + aVarH);
        }
        return aVarH.t(this.f25365a, interfaceC0492a);
    }

    @Override // n4.a
    public void d() {
        this.b.j();
    }

    @NonNull
    public final <D> o4.b<D> e(int i10, Bundle bundle, @NonNull n4.a.InterfaceC0492a<D> interfaceC0492a, o4.b<D> bVar) {
        try {
            this.b.l();
            o4.b<D> bVarB = interfaceC0492a.b(i10, bundle);
            if (bVarB == null) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
            }
            if (bVarB.getClass().isMemberClass() && !Modifier.isStatic(bVarB.getClass().getModifiers())) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + bVarB);
            }
            a aVar = new a(i10, bundle, bVarB, bVar);
            if (f25364c) {
                Log.v("LoaderManager", "  Created new loader " + aVar);
            }
            this.b.k(i10, aVar);
            this.b.f();
            return aVar.t(this.f25365a, interfaceC0492a);
        } catch (Throwable th2) {
            this.b.f();
            throw th2;
        }
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("LoaderManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        Class<?> cls = this.f25365a.getClass();
        sb2.append(cls.getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(cls)));
        sb2.append("}}");
        return sb2.toString();
    }
}
