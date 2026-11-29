package eh;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f13581a;
    public static final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ThreadFactory f13582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final BlockingQueue<Runnable> f13583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Executor f13584e;

    public class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicInteger f13585a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "ReportingThread #" + this.f13585a.getAndIncrement());
        }
    }

    public static class b implements RejectedExecutionHandler {
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f13581a = iAvailableProcessors;
        b = (iAvailableProcessors * 2) + 1;
        f13582c = new a();
        f13583d = new LinkedBlockingQueue(128);
    }

    public static synchronized Executor a() {
        try {
            if (f13584e == null) {
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, b, 30L, TimeUnit.SECONDS, f13583d, f13582c);
                threadPoolExecutor.allowCoreThreadTimeOut(true);
                threadPoolExecutor.setRejectedExecutionHandler(new b());
                f13584e = threadPoolExecutor;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f13584e;
    }
}
