package tb;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class n0<TResult> extends Task<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f32333a = new Object();
    public final i0 b = new i0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f32334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f32335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f32336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Exception f32337f;

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final Task<TResult> a(@NonNull Executor executor, @NonNull e eVar) {
        this.b.a(new y(executor, eVar));
        x();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final Task<TResult> addOnCompleteListener(@NonNull OnCompleteListener<TResult> onCompleteListener) {
        this.b.a(new a0(l.f32330a, onCompleteListener));
        x();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final Task<TResult> b(@NonNull Activity activity, @NonNull OnCompleteListener<TResult> onCompleteListener) {
        a0 a0Var = new a0(l.f32330a, onCompleteListener);
        this.b.a(a0Var);
        m0.l(activity).m(a0Var);
        x();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final Task<TResult> c(@NonNull Executor executor, @NonNull OnCompleteListener<TResult> onCompleteListener) {
        this.b.a(new a0(executor, onCompleteListener));
        x();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final Task<TResult> d(@NonNull Executor executor, @NonNull f fVar) {
        this.b.a(new c0(executor, fVar));
        x();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final Task<TResult> e(@NonNull f fVar) {
        d(l.f32330a, fVar);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final Task<TResult> f(@NonNull Executor executor, @NonNull g<? super TResult> gVar) {
        this.b.a(new e0(executor, gVar));
        x();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final Task<TResult> g(@NonNull g<? super TResult> gVar) {
        f(l.f32330a, gVar);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Exception getException() {
        Exception exc;
        synchronized (this.f32333a) {
            exc = this.f32337f;
        }
        return exc;
    }

    @Override // com.google.android.gms.tasks.Task
    public final TResult getResult() {
        TResult tresult;
        synchronized (this.f32333a) {
            try {
                u();
                v();
                Exception exc = this.f32337f;
                if (exc != null) {
                    throw new i(exc);
                }
                tresult = (TResult) this.f32336e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return tresult;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final <TContinuationResult> Task<TContinuationResult> h(@NonNull Executor executor, @NonNull c<TResult, TContinuationResult> cVar) {
        n0 n0Var = new n0();
        this.b.a(new u(executor, cVar, n0Var));
        x();
        return n0Var;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final <TContinuationResult> Task<TContinuationResult> i(@NonNull Executor executor, @NonNull c<TResult, Task<TContinuationResult>> cVar) {
        n0 n0Var = new n0();
        this.b.a(new w(executor, cVar, n0Var));
        x();
        return n0Var;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean isSuccessful() {
        boolean z10;
        synchronized (this.f32333a) {
            try {
                z10 = false;
                if (this.f32334c && !this.f32335d && this.f32337f == null) {
                    z10 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final <TContinuationResult> Task<TContinuationResult> j(@NonNull c<TResult, Task<TContinuationResult>> cVar) {
        return i(l.f32330a, cVar);
    }

    @Override // com.google.android.gms.tasks.Task
    public final <X extends Throwable> TResult k(@NonNull Class<X> cls) {
        TResult tresult;
        synchronized (this.f32333a) {
            try {
                u();
                v();
                if (cls.isInstance(this.f32337f)) {
                    throw cls.cast(this.f32337f);
                }
                Exception exc = this.f32337f;
                if (exc != null) {
                    throw new i(exc);
                }
                tresult = (TResult) this.f32336e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return tresult;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean l() {
        return this.f32335d;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean m() {
        boolean z10;
        synchronized (this.f32333a) {
            z10 = this.f32334c;
        }
        return z10;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final <TContinuationResult> Task<TContinuationResult> n(Executor executor, j<TResult, TContinuationResult> jVar) {
        n0 n0Var = new n0();
        this.b.a(new g0(executor, jVar, n0Var));
        x();
        return n0Var;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final <TContinuationResult> Task<TContinuationResult> o(@NonNull j<TResult, TContinuationResult> jVar) {
        Executor executor = l.f32330a;
        n0 n0Var = new n0();
        this.b.a(new g0(executor, jVar, n0Var));
        x();
        return n0Var;
    }

    public final void p(@NonNull Exception exc) {
        o9.s.m(exc, "Exception must not be null");
        synchronized (this.f32333a) {
            w();
            this.f32334c = true;
            this.f32337f = exc;
        }
        this.b.b(this);
    }

    public final void q(Object obj) {
        synchronized (this.f32333a) {
            w();
            this.f32334c = true;
            this.f32336e = obj;
        }
        this.b.b(this);
    }

    public final boolean r() {
        synchronized (this.f32333a) {
            try {
                if (this.f32334c) {
                    return false;
                }
                this.f32334c = true;
                this.f32335d = true;
                this.b.b(this);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean s(@NonNull Exception exc) {
        o9.s.m(exc, "Exception must not be null");
        synchronized (this.f32333a) {
            try {
                if (this.f32334c) {
                    return false;
                }
                this.f32334c = true;
                this.f32337f = exc;
                this.b.b(this);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean t(Object obj) {
        synchronized (this.f32333a) {
            try {
                if (this.f32334c) {
                    return false;
                }
                this.f32334c = true;
                this.f32336e = obj;
                this.b.b(this);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void u() {
        o9.s.q(this.f32334c, "Task is not yet complete");
    }

    public final void v() {
        if (this.f32335d) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    public final void w() {
        if (this.f32334c) {
            throw d.a(this);
        }
    }

    public final void x() {
        synchronized (this.f32333a) {
            try {
                if (this.f32334c) {
                    this.b.b(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
