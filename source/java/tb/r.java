package tb;

import androidx.annotation.NonNull;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class r<T> implements q<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f32340a = new Object();
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n0 f32341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32343e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32344f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Exception f32345g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f32346h;

    public r(int i10, n0 n0Var) {
        this.b = i10;
        this.f32341c = n0Var;
    }

    private final void b() {
        if (this.f32342d + this.f32343e + this.f32344f == this.b) {
            if (this.f32345g == null) {
                if (this.f32346h) {
                    this.f32341c.r();
                    return;
                } else {
                    this.f32341c.q(null);
                    return;
                }
            }
            this.f32341c.p(new ExecutionException(this.f32343e + " out of " + this.b + " underlying tasks failed", this.f32345g));
        }
    }

    @Override // tb.e
    public final void a() {
        synchronized (this.f32340a) {
            this.f32344f++;
            this.f32346h = true;
            b();
        }
    }

    @Override // tb.f
    public final void onFailure(@NonNull Exception exc) {
        synchronized (this.f32340a) {
            this.f32343e++;
            this.f32345g = exc;
            b();
        }
    }

    @Override // tb.g
    public final void onSuccess(T t8) {
        synchronized (this.f32340a) {
            this.f32342d++;
            b();
        }
    }
}
