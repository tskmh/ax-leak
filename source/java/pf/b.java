package pf;

import android.os.Process;
import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class b implements ThreadFactory {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ThreadFactory f29143e = Executors.defaultThreadFactory();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicLong f29144a = new AtomicLong();
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final StrictMode.ThreadPolicy f29146d;

    public b(String str, int i10, StrictMode.ThreadPolicy threadPolicy) {
        this.b = str;
        this.f29145c = i10;
        this.f29146d = threadPolicy;
    }

    public static /* synthetic */ void a(b bVar, Runnable runnable) {
        Process.setThreadPriority(bVar.f29145c);
        StrictMode.ThreadPolicy threadPolicy = bVar.f29146d;
        if (threadPolicy != null) {
            StrictMode.setThreadPolicy(threadPolicy);
        }
        runnable.run();
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(final Runnable runnable) {
        Thread threadNewThread = f29143e.newThread(new Runnable() { // from class: pf.a
            @Override // java.lang.Runnable
            public final void run() {
                b.a(this.f29140a, runnable);
            }
        });
        threadNewThread.setName(String.format(Locale.ROOT, "%s Thread #%d", this.b, Long.valueOf(this.f29144a.getAndIncrement())));
        return threadNewThread;
    }
}
