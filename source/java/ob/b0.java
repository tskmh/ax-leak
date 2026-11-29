package ob;

import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class b0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f27131a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d2 f27132c;

    public b0(d2 d2Var, String str, long j10) {
        this.f27131a = str;
        this.b = j10;
        Objects.requireNonNull(d2Var);
        this.f27132c = d2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f27132c.m(this.f27131a, this.b);
    }
}
