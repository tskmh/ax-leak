package q0;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class d implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile d f29751a;

    public static Executor b() {
        if (f29751a != null) {
            return f29751a;
        }
        synchronized (d.class) {
            try {
                if (f29751a == null) {
                    f29751a = new d();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f29751a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }
}
