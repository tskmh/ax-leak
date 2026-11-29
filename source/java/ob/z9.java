package ob;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class z9 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f28067a;
    public final /* synthetic */ va b;

    public z9(va vaVar, AtomicReference atomicReference) {
        this.f28067a = atomicReference;
        Objects.requireNonNull(vaVar);
        this.b = vaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference = this.f28067a;
        synchronized (atomicReference) {
            try {
                try {
                    va vaVar = this.b;
                    atomicReference.set(Long.valueOf(vaVar.f27674a.w().D(vaVar.f27674a.L().q(), e5.f27266d0)));
                    this.f28067a.notify();
                } catch (Throwable th2) {
                    this.f28067a.notify();
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
