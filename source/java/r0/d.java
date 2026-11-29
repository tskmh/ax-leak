package r0;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import pe.x;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class d<V> implements x<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x<V> f30540a;
    public y1.c.a<V> b;

    public class a implements y1.c.InterfaceC0763c<V> {
        public a() {
        }

        @Override // y1.c.InterfaceC0763c
        public Object a(y1.c.a<V> aVar) {
            x2.g.j(d.this.b == null, "The result can only set once!");
            d.this.b = aVar;
            return "FutureChain[" + d.this + "]";
        }
    }

    public d(x<V> xVar) {
        this.f30540a = (x) x2.g.g(xVar);
    }

    public static <V> d<V> c(x<V> xVar) {
        return xVar instanceof d ? (d) xVar : new d<>(xVar);
    }

    @Override // pe.x
    public void a(Runnable runnable, Executor executor) {
        this.f30540a.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return this.f30540a.cancel(z10);
    }

    public boolean d(V v8) {
        y1.c.a<V> aVar = this.b;
        if (aVar != null) {
            return aVar.c(v8);
        }
        return false;
    }

    public boolean e(Throwable th2) {
        y1.c.a<V> aVar = this.b;
        if (aVar != null) {
            return aVar.f(th2);
        }
        return false;
    }

    public final <T> d<T> f(t.a<? super V, T> aVar, Executor executor) {
        return (d) n.x(this, aVar, executor);
    }

    public final <T> d<T> g(r0.a<? super V, T> aVar, Executor executor) {
        return (d) n.y(this, aVar, executor);
    }

    @Override // java.util.concurrent.Future
    public V get() {
        return this.f30540a.get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f30540a.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f30540a.isDone();
    }

    @Override // java.util.concurrent.Future
    public V get(long j10, TimeUnit timeUnit) {
        return this.f30540a.get(j10, timeUnit);
    }

    public d() {
        this.f30540a = y1.c.a(new a());
    }
}
