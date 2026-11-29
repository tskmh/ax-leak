package ob;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class aa implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f27110a;
    public final /* synthetic */ va b;

    public aa(va vaVar, AtomicReference atomicReference) {
        this.f27110a = atomicReference;
        Objects.requireNonNull(vaVar);
        this.b = vaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference = this.f27110a;
        synchronized (atomicReference) {
            try {
                try {
                    va vaVar = this.b;
                    atomicReference.set(Integer.valueOf(vaVar.f27674a.w().E(vaVar.f27674a.L().q(), e5.f27269e0)));
                    this.f27110a.notify();
                } catch (Throwable th2) {
                    this.f27110a.notify();
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
