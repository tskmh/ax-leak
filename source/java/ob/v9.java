package ob;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class v9 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f27903a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f27905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ va f27906e;

    public v9(va vaVar, AtomicReference atomicReference, String str, String str2, String str3, boolean z10) {
        this.f27903a = atomicReference;
        this.b = str2;
        this.f27904c = str3;
        this.f27905d = z10;
        Objects.requireNonNull(vaVar);
        this.f27906e = vaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f27906e.f27674a.J().g0(this.f27903a, null, this.b, this.f27904c, this.f27905d);
    }
}
