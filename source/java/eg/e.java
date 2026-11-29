package eg;

import bg.p;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f13501d = TimeUnit.HOURS.toMillis(24);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f13502e = TimeUnit.MINUTES.toMillis(30);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f13503a = p.c();
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13504c;

    public static boolean c(int i10) {
        if (i10 != 429) {
            return i10 >= 500 && i10 < 600;
        }
        return true;
    }

    public static boolean d(int i10) {
        return (i10 >= 200 && i10 < 300) || i10 == 401 || i10 == 404;
    }

    public final synchronized long a(int i10) {
        if (c(i10)) {
            return (long) Math.min(Math.pow(2.0d, this.f13504c) + this.f13503a.e(), f13502e);
        }
        return f13501d;
    }

    public synchronized boolean b() {
        return this.f13504c == 0 || this.f13503a.a() > this.b;
    }

    public final synchronized void e() {
        this.f13504c = 0;
    }

    public synchronized void f(int i10) {
        if (d(i10)) {
            e();
            return;
        }
        this.f13504c++;
        this.b = this.f13503a.a() + a(i10);
    }
}
