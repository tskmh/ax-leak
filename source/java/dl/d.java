package dl;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class d implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Deque<Runnable> f12541a = new ArrayDeque();
    public final ScheduledExecutorService b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Runnable f12542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f12543d;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f12544a;

        public a(Runnable runnable) {
            this.f12544a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f12544a.run();
            } finally {
                d.this.c();
            }
        }
    }

    public d(Executor executor, int i10) {
        this.b = (ScheduledExecutorService) executor;
        this.f12543d = i10;
    }

    public final synchronized void c() {
        Runnable runnablePoll = this.f12541a.poll();
        this.f12542c = runnablePoll;
        if (runnablePoll != null) {
            this.b.schedule(runnablePoll, this.f12543d, TimeUnit.MILLISECONDS);
            this.f12541a.clear();
        }
    }

    @Override // java.util.concurrent.Executor
    public synchronized void execute(Runnable runnable) {
        this.f12541a.addFirst(new a(runnable));
        if (this.f12542c == null) {
            c();
        }
    }
}
