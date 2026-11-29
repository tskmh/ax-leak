package ob;

import java.util.Map;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class e6 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d6 f27320a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Throwable f27321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f27322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f27323e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f27324f;

    public /* synthetic */ e6(String str, d6 d6Var, int i10, Throwable th2, byte[] bArr, Map map, byte[] bArr2) {
        o9.s.l(d6Var);
        this.f27320a = d6Var;
        this.b = i10;
        this.f27321c = th2;
        this.f27322d = bArr;
        this.f27323e = str;
        this.f27324f = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f27320a.a(this.f27323e, this.b, this.f27321c, this.f27322d, this.f27324f);
    }
}
