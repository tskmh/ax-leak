package ob;

import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class ib implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gb f27504a;
    public final /* synthetic */ gb b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f27505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f27506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ob f27507e;

    public ib(ob obVar, gb gbVar, gb gbVar2, long j10, boolean z10) {
        this.f27504a = gbVar;
        this.b = gbVar2;
        this.f27505c = j10;
        this.f27506d = z10;
        Objects.requireNonNull(obVar);
        this.f27507e = obVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f27507e.B(this.f27504a, this.b, this.f27505c, this.f27506d, null);
    }
}
