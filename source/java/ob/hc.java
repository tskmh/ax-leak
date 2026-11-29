package ob;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class hc implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f27449a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hf f27451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yc f27452e;

    public hc(yc ycVar, AtomicReference atomicReference, String str, String str2, String str3, hf hfVar) {
        this.f27449a = atomicReference;
        this.b = str2;
        this.f27450c = str3;
        this.f27451d = hfVar;
        Objects.requireNonNull(ycVar);
        this.f27452e = ycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        AtomicReference atomicReference2 = this.f27449a;
        synchronized (atomicReference2) {
            try {
                try {
                    yc ycVar = this.f27452e;
                    i5 i5VarN = ycVar.N();
                    if (i5VarN == null) {
                        ycVar.f27674a.a().o().d("(legacy) Failed to get conditional properties; not connected to service", null, this.b, this.f27450c);
                        atomicReference2.set(Collections.EMPTY_LIST);
                        atomicReference2.notify();
                        return;
                    }
                    if (TextUtils.isEmpty(null)) {
                        hf hfVar = this.f27451d;
                        o9.s.l(hfVar);
                        atomicReference2.set(i5VarN.l1(this.b, this.f27450c, hfVar));
                    } else {
                        atomicReference2.set(i5VarN.L(null, this.b, this.f27450c));
                    }
                    ycVar.J();
                    atomicReference = this.f27449a;
                    atomicReference.notify();
                } catch (RemoteException e10) {
                    this.f27452e.f27674a.a().o().d("(legacy) Failed to get conditional properties; remote exception", null, this.b, e10);
                    this.f27449a.set(Collections.EMPTY_LIST);
                    atomicReference = this.f27449a;
                }
            } catch (Throwable th2) {
                this.f27449a.notify();
                throw th2;
            }
        }
    }
}
