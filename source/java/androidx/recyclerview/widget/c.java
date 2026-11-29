package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f2682a;

    @NonNull
    public final Executor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final g.f<T> f2683c;

    public static final class a<T> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Object f2684d = new Object();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static Executor f2685e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Executor f2686a;
        public Executor b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final g.f<T> f2687c;

        public a(@NonNull g.f<T> fVar) {
            this.f2687c = fVar;
        }

        @NonNull
        public c<T> a() {
            if (this.b == null) {
                synchronized (f2684d) {
                    try {
                        if (f2685e == null) {
                            f2685e = Executors.newFixedThreadPool(2);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                this.b = f2685e;
            }
            return new c<>(this.f2686a, this.b, this.f2687c);
        }
    }

    public c(Executor executor, @NonNull Executor executor2, @NonNull g.f<T> fVar) {
        this.f2682a = executor;
        this.b = executor2;
        this.f2683c = fVar;
    }

    @NonNull
    public Executor a() {
        return this.b;
    }

    @NonNull
    public g.f<T> b() {
        return this.f2683c;
    }

    public Executor c() {
        return this.f2682a;
    }
}
