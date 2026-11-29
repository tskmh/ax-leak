package pe;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public abstract class p<V> extends o<V> implements x<V> {

    public static abstract class a<V> extends p<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final x<V> f29133a;

        public a(x<V> xVar) {
            this.f29133a = (x) je.n.l(xVar);
        }

        @Override // ke.o
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public final x<V> delegate() {
            return this.f29133a;
        }
    }

    @Override // pe.x
    public void a(Runnable runnable, Executor executor) {
        c().a(runnable, executor);
    }

    /* JADX INFO: renamed from: d */
    public abstract x<? extends V> c();
}
