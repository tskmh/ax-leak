package ob;

import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class p7 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f27740a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f27742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n8 f27743e;

    public p7(n8 n8Var, String str, String str2, String str3, long j10) {
        this.f27740a = str;
        this.b = str2;
        this.f27741c = str3;
        this.f27742d = j10;
        Objects.requireNonNull(n8Var);
        this.f27743e = n8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f27740a;
        if (str == null) {
            n8 n8Var = this.f27743e;
            n8Var.z2().t0(this.b, null);
        } else {
            gb gbVar = new gb(this.f27741c, str, this.f27742d);
            n8 n8Var2 = this.f27743e;
            n8Var2.z2().t0(this.b, gbVar);
        }
    }
}
