package di;

import java.util.HashMap;
import java.util.function.LongSupplier;
import ok.q;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static m f12499d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LongSupplier f12501c = new LongSupplier() { // from class: di.l
        @Override // java.util.function.LongSupplier
        public final long getAsLong() {
            return System.currentTimeMillis();
        }
    };
    public HashMap<String, Long> b = new HashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f12500a = 180000;

    public static m b() {
        m mVar = f12499d;
        if (mVar != null) {
            return mVar;
        }
        synchronized (m.class) {
            try {
                if (f12499d == null) {
                    f12499d = new m();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f12499d;
    }

    public boolean a(String str) {
        q.h("WebFragmentRefreshHelper", "Checking is refresh is needed. url=" + str);
        boolean z10 = false;
        if (this.b.containsKey(str)) {
            long jLongValue = this.b.get(str).longValue();
            this.b.put(str, Long.valueOf(this.f12501c.getAsLong()));
            z10 = this.f12501c.getAsLong() - jLongValue >= this.f12500a;
            q.h("WebFragmentRefreshHelper", "Needs refresh=" + z10);
        }
        return z10;
    }

    public void c(String str) {
        this.b.put(str, Long.MAX_VALUE);
    }

    public void d(long j10) {
        this.f12500a = j10;
    }
}
