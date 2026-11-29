package ob;

import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f27094a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d2 f27095c;

    public a(d2 d2Var, String str, long j10) {
        this.f27094a = str;
        this.b = j10;
        Objects.requireNonNull(d2Var);
        this.f27095c = d2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f27095c.l(this.f27094a, this.b);
    }
}
