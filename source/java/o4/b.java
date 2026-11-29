package o4;

import android.content.Context;
import androidx.annotation.NonNull;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class b<D> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26770a;
    public a<D> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f26771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f26772d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f26773e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f26774f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f26775g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f26776h = false;

    public interface a<D> {
        void a(@NonNull b<D> bVar, D d10);
    }

    public b(@NonNull Context context) {
        this.f26771c = context.getApplicationContext();
    }

    public void a() {
        this.f26773e = true;
        k();
    }

    public boolean b() {
        return l();
    }

    public void c() {
        this.f26776h = false;
    }

    @NonNull
    public String d(D d10) {
        StringBuilder sb2 = new StringBuilder(64);
        if (d10 == null) {
            sb2.append("null");
        } else {
            Class<?> cls = d10.getClass();
            sb2.append(cls.getSimpleName());
            sb2.append("{");
            sb2.append(Integer.toHexString(System.identityHashCode(cls)));
            sb2.append("}");
        }
        return sb2.toString();
    }

    public void e() {
    }

    public void f(D d10) {
        a<D> aVar = this.b;
        if (aVar != null) {
            aVar.a(this, d10);
        }
    }

    @Deprecated
    public void g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mId=");
        printWriter.print(this.f26770a);
        printWriter.print(" mListener=");
        printWriter.println(this.b);
        if (this.f26772d || this.f26775g || this.f26776h) {
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.print(this.f26772d);
            printWriter.print(" mContentChanged=");
            printWriter.print(this.f26775g);
            printWriter.print(" mProcessingChange=");
            printWriter.println(this.f26776h);
        }
        if (this.f26773e || this.f26774f) {
            printWriter.print(str);
            printWriter.print("mAbandoned=");
            printWriter.print(this.f26773e);
            printWriter.print(" mReset=");
            printWriter.println(this.f26774f);
        }
    }

    public void h() {
        n();
    }

    public boolean i() {
        return this.f26773e;
    }

    public boolean j() {
        return this.f26772d;
    }

    public void k() {
    }

    public boolean l() {
        throw null;
    }

    public void m() {
        if (this.f26772d) {
            h();
        } else {
            this.f26775g = true;
        }
    }

    public void n() {
    }

    public void o() {
    }

    public void p() {
        throw null;
    }

    public void q() {
    }

    public void r(int i10, @NonNull a<D> aVar) {
        if (this.b != null) {
            throw new IllegalStateException("There is already a listener registered");
        }
        this.b = aVar;
        this.f26770a = i10;
    }

    public void s() {
        o();
        this.f26774f = true;
        this.f26772d = false;
        this.f26773e = false;
        this.f26775g = false;
        this.f26776h = false;
    }

    public void t() {
        if (this.f26776h) {
            m();
        }
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        Class<?> cls = getClass();
        sb2.append(cls.getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(cls)));
        sb2.append(" id=");
        sb2.append(this.f26770a);
        sb2.append("}");
        return sb2.toString();
    }

    public final void u() {
        this.f26772d = true;
        this.f26774f = false;
        this.f26773e = false;
        p();
    }

    public void v() {
        this.f26772d = false;
        q();
    }

    public void w(@NonNull a<D> aVar) {
        a<D> aVar2 = this.b;
        if (aVar2 == null) {
            throw new IllegalStateException("No listener register");
        }
        if (aVar2 != aVar) {
            throw new IllegalArgumentException("Attempting to unregister the wrong listener");
        }
        this.b = null;
    }
}
