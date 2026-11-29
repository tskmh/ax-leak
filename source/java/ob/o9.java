package ob;

import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class o9 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f27675a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f27676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f27677d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ va f27678e;

    public o9(va vaVar, String str, String str2, Object obj, long j10) {
        this.f27675a = str;
        this.b = str2;
        this.f27676c = obj;
        this.f27677d = j10;
        Objects.requireNonNull(vaVar);
        this.f27678e = vaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f27678e.B(this.f27675a, this.b, this.f27676c, this.f27677d);
    }
}
